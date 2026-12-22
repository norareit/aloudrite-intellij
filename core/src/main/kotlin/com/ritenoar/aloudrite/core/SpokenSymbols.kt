package com.ritenoar.aloudrite.core

private val SYMBOL_NAMES = mapOf(
    '/' to listOf("slash"),
    '\\' to listOf("backslash"),
    '@' to listOf("at"),
    '=' to listOf("equals"),
    '+' to listOf("plus"),
    '*' to listOf("asterisk"),
    '#' to listOf("hash"),
    '%' to listOf("percent"),
    '&' to listOf("and"),
    '~' to listOf("tilde"),
    '$' to listOf("dollar"),
    '£' to listOf("pound"),
    '€' to listOf("euros"),
    '°' to listOf("degrees"),
    '§' to listOf("section"),
    '×' to listOf("times"),
    '©' to listOf("copyright"),
    '→' to listOf("right", "arrow"),
    '.' to listOf("dot"),
    '-' to listOf("dash"),
    '!' to listOf("exclamation"),
)

internal fun wordsOfSymbol(
    symbol: Char,
    before: String?,
    after: String?,
    followedBySpokenSymbol: Boolean,
    aloneBetweenBlanks: Boolean,
): List<String> {
    val previous = before?.last()
    val next = after?.first()
    val said = when (symbol) {
        '=' -> previous != '<' && previous != '>' && previous != '!'
        '.' -> aloneBetweenBlanks || followedBySpokenSymbol ||
            (next?.isLetter() == true && !(isOneLetter(before) && isOneLetter(after)))
        '-' -> previous in '0'..'9' && next in '0'..'9'
        '!' -> next?.isLetter() == true || next in '0'..'9'
        else -> true
    }
    return if (said) SYMBOL_NAMES[symbol].orEmpty() else emptyList()
}

private fun isOneLetter(token: String?): Boolean = token?.singleOrNull()?.isLetter() == true
