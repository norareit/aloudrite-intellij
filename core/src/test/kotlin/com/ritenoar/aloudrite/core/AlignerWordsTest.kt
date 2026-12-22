package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Test

class AlignerWordsTest {

    private fun heardWord(text: String) = HeardWord(SourceRange(0, text.length), SourceRange(0, text.length), text.length, text)

    @Test
    fun aWordIsSplitAtWhiteSpaceStrippedOfPunctuationAtBothEndsAndLowercased() {
        assertEquals(listOf("hello"), partsOf(heardWord("\"Hello,\"")))
        assertEquals(listOf("don't"), partsOf(heardWord("Don't")))
        assertEquals(listOf("well-known"), partsOf(heardWord("(Well-Known)!")))
        assertEquals(listOf("code", "example"), partsOf(heardWord("code example")))
        assertEquals(listOf("one", "two"), partsOf(heardWord("One \t\n Two")))
    }

    @Test
    fun aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuationAndAHeartAsItIs() {
        val emoji = String(Character.toChars(0x1F600))

        assertEquals(listOf("emoji"), partsOf(heardWord(emoji)))
        assertEquals(listOf("emoji"), partsOf(heardWord("$emoji,")))
        assertEquals(listOf("emoji"), partsOf(heardWord("($emoji)")))
        assertEquals(listOf("\u2764"), partsOf(heardWord("\u2764")))
    }

    @Test
    fun aWordOfPunctuationOnlyHasNoParts() {
        assertEquals(emptyList<String>(), partsOf(heardWord("-")))
        assertEquals(emptyList<String>(), partsOf(heardWord("...")))
    }
}
