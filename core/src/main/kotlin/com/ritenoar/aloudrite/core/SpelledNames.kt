package com.ritenoar.aloudrite.core

import java.util.Locale

fun isSpelledOutByEspeak(name: String): Boolean = isSpelledOut(name) { text ->
    EspeakPhonemes.sentencesOf(text, Accent.AMERICAN.espeakLanguage).joinToString(" ") { phonemes ->
        String(phonemes, 0, phonemes.size)
    }
}

internal fun canBeSpelledOut(name: String): Boolean =
    name.codePointCount(0, name.length) >= 2 && name.codePoints().allMatch(Character::isLetter)

internal fun isSpelledOut(name: String, phonemesOf: (text: String) -> String): Boolean {
    if (!canBeSpelledOut(name)) return false
    // The full stops make eSpeak say each letter by name, including A rather than the article.
    val letters = name.uppercase(Locale.ROOT).codePoints().toArray().joinToString("") { codePoint ->
        String(Character.toChars(codePoint)) + "."
    }
    val asWritten = withoutStress(phonemesOf("the $name is here"))
    val asLetters = withoutStress(phonemesOf("the $letters is here"))
    return asWritten.isNotEmpty() && asWritten == asLetters
}

private fun withoutStress(phonemes: String): String = phonemes.filterNot { it == 'ˈ' || it == 'ˌ' }
