package com.ritenoar.aloudrite.core

import java.util.Locale

// What the aligner is given for a word of the plugin, on plain values

internal data class WordBoundaries(val beforeIsBlank: Boolean, val afterIsBlank: Boolean)

fun partsOfThePiece(piece: ReadingSegment, isSpelledOut: (name: String) -> Boolean): List<List<String>> {
    val text = (piece.spoken as? Words)?.text ?: return emptyList()
    var afterWord = 0
    return piece.words.map { word ->
        val start = text.indexOf(word.text, startIndex = afterWord)
        afterWord = start + word.text.length
        val beforeIsBlank = start == 0 || text[start - 1].isWhitespace()
        val afterIsBlank = afterWord == text.length || text[afterWord].isWhitespace()
        partsOf(word, WordBoundaries(beforeIsBlank, afterIsBlank), isSpelledOut)
    }
}

// The words that a word of the plugin is given to the aligner as, which are those the voice says for it as far as its
// characters tell. The aligner finds only a short stretch of speech for a word that its lexicon lacks, so a path or a number
// given whole would leave the words after it to be placed over its own speech. A word of punctuation only has none, which is
// also a word of weight 0 in the estimate, so that the alignment never shows it
@Suppress("UNUSED_PARAMETER")
internal fun partsOf(word: HeardWord, betweenWhiteSpace: WordBoundaries, isSpelledOut: (name: String) -> Boolean): List<String> =
    word.text.split(WHITE_SPACE)
        .map { part -> part.trim { isPunctuation(it.code) } }
        .filter { it.isNotEmpty() }
        .flatMap { spokenWordsOf(it) }

// The word given for what the voice says that the lexicon of the aligner has no word for: a symbol that stands alone and an
// emoji. The aligner gives no interval for either, so that a piece that held one would have no alignment at all. Given a word
// its lexicon lacks, it places the speech of the name there, which keeps the words around it where they are heard. A test
// checks that the lexicon of the model holds no line for it
const val WORD_THE_LEXICON_LACKS = "emoji"

// A part in which neither a letter nor an ASCII digit is found is given whole as the word the lexicon lacks. A symbol is the
// case that matters, and a fraction such as "½" or a character that is not seen is given so too
private fun spokenWordsOf(part: String): List<String> {
    if (part.codePoints().anyMatch { it > MAXIMUM_BASIC_CODE_POINT }) return listOf(WORD_THE_LEXICON_LACKS)
    return RUN_OF_LETTERS_OR_NUMBER.findAll(part).flatMap { wordsOfRun(it.value) }.toList()
        .ifEmpty { listOf(WORD_THE_LEXICON_LACKS) }
}

private fun wordsOfRun(run: String): List<String> =
    if (run.first() in '0'..'9') wordsOfNumber(run) else run.split(CAPITAL_OF_A_JOINED_NAME).map { it.lowercase(Locale.ROOT) }

// The voice says "point" between the parts of a version and of a decimal
private fun wordsOfNumber(number: String): List<String> =
    number.replace(",", "").split('.').map { numberWordsOf(it) }.reduce { before, after -> before + "point" + after }

private val WHITE_SPACE = Regex("\\s+")

// A mark that combines with a letter and a character that is not seen, as a soft hyphen or a zero-width space, stay in the run
// of the letter, also before the first one, and so does an apostrophe between two letters, since the lexicon holds words such as "don't"
private const val LETTERS = "[\\p{M}\\p{Cf}]*\\p{L}[\\p{L}\\p{M}\\p{Cf}]*"

// The digits of one number, with commas only where they group it by thousands
private const val DIGITS = "(?:[0-9]{1,3}(?:,[0-9]{3})+(?![0-9])|[0-9]+)"

private val RUN_OF_LETTERS_OR_NUMBER = Regex("$LETTERS(?:['\u2019]$LETTERS)*|$DIGITS(?:\\.$DIGITS)*")

// Before a capital after a lowercase letter, and before the last of several capitals where a lowercase letter follows it, but
// not where that letter is the "s" that ends a plural such as "URLs"
private val CAPITAL_OF_A_JOINED_NAME = Regex("(?<=\\p{Ll})(?=\\p{Lu})|(?<=\\p{Lu})(?=\\p{Lu}(?!s$)\\p{Ll})")
