package com.ritenoar.aloudrite.core

import java.nio.file.Files
import java.nio.file.Paths
import org.junit.Assert.assertEquals
import org.junit.Test

class ReadingSegmentsTest {

    private fun segmentsOf(markdown: String, place: PlaceInTheText = PlaceInTheText.NoText) =
        ReadingSegments(whatToRead(markdown, place).placedParts)

    // The characters of the file that each word covers, for the words of every segment
    private fun wordsIn(markdown: String, segments: ReadingSegments): List<String> =
        segments.segments.flatMap { segment -> segment.words.map { markdown.substring(it.place.start, it.place.end) } }

    private fun sentencesIn(markdown: String, segments: ReadingSegments): List<String> =
        segments.segments.flatMap { segment -> segment.words.map { markdown.substring(it.sentence.start, it.sentence.end) } }
            .distinct()

    private fun piecesIn(segments: ReadingSegments): List<String> =
        segments.spoken.filterIsInstance<Words>().map { it.text }

    private fun placeOf(markdown: String, text: String, from: Int = 0): SourceRange {
        val start = markdown.indexOf(text, from)
        check(start >= 0) { "\"$text\" is not in the Markdown" }
        return SourceRange(start, start + text.length)
    }

    @Test
    fun theSegmentsAreTheOnesTheServiceCutBefore() {
        val markdown = Files.readString(Paths.get("samples/markdown-features.md"))
        val parts = whatToRead(markdown, PlaceInTheText.NoText).placedParts

        val before = parts.flatMap { part ->
            when (part) {
                is PlacedWords -> pieceRangesOf(part.text, part.code)
                    .map { Words(part.text.substring(it.start, it.end)) }
                is PlacedSilence -> listOf(Silence(part.milliseconds))
            }
        }

        assertEquals(before, segmentsOf(markdown).spoken)
    }

    @Test
    fun aWordOfBoldOrItalicTextCoversItsLettersAndNotTheMarksAroundIt() {
        val markdown = "Say **bold** and *it* now."

        assertEquals(listOf("Say", "bold", "and", "it", "now."), wordsIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun aWordOfALinkWithTextCoversItsLetters() {
        val markdown = "Go to [the link](http://x.example) now."

        assertEquals(listOf("Go", "to", "the", "link", "now."), wordsIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun aSelectionThatCutsAWordGivesTheWholeWord() {
        val markdown = "One wonderful day."
        val selection = PlaceInTheText.Selection(markdown.indexOf("nder"), markdown.indexOf("nder") + 2)

        assertEquals(listOf("wonderful"), wordsIn(markdown, segmentsOf(markdown, selection)))
    }

    @Test
    fun anEscapedCharacterAndAnEntityHaveAPlace() {
        val markdown = "a \\* b &amp; c"

        val words = segmentsOf(markdown).segments.single().words

        assertEquals(listOf("a", "*", "b", "&", "c"), words.map { markdown.substring(it.place.start, it.place.end) })
    }

    @Test
    fun anEmojiSplitsTwoWordsAndIsAWordOfItsOwnWithItsTwoHalvesAsItsPlace() {
        val emoji = String(Character.toChars(0x1F600))
        val markdown = "one${emoji}two"

        val words = segmentsOf(markdown).segments.single().words

        assertEquals(listOf("one", emoji, "two"), wordsIn(markdown, segmentsOf(markdown)))
        assertEquals(listOf(SourceRange(0, 3), SourceRange(3, 5), SourceRange(5, 8)), words.map { it.place })
        assertEquals(listOf(3, 1, 3), words.map { it.weight })
    }

    @Test
    fun anEmojiAtTheStartAndTheEndOfABlockAndNextToAHeartAreWordsOfTheirOwn() {
        val emoji = String(Character.toChars(0x1F600))

        for ((markdown, words) in listOf(
            "$emoji start" to listOf(emoji, "start"),
            "end $emoji" to listOf("end", emoji),
            emoji to listOf(emoji),
            "\u2764$emoji" to listOf("\u2764", emoji),
        )) {
            assertEquals(markdown, words, wordsIn(markdown, segmentsOf(markdown)))
        }
    }

    @Test
    fun noBreakSpacesSeparateWordsAsOtherWhiteSpaceDoes() {
        for (separator in listOf("\u00A0", "\u2007", "\u202F", " ")) {
            val markdown = "one${separator}two"

            val words = segmentsOf(markdown).segments.single().words

            assertEquals(listOf("one", "two"), wordsIn(markdown, segmentsOf(markdown)))
            assertEquals(listOf(SourceRange(0, 3), SourceRange(4, 7)), words.map { it.place })
        }
    }

    @Test
    fun fourEmojiAtTheStartOfALineAreFourWordsWithTheirPlaces() {
        val emoji = String(Character.toChars(0x1F600))
        val markdown = "${emoji.repeat(4)} not code."

        val words = segmentsOf(markdown).segments.single().words

        assertEquals(List(4) { emoji } + listOf("not", "code."), wordsIn(markdown, segmentsOf(markdown)))
        assertEquals(List(4) { SourceRange(it * 2, it * 2 + 2) }, words.take(4).map { it.place })
    }

    @Test
    fun codeExampleIsOneWordOverTheWholeCodeBlockAndItsSentenceIsThatBlock() {
        val markdown = "Before.\n\n```kotlin\nval x = 1\n```\n\nAfter."
        val block = placeOf(markdown, "```kotlin\nval x = 1\n```")

        val code = segmentsOf(markdown).segments.single { (it.spoken as? Words)?.text == "code example" }

        assertEquals(listOf(HeardWord(block, block, 11, "code example")), code.words)
    }

    @Test
    fun seeTableIsOneWordOverTheWholeTable() {
        val markdown = "Before.\n\n| a | b |\n|---|---|\n| 1 | 2 |\n\nAfter."
        val table = placeOf(markdown, "| a | b |\n|---|---|\n| 1 | 2 |")

        val words = segmentsOf(markdown).segments.single { (it.spoken as? Words)?.text == "see table" }.words

        assertEquals(listOf(table), words.map { it.place })
        assertEquals(listOf(table), words.map { it.sentence })
    }

    @Test
    fun linkIsOneWordOverTheAddressAndItsSentenceIsThatOfTheParagraphAroundIt() {
        val markdown = "See <http://x.example/page> for more."

        val segments = segmentsOf(markdown)

        assertEquals(listOf("See", "<http://x.example/page>", "for", "more."), wordsIn(markdown, segments))
        assertEquals(listOf(markdown), sentencesIn(markdown, segments))
    }

    @Test
    fun aSentenceOfTwoPiecesCutAtACommaIsOneSentenceCoveringBoth() {
        val clause = "a clause that is long enough to be cut off from the rest of its sentence at the comma"
        val markdown = "$clause, and then it goes on to the end."

        val segments = segmentsOf(markdown)

        assertEquals(2, segments.segments.size)
        assertEquals(listOf(markdown), sentencesIn(markdown, segments))
    }

    @Test
    fun twoSentencesOfOneParagraphAreTwo() {
        val markdown = "First one. Second one."

        assertEquals(listOf("First one.", "Second one."), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun aSentenceWithInlineCodeInItKeepsItsWordsAndRange() {
        val markdown = "Call `run` now."

        val segments = segmentsOf(markdown)

        assertEquals(listOf("Call", "run", "now."), wordsIn(markdown, segments))
        assertEquals(listOf(markdown), sentencesIn(markdown, segments))
    }

    @Test
    fun theNumberOfAnItemBelongsToTheFirstSentenceOfTheItem() {
        val markdown = "1. First one. Second one.\n2. Next."

        val sentences = sentencesIn(markdown, segmentsOf(markdown))

        assertEquals(listOf("1. First one.", "Second one.", "2. Next."), sentences)
    }

    @Test
    fun theNumberOfAnItemBelongsToTheFirstSentenceAlsoInAReadingFromTheCaretAndASelection() {
        val markdown = "1. First one. Second one.\n2. Next."
        val fromTheCaret = PlaceInTheText.Caret(markdown.indexOf("First"))
        val selected = PlaceInTheText.Selection(markdown.indexOf("First"), markdown.indexOf("Second"))

        assertEquals(listOf("1. First one.", "Second one.", "2. Next."), sentencesIn(markdown, segmentsOf(markdown, fromTheCaret)))
        assertEquals(listOf("1. First one."), sentencesIn(markdown, segmentsOf(markdown, selected)))
    }

    @Test
    fun theFullStopAddedToAListItemBelongsToItsLastWord() {
        val markdown = "- one two"

        val words = segmentsOf(markdown).segments.single().words

        assertEquals(listOf("one", "two"), words.map { markdown.substring(it.place.start, it.place.end) })
        assertEquals(listOf(3, 3), words.map { it.weight })
    }

    @Test
    fun theWeightsLeaveOutWhiteSpaceAndPunctuationAndCountDigitsAndSymbols() {
        val markdown = "Hi, \"you\" - 42 ✓ (ok)!"

        val words = segmentsOf(markdown).segments.single().words

        assertEquals(listOf("Hi,", "\"you\"", "-", "42", "✓", "(ok)!"), words.map { markdown.substring(it.place.start, it.place.end) })
        assertEquals(listOf(2, 3, 0, 2, 1, 2), words.map { it.weight })
    }

    @Test
    fun eachWordHasTheCharactersOfTheWordThatItsPieceHolds() {
        val markdown = "Hi, \"you\" - 42 ✓ (ok)!"

        val words = segmentsOf(markdown).segments.single().words

        assertEquals(listOf("Hi,", "\"you\"", "-", "42", "✓", "(ok)!"), words.map { it.text })
    }

    @Test
    fun aWordThatTheLimitOfAPieceCutsHasInEachPieceTheCharactersThatPieceHolds() {
        val markdown = "a".repeat(MAXIMUM_PIECE_BYTES + 1)

        val segments = segmentsOf(markdown, PlaceInTheText.Selection(200, 201))

        assertEquals(listOf("a".repeat(MAXIMUM_PIECE_BYTES), "a"), segments.segments.map { it.words.single().text })
    }

    @Test
    fun aSilenceHasNoWords() {
        val markdown = "One.\n\nTwo."

        val segments = segmentsOf(markdown).segments

        assertEquals(listOf(1, 0, 1), segments.map { it.words.size })
    }

    @Test
    fun aMultiDigitNumberMarkerIsHighlightedWhole() {
        val markdown = "10. Hello. World."

        val whole = wordsIn(markdown, segmentsOf(markdown))
        val selected = wordsIn(markdown, segmentsOf(markdown, PlaceInTheText.Selection(markdown.indexOf("Hello"), markdown.indexOf("Hello") + 2)))

        assertEquals("10.", whole.first())
        assertEquals(listOf("10.", "Hello."), selected)
    }

    @Test
    fun aParenthesisMarkerOfAListThatStartsAtAnotherNumberIsHighlightedWholeInTheFirstSentenceOfItsItem() {
        val markdown = "10) Hello there. World.\n11) Next."

        val words = wordsIn(markdown, segmentsOf(markdown))
        val sentences = sentencesIn(markdown, segmentsOf(markdown))

        assertEquals("10)", words.first())
        assertEquals("11)", words[words.indexOf("Next.") - 1])
        assertEquals(listOf("10) Hello there.", "World.", "11) Next."), sentences)
    }

    @Test
    fun anIndentedMultiDigitNumberMarkerIsHighlightedWhole() {
        for (markdown in listOf("  10. Hello. World.", ">  10. Hello. World.", "> 10. Hello. World.", "- One\n\n   10. Hello. World.")) {
            val hello = markdown.indexOf("Hello")

            val whole = wordsIn(markdown, segmentsOf(markdown))
            val selected = wordsIn(markdown, segmentsOf(markdown, PlaceInTheText.Selection(hello, hello + 2)))

            assertEquals(markdown, "10.", whole[whole.indexOf("Hello.") - 1])
            assertEquals(markdown, listOf("10.", "Hello."), selected)
        }
    }

    @Test
    fun aWordLongerThanAPieceIsHighlightedWholeInEveryFragment() {
        val markdown = "a".repeat(MAXIMUM_PIECE_BYTES + 1)

        val segments = segmentsOf(markdown, PlaceInTheText.Selection(200, 201))

        assertEquals(2, segments.segments.size)
        assertEquals(List(2) { SourceRange(0, markdown.length) }, segments.segments.map { it.words.single().place })
        assertEquals(listOf(MAXIMUM_PIECE_BYTES, 1), segments.segments.map { it.words.single().weight })
    }

    @Test
    fun theSentenceAroundAnEmojiIsTheOneOfAReadingFromTheCaret() {
        val emoji = String(Character.toChars(0x1F600))
        val markdown = "Before.\n\nHello.${emoji}World."
        val fromTheCaret = segmentsOf(markdown, PlaceInTheText.Caret(markdown.indexOf("World")))
        val whole = segmentsOf(markdown)

        assertEquals(listOf("Hello.${emoji}World."), sentencesIn(markdown, fromTheCaret))
        assertEquals(listOf("Before.", "Hello.${emoji}World."), sentencesIn(markdown, whole))
    }

    @Test
    fun inlineCodeWithAQuestionMarkIsOnePiece() {
        val markdown = "Call `isReady?` and then wait for the answer before you go on."

        assertEquals(
            listOf("Call “isReady?” and then wait for the answer before you go on."),
            piecesIn(segmentsOf(markdown)),
        )
    }

    @Test
    fun inlineCodeWithAQuestionMarkDoesNotEndTheSentence() {
        val markdown = "Call `isReady?` and then wait for the answer before you go on."

        assertEquals(listOf(markdown), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun inlineCodeWithFullStopsIsOnePiece() {
        val markdown = "Use `a.b. c` here and then go on with the rest of the sentence."

        assertEquals(
            listOf("Use “a.b. c” here and then go on with the rest of the sentence."),
            piecesIn(segmentsOf(markdown)),
        )
    }

    @Test
    fun inlineCodeWithFullStopsDoesNotEndTheSentence() {
        val markdown = "Use `a.b. c` here and then go on with the rest of the sentence."

        assertEquals(listOf(markdown), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun longInlineCodeWithCommasIsOnePiece() {
        val markdown = "Write `foo(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t)` in the file and go on."

        assertEquals(
            listOf("Write “foo(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t)” in the file and go on."),
            piecesIn(segmentsOf(markdown)),
        )
    }

    @Test
    fun longInlineCodeWithCommasDoesNotEndTheSentence() {
        val markdown = "Write `foo(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t)` in the file and go on."

        assertEquals(listOf(markdown), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun inlineCodeAtTheStartOfANumberedListItemKeepsItsNumberAndSentence() {
        val markdown = "1. `foo? bar` is it. Next."
        val segments = segmentsOf(markdown)

        assertEquals("1, “foo? bar” is it. ", piecesIn(segments).first())
        assertEquals(listOf("1. `foo? bar` is it.", "Next."), sentencesIn(markdown, segments))
    }

    @Test
    fun inlineCodeAtTheEndOfAListItemKeepsTheAddedFullStopWithoutCuttingTheCode() {
        val markdown = "- Call `a.b. c`"

        assertEquals(listOf("Call “a.b. c”."), piecesIn(segmentsOf(markdown)))
    }

    @Test
    fun endingAListItemKeepsTrailingWhiteSpaceInsideTheCodeQuotes() {
        assertEquals(listOf("Run “x ”."), piecesIn(segmentsOf("- Run `x `")))
    }

    @Test
    fun endingAListItemKeepsWhiteSpaceOnlyCodeAsOneSpace() {
        assertEquals(listOf("one ."), piecesIn(segmentsOf("- one`   `")))
    }

    @Test
    fun aSelectionInsideInlineCodeWithPunctuationIsOnePiece() {
        val markdown = "Say `one two. three, four` now."
        val start = markdown.indexOf("two")
        val end = markdown.indexOf("three") + "three".length

        assertEquals(listOf("“two. three,”"), piecesIn(segmentsOf(markdown, PlaceInTheText.Selection(start, end))))
    }

    @Test
    fun inlineCodeEndingWithAFullStopDoesNotEndTheSentence() {
        val markdown = "Run `make test.` Then go."

        assertEquals(listOf(markdown), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun inlineCodeInsideBracketsWithAQuestionMarkDoesNotEndTheSentence() {
        val markdown = "Run (`x?`) more."

        assertEquals(listOf(markdown), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun inlineCodeWithACloserAfterAFullStopDoesNotEndTheSentence() {
        val markdown = "Type `say \"yes.\" now` here."

        assertEquals(listOf(markdown), sentencesIn(markdown, segmentsOf(markdown)))
    }

    @Test
    fun inlineCodeLongerThanThePieceLimitIsCutAtWhiteSpaceWithinTheLimit() {
        val code = "ab, ".repeat(150) + "c"
        val markdown = "`$code`"
        val pieces = piecesIn(segmentsOf(markdown))

        assertEquals(2, pieces.size)
        assertEquals(399, pieces[0].toByteArray(Charsets.UTF_8).size)
        assertEquals(true, pieces[0].last().isWhitespace())
        assertEquals("“$code”", pieces.joinToString(""))
    }

    @Test
    fun aSentenceEndDirectlyAfterInlineCodeStillEndsTheSentence() {
        val markdown = "Open `README.md`. Then go."
        val segments = segmentsOf(markdown)

        assertEquals(listOf("Open “README.md”. ", "Then go."), piecesIn(segments))
        assertEquals(listOf("Open `README.md`.", "Then go."), sentencesIn(markdown, segments))
    }

    @Test
    fun aCommaDirectlyAfterInlineCodeStaysInThePiece() {
        val markdown = "Open `README.md`, then wait."
        val segments = segmentsOf(markdown)

        assertEquals(listOf("Open “README.md”, then wait."), piecesIn(segments))
        assertEquals(listOf(markdown), sentencesIn(markdown, segments))
    }

    @Test
    fun aSentenceEndBeforeInlineCodeStartingWithASpaceStillEndsTheSentence() {
        val markdown = "Open `README.md`.` Then` go."
        val segments = segmentsOf(markdown)

        assertEquals(listOf("Open `README.md`.", "Then` go."), sentencesIn(markdown, segments))
    }

    @Test
    fun inlineCodeWithANonbreakingSpaceBetweenLineBreaksDoesNotCutTheSentence() {
        val markdown = "Intro.\n\nAlpha\n`\u00a0`\nBeta."
        val segments = segmentsOf(markdown)

        assertEquals(listOf("Intro.", "Alpha\n`\u00a0`\nBeta."), sentencesIn(markdown, segments))
    }

    @Test
    fun inlineCodeWithASpaceBetweenLineBreaksDoesNotCutTheSentence() {
        val markdown = "Intro.\n\nAlpha\n` `\nBeta."
        val segments = segmentsOf(markdown)

        assertEquals(listOf("Intro.", "Alpha\n` `\nBeta."), sentencesIn(markdown, segments))
    }

    @Test
    fun eachListeningSampleIsOnePieceWithItsCodeQuoted() {
        val samples = listOf(
            "Run `npm` to install the kit, then open `README.md` in the editor.",
            "The function `parseConfig` returns null when the file is missing.",
            "Set `defaultBranch` in the configuration file and commit it.",
            "Pass `--dry-run` to see what would change.",
            "Each unit has a `record.md`, and a feature also has a `spec.md` and a `plan.md`.",
            "Run `npm ci` before you build the plugin.",
            "Commit with `git commit -m` and a short message.",
            "The check is `npm run check-changes`, which runs the script of the kit.",
            "Call `readFile(path, encoding)` to get the text of the file.",
            "Set `max_threads = 6` in the file and start it again.",
        )
        val backtickedCode = Regex("`([^`]+)`")

        assertEquals(
            samples.map { listOf(it.replace(backtickedCode, "“$1”")) },
            samples.map { piecesIn(segmentsOf(it)) },
        )
    }

    @Test
    fun inlineCodeOfWhiteSpaceOnlyKeepsTheWordsApartWithOneSpace() {
        assertEquals(
            listOf(listOf("one two"), listOf("one two")),
            listOf("one` `two", "one`   `two").map { piecesIn(segmentsOf(it)) },
        )
    }

    @Test
    fun leadingWhiteSpaceWithinASentenceIsQuotedWithTheCode() {
        val markdown = "Run ` a` now."
        val segments = segmentsOf(markdown)

        assertEquals(listOf("Run “ a” now."), piecesIn(segments))
        assertEquals(listOf("Run", "a", "now."), wordsIn(markdown, segments))
    }

    @Test
    fun leadingWhiteSpaceAfterASentenceEndStaysInsideTheCodeQuotes() {
        val markdown = "Open `README.md`.` Then` go."

        assertEquals(listOf("Open “README.md”.", "“ Then” go."), piecesIn(segmentsOf(markdown)))
    }

    @Test
    fun leadingWhiteSpaceInCodeStillAllowsAnOrdinaryClauseCut() {
        val clause = "This is a very long clause with enough words to reach the normal threshold,"
        val markdown = "$clause` next` please."
        val segments = segmentsOf(markdown)

        assertEquals(listOf(clause, "“ next” please."), piecesIn(segments))
        assertEquals(listOf(markdown), sentencesIn(markdown, segments))
    }

    @Test
    fun curlyQuotesInCodeArePreservedInsideTheAddedQuotes() {
        assertEquals(listOf("Use ““x”” now."), piecesIn(segmentsOf("Use `“x”` now.")))
    }

    @Test
    fun punctuationAfterInlineCodeIsSplitOffOnlyWhenItDoesNotFit() {
        val fits = "a".repeat(393)
        val fills = "a".repeat(394)

        assertEquals(listOf("“$fits”.", "Go."), piecesIn(segmentsOf("`$fits`. Go.")))
        assertEquals(listOf("“$fills”", ". ", "Go."), piecesIn(segmentsOf("`$fills`. Go.")))
    }

    @Test
    fun aSelectionQuotesTheCodeWordsItTouches() {
        val cases = listOf(
            "Use `npm`-based tools." to "pm",
            "Use `npm`-based tools." to "m`-b",
            "Say `one two` now." to "two",
            "- Call `x`" to "x",
        )

        assertEquals(
            listOf(listOf("“npm”"), listOf("“npm”-based"), listOf("“two”"), listOf("“x”.")),
            cases.map { (markdown, selected) ->
                val range = placeOf(markdown, selected)
                piecesIn(segmentsOf(markdown, PlaceInTheText.Selection(range.start, range.end)))
            },
        )
    }

    @Test
    fun codeAndItsNeighborsKeepTheirOwnWordsAndWeights() {
        val markdown = "Use `npm`-based (`y z`)."
        val segments = segmentsOf(markdown)
        val words = segments.segments.flatMap { it.words }
        val expected = listOf("Use", "npm", "-based", "(", "y", "z", ").")

        assertEquals(expected, wordsIn(markdown, segments))
        assertEquals(expected, words.map { it.text })
        assertEquals(listOf(3, 3, 5, 0, 1, 1, 0), words.map { it.weight })
    }

    @Test
    fun aSelectionOfTheWordNextToCodeDoesNotReadTheCode() {
        val markdown = "Use `npm`-based tools."
        val range = placeOf(markdown, "based")

        assertEquals(listOf("-based"), piecesIn(segmentsOf(markdown, PlaceInTheText.Selection(range.start, range.end))))
    }
}
