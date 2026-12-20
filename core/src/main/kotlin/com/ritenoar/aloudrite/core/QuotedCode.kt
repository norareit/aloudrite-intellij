package com.ritenoar.aloudrite.core

// Quote after choosing the part to read, so the marks surround only the code that part includes
internal fun withQuotedCode(words: PlacedWords): PlacedWords {
    if (words.code.isEmpty()) return words
    var quoted = words.slice(0, 0)
    var passed = 0
    for (mark in words.code) {
        quoted += words.slice(passed, mark.start)
        val code = words.slice(mark.start, mark.end)
        quoted += quotedCode(code)
        passed = mark.end
    }
    return quoted + words.slice(passed, words.text.length)
}

private fun quotedCode(code: PlacedWords): PlacedWords {
    if (code.text.isBlank()) return code.slice(0, 1).copy(text = " ")

    val quoted = quoteAt("“", code, 0) + code + quoteAt("”", code, code.text.lastIndex)
    return quoted.copy(code = listOf(quoted.code.single().copy(hasOpeningQuote = true)))
}

private fun quoteAt(quote: String, code: PlacedWords, neighbor: Int): PlacedWords {
    val offset = code.offsets[neighbor]
    return PlacedWords(quote, listOf(offset), code.block, ends = listOf(offset))
}
