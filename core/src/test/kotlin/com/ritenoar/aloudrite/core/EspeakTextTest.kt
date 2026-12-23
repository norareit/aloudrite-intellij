package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Test

class EspeakTextTest {
    @Test
    fun keepsEmptyTextAndOrdinaryProseWhole() {
        val paragraph = "For example, e.g. in this sentence, or i.e. in the next one. ".repeat(12)
        val wordsEndingInDots = "word. ".repeat(30)

        for (text in listOf("", paragraph, wordsEndingInDots)) {
            assertEquals(listOf(text), textForEspeak(text))
        }
    }

    @Test
    fun leavesExactlyTwentyWholeAndPreservesEveryCharacterAtTheCuts() {
        val dottedLetter = "𝐀."
        val first = "Start with " + dottedLetter.repeat(20) + "\u00A0"
        val second = dottedLetter.repeat(20) + "\t"
        val last = dottedLetter + " and stop."

        assertEquals(listOf(first), textForEspeak(first))
        assertEquals(listOf(first, second, last), textForEspeak(first + second + last))
    }

    @Test
    fun countsDottedMarksInUppercaseSpellings() {
        val dottedUppercase = "J.\u030C."
        val first = "the " + dottedUppercase.repeat(10)
        val last = dottedUppercase + " is here"

        assertEquals(listOf(first, last), textForEspeak(first + last))
    }

    @Test
    fun countsAcrossPunctuationWithoutDroppingIt() {
        val letters = "A.".repeat(20)
        val last = "B. is here"
        for (separator in listOf("-", "_", ",", ":", "\u00AD", ".")) {
            val first = "the $letters$separator"
            assertEquals(listOf(first, last), textForEspeak(first + last))
        }
    }
}
