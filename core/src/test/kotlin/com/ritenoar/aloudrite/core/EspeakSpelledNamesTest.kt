package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Test

class EspeakSpelledNamesTest {
    @Test
    fun distinguishesNamesEspeakSpellsFromTheOnesItReadsAsWords() {
        val folder = INT8_MODEL.folderIn(userModelsFolder())
        assumeTrue(isSpeechSupported(System.getProperty("os.name"), System.getProperty("os.arch")))
        assumeTrue("The model is not in $folder", INT8_MODEL.isInPlace(folder))
        EspeakPhonemes.useDataOf(folder.resolve(MODEL_DATA_DIRECTORY_NAME))

        val spelled = listOf("APP", "API", "URL", "HTTP", "SET", "md", "kt", "npm", "SQL", "CPU", "XML", "jdk", "txt", "www")
        val readAsWords = listOf("JSON", "README", "PATH", "NASA", "gradle", "kotlin", "lib", "yaml", "git")
        assertEquals(spelled, (spelled + readAsWords).filter(::isSpelledOutByEspeak))
    }
}
