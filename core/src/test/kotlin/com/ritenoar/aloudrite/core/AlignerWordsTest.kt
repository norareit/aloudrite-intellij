package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Locale

class AlignerWordsTest {
    private fun partsOf(word: HeardWord): List<String> = partsOf(word, WordBoundaries(true, true)) { false }

    private fun heardWord(text: String) = HeardWord(SourceRange(0, text.length), SourceRange(0, text.length), text.length, text)

    @Test
    fun aWordIsSplitAtWhiteSpaceStrippedOfPunctuationAtBothEndsAndLowercased() {
        assertEquals(listOf("hello"), partsOf(heardWord("\"Hello,\"")))
        assertEquals(listOf("don't"), partsOf(heardWord("Don't")))
        assertEquals(listOf("well", "known"), partsOf(heardWord("(Well-Known)!")))
        assertEquals(listOf("code", "example"), partsOf(heardWord("code example")))
        assertEquals(listOf("one", "two"), partsOf(heardWord("One \t\n Two")))
    }

    @Test
    fun aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation() {
        val emoji = String(Character.toChars(0x1F600))

        assertEquals(listOf("emoji"), partsOf(heardWord(emoji)))
        assertEquals(listOf("emoji"), partsOf(heardWord("$emoji,")))
        assertEquals(listOf("emoji"), partsOf(heardWord("($emoji)")))
    }

    @Test
    fun aWordOfPunctuationOnlyHasNoParts() {
        assertEquals(emptyList<String>(), partsOf(heardWord("-")))
        assertEquals(emptyList<String>(), partsOf(heardWord("...")))
    }

    @Test
    fun aSymbolThatStandsAloneIsGivenAsTheWordTheLexiconLacks() {
        for (symbol in listOf("=", "+", "\u201C=\u201D", "\u2764", "\u2764\uFE0F", "$", "<=", "=-=")) {
            assertEquals(symbol, listOf(WORD_THE_LEXICON_LACKS), partsOf(heardWord(symbol)))
        }
    }

    @Test
    fun aPathIsCutAtItsPunctuationWithItsNumbersInWords() {
        assertParts("research two thousand twenty six twelve twenty one declines and run outs", "\u201Cresearch/2026-12-21-declines-and-run-outs/\u201D")
        assertParts(
            "src main kotlin com ritenoar aloudrite core word alignment kt",
            "src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt",
        )
    }

    @Test
    fun aJoinedNameIsCutAtItsCapitalsAndItsPunctuation() {
        assertParts("parse config", "parseConfig")
        assertParts("highlight following measurement", "HighlightFollowingMeasurement")
        assertParts("xml parser", "XMLParser")
        assertParts("urls", "URLs")
        assertParts("aloudrite measure highlight following one", "ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1")
    }

    @Test
    fun anApostropheBetweenTwoLettersStaysInTheWord() {
        assertParts("don't", "Don't")
        assertParts("don\u2019t", "Don\u2019t")
        assertParts("rock n", "rock/'n'")
    }

    @Test
    fun aCombiningMarkAndASoftHyphenStayInTheWord() {
        assertParts("cafe\u0301s", "Cafe\u0301s")
        assertParts("light\u00ADhouse", "Light\u00ADhouse")
    }

    @Test
    fun aCharacterThatIsNotSeenAndACombiningMarkStayBeforeTheFirstLetter() {
        val words = piecesOfWordsOf("We \u200Bread this aloud.").flatMap { it.words }

        assertEquals(listOf("we", "\u200Bread", "this", "aloud"), words.flatMap { partsOf(it) })
        assertParts("\u0301read", "\u0301Read")
    }

    @Test
    fun aHashIsCutBetweenLettersAndDigits() {
        assertParts("two hundred sixty nine ca eight b", "269ca8b")
    }

    @Test
    fun aNumberIsGivenInWords() {
        assertParts("zero", "0")
        assertParts("seven", "7")
        assertParts("thirteen", "13")
        assertParts("twenty", "20")
        assertParts("forty five", "45")
        assertParts("one hundred", "100")
        assertParts("four hundred sixteen", "416")
        assertParts("one thousand", "1000")
        assertParts("two thousand twenty six", "2026")
        assertParts("one million", "1000000")
    }

    @Test
    fun aNumberThatStartsWithZeroOrIsTooLongIsGivenDigitByDigit() {
        assertParts("zero zero seven", "007")
        assertParts("one two three four five six seven eight nine zero one two three four five six seven eight nine", "1234567890123456789")
        assertParts("nine hundred ninety nine quadrillion", "999000000000000000")
    }

    @Test
    fun theNumbersOfAVersionAndOfADecimalAreJoinedByPoint() {
        assertParts("one point thirteen point eight", "1.13.8")
        assertParts("one point thirteen point eight", "1.13.8.")
        assertParts("two point zero point two", "2.0.2")
        assertParts("zero point twenty five", "0.25")
    }

    @Test
    fun aGroupedNumberIsOneNumber() {
        assertParts("twenty one million nine hundred forty four thousand seven hundred ten", "21,944,710")
        assertParts("one twenty three", "1,23")
        assertParts("one thousand two hundred thirty four point five", "1,234.5")
        assertParts("one two thousand three hundred forty five", "1,2345")
        assertParts("one thousand two hundred thirty four five hundred sixty seven", "1234,567")
    }

    @Test
    fun theWordsOfPlainSentencesAreGivenAsTheyWereBeforeTheCuts() {
        for (word in TRIAL_SENTENCES.flatMap { piecesOfWordsOf(it) }.flatMap { it.words }) {
            val asBefore = word.text.split(Regex("\\s+")).map { part -> part.trim { isPunctuation(it.code) }.lowercase(Locale.ROOT) }.filter { it.isNotEmpty() }

            assertEquals(word.text, asBefore, partsOf(word))
        }
    }

    private fun assertParts(expected: String, text: String) = assertEquals(text, expected.split(" "), partsOf(heardWord(text)))
}
