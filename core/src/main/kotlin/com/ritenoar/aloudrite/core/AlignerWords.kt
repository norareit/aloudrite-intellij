package com.ritenoar.aloudrite.core

import java.util.Locale

// What the aligner is given for a word of the plugin, on plain values

internal data class WordBoundaries(val beforeIsBlank: Boolean, val afterIsBlank: Boolean)

// A dot after inline code has no space next to the closing quote, even when it is a separate HeardWord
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

// A path or number given whole would leave the next word to be placed over its speech. The aligner instead gets
// the parts of each word that the voice says, without changing the word's range in the file
internal fun partsOf(word: HeardWord, boundaries: WordBoundaries, isSpelledOut: (name: String) -> Boolean): List<String> {
    val parts = word.text.split(WHITE_SPACE)
    return parts.flatMapIndexed { index, part ->
        val beforeIsBlank = index > 0 || boundaries.beforeIsBlank
        val afterIsBlank = index < parts.lastIndex || boundaries.afterIsBlank
        spokenWordsOf(part, beforeIsBlank && afterIsBlank, isSpelledOut)
    }
}

// An emoji or a symbol with no spoken name in the table still needs an interval if the plugin counts it as a word.
// The aligner can place it when given a word that its lexicon lacks
const val WORD_THE_LEXICON_LACKS = "emoji"

private fun spokenWordsOf(part: String, betweenWhiteSpace: Boolean, isSpelledOut: (name: String) -> Boolean): List<String> {
    if (part.codePoints().anyMatch { it > MAXIMUM_BASIC_CODE_POINT }) return listOf(WORD_THE_LEXICON_LACKS)
    val tokens = tokensOf(part)
    val symbols = namedSymbolsIn(tokens, betweenWhiteSpace)
    return tokens.flatMapIndexed { index, token ->
        when (token.kind) {
            TokenKind.SYMBOL -> symbols[index].orEmpty()
            TokenKind.NUMBER -> wordsOfNumber(token.text)
            TokenKind.LETTERS -> wordsOfLetters(token.text, isSpelledOut)
        }
    }.ifEmpty {
        // The estimate gives punctuation-only words zero weight, so silent punctuation gets no alignment start either
        if (part.any { !isPunctuation(it.code) }) listOf(WORD_THE_LEXICON_LACKS) else emptyList()
    }
}

private enum class TokenKind { LETTERS, NUMBER, SYMBOL }

private data class Token(val text: String, val kind: TokenKind)

private fun tokensOf(part: String): List<Token> = LETTERS_NUMBER_OR_SYMBOL.findAll(part).map { match ->
    val kind = when {
        match.groups["symbol"] != null -> TokenKind.SYMBOL
        match.groups["number"] != null -> TokenKind.NUMBER
        else -> TokenKind.LETTERS
    }
    Token(match.value, kind)
}.toList()

private fun namedSymbolsIn(tokens: List<Token>, betweenWhiteSpace: Boolean): Map<Int, List<String>> = buildMap {
    // A dot before a symbol is spoken only if that symbol is spoken in its own context
    for (index in tokens.indices.reversed()) {
        val token = tokens[index]
        if (token.kind != TokenKind.SYMBOL) continue
        val words = wordsOfSymbol(
            token.text.single(), tokens.getOrNull(index - 1)?.text, tokens.getOrNull(index + 1)?.text,
            containsKey(index + 1), tokens.size == 1 && betweenWhiteSpace,
        )
        if (words.isNotEmpty()) put(index, words)
    }
}

private fun wordsOfLetters(run: String, isSpelledOut: (name: String) -> Boolean): List<String> =
    run.split(CAPITAL_OF_A_JOINED_NAME).flatMap { name ->
        val lowered = name.lowercase(Locale.ROOT)
        if (canBeSpelledOut(name) && isSpelledOut(name)) name.map { it.toString().lowercase(Locale.ROOT) }
        else listOf(lowered)
    }

// The voice says "point" between the parts of a version and of a decimal
private fun wordsOfNumber(number: String): List<String> =
    number.replace(",", "").split('.').map { numberWordsOf(it) }.reduce { before, after -> before + "point" + after }

private val WHITE_SPACE = Regex("\\s+")

// A mark that combines with a letter and a character that is not seen, as a soft hyphen or a zero-width space, stay in the run
// of the letter, also before the first one, and so does an apostrophe between two letters, since the lexicon holds words such as "don't"
private const val LETTERS = "[\\p{M}\\p{Cf}]*\\p{L}[\\p{L}\\p{M}\\p{Cf}]*"

// The digits of one number, with commas only where they group it by thousands
private const val DIGITS = "(?:[0-9]{1,3}(?:,[0-9]{3})+(?![0-9])|[0-9]+)"

private val LETTERS_NUMBER_OR_SYMBOL =
    Regex("$LETTERS(?:['\u2019]$LETTERS)*|(?<number>$DIGITS(?:\\.$DIGITS)*)|(?<symbol>.)", RegexOption.DOT_MATCHES_ALL)

// Before a capital after a lowercase letter, and before the last of several capitals where a lowercase letter follows it, but
// not where that letter is the "s" that ends a plural such as "URLs"
private val CAPITAL_OF_A_JOINED_NAME = Regex("(?<=\\p{Ll})(?=\\p{Lu})|(?<=\\p{Lu})(?=\\p{Lu}(?!s$)\\p{Ll})")
