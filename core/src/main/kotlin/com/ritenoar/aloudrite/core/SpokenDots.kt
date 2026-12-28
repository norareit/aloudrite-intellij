package com.ritenoar.aloudrite.core

// What lies around a part of a word: whether white space lies on both sides of the part, for one dot, and the words
// next to it, for two dots that are a word of their own, null where anything but white space lies between
internal data class DotContext(val betweenWhiteSpace: Boolean, val wordBefore: String?, val wordAfter: String?)

private const val DOT = "."

// The voice says a run of dots once at most, and not at all after a dot that it said in the same path, so the dots of a
// part are judged as runs and not each on its own. Returns the index of the first dot of each run that is said
internal fun saidDotRuns(tokens: List<Token>, namedSymbols: Set<Int>, context: DotContext): List<Int> {
    val texts = tokens.map { it.text }
    if (texts == listOf(DOT) && context.betweenWhiteSpace) return listOf(0)
    if (texts == listOf(DOT, DOT) && context.wordAfter != null) return if (isSaidBetweenWords(context)) listOf(0) else emptyList()
    return saidDotRunsOfAPath(tokens, namedSymbols)
}

// Two dots that are a word of their own are said before white space and a lowercase letter, wherever they start, but
// not between two single letters
private fun isSaidBetweenWords(context: DotContext): Boolean {
    val after = context.wordAfter ?: return false
    return after.first().isLowerCase() && !(isOneLetter(context.wordBefore) && isOneLetter(after))
}

// A dot after an ellipsis is said and a dot after one that was said is not, so each run knows whether it follows a said
// one over slashes and backslashes alone
private fun saidDotRunsOfAPath(tokens: List<Token>, namedSymbols: Set<Int>): List<Int> {
    val said = mutableListOf<Int>()
    var chained = false
    var index = 0
    while (index < tokens.size) {
        val token = tokens[index]
        if (token.text != DOT) {
            if (token.text != "/" && token.text != "\\") chained = false
            index++
            continue
        }
        val end = (index until tokens.size).firstOrNull { tokens[it].text != DOT } ?: tokens.size
        val length = end - index
        if (length >= 3) {
            chained = false
        } else if (!chained && isSaidBefore(tokens, index, end, namedSymbols)) {
            said += index
            chained = true
        }
        index = end
    }
    return said
}

private fun isSaidBefore(tokens: List<Token>, start: Int, end: Int, namedSymbols: Set<Int>): Boolean {
    val after = tokens.getOrNull(end) ?: return false
    val isSaidAfter = after.kind == TokenKind.LETTERS || (after.kind == TokenKind.SYMBOL && end in namedSymbols)
    return isSaidAfter && !(isOneLetter(tokens.getOrNull(start - 1)?.text) && isOneLetter(after.text))
}

// Punctuation at the edge of a word does not make a letter a longer one
private fun isOneLetter(token: String?): Boolean =
    token?.trim { isPunctuation(it.code) }?.singleOrNull()?.isLetter() == true
