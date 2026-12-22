package com.ritenoar.aloudrite.core

fun isSpelledOutByEspeak(name: String): Boolean = isSpelledOut(name) { text ->
    EspeakPhonemes.sentencesOf(text, Accent.AMERICAN.espeakLanguage).joinToString(" ") { phonemes ->
        String(phonemes, 0, phonemes.size)
    }
}

// Until the spelling rule is added, every name is given as a word.
@Suppress("UNUSED_PARAMETER")
internal fun isSpelledOut(name: String, phonemesOf: (text: String) -> String): Boolean = false
