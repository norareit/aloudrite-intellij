package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test

class EspeakSpelledNamesTest {
    @Before
    fun useModelData() {
        val folder = INT8_MODEL.folderIn(userModelsFolder())
        assumeTrue(isSpeechSupported(System.getProperty("os.name"), System.getProperty("os.arch")))
        assumeTrue("The model is not in $folder", INT8_MODEL.isInPlace(folder))
        EspeakPhonemes.useDataOf(folder.resolve(MODEL_DATA_DIRECTORY_NAME))
    }

    @Test
    fun distinguishesNamesEspeakSpellsFromTheOnesItReadsAsWords() {
        val spelled = listOf("APP", "API", "URL", "HTTP", "SET", "md", "kt", "npm", "SQL", "CPU", "XML", "jdk", "txt", "www")
        val readAsWords = listOf("JSON", "README", "PATH", "NASA", "gradle", "kotlin", "lib", "yaml", "git")
        assertEquals(spelled, (spelled + readAsWords).filter(::isSpelledOutByEspeak))
    }

    @Test
    fun aMixedCaseNameReadAsOneWordDoesNotInheritTheSpellingOfAPiece() {
        val sentence = "Choose `GHz`, `MHz` or `XMLParser` here."
        val words = piecesOfWordsOf(sentence).flatMap { piece -> partsOfThePiece(piece, ::isSpelledOutByEspeak).flatten() }

        assertEquals(listOf("choose", "ghz", "mhz", "or", "x", "m", "l", "parser", "here"), words)
    }
}
