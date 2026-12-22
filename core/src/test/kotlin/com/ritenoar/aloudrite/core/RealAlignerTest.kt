package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files

// Runs the real engine with the fp32 model and the real forced aligner with its model, without playing anything, and skips
// where either model is not in its folder. A sentence of the trial of unit 0028 is made at two speeds and aligned with its
// words, which the aligner must place one interval each, in order, within the audio, an end allowed to lie past it by less than one step
// of the aligner's times. Unit 0035 adds a sentence with an
// emoji, which the voice reads by its name and the aligner is given as the word it has no line for
class RealAlignerTest {

    @Test
    fun theSentencesOfTheTrialAreAlignedOneIntervalToAWordInOrderWithinTheAudio() {
        withTheRealEngineAndAligner { real ->
            for (speed in listOf("1.0", "1.5").map { checkNotNull(parsedSpeed(it)) }) {
                for (sentence in TRIAL_SENTENCES + SENTENCE_WITH_AN_EMOJI) {
                    piecesOfWordsOf(sentence).forEach { piece -> real.assertPieceAligned(piece, sentence, speed) }
                }
            }
        }
    }

    // The aligner gives no interval for a character above U+FFFF, so the plugin gives it the word it names as WORD_THE_LEXICON_LACKS.
    // It places the speech of the name there only while its lexicon has no line for that word
    @Test
    fun theLexiconOfTheAlignerHoldsNoLineForTheWordGivenInPlaceOfAnEmoji() {
        val alignerFolder = alignerFolderInPlace()

        val lines = Files.readAllLines(alignerFolder.resolve("lexicon.txt"))

        assertTrue("lexicon.txt holds ${lines.size} lines", lines.size > 1000)
        assertEquals(emptyList<String>(), lines.filter { it.substringBefore('\t').substringBefore(' ') == WORD_THE_LEXICON_LACKS })
    }

    private fun RealEngineAndAligner.assertPieceAligned(segment: ReadingSegment, sentence: String, speed: ReadingSpeed) {
        val samples = audioOf(segment, speed)
        val parts = partsOfThePiece(segment, ::isSpelledOutByEspeak)
        val where = "\"$sentence\" at ${speed.display}"

        val intervals = aligner.align(samples, engine.sampleRate, parts.flatten())

        val spoken = intervals.filter { it.text.isNotBlank() }
        assertEquals("Intervals with text for $where", parts.sumOf { it.size }, spoken.size)
        assertEquals("Texts of the intervals for $where", parts.flatten(), spoken.map { it.text.lowercase() })
        val seconds = samples.size.toDouble() / engine.sampleRate
        for (interval in spoken) {
            assertTrue("$interval starts at or before its end for $where", interval.startSeconds <= interval.endSeconds)
            assertTrue("$interval starts within the audio for $where", interval.startSeconds >= 0.0)
            assertTrue("$interval ends within the $seconds s of audio and less than $ALIGNER_STEP_SECONDS s past it for $where", isEndWithinTheAudio(interval.endSeconds, seconds))
        }
        assertNotNull("An alignment for $where", wordStartsOf(parts, intervals, engine.sampleRate, samples.size))
    }

    private companion object {
        val SENTENCE_WITH_AN_EMOJI = "Before the sign, ${String(Character.toChars(0x1F600))} and after the sign."
    }
}
