package com.ritenoar.aloudrite.core

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Locale

class AlignerWordsTest {
    private fun partsOf(word: HeardWord): List<String> = partsOf(word, WordBoundaries(true, true, null, null), ::namesWithoutSpelling)

    private fun heardWord(text: String) = HeardWord(SourceRange(0, text.length), SourceRange(0, text.length), text.length, text)

    @Test
    fun aWordIsSplitAtWhiteSpaceStrippedOfPunctuationAtBothEndsAndLowercased() {
        assertEquals(listOf("hello"), partsOf(heardWord("\"Hello,\"")))
        assertEquals(listOf("don't"), partsOf(heardWord("Don't")))
        assertEquals(listOf("well", "known"), partsOf(heardWord("(Well-Known)!")))
        assertEquals(listOf("code", "example"), partsOf(heardWord("code example")))
        assertEquals(listOf("one", "two"), partsOf(heardWord("One \t\n Two")))
    }

    @Test
    fun aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation() {
        val emoji = String(Character.toChars(0x1F600))

        assertEquals(listOf("emoji"), partsOf(heardWord(emoji)))
        assertEquals(listOf("emoji"), partsOf(heardWord("$emoji,")))
        assertEquals(listOf("emoji"), partsOf(heardWord("($emoji)")))
    }

    @Test
    fun aWordOfPunctuationOnlyHasNoParts() {
        assertEquals(emptyList<String>(), partsOf(heardWord("-")))
        assertEquals(emptyList<String>(), partsOf(heardWord("_")))
        assertEquals(emptyList<String>(), partsOf(heardWord("...")))
    }

    @Test
    fun aSymbolThatStandsAloneIsGivenAsTheWordTheLexiconLacks() {
        for (symbol in listOf("<", "<-", "❤", "❤\uFE0F", "<=", ">=", "!=")) {
            assertEquals(symbol, listOf(WORD_THE_LEXICON_LACKS), partsOf(heardWord(symbol)))
        }
    }

    @Test
    fun symbolsSaidEverywhereAreNamedAtTheStartInTheMiddleAndAtTheEnd() {
        val names = mapOf(
            '/' to "slash", '\\' to "backslash", '@' to "at", '=' to "equals", '+' to "plus", '*' to "asterisk",
            '#' to "hash", '%' to "percent", '&' to "and", '~' to "tilde", '$' to "dollar", '£' to "pound",
            '€' to "euros", '°' to "degrees", '§' to "section", '×' to "times", '©' to "copyright", '→' to "right arrow",
        )
        for ((symbol, name) in names) {
            assertParts("$name red", "${symbol}red")
            assertParts("red $name blue", "red${symbol}blue")
            assertParts("red $name", "red$symbol")
        }
    }

    @Test
    fun symbolsSaidAloneAreAlsoGivenUnderTheirNames() {
        for ((symbol, name) in mapOf("=" to "equals", "+" to "plus", "/" to "slash", "$" to "dollar", "&" to "and",
            "“=”" to "equals", "=-=" to "equals equals")) {
            assertParts(name, symbol)
        }
    }

    @Test
    fun onlyDotsBeforeLettersOrSpokenSymbolsOrSurroundedByBlanksAreNamed() {
        assertParts("agent dot sh", "agent.sh")
        assertParts("dot slash gradlew", "./gradlew")
        assertParts("dot gitignore", ".gitignore")
        assertParts("index", "index.")
        assertParts("e g", "e.g.")
        assertParts("mr dot smith", "Mr.Smith")
        assertParts("a b", "a.>=b")
        assertEquals(listOf("use", "red", "dot", "blue", "here"), wordsGivenFor("Use `red . blue` here."))
        assertEquals(listOf("it", "is", "disposable"), wordsGivenFor("It is `Disposable`."))
    }

    @Test
    fun dashesAreNamedOnlyBetweenDigitsAndExclamationsOnlyBeforeLettersOrDigits() {
        assertParts("two thousand twenty six dash twelve dash twenty one", "2026-12-21")
        assertParts("well known", "well-known")
        assertParts("run outs", "run-outs")
        assertParts("twenty one declines", "21-declines")
        assertParts("five", "-5")
        assertParts("exclamation important", "!important")
        assertParts("exclamation one", "!1")
        assertParts("now", "now!")
    }

    @Test
    fun aStandaloneDotAtTheEndOfAPieceDoesNotHaveWhiteSpaceOnBothSides() {
        assertEquals(listOf("error"), wordsGivenFor("Error ."))
        assertEquals(listOf("the", "symbols", "are", "and", "slash"), wordsGivenFor("The symbols are . and /."))
    }

    @Test
    fun theExclamationIsNamedBeforeADigitOutsideAscii() {
        assertEquals(listOf("accept", "exclamation", "here"), wordsGivenFor("Accept `!٢` here."))
    }

    @Test
    fun silentSymbolsAndComparisonPairsAreDroppedInsideWords() {
        for (symbols in listOf("_", ":", ";", ",", "<", ">", "|", "^", "()", "[]", "{}", "\"", "“”", ">=", "<=", "!=")) {
            assertParts("a b", "a${symbols}b")
        }
    }

    @Test
    fun asksAboutWholeJoinedNamesAndTheirPiecesAsWrittenButNotNamesWithNonletters() {
        val asked = mutableListOf<String>()
        val spelled = setOf("APP", "kt", "XML")
        fun wordsOf(text: String) = partsOf(heardWord(text), WordBoundaries(true, true, null, null)) { name, parts ->
            wordsOfName(name, parts, { candidate ->
                asked += candidate
                candidate in spelled
            }) { true }
        }.joinToString(" ")

        assertEquals("at service service dot level dot a p p", wordsOf("@Service(Service.Level.APP)"))
        assertEquals("speech service dot k t", wordsOf("SpeechService.kt"))
        assertEquals("x m l parser", wordsOf("XMLParser"))
        assertEquals("a don't cafe\u0301", wordsOf("A Don't Cafe\u0301"))
        assertEquals(listOf("Service", "Service", "Level", "APP", "SpeechService", "Speech", "Service", "kt", "XMLParser", "XML", "Parser"), asked)
    }

    @Test
    fun theSpokenSymbolsSentencesGiveTheWordsAndNamesOfTheSymbolsAndTheLettersOfSpelledNames() {
        val path = "research slash two thousand twenty six dash twelve dash twenty one declines and run outs slash"
        val sentences = listOf(
            "The research in `research/2026-12-21-declines-and-run-outs/` covers 416 orchestrator runs of 208 units in 16 projects," to
                "the|research|in|$path|covers|four hundred sixteen|orchestrator|runs|of|two hundred eight|units|in|sixteen|projects",
            "The research in research/2026-12-21-declines-and-run-outs/ covers many runs of the units in the projects." to
                "the|research|in|$path|covers|many|runs|of|the|units|in|the|projects",
            "Set `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` before you run the measurement in the core module." to
                "set|aloudrite measure highlight following equals one|before|you|run|the|measurement|in|the|core|module",
            "Neither `agent.sh` nor `agent` exists or is in the index." to
                "neither|agent dot s h|nor|agent|exists|or|is|in|the|index",
            "The fix of the Java binding for characters above U+FFFF, pull request 4062 of sherpa-onnx, was merged after the removal of eSpeak NG and is only in sherpa-onnx 2.0." to
                "the|fix|of|the|java|binding|for|characters|above|u plus f f f f|pull|request|four thousand sixty two|of|sherpa onnx|was|merged|after|the|removal|of|e speak|n g|and|is|only|in|sherpa onnx|two point zero",
            "The key `C:\\Users\\stef\\AppData` is only there on Windows machines." to
                "the|key|c backslash users backslash stef backslash app data|is|only|there|on|windows|machines",
            "It costs $12.50 a month and is paid on the 1st of the month." to
                "it|costs|dollar twelve point fifty|a|month|and|is|paid|on|the|one st|of|the|month",
            "Write `SpeechService.kt`, an application-level light service, `@Service(Service.Level.APP)`, that is `Disposable`." to
                "write|speech service dot k t||an|application level|light|service|at service service dot level dot a p p||that|is|disposable|",
        )
        val spelled = setOf("APP", "kt", "sh", "FFFF", "NG")
        for ((sentence, expected) in sentences) {
            val parts = piecesOfWordsOf(sentence).flatMap { piece ->
                partsOfThePiece(piece) { name, pieces -> wordsOfName(name, pieces, spelled::contains) { true } }
            }
            assertEquals(sentence, expected, parts.joinToString("|") { it.joinToString(" ") })
        }
    }

    @Test
    fun aPathIsCutAtItsPunctuationWithItsNumbersInWords() {
        assertParts("research slash two thousand twenty six dash twelve dash twenty one declines and run outs slash", "\u201Cresearch/2026-12-21-declines-and-run-outs/\u201D")
        assertParts(
            "src slash main slash kotlin slash com slash ritenoar slash aloudrite slash core slash word alignment dot kt",
            "src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt",
        )
    }

    @Test
    fun aJoinedNameIsCutAtItsCapitalsAndItsPunctuation() {
        assertParts("parse config", "parseConfig")
        assertParts("highlight following measurement", "HighlightFollowingMeasurement")
        assertParts("xml parser", "XMLParser")
        assertParts("urls", "URLs")
        assertParts("aloudrite measure highlight following equals one", "ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1")
    }

    @Test
    fun anApostropheBetweenTwoLettersStaysInTheWord() {
        assertParts("don't", "Don't")
        assertParts("don\u2019t", "Don\u2019t")
        assertParts("rock slash n", "rock/'n'")
    }

    @Test
    fun aCombiningMarkAndASoftHyphenStayInTheWord() {
        assertParts("cafe\u0301s", "Cafe\u0301s")
        assertParts("light\u00ADhouse", "Light\u00ADhouse")
    }

    @Test
    fun aCharacterThatIsNotSeenAndACombiningMarkStayBeforeTheFirstLetter() {
        val words = piecesOfWordsOf("We \u200Bread this aloud.").flatMap { it.words }

        assertEquals(listOf("we", "\u200Bread", "this", "aloud"), words.flatMap { partsOf(it) })
        assertParts("\u0301read", "\u0301Read")
    }

    @Test
    fun aHashIsCutBetweenLettersAndDigits() {
        assertParts("two hundred sixty nine ca eight b", "269ca8b")
    }

    @Test
    fun aNumberIsGivenInWords() {
        assertParts("zero", "0")
        assertParts("seven", "7")
        assertParts("thirteen", "13")
        assertParts("twenty", "20")
        assertParts("forty five", "45")
        assertParts("one hundred", "100")
        assertParts("four hundred sixteen", "416")
        assertParts("one thousand", "1000")
        assertParts("two thousand twenty six", "2026")
        assertParts("one million", "1000000")
    }

    @Test
    fun aNumberThatStartsWithZeroOrIsTooLongIsGivenDigitByDigit() {
        assertParts("zero zero seven", "007")
        assertParts("one two three four five six seven eight nine zero one two three four five six seven eight nine", "1234567890123456789")
        assertParts("nine hundred ninety nine quadrillion", "999000000000000000")
    }

    @Test
    fun theNumbersOfAVersionAndOfADecimalAreJoinedByPoint() {
        assertParts("one point thirteen point eight", "1.13.8")
        assertParts("one point thirteen point eight", "1.13.8.")
        assertParts("two point zero point two", "2.0.2")
        assertParts("zero point twenty five", "0.25")
    }

    @Test
    fun aGroupedNumberIsOneNumber() {
        assertParts("twenty one million nine hundred forty four thousand seven hundred ten", "21,944,710")
        assertParts("one twenty three", "1,23")
        assertParts("one thousand two hundred thirty four point five", "1,234.5")
        assertParts("one two thousand three hundred forty five", "1,2345")
        assertParts("one thousand two hundred thirty four five hundred sixty seven", "1234,567")
    }

    @Test
    fun theWordsOfPlainSentencesAreGivenAsTheyWereBeforeTheCuts() {
        for (word in TRIAL_SENTENCES.flatMap { piecesOfWordsOf(it) }.flatMap { it.words }) {
            val asBefore = word.text.split(Regex("\\s+")).map { part -> part.trim { isPunctuation(it.code) }.lowercase(Locale.ROOT) }.filter { it.isNotEmpty() }

            assertEquals(word.text, asBefore, partsOf(word))
        }
    }

    @Test
    fun aRunOfDotsAndTheDotsOfAPathAreGivenAsOftenAsTheVoiceSaysThem() {
        assertParts("dot slash gradlew", "./gradlew")
        assertParts("dot slash lib", "../lib")
        assertParts("foo dot bar", "foo..bar")
        assertParts("zero dot n", "0..n")
        assertParts("args", "...args")
        assertParts("main dev", "main...dev")
        assertParts("slash lib", ".../lib")
        assertParts("dot slash slash lib", "../../lib")
        assertParts("dot slash slash slash bin", "../../../bin")
        assertParts("dot backslash backslash backslash bin", "..\\..\\..\\bin")
        assertParts("dot slash env", "../.env")
        assertParts("e g", "e.g.")
        assertParts("a z", "a..z")
        assertParts("slash dot slash lib", ".../../lib")
        assertParts("dot slash slash dot slash lib", "../.../../lib")
        assertParts("dot git slash dot slash github", ".git/../.github")
    }

    @Test
    fun twoDotsThatAreAWordOfTheirOwnAreGivenOnlyBeforeWhiteSpaceAndALowercaseLetter() {
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `cp -r .. dest` in the folder.", ".."))
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `cp .. x` in the folder.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `a .. b` in the folder.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `cd .. && ls` in the folder.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `mv .. Backup` in the folder.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `cp .. /tmp` in the folder.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `cd ..` now.", ".."))
        assertEquals(listOf("dot", "slash"), partsOfTheWordIn("Run `cp -r ../.. dest` in the folder.", "../.."))
    }

    @Test
    fun twoDotsThatOpenInlineCodeAreGivenBeforeALowercaseLetter() {
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `.. dest` now.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `.. Dest` now.", ".."))
    }

    @Test
    fun punctuationAfterASingleLetterDoesNotMakeTwoDotsBetweenLettersSaid() {
        assertEquals(emptyList<String>(), partsOfTheWordIn("Use `a .. b, c` now.", ".."))
        assertEquals(emptyList<String>(), partsOfTheWordIn("Run `a .. b.` now.", ".."))
    }

    @Test
    fun punctuationBeforeASingleLetterKeepsTwoDotsBetweenThemSaid() {
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `a/ .. b` now.", ".."))
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `a\\ .. b` now.", ".."))
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `(a) .. b` now.", ".."))
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `[a] .. b` now.", ".."))
    }

    @Test
    fun aDotBeforeANumberAndOneDotThatStandsAloneAreGivenAsBefore() {
        assertParts("five", ".5")
        assertParts("v two", "v.2")
        assertParts("one five", "1..5")
        assertEquals(listOf("dot"), partsOfTheWordIn("Use `a . b` here.", "."))
        assertEquals(listOf("dot"), partsOfTheWordIn("Run `git add . && git commit` now.", "."))
    }

    // The first word of the pieces of the markdown with this text, given the words next to it as the plugin does
    private fun partsOfTheWordIn(markdown: String, word: String): List<String> =
        piecesOfWordsOf(markdown).firstNotNullOf { piece ->
            val index = piece.words.indexOfFirst { it.text == word }
            if (index < 0) null else partsOfThePiece(piece, ::namesWithoutSpelling)[index]
        }

    private fun assertParts(expected: String, text: String) = assertEquals(text, expected.split(" "), partsOf(heardWord(text)))

    private fun wordsGivenFor(markdown: String) =
        piecesOfWordsOf(markdown).flatMap { partsOfThePiece(it, ::namesWithoutSpelling).flatten() }
}

internal fun namesWithoutSpelling(name: String, parts: List<String>): List<String> =
    wordsOfName(name, parts, { false }) { error("No spelling was requested for $name") }
