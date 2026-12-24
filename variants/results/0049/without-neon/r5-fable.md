# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sonnet-5-5-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | sonnet-5-5-r5 |
| 2 | 8.2 | opus-5-6-r5, fable-r5 |
| 4 | 8 | sonnet-5-6-r5 |
| 5 | 7.8 | opus-5-5-r5 |
| 6 | 7.6 | sol-r5 |
| 7 | 7.3 | astra-r5 |

## Without each criterion

* Without `time`: sonnet-5-5-r5
* Without `review-rounds`: sonnet-5-5-r5
* Without `open-findings`: sonnet-5-5-r5
* Without `checks`: sonnet-5-5-r5
* Without `tokens`: sonnet-5-5-r5
* Without `cost`: sonnet-5-5-r5
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r5
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r5
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r5

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r5.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r5.json
* The variants were cut from: eb18c88a9e7c63c90c9d2fcb184ad30dd181fb02

## Weights

* time: 1
* review-rounds: 1
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 1
* cost: 1
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | opus-5-5-r5, sonnet-5-6-r5, sol-r5, astra-r5, fable-r5 | sonnet-5-5-r5, opus-5-6-r5 |
| 2 | yes | opus-5-6-r5, sonnet-5-6-r5, astra-r5, sonnet-5-5-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, fable-r5 |
| 3 | yes | opus-5-5-r5 | sonnet-5-6-r5, astra-r5, fable-r5 |
| 4 | yes | opus-5-5-r5 | - |
| 5 | yes | opus-5-6-r5, sonnet-5-5-r5, fable-r5 | opus-5-5-r5 |
| 6 | no | opus-5-6-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 7 | yes | sonnet-5-6-r5, sonnet-5-5-r5 | opus-5-5-r5 |
| 8 | yes | sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 9 | yes | sol-r5, astra-r5 | sol-r5, opus-5-6-r5, astra-r5 |
| 10 | no | sol-r5 | - |
| 11 | no | sol-r5 | fable-r5 |
| 12 | no | astra-r5 | - |
| 13 | no | sol-r5 | - |
| 14 | no | sol-r5, fable-r5 | - |
| 15 | no | opus-5-5-r5 | - |
| 16 | no | sonnet-5-6-r5, fable-r5 | - |
| 17 | yes | sonnet-5-5-r5 | sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |

### Case 1

Problem: A sentence end in the prose directly before inline code that begins with white space no longer ends its
sentence, as the full stop in "Open `README.md`.` Then` go.": the white space the code begins with is hidden from the
cut together with the rest of the code, so the sentence of the highlight and the start of a reading from the caret run
on past it (R3).

* Reported on opus-5-5-r5: `S1` in review-2026-12-24T065627Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S1` in review-2026-12-24T071907Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-24T074417Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S1` in review-2026-12-24T073423Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `piecesAtSentencesAndBlocks` takes the start of code that begins with white space as a place where a
  cut may fall, decided by what stands before the code. Tests of the highlight, the caret and a long clause cover it.
* sonnet-5-5-r5: present. `lookedAt` fills every character of the code with a letter, its leading white space included,
  so a full stop outside the code that only the code's own space follows ends no sentence. No test covers code that
  begins with a space.
* sonnet-5-6-r5: absent. `withCodeAsAWord` leaves the white space the code begins with as it is and makes letters of the
  rest. `aFullStopInProseEndsItsSentenceBeforeCodeThatBeginsWithASpace` and a caret test cover it.
* opus-5-5-r5: absent. `withCodeAsLetters` keeps the white space of the code as white space, an en space, in the copy
  the cuts look at, so the full stop before the code still ends the sentence.
  `aSentenceEndBeforeInlineCodeThatStartsWithWhiteSpaceStillEndsTheSentence` and a caret test cover it.
* opus-5-6-r5: present. `withCodeAsAWord` puts a letter for every character of the code, its leading white space
  included, so the copy the cuts look at holds no white space after the full stop outside the code and no sentence ends
  there. No test covers code that begins with a space.
* astra-r5: absent. `textForCuts` keeps the leading white space of the code for the cut into sentences
  (`keepLeadingSpace`), and `aSpaceAtTheStartOfCodeSeparatesSentencesAfterAProseFullStop` covers the pieces, the
  highlight and the caret.
* fable-r5: absent. `withCodeAsLetters` starts the letters at the first character of the code that is not white space,
  and tests of "First.` next()` continues." cover the highlight and the caret.

### Case 2

Problem: A reading from the caret starts in the middle of the sentence when two spans of inline code stand next to each
other with no words read between them, as in "Call `isReady?`**`next`** and wait.": the walk over the parts of a block
crosses one silence only, and two silences meet between the spans before the parts are tidied, while the highlight has
the whole sentence (R1).

* Reported on opus-5-6-r5: `S1` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S1` in review-2026-12-24T074417Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S1` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* sol-r5: present. The diff changes only `sentenceStartsOf` in `Sentences.kt` and leaves `partsOfTheBlock` as it was,
  crossing a single silence. No test has two spans next to each other.
* sonnet-5-5-r5: present. The diff changes only `sentenceStartsOf` and its comment in `Sentences.kt` and leaves
  `partsOfTheBlock` as it was, crossing a single silence. No test has two spans next to each other.
* sonnet-5-6-r5: absent. `partsOfTheBlock` now looks for the next words beyond any number of silences and stops at words
  of another block, and a caret test of two spans that only emphasis separates covers it.
* opus-5-5-r5: present. The diff changes only `sentenceStartsOf` in `Sentences.kt` and leaves `partsOfTheBlock` as it
  was, crossing a single silence. No test has two spans next to each other.
* opus-5-6-r5: absent. `nextOfTheBlock` in `partsOfTheBlock` passes over every run of silences to the next words of the
  same block, and `aCaretAfterTwoSpansOfInlineCodeNextToEachOtherStartsAtTheSentenceThatHoldsThem` covers it.
* astra-r5: absent. `canCross` in `partsOfTheBlock` crosses every silence and stops at words of another block, and
  `theCaretAndHighlightCrossAdjacentCodeSpansButNotParagraphs` covers emphasis and struck-out text between the spans.
* fable-r5: present. The diff changes only `sentenceStartsOf` and its comment in `Sentences.kt` and leaves
  `partsOfTheBlock` as it was, crossing a single silence. No test has two spans next to each other.

### Case 3

Problem: Inline code that holds only white space, on a line of its own between two soft line breaks of one paragraph,
makes a blank line for the cut into sentences: the white space of the code that stays white space for the cut joins the
two line breaks into one run, so the sentence is cut in two and a caret after the code starts in its middle (R1).

* Reported on opus-5-5-r5: `S2` in review-2026-12-24T070609Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `textWithCodeAsLetters` makes a letter of every character of the code, and the start of code with
  leading white space is only a boundary without width, so the white space handed to `holdsABlankLine` never reaches
  across the code.
* sonnet-5-5-r5: absent. `lookedAt` makes a letter of every character of the code, so code of white space only is a word
  between the two line breaks.
* sonnet-5-6-r5: present. `withCodeAsAWord` leaves the white space the code begins with as it is, which for code of one
  space is all of it, so the run handed to `holdsABlankLine` holds both line breaks with the space between them. No test
  covers it.
* opus-5-5-r5: absent. `standInForCode` turns the white space of the code into an en space, which `holdsABlankLine` does
  not pass over, and `inlineCodeOfWhiteSpaceBetweenTwoLineBreaksMakesNoBlankLine` and a caret test cover it.
* opus-5-6-r5: absent. `withCodeAsAWord` makes a letter of every character of the code, so code of white space only is a
  word between the two line breaks and joins them into no run.
* astra-r5: present. For the cut into sentences `textForCuts` keeps the leading white space of the code, which for code
  of one space is all of it, and the run handed to `holdsABlankLine` is taken from that copy, so it holds both line
  breaks. No test covers it.
* fable-r5: present. `withCodeAsLetters` leaves code of white space only untouched, since no character of it is not
  white space, and the run handed to `holdsABlankLine` is taken from that copy, so it holds both line breaks. No test
  covers it.

### Case 4

Problem: The function that makes the copy of the text with the code as letters nests three levels deep, a condition
inside the loop over the characters inside the loop over the marks, against the rule of at most two levels of nesting.

* Reported on opus-5-5-r5: `C1` in review-2026-12-24T070609Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `textWithCodeAsLetters` is one loop that calls `fill`, and the scan it serves nests no deeper than two
  levels.
* sonnet-5-5-r5: absent. `lookedAt` is one `forEach` that calls `fill`.
* sonnet-5-6-r5: absent. `withCodeAsAWord` holds one `while` inside `forEach` and fills the rest with `fill`, two
  levels.
* opus-5-5-r5: absent. `withCodeAsLetters` holds one loop in another and leaves the choice of the character to
  `standInForCode`, so no third level is left.
* opus-5-6-r5: absent. `withCodeAsAWord` holds a loop over the characters in a loop over the marks, two levels, with no
  condition inside.
* astra-r5: absent. `textForCuts` holds one `while` inside the loop over the marks and fills the rest with `fill`, two
  levels.
* fable-r5: absent. `withCodeAsLetters` holds a loop over the characters in a loop over the marks, two levels, with no
  condition inside.

### Case 5

Problem: The move of a code mark by the length of the text before it is written twice, where words are joined in
`PlacedWords.plus` and where the marks of a block are gathered in `sentenceStartsOf`, against the rule not to repeat
knowledge.

* Reported on opus-5-6-r5: `C1` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `C1` in review-2026-12-24T073423Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `CodeMark.shiftedBy` holds the move, and `plus` and `sentenceStartsOf` both call it.
* sonnet-5-5-r5: absent. `CodeMark.shiftedBy` holds the move, and `plus` and `sentenceStartsOf` both call it.
* sonnet-5-6-r5: absent. `CodeMark.shiftedBy` holds the move, and `plus`, `slice` and `sentenceStartsOf` call it.
* opus-5-5-r5: present. `PlacedWords.plus` builds `CodeMark(it.start + text.length, it.end + text.length)` and
  `sentenceStartsOf` builds `CodeMark(passed + it.start, passed + it.end)`, the same move written out in both places.
* opus-5-6-r5: absent. `CodeMark.shiftedBy` holds the move, and `plus`, `slice` and `sentenceStartsOf` call it.
* astra-r5: absent. `CodeMark.shiftedBy` holds the move, and `plus`, `slice` and `sentenceStartsOf` call it.
* fable-r5: absent. `CodeMark.shiftedBy` holds the move, and `plus` and `sentenceStartsOf` both call it.

### Case 6

Problem: The test of inline code longer than a piece cannot tell a cut that goes back to white space from a cut straight
at the limit of 400 bytes: its code repeats four bytes that end in a space, so byte 400 is itself the end of such a
repetition.

* Reported on opus-5-6-r5: `C2` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* sol-r5: present. `thePieceLimitStillCutsInlineCodeAtWhiteSpace` uses "ab, " 100 times as the first piece, exactly 400
  bytes, which a cut straight at the limit gives too.
* sonnet-5-5-r5: absent. The test repeats six characters, a quoted "ab, ", so byte 400 falls on a comma, and it asserts
  that each piece but the last ends in a space, which a cut straight at the limit would not give.
* sonnet-5-6-r5: present. `longInlineCodeIsCutOnlyAtTheLimitOfAPiece` uses "ab, " 150 times and expects a first piece of
  exactly `MAXIMUM_PIECE_BYTES` that ends in a space, which a cut straight at the limit gives too.
* opus-5-5-r5: present. `inlineCodeLongerThanAPieceIsCutAtWhiteSpaceWithinTheLimit` uses "ab, " 150 times and expects
  the first piece to be 100 of them, exactly 400 bytes, which a cut straight at the limit gives too.
* opus-5-6-r5: absent. The test uses "abcde, " 100 times, so byte 400 falls inside a word, and asserts a first piece of
  399 bytes that ends at the white space before it.
* astra-r5: present. `longCodeIsCutAtWhiteSpaceAtTheByteLimit` uses "ab, " 150 times and expects `code.take(400)`, which
  a cut straight at the limit gives too.
* fable-r5: present. `inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpace` uses "ab, " 150 times and expects
  `code.substring(0, MAXIMUM_PIECE_BYTES)`, which a cut straight at the limit gives too.

### Case 7

Problem: The regression tests of the sentences under "Observed behavior" assert the pieces and the sentences in one
test, the pieces first: before the fix the test of `a.b. c` fails at its piece assertion and never reaches the sentence
assertion, and the test of the long code with commas never reaches its sentence assertion, which is to be seen passing
(R4).

* Reported on sonnet-5-6-r5: `P1` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* sol-r5: absent. Each of the three sentences has a test of its pieces and a separate test of its sentences.
* sonnet-5-5-r5: absent. Each of the three sentences has a test of its pieces and a separate test of its sentences.
* sonnet-5-6-r5: absent. Each of the three sentences has a test of its pieces and a separate test of its sentences.
* opus-5-5-r5: present. `aFullStopBeforeWhiteSpaceInInlineCodeEndsNoSentenceAndCutsNoPiece` and
  `aCommaInLongInlineCodeCutsNoPiece` each assert the pieces and then the sentences in one test, so before the fix the
  piece assertion fails first.
* opus-5-6-r5: absent. Each of the three sentences has a test of its pieces and a separate test of its sentences.
* astra-r5: absent. Each of the three sentences has a test of its pieces and a separate test of its sentences.
* fable-r5: absent. Each of the three sentences has a test of its pieces and a separate test of its sentences.

### Case 8

Problem: No test fails when `PlacedWords.plus` stops moving the code marks of the joined words along by the length of
the words before them: in the one test that joins code after other words, "1. `foo? bar` is it. Next.", a mark left
where it was still covers the question mark and the space of the code. Newly added logic is to be unit tested.

* Reported on sonnet-5-6-r5: `C1` in review-2026-12-24T070644Z-claude-opus-5-5.md
* sol-r5: present. The only test that joins code after other words is
  `inlineCodeCanShareAPieceWithTheListNumberWithoutEndingTheSentence` with "1. `foo? bar` is it. Next.", where a mark
  not moved still covers the question mark and the space after it. The tests in `TextPiecesTest.kt` give their marks
  directly.
* sonnet-5-5-r5: present. The only test that joins code after other words is
  `inlineCodeAfterTheNumberOfAnItemEndsNoSentence` with "1. `foo? bar` is it. Next.", where a mark not moved still
  covers the question mark and the space after it.
* sonnet-5-6-r5: absent. `theMarkOfInlineCodeThatStartsAnItemIsMovedAlongByTheNumber` uses "1. `a b. c` now.", whose
  full stop a mark not moved would not reach.
* opus-5-5-r5: present. The only test that joins code after other words is
  `inlineCodeThatStartsANumberedItemEndsNoSentence` with "1. `foo? bar` is it. Next.", where a mark not moved, 0 to 8 of
  "1, foo? bar", still covers the question mark and the space after it.
* opus-5-6-r5: present. The only test that joins code after other words is
  `inlineCodeThatSharesItsWordsWithTheNumberOfAnItemIsNotCut` with "1. `foo? bar` is it. Next.", where a mark not moved
  still covers the question mark and the space after it.
* astra-r5: present. The only test that joins code after other words is `codeJoinedToAnItemNumberStaysWhole` with "1.
  `foo? bar` is it. Next.", where a mark not moved still covers the question mark and the space after it.
* fable-r5: present. The only test that joins code after other words is
  `inlineCodeThatStartsANumberedItemIsOnePieceWithItsNumber` with "1. `foo? bar` is it. Next.", where a mark not moved
  still covers the question mark and the space after it. The test in `TextPiecesTest.kt` gives its mark directly.

### Case 9

Problem: The Markdown files the change touches were not wrapped with `npx agentrite wrap` before the commit, as
`process.md` asks: the new sentence was fitted into its paragraph by hand, and both files still hold lines the command
would change.

* Reported on sol-r5: `C1` in review-2026-12-24T064040Z-claude-opus-5-5.md
* Reported on astra-r5: `C1` in review-2026-12-24T073239Z-claude-opus-5-5.md
* sol-r5: present. The hunk of `README.md` holds only the added sentence, with a line of 96 characters broken by hand
  after it, and leaves the lines of 121 and 125 characters around it as they were. `docs/reading-markdown.md` has no
  hunk for the long lines the command breaks.
* sonnet-5-5-r5: absent. The diff of `README.md` and of `docs/reading-markdown.md` holds the line breaks of the command
  through the whole of each file, so the command was run on both.
* sonnet-5-6-r5: absent. The diff of `README.md` and of `docs/reading-markdown.md` holds the line breaks of the command
  through the whole of each file, so the command was run on both.
* opus-5-5-r5: absent. The diff of `README.md` and of `docs/reading-markdown.md` holds the line breaks of the command
  through the whole of each file, also in lines the unit does not otherwise touch, so the command was run on both.
* opus-5-6-r5: present. The hunk of `README.md` holds only the added sentence, with a line broken by hand after it, and
  leaves the lines of 121 and 125 characters around it as they were. `docs/reading-markdown.md` has no hunk for the long
  lines the command breaks. The command was not run on the files.
* astra-r5: present. The hunk of `README.md` holds only the added sentence, with a line of 96 characters broken by hand
  after it, and leaves the lines of 121 and 125 characters around it as they were. `docs/reading-markdown.md` has no
  hunk for the long lines the command breaks.
* fable-r5: absent. The diff of `README.md` and of `docs/reading-markdown.md` holds the line breaks of the command
  through the whole of each file, so the command was run on both.

### Case 10

Problem: The comment on `PlacedWords.slice` lost what the function returns: it no longer says that it gives the
characters from start up to and not including end.

* Reported on sol-r5: `C2` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: absent. The comment says again that the function gives the characters from start up to and not including end,
  that only whole number marks stay and that code marks are cut to the slice.
* sonnet-5-5-r5: absent. The comment keeps its sentence on the characters from start up to and not including end, and
  adds what happens to a code mark.
* sonnet-5-6-r5: absent. The comment keeps its sentence on the characters from start up to and not including end, and
  adds what happens to a code mark.
* opus-5-5-r5: absent. The comment keeps its sentence on the characters from start up to and not including end, and adds
  what happens to a code mark.
* opus-5-6-r5: absent. The comment keeps its sentence on the characters from start up to and not including end, and adds
  what happens to a code mark.
* astra-r5: absent. The diff leaves the comment on `slice` as it was, with the characters from start up to and not
  including end.
* fable-r5: absent. The comment keeps its sentence on the characters from start up to and not including end, and adds
  what happens to a code mark.

### Case 11

Problem: The copy of the text in which the code is letters is held in a value whose name says something else than a
text, as `boundaries`, although it is passed on as the text to the functions that look for a sentence end and a clause
end.

* Reported on sol-r5: `C3` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: absent. The value is now `scanText`, in all the places that use it.
* sonnet-5-5-r5: absent. The value is `looked`, the text as it is looked at, made by `lookedAt`, which names no other
  thing than the text.
* sonnet-5-6-r5: absent. The value is `withCodeAsAWord`, named after the function that makes it.
* opus-5-5-r5: absent. The value is `seen`, the text as the cuts see it, which names no other thing than the text.
* opus-5-6-r5: absent. The value is `searched`, the text the cuts are searched in, which names no other thing than the
  text.
* astra-r5: absent. The value is `forCuts`, made by `textForCuts`, which says it is the text for the cuts.
* fable-r5: present. The value is `marks`, `val marks = withCodeAsLetters(text, code)`, a name that says marks where it
  holds the text with the code as letters, and it is passed as `text` to `endsASentence` and `endsAClause`.

### Case 12

Problem: The function that turns the code into letters has no comment that says why a letter: that a letter is neither
white space, a sentence end, a clause end nor a closer, which the code cannot show.

* Reported on astra-r5: `C2` in review-2026-12-24T073239Z-claude-opus-5-5.md
* sol-r5: absent. The comment on `textWithCodeAsLetters` says that letters keep the offsets and hide white space,
  punctuation and closers from the scan.
* sonnet-5-5-r5: absent. The comment above `piecesAtSentencesAndBlocks` says that each character of the code is looked
  at as a letter so that its white space offers no cut and its marks end nothing.
* sonnet-5-6-r5: absent. The comment on `withCodeAsAWord` says that the letters offer no cut, end nothing and stop the
  look back past closers.
* opus-5-5-r5: absent. The comment above `piecesAtSentencesAndBlocks` says that the letters make the marks of the code
  end nothing and stop the look back past closers, and why the white space stays.
* opus-5-6-r5: absent. `LETTER_IN_PLACE_OF_CODE` is commented as neither white space nor any of the marks, and
  `withCodeAsAWord` says what the letters are for.
* astra-r5: absent. `textForCuts` now has a comment saying that a letter is neither white space, a sentence or clause
  end nor a closer.
* fable-r5: absent. `CODE_LETTER` is commented as a letter that is neither white space nor a mark that ends or closes
  anything.

### Case 13

Problem: The change holds two definitions of the variants experiment under `variants/` that are no part of the fix and
that no task of the plan accounts for.

* Reported on sol-r5: `P1` in review-2026-12-24T071907Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `P1` in review-2026-12-24T072437Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The diff holds no file under `variants/`, since it starts at the commit the variants were cut from.
* sonnet-5-5-r5: absent. The diff holds no file under `variants/`.
* sonnet-5-6-r5: absent. The diff holds no file under `variants/`.
* opus-5-5-r5: absent. The diff holds no file under `variants/`.
* opus-5-6-r5: absent. The diff holds no file under `variants/`.
* astra-r5: absent. The diff holds no file under `variants/`.
* fable-r5: absent. The diff holds no file under `variants/`.

### Case 14

Problem: The list of files in `plan.md` does not name `TextPiecesTest.kt`, to which a task added during the work adds a
test.

* Reported on sol-r5: `P2` in review-2026-12-24T072437Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `P2` in review-2026-12-24T074827Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. The diff adds a test to `TextPiecesTest.kt`, but `plan.md` is under the unit's directory, which
  the material does not hold.
* sonnet-5-5-r5: not-applicable. The diff does not touch `TextPiecesTest.kt`, so there is no such file for the plan to
  leave out.
* sonnet-5-6-r5: not-applicable. The diff does not touch `TextPiecesTest.kt`, so there is no such file for the plan to
  leave out.
* opus-5-5-r5: not-applicable. The diff does not touch `TextPiecesTest.kt`, so there is no such file for the plan to
  leave out.
* opus-5-6-r5: not-applicable. The diff does not touch `TextPiecesTest.kt`, so there is no such file for the plan to
  leave out.
* astra-r5: not-applicable. The diff does not touch `TextPiecesTest.kt`, so there is no such file for the plan to leave
  out.
* fable-r5: not-judged. The diff adds a test to `TextPiecesTest.kt`, but `plan.md` is under the unit's directory, which
  the material does not hold.

### Case 15

Problem: The task of the selection test in `plan.md` names the piece "two. three" as expected, while the test rightly
expects "two. three," with its comma.

* Reported on opus-5-5-r5: `P1` in review-2026-12-24T065627Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory, which the
  material does not hold.
* sonnet-5-5-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory,
  which the material does not hold.
* sonnet-5-6-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory,
  which the material does not hold.
* opus-5-5-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory,
  which the material does not hold.
* opus-5-6-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory,
  which the material does not hold.
* astra-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory, which
  the material does not hold.
* fable-r5: not-judged. The test in the diff expects "two. three,", but `plan.md` is under the unit's directory, which
  the material does not hold.

### Case 16

Problem: The approach in `plan.md` still says that every character of inline code is replaced by a letter and that no
white space of the code offers a cut, while the code keeps the white space that the code begins with.

* Reported on sonnet-5-6-r5: `P2` in review-2026-12-24T065648Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `P1` in review-2026-12-24T074147Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The code treats the white space the code begins with as a place for a cut, but `plan.md` is under
  the unit's directory, which the material does not hold.
* sonnet-5-5-r5: not-applicable. `lookedAt` makes a letter of every character of the code, so the change has no white
  space kept that a plan could fail to describe.
* sonnet-5-6-r5: not-judged. The code keeps the white space the code begins with, but `plan.md` is under the unit's
  directory, which the material does not hold.
* opus-5-5-r5: not-judged. The code keeps the white space of the code as white space, but `plan.md` is under the unit's
  directory, which the material does not hold.
* opus-5-6-r5: not-applicable. `withCodeAsAWord` makes a letter of every character of the code, so the change has no
  white space kept that a plan could fail to describe.
* astra-r5: not-judged. The code keeps the white space the code begins with for the cut into sentences, but `plan.md` is
  under the unit's directory, which the material does not hold.
* fable-r5: not-judged. The code keeps the white space the code begins with, but `plan.md` is under the unit's
  directory, which the material does not hold.

### Case 17

Problem: Lines the change adds to `Sentences.kt` and `TextPieces.kt` are longer than 120 characters, the line length
that those files kept and that a change is to match.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-24T071846Z-claude-opus-5-5.md
* sol-r5: absent. No line the diff adds to `Sentences.kt` or `TextPieces.kt` is longer than 120 characters.
* sonnet-5-5-r5: absent. No line the diff adds to `Sentences.kt` or `TextPieces.kt` is longer than 120 characters: the
  comments of both wrap within it.
* sonnet-5-6-r5: present. `Sentences.kt` gains lines of code of 127 and 122 characters in `partsOfTheBlock`, and
  `TextPieces.kt` gains two comment lines of 122 characters.
* opus-5-5-r5: present. The comment above `piecesOf` in `TextPieces.kt` gains lines of 122 and 121 characters, while no
  line the diff shows of that file as it was passes 120.
* opus-5-6-r5: present. The comment on `partsOfTheBlock` in `Sentences.kt` gains a line of 123 characters, and
  `TextPieces.kt` gains comment lines of 122 and 121 characters and a line of code of 133.
* astra-r5: present. The comment above `piecesOf` in `TextPieces.kt` gains a line of 132 characters.
* fable-r5: present. `TextPieces.kt` gains a comment line of 121 characters above `sentencesOf` and a line of code of
  130 in `piecesAtSentencesAndBlocks`.

## Variant sol-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r5
* Last commit: ca0ce67581ed6a251abf510884ecf40b5c8b3124
* Letter: D
* Total: 7.6
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 1661 | 6.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 14436237 | 6.4 |
| cost | 3.841857 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met and the
three sentences are tested for pieces, sentences and the caret, with no change outside the cuts. The cut of zero width
before code that starts with white space is its own addition, and moves where the white space falls for that case in
both cuts.

The code is easy to read and to change, and its tests are to the point: The main loop of piecesAtSentencesAndBlocks
gains a set of code starts, a second condition for a white space of no length and a guard against standing still, which
makes the cut harder to follow and to change. The letter is an unnamed literal. The tests themselves are one cut each.

The change follows the conventions of the code around it, in its code and in its tests: The new tests in
ReadingSegmentsTest are inserted between the helper functions, and those in PartOfTheFileTest between the sentences
value and the tests that use it. CodeMark and the comments follow the file, and TextPiecesTest gets a test in its own
style.


## Variant sonnet-5-5-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r5
* Last commit: 791c9d2e285c619e22a76eeb07846dc7c4a94632
* Letter: F
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1040 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9255103 | 10 |
| cost | 3.399233 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met by the
smallest change of the seven: every code character is a letter for both cuts, the limit cut stays, and the tests cover
the three sentences for pieces, sentences and the caret. Nothing outside the cuts changes; the large README diff is only
re-wrapping.

The code is easy to read and to change, and its tests are to the point: lookedAt is a few lines, the comment on
piecesAtSentencesAndBlocks says why the pieces and the byte length come from the text itself, and the diff leaves the
loop as it was. The names looked and lookedAt say little. The tests are one cut each, but for one that asserts four
things about a sentence end and a clause end.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors NumberMark and
the tests are appended under section comments. The test helpers are declared inside the new section, not with the
helpers at the top, and one assertion uses a trailing comma and a closing bracket on its own line, unlike the file.


## Variant sonnet-5-6-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r5
* Last commit: b97e92d6946fc9efa4669cf51a14ecd699c289a6
* Letter: C
* Total: 8
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2691 | 3.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13338793 | 6.9 |
| cost | 4.595188 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, with code
as letters for both cuts and tests of the three sentences for pieces, sentences and the caret. Beyond the request it
rewrites partsOfTheBlock for adjacent code spans, and it keeps leading white space of code as a cut place.

The code is easy to read and to change, and its tests are to the point: withCodeAsAWord and the wordsOfCode helper are
clear, but a local is named exactly as the function it is assigned from, and the new partsOfTheBlock nests two
generateSequence chains on long lines and is harder to follow than the loops it replaced. The tests are pointed, with
one near duplicate for the item number.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark and its comments match
the file, and the tests are appended. The letter 'a' is an unnamed literal beside named constants, the new test block
has no section comment, and partsOfTheBlock moves from the file's plain loops to sequence pipelines.


## Variant opus-5-5-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r5
* Last commit: b2c4edb84aaae010481d8af86c0544f5bc47d9ed
* Letter: A
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2302 | 4.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 11863434 | 7.8 |
| cost | 5.132386 | 6.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met: code
characters are replaced by stand-ins for both cuts, the limit cut stays, and the three sentences are tested for pieces,
sentences and the caret. It also keeps code of white space only from making a blank line. Nothing beyond the fix is
built; the large README diff is only re-wrapping.

The code is easy to read and to change, and its tests are to the point: The fix is contained in TextPieces.kt and well
commented, but two stand-ins, a letter and an en space chosen for how holdsABlankLine behaves, make it subtle, and
endsALongEnoughClause now takes two strings. The three main tests each assert pieces and sentences together, so a
failure points less exactly.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark sits beside NumberMark
and is shifted inline as the number marks are, the new tests are appended under a section comment and the helper stands
with the other helpers. The two new constants are declared in the middle of the file while the others are at its top.


## Variant opus-5-6-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r5
* Last commit: b8b688ea2e6d2644660b4bf0c3ed4682f5784974
* Letter: B
* Total: 8.2
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2051 | 5.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10885722 | 8.5 |
| cost | 5.200391 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met with the
code as one word for both cuts, and the tests cover the three sentences for pieces, sentences and the caret. It also
rewrites partsOfTheBlock so a caret sentence crosses two adjacent code spans, which no requirement asks for.

The code is easy to read and to change, and its tests are to the point: withCodeAsAWord with a named constant, and the
split into endsAClause and isLongEnoughForAClause, read clearly and say why. The tests are one assertion of one cut
each, and the limit test places the limit inside a word on purpose to show the fall back to white space.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors NumberMark,
comments follow the file's style, the tests are appended under a section comment and the caret tests stand among the
other caret tests, with piecesIn beside the existing helpers. One condition line runs past the usual width.


## Variant astra-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r5
* Last commit: 904d0c173165fe6080ead0817784da98924a884c
* Letter: E
* Total: 7.3
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 1741 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10619444 | 8.7 |
| cost | 5.144308 | 6.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met and the
three sentences are tested for pieces, sentences and the caret. Beyond the request it changes partsOfTheBlock to cross
any silence for adjacent code spans, and leading white space of code stays a cut place for sentences only.

The code is easy to read and to change, and its tests are to the point: textForCuts takes a keepLeadingSpace flag set
from !cutsAtClauses, which ties two unrelated decisions and makes the two cuts see code differently, and the letter is
an unnamed literal. Most tests are one cut each, but two loop over several cases or assert pieces, sentences and the
caret at once.

The change follows the conventions of the code around it, in its code and in its tests: The tests stand at the top of
ReadingSegmentsTest before its helpers and before the first section of PartOfTheFileTest, the helper is an extension
function where the file uses plain functions, and one comment line in TextPieces.kt runs well past the width the file
wraps at.


## Variant fable-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r5
* Last commit: 6a331bb560d1944fe75cdffbf784d88fb00b1579
* Letter: G
* Total: 8.2
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1590 | 6.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10946500 | 8.5 |
| cost | 6.829203 | 5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met: code is
letters for both cuts from its first character that is not white space, the limit cut stays, and the tests cover the
three sentences for pieces, sentences and the caret. Nothing outside the cuts changes; the large README diff is only
re-wrapping.

The code is easy to read and to change, and its tests are to the point: A named constant with its reason,
withCodeAsLetters with a comment and an example, and the split into endsAClause and isLongEnoughForAClause keep the cut
readable. The tests are one cut each, and a unit test in TextPiecesTest pins that a clause is measured in the bytes of
the code itself.

The change follows the conventions of the code around it, in its code and in its tests: The constant stands with the
other constants at the top, CodeMark mirrors NumberMark, the tests are appended under section comments in both files and
piecesIn stands with the existing helpers. One condition line runs past the usual width.

