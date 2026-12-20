package com.ritenoar.aloudrite

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

// The facts that the documents for publishing on the JetBrains Marketplace, a first version and a later one, state, which drift from the
// code and from each other
class PublishingDocumentsTest {

    private val eula = File("EULA.md").readText()
    private val privacy = File("PRIVACY.md").readText()
    private val thirdParty = File("THIRD-PARTY.md").readText()
    private val checklist = File("docs/publishing.md").readText()
    private val readme = File("README.md").readText()

    @Test
    fun theEulaNamesTheLicenseTheLicensorAndTheThirdPartyListAndSaysJetBrainsIsNoParty() {
        listOf("GPL-3.0-or-later", "Ritenoar CommV", "Belgium", "licensor", "THIRD-PARTY.md", "JetBrains", "warranty")
            .forEach { fact -> assertTrue(fact, eula.contains(fact)) }
    }

    @Test
    fun thePrivacyNoticeNamesThePublisherTheAddressAndWhatTheDownloadShowsToHuggingFace() {
        listOf("Ritenoar CommV", "nora+aloud@ritenoar.com", "Hugging Face", "https://huggingface.co/privacy", "IP address")
            .forEach { fact -> assertTrue(fact, privacy.contains(fact)) }
    }

    @Test
    fun theReadmeLinksTheChecklistTheEulaThePrivacyNoticeAndTheChangelog() {
        listOf("docs/publishing.md", "EULA.md", "PRIVACY.md", "CHANGELOG.md")
            .forEach { document -> assertTrue(document, readme.contains("]($document)")) }
    }

    @Test
    fun theReadmeNamesNoArchiveByAVersionNumber() {
        assertFalse(Regex("""aloudrite-(intellij|core)-\d""").containsMatchIn(readme))
    }

    @Test
    fun theArchiveHoldsTheFourDocumentsBesideTheLicense() {
        val build = File("build.gradle.kts").readText()

        assertTrue(build.contains("""files("LICENSE", "THIRD-PARTY.md", "EULA.md", "PRIVACY.md")"""))
        assertTrue(readme.contains("holds all four"))
    }

    @Test
    fun eachSourceArchiveHasAFileNameAGitHubAddressAndASha256AndNoneIsOfOnnxRuntime() {
        val rows = File("scripts/third-party-sources.tsv").readLines().filter { it.isNotBlank() }.map { it.split("\t") }

        assertEquals(16, rows.size)
        rows.forEach { row ->
            assertEquals(row.toString(), 3, row.size)
            assertTrue(row[1], row[1].startsWith("https://github.com/"))
            assertTrue(row[2], Regex("[0-9a-f]{64}").matches(row[2]))
            assertFalse(row[0], row[0].contains("onnxruntime", ignoreCase = true))
            assertTrue(row[0], thirdParty.contains("`${row[0]}`"))
        }
        assertEquals(rows.size, rows.map { it[0] }.toSet().size)
    }

    @Test
    fun theThirdPartyListNamesTheReleaseThatHoldsTheSourceAndTheSourceOfOnnxRuntime() {
        listOf("release `v1.0.0`", "https://github.com/microsoft/onnxruntime", "`v1.28.2`", "`33ca962`")
            .forEach { fact -> assertTrue(fact, thirdParty.contains(fact)) }
    }

    @Test
    fun theChecklistHoldsTheCommandsTheKeepingPlaceAndTheStepsOfThePublication() {
        listOf(
            "-days 3650", ".signing/", "CERTIFICATE_CHAIN", "git tag", "33ca962", "verifyPluginSignature",
            "marketplace@jetbrains.com", "20.1(g)", "nora+aloud@ritenoar.com", "trader", "hidden",
        ).forEach { fact -> assertTrue(fact, checklist.contains(fact)) }
    }

    @Test
    fun theChecklistNeverAsksForTheInfoOrDebugLevelOfGradleWhereTheKeyIsGiven() {
        val signingCommands = checklist.lines().filter { it.contains("signPlugin") && it.contains("./gradlew") }

        assertTrue(signingCommands.isNotEmpty())
        signingCommands.forEach { line -> assertFalse(line, line.contains("--info") || line.contains("--debug")) }
    }

    @Test
    fun theChecklistHoldsTheStepsOfAVersionAfterTheFirst() {
        val laterVersion = checklist.substringAfter("\n## 8.", "")

        listOf(
            "signPlugin verifyPluginSignature", "verifyPlugin", "git tag", "getChangelog", "--notes-file", "Upload Update",
            "release `v1.0.0`", "THIRD-PARTY.md",
        ).forEach { fact -> assertTrue(fact, laterVersion.contains(fact)) }
    }
}
