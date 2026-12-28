package com.ritenoar.aloudrite.core

// What the aligner is given for a word of the plugin, on plain values

// The words next to a word are null where anything but white space lies between the two in the text of the piece
internal data class WordBoundaries(
    val beforeIsBlank: Boolean,
    val afterIsBlank: Boolean,
    val wordBefore: String?,
    val wordAfter: String?,
)

// A dot after inline code has no space next to the closing quote, even when it is a separate HeardWord
fun partsOfThePiece(piece: ReadingSegment, nameWords: (name: String, parts: List<String>) -> List<String>): List<List<String>> {
    val text = (piece.spoken as? Words)?.text ?: return emptyList()
    // A sentence cut can leave blanks after a silent full stop at the edge of the piece
    val firstContent = text.indexOfFirst { !it.isWhitespace() }
    val lastContent = text.indexOfLast { !it.isWhitespace() }
    var afterWord = 0
    val places = piece.words.map { word ->
        val start = text.indexOf(word.text, startIndex = afterWord)
        afterWord = start + word.text.length
        start until afterWord
    }
    return piece.words.mapIndexed { index, word ->
        val place = places[index]
        val beforeIsBlank = place.first > firstContent && text[place.first - 1].isWhitespace()
        val afterIsBlank = place.last + 1 <= lastContent && text[place.last + 1].isWhitespace()
        val wordBefore = places.getOrNull(index - 1)?.let { previous -> text.substring(previous.last + 1, place.first) }
            ?.takeIf { it.isBlank() }?.let { piece.words[index - 1].text }
        val wordAfter = places.getOrNull(index + 1)?.let { next -> text.substring(place.last + 1, next.first) }
            ?.takeIf { it.isBlank() }?.let { piece.words[index + 1].text }
        partsOf(word, WordBoundaries(beforeIsBlank, afterIsBlank, wordBefore, wordAfter), nameWords)
    }
}

// A path or number given whole would leave the next word to be placed over its speech. The aligner instead gets
// the parts of each word that the voice says, without changing the word's range in the file
internal fun partsOf(
    word: HeardWord,
    boundaries: WordBoundaries,
    nameWords: (name: String, parts: List<String>) -> List<String>,
): List<String> {
    val parts = word.text.split(WHITE_SPACE)
    return parts.flatMapIndexed { index, part ->
        val beforeIsBlank = index > 0 || boundaries.beforeIsBlank
        val afterIsBlank = index < parts.lastIndex || boundaries.afterIsBlank
        val context = DotContext(
            beforeIsBlank && afterIsBlank,
            wordBefore = if (index > 0) parts[index - 1] else boundaries.wordBefore,
            wordAfter = if (index < parts.lastIndex) parts[index + 1] else boundaries.wordAfter,
        )
        spokenWordsOf(part, context, nameWords)
    }
}

// An emoji or a symbol with no spoken name in the table still needs an interval if the plugin counts it as a word.
// The aligner can place it when given a word that its lexicon lacks
const val WORD_THE_LEXICON_LACKS = "emoji"

private fun spokenWordsOf(
    part: String,
    context: DotContext,
    nameWords: (name: String, parts: List<String>) -> List<String>,
): List<String> {
    if (part.codePoints().anyMatch { it > MAXIMUM_BASIC_CODE_POINT }) return listOf(WORD_THE_LEXICON_LACKS)
    val tokens = tokensOf(part)
    val symbols = namedSymbolsIn(tokens, context)
    return tokens.flatMapIndexed { index, token ->
        when (token.kind) {
            TokenKind.SYMBOL -> symbols[index].orEmpty()
            TokenKind.NUMBER -> wordsOfNumber(token.text)
            TokenKind.LETTERS -> nameWords(token.text, token.text.split(CAPITAL_OF_A_JOINED_NAME))
        }
    }.ifEmpty {
        // The estimate gives punctuation-only words zero weight, so silent punctuation gets no alignment start either
        if (part.any { !isPunctuation(it.code) }) listOf(WORD_THE_LEXICON_LACKS) else emptyList()
    }
}

internal enum class TokenKind { LETTERS, NUMBER, SYMBOL }

internal data class Token(val text: String, val kind: TokenKind)

private fun tokensOf(part: String): List<Token> = LETTERS_NUMBER_OR_SYMBOL.findAll(part).map { match ->
    val kind = when {
        match.groups["symbol"] != null -> TokenKind.SYMBOL
        match.groups["number"] != null -> TokenKind.NUMBER
        else -> TokenKind.LETTERS
    }
    Token(match.value, kind)
}.toList()

private fun namedSymbolsIn(tokens: List<Token>, context: DotContext): Map<Int, List<String>> {
    val named = buildMap {
        tokens.forEachIndexed { index, token ->
            if (token.kind != TokenKind.SYMBOL || token.text == ".") return@forEachIndexed
            val words = wordsOfSymbol(token.text.single(), tokens.getOrNull(index - 1)?.text, tokens.getOrNull(index + 1)?.text)
            if (words.isNotEmpty()) put(index, words)
        }
    }
    return named + saidDotRuns(tokens, named.keys, context).associateWith { listOf("dot") }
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
