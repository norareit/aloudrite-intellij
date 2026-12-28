package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale
import kotlin.math.abs

// Runs the real engine with the fp32 model and the real forced aligner, without playing anything, and skips where either
// model is not in its folder. For sentences with code, paths, numbers and symbols, the starts that the plugin uses
// are compared with those of a reference: the same audio aligned with the words of the sentence written out by hand. Each
// test goes through all its sentences and names every one that is wrong
class RealAlignerTimesTest {

    // The words of the reference for each word of the sentence that is not given as its own text, and the word from which on
    // the starts are compared
    private class ReferencedSentence(val text: String, val firstCompared: String, val wordsOf: Map<String, String>)

    // The start is null for a word that has none
    private class ComparedWord(val text: String, val start: Double?, val reference: Double?)

    @Test
    fun atNormalSpeedTheWordsAfterCodePathsAndNumbersStartWhereTheReferenceHasThem() = assertTheStartsAreThoseOfTheReference("1.0")

    @Test
    fun atOneAndAHalfTheWordsAfterCodePathsAndNumbersStartWhereTheReferenceHasThem() = assertTheStartsAreThoseOfTheReference("1.5")

    @Test
    fun atNormalSpeedWordsAfterSpokenSymbolsStartWhereTheReferenceHasThem() =
        assertTheStartsAreThoseOfTheReference("1.0", SPOKEN_SYMBOL_SENTENCES)

    @Test
    fun atOneAndAHalfWordsAfterSpokenSymbolsStartWhereTheReferenceHasThem() =
        assertTheStartsAreThoseOfTheReference("1.5", SPOKEN_SYMBOL_SENTENCES)

    @Test
    fun atNormalSpeedWordsAfterRunsOfDotsStartWhereTheReferenceHasThem() =
        assertTheStartsAreThoseOfTheReference("1.0", DOT_SENTENCES)

    @Test
    fun atOneAndAHalfWordsAfterRunsOfDotsStartWhereTheReferenceHasThem() =
        assertTheStartsAreThoseOfTheReference("1.5", DOT_SENTENCES)

    @Test
    fun atOneAndAHalfThePiecesWithManyDotsAreAligned() = withTheRealEngineAndAligner { real ->
        val speed = checkNotNull(parsedSpeed("1.5"))

        val failed = DOT_SENTENCES.take(3).flatMap { sentence ->
            piecesOfWordsOf(sentence.text).filter { piece ->
                // The plugin takes an exception of the aligner as a failed alignment
                runCatching { real.startsOf(real.audioOf(piece, speed), partsOfThePiece(piece, ::wordsOfNameByEspeak)) }.getOrNull() == null
            }.map { "\"${(it.spoken as Words).text}\" of \"${sentence.text}\"" }
        }

        assertEquals("Alignments that failed:\n${failed.joinToString("\n")}\n", 0, failed.size)
    }

    @Test
    fun theWindowsPathReferenceOmitsTheUnspokenDriveColon() = withTheRealEngineAndAligner { real ->
        val piece = piecesOfWordsOf(WINDOWS_PATH_SENTENCE.text).single()
        val word = piece.words.single { "\\" in it.text }
        val phonemes = real.phonemesOf((piece.spoken as Words).text)
        assertTrue(phonemes, phonemes.contains("sˈiː bˈækslæʃ"))
        assertFalse(phonemes, phonemes.contains("kˈoʊlən"))
        assertFalse("The reference includes the unspoken drive colon", referenceWordsOf(word, WINDOWS_PATH_SENTENCE.wordsOf).contains("colon"))
    }

    @Test
    fun atNormalSpeedEveryWordOfASentenceWithASymbolThatStandsAloneHasAStart() = assertEveryWordHasAStart("1.0")

    @Test
    fun atOneAndAHalfEveryWordOfASentenceWithASymbolThatStandsAloneHasAStart() = assertEveryWordHasAStart("1.5")

    private fun assertTheStartsAreThoseOfTheReference(speedText: String, sentences: List<ReferencedSentence> = REFERENCED_SENTENCES) = withTheRealEngineAndAligner { real ->
        val speed = checkNotNull(parsedSpeed(speedText))

        val wrong = sentences.flatMapIndexed { index, sentence -> real.wrongStartsOf(index + 1, sentence, speed) }

        assertEquals("Wrong starts at ${speed.display}:\n${wrong.joinToString("\n")}\n", 0, wrong.size)
    }

    private fun RealEngineAndAligner.wrongStartsOf(number: Int, sentence: ReferencedSentence, speed: ReadingSpeed): List<String> {
        val where = "sentence $number at ${speed.display}"
        val words = piecesOfWordsOf(sentence.text).flatMap { comparedWordsOf(it, sentence, speed, where) }
        val first = words.indexOfFirst { bareTextOf(it.text) == sentence.firstCompared }
        check(first >= 0) { "\"${sentence.firstCompared}\" is not a word of $where" }
        println("$where: " + words.joinToString { "${it.text} ${shown(it.start)}/${shown(it.reference)}" })
        return words.drop(first).filterNot { isNearTheReference(it) }
            .map { "$where: \"${it.text}\" starts at ${shown(it.start)}, in the reference at ${shown(it.reference)}" }
    }

    private fun isNearTheReference(word: ComparedWord): Boolean {
        if (word.start == null || word.reference == null) return word.start == word.reference
        return abs(word.start - word.reference) <= LARGEST_DIFFERENCE_SECONDS
    }

    // Both alignments are of the same audio
    private fun RealEngineAndAligner.comparedWordsOf(piece: ReadingSegment, sentence: ReferencedSentence, speed: ReadingSpeed, where: String): List<ComparedWord> {
        val samples = audioOf(piece, speed)
        val text = (piece.spoken as Words).text
        println("$where: $text: ${phonemesOf(text)}")
        val reference = checkNotNull(startsOf(samples, piece.words.map { referenceWordsOf(it, sentence.wordsOf) })) { "No reference alignment for $where" }
        // The plugin takes an exception of the aligner as a failed alignment, which leaves every word without a start
        val starts = runCatching { startsOf(samples, partsOfThePiece(piece, ::wordsOfNameByEspeak)) }.getOrNull() ?: piece.words.map { null }
        return piece.words.indices.map { ComparedWord(piece.words[it].text, starts[it], reference[it]) }
    }

    private fun RealEngineAndAligner.phonemesOf(text: String): String =
        phonemeRows.rowsOf(text, voice.accent.espeakLanguage).joinToString(" | ") { String(it, 0, it.size) }

    private fun assertEveryWordHasAStart(speedText: String) = withTheRealEngineAndAligner { real ->
        val speed = checkNotNull(parsedSpeed(speedText))

        val wrong = SENTENCES_WITH_A_SYMBOL.flatMap { (text, wordsOf) -> real.wordsWithoutAStartOf(text, wordsOf, speed) }

        assertEquals("Words without a start at ${speed.display}:\n${wrong.joinToString("\n")}\n", 0, wrong.size)
    }

    private fun RealEngineAndAligner.wordsWithoutAStartOf(sentence: String, wordsOf: Map<String, String>, speed: ReadingSpeed): List<String> =
        piecesOfWordsOf(sentence).flatMap { piece ->
            val audio = audioOf(piece, speed)
            val reference = startsOf(audio, piece.words.map { referenceWordsOf(it, wordsOf) }) ?: piece.words.map { null }
            val starts = startsOf(audio, partsOfThePiece(piece, ::wordsOfNameByEspeak)) ?: piece.words.map { null }
            println("\"$sentence\" at ${speed.display}: " + piece.words.zip(starts).joinToString { (word, start) -> "${word.text} ${shown(start)}" })
            piece.words.indices.filter { starts[it] == null || reference[it] == null }.map { "\"${piece.words[it].text}\" of \"$sentence\"" }
        }

    // The start of each word in seconds, or null where the plugin would take no alignment
    private fun RealEngineAndAligner.startsOf(samples: FloatArray, partsOfWords: List<List<String>>): List<Double?>? {
        val intervals = aligner.align(samples, engine.sampleRate, partsOfWords.flatten())
        val alignment = wordStartsOf(partsOfWords, intervals, engine.sampleRate, samples.size) ?: return null
        return alignment.starts.map { start -> start?.let { it.toDouble() / engine.sampleRate } }
    }

    private fun referenceWordsOf(word: HeardWord, wordsOf: Map<String, String>): List<String> {
        val bare = bareTextOf(word.text)
        return (wordsOf[word.text] ?: wordsOf[bare] ?: bare.lowercase(Locale.ROOT)).split(" ").filter { it.isNotEmpty() }
    }

    private fun bareTextOf(text: String) = text.trim { isPunctuation(it.code) }

    private fun shown(seconds: Double?) = seconds?.let { String.format(Locale.ROOT, "%.2f", it) } ?: "none"

    private companion object {
        const val LARGEST_DIFFERENCE_SECONDS = 0.25

        const val PATH = "research/2026-12-21-declines-and-run-outs"
        const val WORDS_OF_THE_PATH = "research slash two thousand twenty six dash twelve dash twenty one declines and run outs slash"

        // The sentences 1 to 10 of "Observed behavior" in the spec of unit 0053, in its order
        val REFERENCED_SENTENCES = listOf(
            ReferencedSentence(
                "The research in `$PATH/` covers 416 orchestrator runs of 208 units in 16 projects,", "covers",
                mapOf(PATH to WORDS_OF_THE_PATH, "416" to "four hundred sixteen", "208" to "two hundred eight", "16" to "sixteen"),
            ),
            ReferencedSentence(
                "Open `src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt` in the editor and look at the first function.", "in",
                mapOf("src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt" to
                    "s r c slash main slash kotlin slash com slash ritenoar slash aloudrite slash core slash word alignment dot k t"),
            ),
            ReferencedSentence(
                "The test `theSentencesOfTheTrialAreAlignedOneIntervalToAWordInOrderWithinTheAudio` runs the real engine and then the aligner.", "runs",
                mapOf(
                    "theSentencesOfTheTrialAreAlignedOneIntervalToAWordInOrderWithinTheAudio" to
                        "the sentences of the trial are aligned one interval to a word in order within the audio",
                ),
            ),
            ReferencedSentence(
                "The commit `269ca8b` records the fixes of the review findings.", "records",
                mapOf("269ca8b" to "two hundred sixty nine ca eight b"),
            ),
            ReferencedSentence(
                "Set `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` before you run the measurement in the core module.", "before",
                mapOf("ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1" to "aloudrite measure highlight following equals one"),
            ),
            ReferencedSentence(
                "The function `parseConfig` returns null when the file is missing.", "returns",
                mapOf("parseConfig" to "parse config"),
            ),
            ReferencedSentence(
                "The settings are in `agentrite.json` at the root of the project and hold the default branch.", "at",
                mapOf("agentrite.json" to "agentrite dot json"),
            ),
            ReferencedSentence(
                "The class `HighlightFollowingMeasurement` runs only where the model is in its folder.", "runs",
                mapOf("HighlightFollowingMeasurement" to "highlight following measurement"),
            ),
            ReferencedSentence(
                "The research in $PATH/ covers many runs of the units in the projects.", "covers",
                mapOf(PATH to WORDS_OF_THE_PATH),
            ),
            ReferencedSentence(
                "It moved from version 1.13.8 to version 2.0.2 and takes 21,944,710 bytes on the disk of the user.", "to",
                mapOf(
                    "1.13.8" to "one point one three point eight",
                    "2.0.2" to "two point zero point two",
                    "21,944,710" to "twenty one million nine hundred forty four thousand seven hundred ten",
                ),
            ),
        )

        val WINDOWS_PATH_SENTENCE = ReferencedSentence(
            "The key `C:\\Users\\stef\\AppData` is only there on Windows machines.", "is",
            mapOf("C:\\Users\\stef\\AppData" to "c backslash users backslash stef backslash app data"),
        )

        // The sentences of "Observed behavior" of unit 0054, with the words of the reference written by hand
        val SPOKEN_SYMBOL_SENTENCES = listOf(
            REFERENCED_SENTENCES[0],
            REFERENCED_SENTENCES[8],
            REFERENCED_SENTENCES[4],
            ReferencedSentence(
                "Neither `agent.sh` nor `agent` exists or is in the index.", "nor",
                mapOf("agent.sh" to "agent dot s h"),
            ),
            ReferencedSentence(
                "The fix of the Java binding for characters above U+FFFF, pull request 4062 of sherpa-onnx, was merged after the removal of eSpeak NG and is only in sherpa-onnx 2.0.",
                "pull", mapOf(
                    "U+FFFF" to "u plus f f f f", "4062" to "four thousand sixty two",
                    "sherpa-onnx" to "sherpa onnx", "eSpeak" to "e speak", "NG" to "n g", "2.0" to "two point zero",
                ),
            ),
            WINDOWS_PATH_SENTENCE,
            ReferencedSentence(
                "It costs $12.50 a month and is paid on the 1st of the month.", "a",
                mapOf("$12.50" to "dollar twelve point five zero", "1st" to "first"),
            ),
            ReferencedSentence(
                "Write `SpeechService.kt`, an application-level light service, `@Service(Service.Level.APP)`, that is `Disposable`.", "an",
                mapOf(
                    "SpeechService.kt" to "speech service dot k t", "application-level" to "application level",
                    "Service(Service.Level.APP" to "at service service dot level dot a p p",
                ),
            ),
        )

        // The sentences of "Observed behavior" of unit 0056, with the words that the voice says written by hand
        val DOT_SENTENCES = listOf(
            ReferencedSentence(
                "The directory `../../../bin` is available.", "is",
                mapOf("../../../bin" to "dot slash slash slash bin"),
            ),
            ReferencedSentence(
                "Run `../../../../gradlew test` in the folder of the module.", "test",
                mapOf("../../../../gradlew" to "dot slash slash slash slash gradlew"),
            ),
            ReferencedSentence("Wait...what is this about?", "is", mapOf("Wait...what" to "wait what")),
            ReferencedSentence(
                "Run `../../tools/build` to build the plugin.", "to",
                mapOf("../../tools/build" to "dot slash slash tools slash build"),
            ),
            ReferencedSentence(
                "The command `git diff main...dev` shows the changes.", "shows",
                mapOf("main...dev" to "main dev"),
            ),
            ReferencedSentence(
                "Run `cp -r .. dest` in the folder.", "dest",
                mapOf("cp" to "c p", "-r" to "r", ".." to "dot"),
            ),
        )

        val SENTENCES_WITH_A_SYMBOL = listOf(
            "Set `max_threads = 6` in the file and start it again." to
                mapOf("max_threads" to "max threads", "=" to "equals", "6" to "six"),
            "The sum a + b is given to the function as its first value." to mapOf("+" to "plus"),
        )
    }
}
