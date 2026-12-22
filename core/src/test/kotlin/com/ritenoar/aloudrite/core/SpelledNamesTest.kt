package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SpelledNamesTest {
    @Test
    fun asksForTheNameAndForItsDottedLettersInTheSameContext() {
        val asked = mutableListOf<String>()
        val spelled = isSpelledOut("npm") { text ->
            asked += text
            "same phonemes"
        }

        assertEquals(listOf("the npm is here", "the N.P.M. is here"), asked)
        assertTrue(spelled)
    }

    @Test
    fun onlyStressMarksMayDifferAndBothReadingsMustHavePhonemes() {
        fun spelledAs(name: String, letters: String) = isSpelledOut("APP") { text ->
            if (text == "the APP is here") name else letters
        }

        assertTrue(spelledAs("ˈeɪpˌiːpˈiː", "ˌeɪpiːpˌiː"))
        assertFalse(spelledAs("æp", "eɪpiːpiː"))
        assertFalse(spelledAs("", "eɪpiːpiː"))
        assertFalse(spelledAs("eɪpiːpiː", ""))
        assertFalse(spelledAs("", ""))
    }

    @Test
    fun doesNotAskAboutASingleLetterOrANameWithNonletters() {
        for (name in listOf("A", "A1", "A\u0301", "Don't")) {
            assertFalse(name, isSpelledOut(name) { error("Unexpected phoneme lookup for $name") })
        }
    }

    @Test
    fun keepsTheOldCutWhenNeitherTheWholeNameNorAnyPieceIsSpelled() {
        val words = wordsOfName("parseConfig", listOf("parse", "Config"), { false }) {
            error("A split pronunciation check would not change the words")
        }
        assertEquals(listOf("parse", "config"), words)
    }

    @Test
    fun aWholeNameCanBeSpelledWithoutAskingHowItsPiecesAreRead() {
        val words = wordsOfName("xyZ", listOf("xy", "Z"), { asked ->
            assertEquals("xyZ", asked)
            true
        }) { error("The voice spells the whole name") }
        assertEquals(listOf("x", "y", "z"), words)
    }
}
