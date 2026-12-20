package com.ritenoar.aloudrite.core

// Quote after choosing the part to read, so the marks surround only the code that part includes.
internal fun withQuotedCode(words: PlacedWords): PlacedWords {
    if (words.code.isEmpty()) return words
    var quoted = words.slice(0, 0)
    var passed = 0
    for (mark in words.code) {
        quoted += words.slice(passed, mark.start)
        val code = words.slice(mark.start, mark.end)
        quoted += quotedCode(code, endsWithASentenceEnd(quoted.text))
        passed = mark.end
    }
    return quoted + words.slice(passed, words.text.length)
}

private fun quotedCode(code: PlacedWords, afterSentence: Boolean): PlacedWords {
    if (code.text.isEmpty()) return code
    val firstNonBlank = code.text.indexOfFirst { !it.isWhitespace() }
    if (firstNonBlank < 0) return code.slice(0, 1).copy(text = " ")

    // Let the sentence cut take the intervening white space, but not the opening quote.
    val opening = if (afterSentence) firstNonBlank else 0
    val closing = code.text.lastIndex
    return code.slice(0, opening) + quoteAt("“", code, opening) +
        code.slice(opening, code.text.length) + quoteAt("”", code, closing)
}

private fun quoteAt(quote: String, code: PlacedWords, neighbor: Int): PlacedWords {
    val offset = code.offsets[neighbor]
    return PlacedWords(quote, listOf(offset), code.block, ends = listOf(offset))
}
