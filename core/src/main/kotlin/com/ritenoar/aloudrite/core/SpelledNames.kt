package com.ritenoar.aloudrite.core

import java.util.Locale

internal fun isSpelledOutByEspeak(name: String): Boolean = isSpelledOut(name, ::americanPhonemes)

fun wordsOfNameByEspeak(name: String, parts: List<String>): List<String> =
    wordsOfName(name, parts, ::isSpelledOutByEspeak) {
        val joined = forComparison(americanPhonemes(inContext(name)))
        val separated = forComparison(americanPhonemes(inContext(parts.joinToString(" "))))
        joined.isNotEmpty() && joined == separated
    }

fun wordsOfName(
    name: String,
    parts: List<String>,
    isSpelledOut: (String) -> Boolean,
    readsAsItsParts: () -> Boolean,
): List<String> {
    if (parts.size > 1 && canBeSpelledOut(name) && isSpelledOut(name)) return lettersOf(name)
    val spelled = parts.map { part -> canBeSpelledOut(part) && isSpelledOut(part) }
    // A name like GHz can be read as a word even when one of its pieces would be spelled in isolation
    if (parts.size > 1 && spelled.any { it } && !readsAsItsParts()) return listOf(name.lowercase(Locale.ROOT))
    return parts.zip(spelled).flatMap { (part, byLetter) ->
        if (byLetter) lettersOf(part) else listOf(part.lowercase(Locale.ROOT))
    }
}

private fun lettersOf(name: String): List<String> = name.map { it.toString().lowercase(Locale.ROOT) }

private fun americanPhonemes(text: String): String =
    EspeakPhonemes.sentencesOf(text, Accent.AMERICAN.espeakLanguage).joinToString(" ") { phonemes ->
        String(phonemes, 0, phonemes.size)
    }

private fun canBeSpelledOut(name: String): Boolean =
    name.codePointCount(0, name.length) >= 2 && name.codePoints().allMatch(Character::isLetter)

internal fun isSpelledOut(name: String, phonemesOf: (text: String) -> String): Boolean {
    if (!canBeSpelledOut(name)) return false
    // The full stops make eSpeak say each letter by name, including A rather than the article
    val letters = name.uppercase(Locale.ROOT).codePoints().toArray().joinToString("") { codePoint ->
        String(Character.toChars(codePoint)) + "."
    }
    val asWritten = withoutStress(phonemesOf(inContext(name)))
    val asLetters = withoutStress(phonemesOf(inContext(letters)))
    return asWritten.isNotEmpty() && asWritten == asLetters
}

private fun withoutStress(phonemes: String): String = phonemes.filterNot { it == 'ˈ' || it == 'ˌ' }

private fun forComparison(phonemes: String): String = withoutStress(phonemes).filterNot(Char::isWhitespace)

private fun inContext(name: String): String = "the $name is here"
