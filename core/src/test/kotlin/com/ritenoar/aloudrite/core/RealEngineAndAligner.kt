package com.ritenoar.aloudrite.core

import org.junit.Assume.assumeTrue
import java.nio.file.Files
import java.nio.file.Path

// What the tests with the real engine and the real forced aligner share: the check that their models are in place, which
// skips the test where one is not, and the audio of a piece as the engine makes it

class RealEngineAndAligner(
    val engine: KokoroSpeechEngine,
    val aligner: WordAligner,
    val voice: Voice,
    val phonemeRows: PhonemeRows,
)

fun withTheRealEngineAndAligner(use: (RealEngineAndAligner) -> Unit) {
    assumeTrue(isSpeechSupported(System.getProperty("os.name"), System.getProperty("os.arch")))
    val speechModel = SPEECH_MODELS.single { it.packageName == "kokoro-multi-lang-v1_0" }
    val speechFolder = speechModel.folderIn(userModelsFolder())
    assumeTrue("The model ${speechModel.packageName} is not in $speechFolder", speechModel.isInPlace(speechFolder))
    val alignerFolder = alignerFolderInPlace()
    val voice = checkNotNull(voiceNamed("af_heart"))

    val tokenLines = Files.readAllLines(speechFolder.resolve(TOKENS_FILE_NAME))
    val phonemeRows = PhonemeRows(tokenCodePointsOf(tokenLines), EspeakPhonemes::sentencesOf)
    KokoroSpeechEngine(speechFolder, speechModel.modelFileName, engineThreadCount(Runtime.getRuntime().availableProcessors()), debugOutput = false).use { engine ->
        ForcedWordAligner(alignerFolder).use { aligner -> use(RealEngineAndAligner(engine, aligner, voice, phonemeRows)) }
    }
}

fun alignerFolderInPlace(): Path {
    val folder = ALIGNER_MODEL.folderIn(userModelsFolder())
    assumeTrue("The model ${ALIGNER_MODEL.packageName} is not in $folder", ALIGNER_MODEL.isInPlace(folder))
    return folder
}

fun RealEngineAndAligner.audioOf(piece: ReadingSegment, speed: ReadingSpeed): FloatArray {
    val rows = mutableListOf<FloatArray>()
    engine.speak((piece.spoken as Words).text, speed.forTheEngine, voice) { samples ->
        rows += samples.copyOf()
        true
    }
    return rows.reduce { all, row -> all + row }
}

// A long sentence is cut into several pieces, each of which is aligned on its own as at play time
fun piecesOfWordsOf(sentence: String): List<ReadingSegment> =
    ReadingSegments(placedWhatToRead(sentence).placedParts).segments.filter { it.words.isNotEmpty() }
