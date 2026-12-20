package com.ritenoar.aloudrite.core

// One call of the engine with more than about 1,500 characters ends the process, see the plan of unit 0006. A piece
// of this size stays far below that, also for characters of four bytes, and keeps a stop waiting for little
const val MAXIMUM_PIECE_BYTES = 400

private const val SENTENCE_ENDS = ".!?"
private const val SENTENCE_CLOSERS = "\"')]*"
private const val CLAUSE_ENDS = ",:;"
private const val CODE_PLACEHOLDER = 'a'
// White space inside inline code is masked as a nonbreaking space so isWhitespace still sees a sentence end directly
// before code that starts with white space, while holdsABlankLine does not skip it and code between two line breaks
// makes no blank line
private const val CODE_WHITE_SPACE = '\u00a0'

// The engine makes a whole piece before any of it plays, so a long sentence after a short one left a silence of
// seconds at the start of a reading. Ending a piece at a clause as well lets the engine finish its first part sooner.
// The minimum keeps a list of short words from becoming a piece per word
private const val MINIMUM_CLAUSE_BYTES = 60

// A piece of a text, from its start up to and not including its end
data class PieceRange(val start: Int, val end: Int)

// Where piecesOf cuts the text, without the pieces of white space only
fun pieceRangesOf(text: String, code: List<CodeMark>): List<PieceRange> {
    var start = 0
    return piecesOf(text, code).mapNotNull { piece ->
        PieceRange(start, start + piece.length).takeUnless { piece.isBlank() }.also { start += piece.length }
    }
}

// Cuts the text where the engine may pause anyway: after a sentence, after a long enough clause and after a block,
// passing over inline code. The pieces joined give the text exactly, and a piece may be white space only
fun piecesOf(text: String, code: List<CodeMark> = emptyList()): List<String> =
    piecesAtSentencesAndBlocks(text, code, cutsAtClauses = true).flatMap { piecesWithinTheLimit(it) }

// Cuts the text where a sentence ends and at a blank line, passing over inline code, and not at a clause, which is
// about making audio sooner and not about where a sentence starts. The sentences joined give the text exactly
fun sentencesOf(text: String, code: List<CodeMark> = emptyList()): List<String> =
    piecesAtSentencesAndBlocks(text, code, cutsAtClauses = false)

private fun piecesAtSentencesAndBlocks(text: String, code: List<CodeMark>, cutsAtClauses: Boolean): List<String> {
    val (scanned, leadingCodeStarts) = maskedForCuts(text, code)
    val pieces = mutableListOf<String>()
    var pieceStart = 0
    var index = 0
    while (index < scanned.length) {
        if (!scanned[index].isWhitespace()) {
            index++
            continue
        }
        val whiteSpaceStart = index
        while (index < scanned.length && scanned[index].isWhitespace()) index++
        val whiteSpace = scanned.substring(whiteSpaceStart, index)
        if (endsASentence(scanned, whiteSpaceStart) ||
            (cutsAtClauses && endsALongEnoughClause(text, scanned, pieceStart, whiteSpaceStart)) ||
            holdsABlankLine(whiteSpace)
        ) {
            // On a cut, the next piece takes the leading white space of nonblank code with its opening quote
            val cut = (whiteSpaceStart until index).firstOrNull { it in leadingCodeStarts } ?: index
            if (cut > pieceStart) pieces += text.substring(pieceStart, cut)
            pieceStart = cut
        }
    }
    if (pieceStart < text.length) pieces += text.substring(pieceStart)
    return pieces
}

private data class CutText(val scanned: String, val leadingCodeStarts: Set<Int> = emptySet())

private fun maskedForCuts(text: String, code: List<CodeMark>): CutText {
    for (mark in code) {
        require(mark.end <= text.length) {
            "Code mark ${mark.start}..<${mark.end} extends past text of length ${text.length}"
        }
    }
    if (code.isEmpty()) return CutText(text)
    val characters = text.toCharArray()
    val leadingCodeStarts = mutableSetOf<Int>()
    for (mark in code) {
        for (index in mark.start until mark.end) {
            characters[index] = if (characters[index].isWhitespace()) CODE_WHITE_SPACE else CODE_PLACEHOLDER
        }
        if (hasLeadingCodeSpace(text, mark)) {
            val start = if (mark.hasOpeningQuote) mark.start - 1 else mark.start
            // Let the scanner see the code's white space even when a quote stands in front of it
            characters[start] = CODE_WHITE_SPACE
            leadingCodeStarts += start
        }
    }
    return CutText(String(characters), leadingCodeStarts)
}

private fun hasLeadingCodeSpace(text: String, mark: CodeMark): Boolean =
    mark.start < mark.end && text[mark.start].isWhitespace() &&
        (mark.start until mark.end).any { !text[it].isWhitespace() }

// Looks past the marks that close a sentence, such as a quote or the asterisks of bold
fun endsWithASentenceEnd(text: String): Boolean = endsASentence(text, text.length)

private fun endsASentence(text: String, whiteSpaceStart: Int): Boolean {
    val index = lastBeforeTheClosers(text, whiteSpaceStart)
    return index >= 0 && text[index] in SENTENCE_ENDS
}

private fun endsALongEnoughClause(text: String, scanned: String, pieceStart: Int, whiteSpaceStart: Int): Boolean {
    val index = lastBeforeTheClosers(scanned, whiteSpaceStart)
    return index >= 0 &&
        scanned[index] in CLAUSE_ENDS &&
        utf8Length(text, pieceStart, whiteSpaceStart) >= MINIMUM_CLAUSE_BYTES
}

private fun lastBeforeTheClosers(text: String, whiteSpaceStart: Int): Int {
    var index = whiteSpaceStart - 1
    while (index >= 0 && text[index] in SENTENCE_CLOSERS) index--
    return index
}

// A carriage return counts as part of a line break, so that a file read from disk with Windows line ends is cut alike
private fun holdsABlankLine(whiteSpace: String): Boolean {
    var lineBreaks = 0
    for (character in whiteSpace) {
        when (character) {
            '\n' -> if (++lineBreaks == 2) return true
            ' ', '\t', '\r' -> Unit
            else -> lineBreaks = 0
        }
    }
    return false
}

private fun piecesWithinTheLimit(piece: String): List<String> {
    val pieces = mutableListOf<String>()
    var start = 0
    while (start < piece.length) {
        val limit = endWithinTheLimit(piece, start)
        if (limit == piece.length) {
            pieces += piece.substring(start)
            break
        }
        val lastWhiteSpace = (limit - 1 downTo start).firstOrNull { piece[it].isWhitespace() }
        val cut = if (lastWhiteSpace != null) lastWhiteSpace + 1 else limit
        pieces += piece.substring(start, cut)
        start = cut
    }
    return pieces
}

// Steps by code point, so that the end never falls inside a surrogate pair
private fun endWithinTheLimit(text: String, start: Int): Int {
    var bytes = 0
    var index = start
    while (index < text.length) {
        val codePoint = text.codePointAt(index)
        bytes += utf8Length(codePoint)
        if (bytes > MAXIMUM_PIECE_BYTES) break
        index += Character.charCount(codePoint)
    }
    return index
}

private fun utf8Length(text: String, start: Int, end: Int): Int {
    var bytes = 0
    var index = start
    while (index < end) {
        val codePoint = text.codePointAt(index)
        bytes += utf8Length(codePoint)
        index += Character.charCount(codePoint)
    }
    return bytes
}

private fun utf8Length(codePoint: Int): Int = when {
    codePoint < 0x80 -> 1
    codePoint < 0x800 -> 2
    codePoint < 0x10000 -> 3
    else -> 4
}
