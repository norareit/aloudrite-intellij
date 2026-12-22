package com.ritenoar.aloudrite.core

import java.util.Locale

// What the aligner is given for a word of the plugin, on plain values

// The words that a word of the plugin is given to the aligner as: its text split at white space, each part stripped of
// punctuation at both ends and lowercased. A word of punctuation only has none, which is also a word of weight 0 in the
// estimate, so that the alignment never shows it
fun partsOf(word: HeardWord): List<String> =
    word.text.split(Regex("\\s+"))
        .map { part -> part.trim { isPunctuation(it.code) }.lowercase(Locale.ROOT) }
        .filter { it.isNotEmpty() }
        .map { part -> if (part.codePoints().anyMatch { it > MAXIMUM_BASIC_CODE_POINT }) WORD_THE_LEXICON_LACKS else part }

// The word given for what the voice says that the lexicon of the aligner has no word for. The aligner gives no interval for a
// character above U+FFFF, so that a piece that held one would have no alignment at all. Given a word its lexicon lacks, it
// places the speech of the name there, which keeps the words around it where they are heard. A test checks that the lexicon
// of the model holds no line for it
const val WORD_THE_LEXICON_LACKS = "emoji"
