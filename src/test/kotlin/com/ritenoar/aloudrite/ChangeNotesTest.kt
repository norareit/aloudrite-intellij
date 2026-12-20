package com.ritenoar.aloudrite

import com.intellij.ide.plugins.PluginManagerCore
import com.intellij.openapi.extensions.PluginId
import com.intellij.openapi.util.text.StringUtil
import com.intellij.testFramework.ApplicationRule
import org.junit.Assert.assertEquals
import org.junit.ClassRule
import org.junit.Test
import java.io.File

// The version and the change notes of the built plugin, which the IDE and the Marketplace show, against the changelog
class ChangeNotesTest {

    private val plugin get() = checkNotNull(PluginManagerCore.getPlugin(PluginId.getId("com.ritenoar.aloudrite")))

    // The newest section of the changelog: the version in its heading, then its text
    private val section = File("CHANGELOG.md").readText().substringAfter("\n## ").substringBefore("\n## ")

    @Test
    fun theVersionOfThePluginIsThatOfTheNewestSectionOfTheChangelog() {
        assertEquals(section.lineSequence().first().trim(), plugin.version)
    }

    @Test
    fun theChangeNotesOfThePluginSayWhatTheNewestSectionOfTheChangelogSays() {
        val markdown = section.substringAfter('\n').replace(Regex("(?m)^(###|-) |`"), "")
        // The tags of inline code stand within a word, every other tag parts two words
        val html = checkNotNull(plugin.changeNotes).replace(Regex("</?code>"), "").replace(Regex("<[^>]*>"), " ")

        assertEquals(words(markdown), words(StringUtil.unescapeXmlEntities(html)))
    }

    private fun words(text: String) = text.split(Regex("\\s+")).filter { it.isNotEmpty() }

    companion object {
        @ClassRule
        @JvmField
        val application = ApplicationRule()
    }
}
