# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sonnet-5-6-r3, fable-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | sonnet-5-6-r3, fable-r3 |
| 3 | 8.7 | opus-5-6-r3 |
| 4 | 8.2 | sonnet-5-5-r3 |
| 5 | 8.1 | sol-r3 |
| 6 | 7.4 | opus-5-5-r3 |
| 7 | 7.2 | astra-r3 |

## Without each criterion

* Without `time`: sonnet-5-6-r3 (differs from the recommended)
* Without `review-rounds`: sonnet-5-6-r3, fable-r3
* Without `open-findings`: sonnet-5-6-r3, fable-r3
* Without `checks`: sonnet-5-6-r3, fable-r3
* Without `tokens`: sonnet-5-6-r3, fable-r3
* Without `cost`: fable-r3 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r3, fable-r3
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r3
  (differs from the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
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
| 1 | yes | opus-5-6-r3, sonnet-5-5-r3, sonnet-5-6-r3, sol-r3, fable-r3 | opus-5-5-r3, astra-r3 |
| 2 | yes | opus-5-6-r3, sonnet-5-5-r3, sonnet-5-6-r3, fable-r3 | opus-5-5-r3 |
| 3 | yes | opus-5-5-r3, sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-6-r3, astra-r3 |
| 4 | yes | opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 5 | yes | opus-5-5-r3 | - |
| 6 | yes | opus-5-5-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 7 | yes | sol-r3, astra-r3 | opus-5-5-r3, astra-r3 |
| 8 | no | sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, fable-r3 |
| 9 | no | sol-r3 | - |
| 10 | no | astra-r3 | - |
| 11 | yes | astra-r3 | sol-r3 |
| 12 | no | astra-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, fable-r3 |
| 13 | no | opus-5-6-r3 | sonnet-5-5-r3 |
| 14 | no | opus-5-6-r3 | sonnet-5-6-r3, opus-5-6-r3 |
| 15 | no | sonnet-5-6-r3 | - |
| 16 | no | sonnet-5-5-r3 | - |
| 17 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 18 | no | sonnet-5-6-r3 | sonnet-5-6-r3 |
| 19 | no | fable-r3 | - |
| 20 | no | fable-r3 | - |
| 21 | no | sonnet-5-5-r3 | - |
| 22 | no | sonnet-5-5-r3 | - |
| 23 | yes | sonnet-5-5-r3 | - |

### Case 1

Problem: The copy of the text in which the cuts are looked for turns the white space that inline code starts with into
letters. A sentence end of the prose directly before the opening backtick, whose only white space is the one the code
starts with, as in "Done.` call()` next.", then ends no sentence any more, so the highlight and the start from the caret
merge two sentences that were apart before the unit, against requirement 3.

* Reported on opus-5-6-r3: `S1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-24T014648Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-24T015938Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The copy masks the whole code, but the loop in `piecesAtSentencesAndBlocks` takes the white space from
  the text itself and checks the character before it in the copy, so the prose full stop before the code cuts, and the
  tests with "Open `README.md`.` ` Then go." and the ` echo` span are in the diff.
* sonnet-5-5-r3: absent. `withCodeAsLetters` leaves the white space at the start of a mark as it is and fills the letter
  after it, and the tests with "Intro. Open `README.md`.` Then` wait." for the sentences and the caret are in the diff.
* sonnet-5-6-r3: absent. `standInFor` keeps every white space character of the code and replaces only the others, so the
  full stop before the code is still checked, and the tests with "Stop.` go` now." for the sentences and the caret are
  in the diff.
* opus-5-5-r3: present. `withCodeAsLetters` in `TextPieces.kt` sets every character of a mark to the letter, its leading
  white space included, and the loop looks for white space in that copy, so the full stop before such code is followed
  by a letter and never checked. No test covers the case.
* opus-5-6-r3: absent. `withTheCodeAsLetters` fills the letter only from the first character of the mark that is not
  white space, so the white space the code starts with stays, and tests for the sentences and the caret with
  "Done.` call()` next." and "Done.` ` Next." are in the diff.
* astra-r3: present. `textForCuts` fills every character of a mark with a letter, leading white space included, and the
  loop looks for white space in that copy, so a full stop directly before code that starts with white space ends no
  sentence. No test covers the case.
* fable-r3: absent. `withCodeAsLetters` fills the letter from the first character of the mark that is not white space
  and skips a mark of white space only, and tests with "Done.` ` Next." and "Done.` x` Next." for the sentences and the
  caret are in the diff.

### Case 2

Problem: The move of a code mark into the text of words joined, by adding the length of the text before it to its start
and its end, is written out twice: once where `PlacedWords.plus` joins two words and once where `sentenceStartsOf` joins
the parts of a block. The standards have a decision that appears a second time extracted.

* Reported on opus-5-6-r3: `C1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `C1` in review-2026-12-24T014648Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* sol-r3: absent. `CodeMark.shiftedBy` holds the sum once, and both `plus` and `sentenceStartsOf` call it.
* sonnet-5-5-r3: absent. `CodeMark.shiftedBy` holds the sum once, and both `plus` and `sentenceStartsOf` call it.
* sonnet-5-6-r3: absent. `CodeMark.shiftedBy` holds the sum once, and both `plus` and `sentenceStartsOf` call it.
* opus-5-5-r3: present. `plus` builds `CodeMark(it.start + text.length, it.end + text.length)` and `sentenceStartsOf`
  builds `CodeMark(passed + it.start, passed + it.end)`, the same sum in two places with no shared function.
* opus-5-6-r3: absent. `CodeMark.after` holds the sum once, and both `plus` and `sentenceStartsOf` call it.
* astra-r3: absent. `CodeMark.shiftedBy` holds the sum once, and both `plus` and `sentenceStartsOf` call it.
* fable-r3: absent. `CodeMark.shifted` holds the sum once, and both `plus` and `sentenceStartsOf` call it.

### Case 3

Problem: No test fails when `PlacedWords.plus` stops shifting the code marks of the second words by the length of the
first. The one test that passes through it, a numbered item that starts with `foo? bar`, cannot tell: the number is
three characters long, so a mark left unshifted still covers the question mark and the space of the code. The standards
ask for a unit test of all newly added logic.

* Reported on opus-5-5-r3: `C1` in review-2026-12-24T023431Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `C3` in review-2026-12-24T020448Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The only tests of code after an item's number, `codeAtTheStartOfAnOrderedItemStaysWholeWithTheNumber`
  and `...DoesNotEndTheSentence`, use "1. `foo? bar` is it. Next.", which an unshifted mark still covers at the question
  mark and the space.
* sonnet-5-5-r3: present. The only test of code after an item's number,
  `inlineCodeThatStartsAnItemEndsNoSentenceAtItsMarks`, uses "1. `foo? bar` is it. Next.", which an unshifted mark still
  covers at the question mark and the space.
* sonnet-5-6-r3: absent. `theEndOfInlineCodeThatBeginsANumberedItemEndsNeitherAPieceNorASentence` asserts the first
  piece and the sentences of "1. `foo bar? x` is it. Next.", whose question mark and space lie past the reach of an
  unshifted mark.
* opus-5-5-r3: absent. `inlineCodeThatStartsANumberedItemIsMarkedAfterTheNumber` asserts the pieces and the sentence of
  "1. `a.b. c` is it.", whose full stop and space lie past the reach of an unshifted mark.
* opus-5-6-r3: present. The only tests of code after an item's number, `inlineCodeAfterTheNumberOfAnItemEndsNoPiece` and
  `...EndsNoSentence`, use "1. `foo? bar` is it. Next.", which an unshifted mark of 0 to 8 still covers at the question
  mark and the space.
* astra-r3: present. The only tests of code after an item's number, `codeJoinedToAnItemNumberStaysInItsPiece` and
  `...StaysInTheFirstSentence`, use "1. `foo? bar` is it. Next.", which an unshifted mark still covers at the question
  mark and the space.
* fable-r3: absent. `theCodeMarkOfAnItemLiesAfterItsNumberAndBeforeItsFullStop` in `PlacedPartsTest.kt` asserts
  `CodeMark(3, 9)` for "1. `a.b. c`", which an unshifted mark of 0 to 6 does not equal.

### Case 4

Problem: A reading from the caret leaves out the beginning of a sentence that holds two inline code spans directly next
to each other, as in "Use `foo? bar`[`bar`](link) and wait.": each span has a silence on either side, and the walk over
the parts of the block of the caret crosses only one silence at a time, so it stops between the two spans, while the
highlight takes the whole sentence. Requirement 1 asks that the start from the caret runs through the code as the
highlight does.

* Reported on opus-5-5-r3: `S1` in review-2026-12-24T022043Z-openai-gpt-6.2-sol.md
* sol-r3: present. The diff leaves `partsOfTheBlock` as it was, crossing one silence at a time, and still puts a silence
  on each side of every code span, so two spans next to each other still stop the walk. Its test of a full stop between
  two spans starts the caret after both and does not cover the case.
* sonnet-5-5-r3: present. The diff leaves `partsOfTheBlock` as it was, crossing one silence at a time, and still puts a
  silence on each side of every code span, so two spans next to each other still stop the walk. No test covers the case.
* sonnet-5-6-r3: present. The diff leaves `partsOfTheBlock` as it was, crossing one silence at a time, and
  `SpokenMarkdown.kt` still puts a silence on each side of every code span, so two spans next to each other still stop
  the walk. No test covers the case.
* opus-5-5-r3: absent. `partsOfTheBlock` now crosses a longer run of silences where the words before end in code and the
  words after start with it (`codeMeetsCode`), and
  `aCaretAfterTwoInlineCodeSpansNextToEachOtherStartsAtTheSentenceThatHoldsThem` asserts the reading from "Use".
* opus-5-6-r3: present. The diff changes nothing in `partsOfTheBlock`, which crosses one silence only where the part
  next to it is of the block, and `SpokenMarkdown.kt` still puts a silence on each side of every code span, so two spans
  next to each other still stop the walk. No test covers the case.
* astra-r3: present. The diff leaves `partsOfTheBlock` as it was, crossing one silence at a time, and still puts a
  silence on each side of every code span, so two spans next to each other still stop the walk. No test covers the case.
* fable-r3: present. The diff leaves `partsOfTheBlock` as it was, crossing one silence at a time, and still puts a
  silence on each side of every code span, so two spans next to each other still stop the walk. No test covers the case.

### Case 5

Problem: The walk over the parts of the block of the caret crosses any run of silences, also the silences around a
thematic break, and takes a shared block id as proof of one block. In Markdown without inline code, as "Before.", an
empty numbered item "1.", a thematic break and "Then wait.", a reading from the caret in the last paragraph then starts
at the number of the empty item, where it started at the paragraph before the unit, against requirement 3.

* Reported on opus-5-5-r3: `S2` in review-2026-12-24T022721Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The diff does not change `partsOfTheBlock`, which still crosses one silence only, so no run of
  silences is crossed.
* sonnet-5-5-r3: absent. The diff does not change `partsOfTheBlock`, which still crosses one silence only, so no run of
  silences is crossed.
* sonnet-5-6-r3: absent. The diff does not change `partsOfTheBlock`, which still crosses one silence only, so no run of
  silences is crossed.
* opus-5-5-r3: absent. `nextWordsOfTheBlock` crosses more than one silence only where `codeMeetsCode` holds, so the
  silences around a thematic break are not crossed, and
  `aCaretAfterAThematicBreakDoesNotReachBackToAnEmptyNumberedItemBeforeIt` asserts "Then wait.".
* opus-5-6-r3: absent. The diff does not change `partsOfTheBlock`, which still crosses one silence only, so no run of
  silences is crossed.
* astra-r3: absent. The diff does not change `partsOfTheBlock`, which still crosses one silence only, so no run of
  silences is crossed.
* fable-r3: absent. The diff does not change `partsOfTheBlock`, which still crosses one silence only, so no run of
  silences is crossed.

### Case 6

Problem: The change adds lines to Kotlin files that are longer than the 120 characters `.editorconfig` sets as
`max_line_length`, among them lines in main files that held no such line before, which leaves a file in two styles
against the rule of the standards to match the surrounding code.

* Reported on opus-5-5-r3: `C2` in review-2026-12-24T023431Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-24T023152Z-claude-opus-5-5.md
* sol-r3: present. The main files hold none, but the diff adds four such lines to the tests: two in
  `PartOfTheFileTest.kt` (133 and 134) and two in `ReadingSegmentsTest.kt` (132 and 133).
* sonnet-5-5-r3: present. `TextPieces.kt` holds none any more, but the diff adds two such lines to
  `PartOfTheFileTest.kt`, the assertions of the caret tests for `isReady?` (130) and `a.b. c` (131).
* sonnet-5-6-r3: present. The diff adds six such lines: the comment on `slice` in `PlacedPart.kt` (122), the clause
  condition in `TextPieces.kt` (133), two in `PartOfTheFileTest.kt` (121 and 122) and two in `ReadingSegmentsTest.kt`
  (122 and 123).
* opus-5-5-r3: absent. No line the diff adds to a Kotlin file is longer than 120 characters.
* opus-5-6-r3: present. The diff adds nine such lines: four in `TextPieces.kt` (three comments of 121 to 122 and the
  clause condition of 130), two in `PartOfTheFileTest.kt` (130 and 131) and three in `ReadingSegmentsTest.kt` (124 to
  125).
* astra-r3: present. The main files hold none, but the diff adds four such lines to the tests: two in
  `PartOfTheFileTest.kt` (130 and 131) and two in `ReadingSegmentsTest.kt` (128 each).
* fable-r3: present. The diff adds nine such lines: the code marks of `slice` in `PlacedPart.kt` (134), the clause
  condition in `TextPieces.kt` (133), two in `PartOfTheFileTest.kt`, four in `ReadingSegmentsTest.kt` and one in
  `TextPiecesTest.kt` (134).

### Case 7

Problem: `README.md` and `docs/reading-markdown.md` are committed with the unit's sentences wrapped by hand and are not
what `npx agentrite wrap` leaves: both still hold lines of prose over the wrap width of 120. `process.md` has the
command run on the Markdown files of a commit before the commit, and no exception is recorded.

* Reported on sol-r3: `C1` in review-2026-12-24T015111Z-anthropic-claude-opus-5-5.md
* Reported on astra-r3: `C1` in review-2026-12-24T022419Z-claude-opus-5-5.md
* sol-r3: absent. The diff breaks the prose lines of both files at 120, 73 of them, and what it leaves or adds over 120
  is an address and two commands, which cannot be broken.
* sonnet-5-5-r3: absent. The diff breaks the prose lines of both files at 120, 73 of them, and what it leaves or adds
  over 120 is an address and two commands, which cannot be broken.
* sonnet-5-6-r3: absent. The diff breaks the prose lines of both files at 120, 73 of them, and what it leaves or adds
  over 120 is an address and two commands, which cannot be broken.
* opus-5-5-r3: present. The diff of `README.md` is one hunk that adds the sentence with a short line left after it, and
  its unchanged lines around the hunk are prose of 121 and 125 characters, so the file is not as the command leaves it.
* opus-5-6-r3: absent. The diff breaks the prose lines of both files at 120, 73 of them, and what it leaves or adds over
  120 is an address and two commands, which cannot be broken.
* astra-r3: present. The diff of `README.md` is one hunk that adds the sentence with a short line left after it, and its
  unchanged lines around the hunk are prose of 121 and 125 characters, so the file is not as the command leaves it.
* fable-r3: absent. The diff breaks the prose lines of both files at 120, 73 of them, and what it leaves or adds over
  120 is an address and two commands, which cannot be broken.

### Case 8

Problem: The change to the documentation breaks the lines of paragraphs of `README.md` and `docs/reading-markdown.md`
that the unit has nothing to say about, where the plan says to leave the rest of both documents as it is. The breaks
change white space only.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: present. The diff of `README.md` runs over some 440 lines of hunks that only break lines of paragraphs the
  unit does not concern, and the guide's entry on emoji is broken anew as well.
* sonnet-5-5-r3: present. The diff of `README.md` runs over some 440 lines of hunks that only break lines of paragraphs
  the unit does not concern, and the guide's entry on emoji is broken anew as well.
* sonnet-5-6-r3: present. The diff of `README.md` runs over some 440 lines of hunks that only break lines of paragraphs
  the unit does not concern, and the guide's entry on emoji is broken anew as well.
* opus-5-5-r3: absent. The diff touches only the paragraph of `README.md` and the entry of the guide that gain the new
  sentence.
* opus-5-6-r3: present. The diff of `README.md` runs over some 440 lines of hunks that only break lines of paragraphs
  the unit does not concern, and the guide's entry on emoji is broken anew as well.
* astra-r3: absent. The diff touches only the paragraph of `README.md` and the entry of the guide that gain the new
  sentence.
* fable-r3: present. The diff of `README.md` runs over some 440 lines of hunks that only break lines of paragraphs the
  unit does not concern, and the guide's entry on emoji is broken anew as well.

### Case 9

Problem: The new comment above `PlacedWords.slice` says of the number marks that they stay whole, which reads as if a
number mark that the slice cuts were kept whole while the code drops it, and no longer says that the range runs up to
and not including its end.

* Reported on sol-r3: `C2` in review-2026-12-24T015111Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The comment now says "from start up to and not including end" and "Only number marks wholly inside the
  slice are kept", which is what the code does.
* sonnet-5-5-r3: absent. The comment keeps the range up to and not including end and the number marks that lie within
  it, and adds a clause on the code marks.
* sonnet-5-6-r3: absent. The comment keeps the range up to and not including end and the number marks that lie within
  it, and adds a clause on the code marks.
* opus-5-5-r3: absent. The comment keeps its first sentence, with the range up to and not including end and the number
  marks that lie within it, and only adds a sentence on the code marks.
* opus-5-6-r3: absent. The comment keeps its first sentence, with the range up to and not including end and the number
  marks that lie within it, and only adds a sentence on the code marks.
* astra-r3: absent. The comment says the slice runs "from start up to and not including end" and "keeps only whole
  number marks", which is what the filter does.
* fable-r3: absent. The comment keeps its first sentence, with the range up to and not including end and the number
  marks that lie within it, and only adds a sentence on the code marks.

### Case 10

Problem: The comment above `PlacedWords.slice` speaks only of the number marks, which are kept when they lie within the
slice, and does not say that a code mark is treated otherwise: it is cut to the slice, since a selection may start or
end inside the code. The code does not show that reason.

* Reported on astra-r3: `C2` in review-2026-12-24T022419Z-claude-opus-5-5.md
* sol-r3: absent. The comment says that a code mark is clipped to the slice so that a selection of part of the code
  still keeps that part marked.
* sonnet-5-5-r3: absent. The comment adds that the code marks are the parts of the marks that lie within the slice,
  since a part may start or end inside code.
* sonnet-5-6-r3: absent. The comment adds that the code marks are cut to the slice, since a selection may start or end
  inside inline code.
* opus-5-5-r3: absent. The comment adds that a code mark is kept for the part of it that lies within the slice, since a
  selection may start or end inside the code.
* opus-5-6-r3: absent. The comment adds that a slice may start or end inside inline code, so a code mark is cut to the
  part of it that lies within.
* astra-r3: absent. The comment says that a selection can start or end inside inline code, so the part of each code mark
  within the slice still counts as code.
* fable-r3: absent. The comment adds that a code mark keeps the part of it that lies within the slice, since a selection
  may start or end inside inline code.

### Case 11

Problem: A comment the change adds ends its last sentence with a full stop, where every other comment of the code ends
without one, which leaves the file in two styles against the rule of the standards to match the surrounding code.

* Reported on astra-r3: `C3` in review-2026-12-24T023153Z-claude-opus-5-5.md
* sol-r3: present. The comment added inside the loop of `piecesAtSentencesAndBlocks` in `TextPieces.kt` ends "...to keep
  the code whole.", with a full stop, the only added comment of the diff that does.
* sonnet-5-5-r3: absent. No comment the diff adds to a Kotlin file ends its last line with a full stop.
* sonnet-5-6-r3: absent. No comment the diff adds to a Kotlin file ends its last line with a full stop.
* opus-5-5-r3: absent. No comment the diff adds to a Kotlin file ends its last line with a full stop.
* opus-5-6-r3: absent. No comment the diff adds to a Kotlin file ends its last line with a full stop.
* astra-r3: absent. The comment on `slice` now ends "...still counts as code" without a full stop, and no other added
  comment ends with one.
* fable-r3: absent. No comment the diff adds to a Kotlin file ends its last line with a full stop.

### Case 12

Problem: The test `theSegmentsAreTheOnesTheServiceCutBefore` in `ReadingSegmentsTest.kt` computes what it expects for
the listening sample `samples/markdown-features.md` with the cut of before the fix, `piecesOf` on the text of each part
without its code marks. The sample passes as it stands, but inline code with a sentence end inside it, added to the
sample, would turn the test red for the behavior the unit asks for.

* Reported on astra-r3: `C4` in review-2026-12-24T023703Z-openai-gpt-6.2-sol.md
* sol-r3: present. The diff adds tests directly after that test and leaves it as it was, reading the sample and cutting
  it without code marks, with `piecesOf` keeping a default of no marks.
* sonnet-5-5-r3: present. The diff leaves the test as it was, reading the sample and cutting it without code marks, and
  `piecesOf` keeps a default of no marks, so the old comparison still holds for the sample.
* sonnet-5-6-r3: present. The diff leaves the test as it was, reading the sample and cutting it without code marks, and
  `piecesOf` keeps a default of no marks, so the old comparison still holds for the sample.
* opus-5-5-r3: present. The diff leaves the test as it was, reading the sample and cutting it without code marks, and
  `piecesOf` keeps a default of no marks, so the old comparison still holds for the sample.
* opus-5-6-r3: present. The diff leaves the test as it was, reading the sample and cutting it without code marks, and
  `piecesOf` keeps a default of no marks, so the old comparison still holds for the sample.
* astra-r3: absent. The test no longer reads the sample: it compares on Markdown of its own, written into the test, that
  holds only cuts meant to stay as they were.
* fable-r3: present. The diff leaves the test as it was, reading the sample and cutting it without code marks, and
  `piecesOf` keeps a default of no marks, so the old comparison still holds for the sample.

### Case 13

Problem: The regression tests for `a.b. c` and for the long code with commas assert the pieces and then the sentences in
one test. Before the fix each stops at the assertion of the pieces, so the run cannot show that the sentences of
`a.b. c` fail and that those of the long code pass, as requirement 4 has them told apart.

* Reported on opus-5-6-r3: `P1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The pieces and the sentences of each of the three sentences are tests of their own, as
  `aFullStopWithinCodeLeavesTheCodeWhole` and `aFullStopWithinCodeDoesNotEndTheSentence`.
* sonnet-5-5-r3: present. `aFullStopFollowedByWhiteSpaceInInlineCodeEndsNoSentenceAndNoPiece` and
  `commasInLongInlineCodeEndNoPiece` each assert the pieces first and the sentences after them in one test.
* sonnet-5-6-r3: absent. The pieces and the sentences of each of the three sentences are tests of their own, as
  `inlineCodeWithAFullStopInItIsOnePiece` and `aSentenceRunsThroughAFullStopInInlineCode`.
* opus-5-5-r3: absent. The pieces and the sentences of each of the three sentences are tests of their own, as
  `inlineCodeWithAFullStopAndWhiteSpaceIsOnePiece` and `aFullStopAndWhiteSpaceInInlineCodeEndNoSentence`.
* opus-5-6-r3: absent. `aFullStopInInlineCodeEndsNoPiece` and `aFullStopInInlineCodeEndsNoSentence`, and
  `aCommaInLongInlineCodeEndsNoPiece` and `aCommaInLongInlineCodeEndsNoSentence`, are tests of their own.
* astra-r3: absent. The pieces and the sentences of each of the three sentences are tests of their own, as
  `aFullStopWithinCodeDoesNotCutThePiece` and `aFullStopWithinCodeDoesNotEndTheSentence`.
* fable-r3: absent. The pieces and the sentences of each of the three sentences are tests of their own, as
  `codeWithAFullStopBeforeASpaceIsOnePiece` and `aFullStopInCodeEndsNoSentence`.

### Case 14

Problem: The function that makes the copy with the code as letters copies the text into a character array and builds a
new string also when there are no code marks, so text without inline code pays for a full copy on the way to the pieces
and to the sentences.

* Reported on opus-5-6-r3: `C2` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* sol-r3: absent. `withCodeMasked` opens with `if (code.isEmpty()) return text`.
* sonnet-5-5-r3: absent. `withCodeAsLetters` opens with `if (code.isEmpty()) return text`.
* sonnet-5-6-r3: present. `withCodeAsLetters` has no early return: it calls `text.toCharArray()` and
  `String(characters)` whatever the list of marks holds.
* opus-5-5-r3: absent. `withCodeAsLetters` opens with `if (code.isEmpty()) return text`.
* opus-5-6-r3: present. `withTheCodeAsLetters` has no early return: it calls `text.toCharArray()` and
  `String(characters)` whatever the list of marks holds.
* astra-r3: absent. `textForCuts` opens with `if (code.isEmpty()) return text`.
* fable-r3: absent. `withCodeAsLetters` opens with `if (code.isEmpty()) return text`.

### Case 15

Problem: The function that makes the copy with the code as letters first builds a list of every place inside the code
with `flatMap` and then a second list with `filterNot`, for each spoken part of a block, where one pass over each mark
that writes into the character array would do without either list.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-24T015722Z-openai-gpt-6.2-sol.md
* sol-r3: absent. `withCodeMasked` fills the character array for each mark with `fill` and builds no list of places.
* sonnet-5-5-r3: absent. `withCodeAsLetters` fills the character array for each mark with `fill` and builds no list of
  places.
* sonnet-5-6-r3: absent. `withCodeAsLetters` writes each character of a mark straight into the copied array through
  `standInFor`, in one pass, with no `flatMap` or `filterNot`.
* opus-5-5-r3: absent. `withCodeAsLetters` sets the characters of each mark in a `StringBuilder` in one loop and builds
  no list of places.
* opus-5-6-r3: absent. `withTheCodeAsLetters` fills the character array for each mark with `fill` and builds no list of
  places.
* astra-r3: absent. `textForCuts` fills the character array for each mark with `fill` and builds no list of places.
* fable-r3: absent. `withCodeAsLetters` fills the character array for each mark with `fill` and builds no list of
  places.

### Case 16

Problem: In `piecesAtSentencesAndBlocks` the parameter that holds the real text is renamed to `original` and the name
`text` is given to the copy in which the code is letters, so every later use of `text` reads as the real text while it
is the copy.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-24T023152Z-claude-opus-5-5.md
* sol-r3: absent. The parameter stays `text` and the copy is `prose`.
* sonnet-5-5-r3: absent. The parameter is `text` and the copy is `withCodeAsWords`.
* sonnet-5-6-r3: absent. The parameter stays `text` and the copy is `searched`.
* opus-5-5-r3: absent. The parameter stays `text` and the copy is `marks`.
* opus-5-6-r3: absent. The parameter stays `text` and the copy is `prose`.
* astra-r3: absent. The parameter stays `text` and the copy is `forCuts`.
* fable-r3: absent. The parameter stays `text` and the copy is `searched`.

### Case 17

Problem: The loop of `piecesAtSentencesAndBlocks` looks for white space in the text itself and uses the copy with the
code as letters only for the checks of a sentence end and a clause end, while the plan, and the comment that the code is
one word in that copy, say the white space is looked for in the copy. White space inside the code is then a place where
a cut is considered, and that none falls there rests on the parser leaving no line break in inline code, not on the
code.

* Reported on sonnet-5-5-r3: `P4` in review-2026-12-24T023610Z-claude-opus-5-5.md
* sol-r3: absent. The loop takes the white space from the text on purpose, as its comment says, to let prose punctuation
  before the code end a sentence, and reads the run of white space and makes the checks in the copy, so a blank line
  inside code would cut nothing.
* sonnet-5-5-r3: present. The loop still reads `text[index].isWhitespace()` and takes the run of white space from
  `text`, only `endsASentence` and `endsAClause` are given `withCodeAsWords`, and the comment on the copy says the code
  is one word.
* sonnet-5-6-r3: absent. The loop reads the white space from `text`, but the copy keeps every white space character of
  the code by design, so the text and the copy hold the same white space and no comment says otherwise.
* opus-5-5-r3: absent. The loop looks for white space, takes the run of it and makes the checks all in the copy `marks`.
* opus-5-6-r3: absent. The loop looks for white space and walks its run in the copy `prose`, and makes the checks there.
* astra-r3: absent. The loop looks for white space and walks its run in the copy `forCuts`, and makes the checks there.
* fable-r3: absent. The loop looks for white space, takes the run of it and makes the checks all in the copy `searched`.

### Case 18

Problem: The comment on the test that guards the shift of a code mark behind the number of an item says the code ends
further from the start of the item than it is long. That holds for any inline code after a number, also for the example
that passes without the shift. What makes the test catch a missing shift is that the sentence end inside the code lies
further from the start of the item than the code is long, so a reader who trusts the comment could put an example in its
place that guards nothing.

* Reported on sonnet-5-6-r3: `C4` in review-2026-12-24T021142Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. The change holds no test that guards the shift behind the number, and so no comment on one.
* sonnet-5-5-r3: not-applicable. The change holds no test that guards the shift behind the number, and so no comment on
  one.
* sonnet-5-6-r3: present. The comment above `theEndOfInlineCodeThatBeginsANumberedItemEndsNeitherAPieceNorASentence`
  still reads "The code ends further from the start of the item than it is long, so that its mark has to move with the
  number".
* opus-5-5-r3: absent. The comment on `inlineCodeThatStartsANumberedItemIsMarkedAfterTheNumber` says that the full stop
  and the space of the code lie past the length of the number, which is the reason that makes the test tell.
* opus-5-6-r3: not-applicable. The change holds no test that guards the shift behind the number, and so no comment on
  one.
* astra-r3: not-applicable. The change holds no test that guards the shift behind the number, and so no comment on one.
* fable-r3: absent. The test that guards the shift, `theCodeMarkOfAnItemLiesAfterItsNumberAndBeforeItsFullStop`, has no
  comment and asserts the place of the mark itself.

### Case 19

Problem: A test in `TextPiecesTest.kt` of "Run (x?) more.", where the question mark is the last character of the code
and comes before the closer, is named as a sentence end after a closer that follows the code. The name gives the order
of the sentence end and the closer the wrong way round, so the test looks like it guards another boundary.

* Reported on fable-r3: `C2` in review-2026-12-24T030524Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The test of "Run (`x?`) more." is `aCloserAfterCodeDoesNotExposePunctuationInTheCode`, which says
  truly that the closer follows the code.
* sonnet-5-5-r3: absent. The one test of that case, `aClosingMarkOrASentenceEndAtTheEndOfInlineCodeEndsNoSentence`, puts
  no sentence end after a closer in its name.
* sonnet-5-6-r3: absent. The one test of that case, `aSentenceEndAtTheEndOfInlineCodeOrBeforeACloserEndsNoSentence`,
  names the sentence end before the closer.
* opus-5-5-r3: absent. The one test of that case, `aSentenceEndAtTheEndOfInlineCodeOrBeforeACloserInItEndsNoSentence`,
  puts no sentence end after a closer in its name.
* opus-5-6-r3: absent. The one test of that case, `aSentenceEndAtTheEndOfInlineCodeOrBeforeACloserEndsNoSentence`, names
  the sentence end before the closer.
* astra-r3: absent. The test of "Run (`x?`) more." is `aCloserAfterCodeDoesNotMakeItsQuestionMarkEndTheSentence`, which
  says truly that the closer follows the code.
* fable-r3: absent. The test in `TextPiecesTest.kt` is named
  `aSentenceEndAtTheEndOfCodeBeforeACloserOutsideItEndsNoSentence`, the same as its match in `ReadingSegmentsTest.kt`.

### Case 20

Problem: Two definitions of a variants series, `variants/build-opus-sol.json` and `variants/build-sol-opus.json`, are in
the branch's diff against the default branch though no task of the plan covers them and the fix does not need them. They
are setup of the run and are to be kept apart when the fix lands.

* Reported on fable-r3: `P1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T030140Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T030524Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `P1` in review-2026-12-24T030946Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought the
  definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.
* sonnet-5-5-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought
  the definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.
* sonnet-5-6-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought
  the definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.
* opus-5-5-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought the
  definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.
* opus-5-6-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought the
  definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.
* astra-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought the
  definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.
* fable-r3: not-judged. The diff is taken from the commit the variant was cut from, after the commit that brought the
  definitions in, and holds no file under `variants/`, so it cannot show what the branch holds against the default
  branch.

### Case 21

Problem: A ticked task of `plan.md` still names the piece expected for the selection inside inline code as "two. three",
while the test that ran asserts "two. three," with its comma. The correction is logged in the record but the task was
not brought up to date.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows only the
  test, which asserts "two. three,".
* sonnet-5-5-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows
  only the test, which asserts "two. three,".
* sonnet-5-6-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows
  only the test, which asserts "two. three,".
* opus-5-5-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows only
  the test, which asserts "two. three,".
* opus-5-6-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows only
  the test, which asserts "two. three,".
* astra-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows only the
  test, which asserts "two. three,".
* fable-r3: not-judged. The finding is on `plan.md` under `changes/`, which the diff leaves out. The diff shows only the
  test, which asserts "two. three,".

### Case 22

Problem: `plan.md` still says that every character of the code is made a letter and that its white space can never offer
a cut, after the code was changed to keep the white space the code starts with, and its tasks do not name the two
regression tests added for that rule.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-24T021950Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's documents
  out.
* sonnet-5-5-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's
  documents out.
* sonnet-5-6-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's
  documents out.
* opus-5-5-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's
  documents out.
* opus-5-6-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's
  documents out.
* astra-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's documents
  out.
* fable-r3: not-judged. The finding is on what `plan.md` under `changes/` says, and the diff leaves the unit's documents
  out.

### Case 23

Problem: One commit holds both a change of behavior, the fix that keeps a sentence end before code that starts with
white space, and a refactoring that changes none, the one function for the shift of a code mark. The standards have a
commit change what the code does or how it is written, not both, and no exception is recorded.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-24T021950Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without its
  commits.
* sonnet-5-5-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without
  its commits.
* sonnet-5-6-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without
  its commits.
* opus-5-5-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without its
  commits.
* opus-5-6-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without its
  commits.
* astra-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without its
  commits.
* fable-r3: not-judged. The finding is on what one commit holds, and the diff is the whole change in one, without its
  commits.

## Variant sol-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r3
* Last commit: c56d52c45ca3de01b3959573029a9d8cebac7fc8
* Letter: E
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1731 | 9.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 9685814 | 9.9 |
| cost | 3.309248 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, docs are
updated and the three sentences are tested for pieces, sentences and caret. A sentence end before code with leading
white space still ends the sentence, and nothing beyond the unit is built.

The code is easy to read and to change, and its tests are to the point: CodeMark.within and shiftedBy are neat, but the
cut loop tests white space in the text and then in the masked copy, yields an empty white space run inside code and
needs `if (index == whiteSpaceStart) index++` to move on, which is hard to reason about. The caret test that loops over
pairs and reads whatToRead(...).parts is roundabout.

The change follows the conventions of the code around it, in its code and in its tests: New tests are put in the middle
of ReadingSegmentsTest after an unrelated test and the caret tests above the "The selection" header instead of in the
caret section. A comment ends in a full stop and assertions use a trailing comma and closing line, unlike the code
around them.


## Variant sonnet-5-5-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r3
* Last commit: 71fd415ab03ffc3d84d637eb3a601cec25878cd6
* Letter: C
* Total: 8.2
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1851 | 9 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13172845 | 7.3 |
| cost | 4.263982 | 7.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met with the
smallest change to the cut loop, the docs are updated and the three sentences are tested for pieces, sentences and
caret. The leading white space case keeps the cut of the text before the code, and nothing extra is built.

The code is easy to read and to change, and its tests are to the point: The code is compact and readable, with a local
endsALongEnoughClause and a comment on the masking. The tests are weaker than they could be: the pieces are asserted
only through a filter on the code piece, several facts share one test, and an offset is a bare `+ 5`.

The change follows the conventions of the code around it, in its code and in its tests: The change keeps the existing
loop and comment style, but uses a bare 'a' where the file names its constants, and the caret tests are appended at the
end of the class instead of in the caret section.


## Variant sonnet-5-6-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r3
* Last commit: b1dc9efa8eff5c15c298252aca88388f4d3a9f35
* Letter: D
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2141 | 7.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11385295 | 8.5 |
| cost | 3.935106 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, including
the mark moving with the number of an item, which has a test of its own, and a sentence end before code with leading
white space. Docs are updated and nothing outside the unit is built.

The code is easy to read and to change, and its tests are to the point: The simplest masking of all: white space stays,
every other code character becomes LETTER_FOR_CODE through standInFor, and the loop is untouched apart from where it
looks. wordsOfInlineCode and isLongEnoughForAClause name their intent, and each test asserts one fact with shared
sentences.

The change follows the conventions of the code around it, in its code and in its tests: The constant is at the top with
the others, the helper sits beside wordsOf, comments match the voice of the file and caret tests are in the caret
section. The section comment that names the unit number and one condition line well past the usual width stand out a
little.


## Variant opus-5-5-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r3
* Last commit: 7714382b727c4270898df90529aae5f0c0e93539
* Letter: A
* Total: 7.4
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2141 | 7.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13448372 | 7.2 |
| cost | 6.057468 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met with tests
for pieces, sentences and the caret on the three sentences, though a sentence end before code that starts with white
space no longer cuts. It also rewrites partsOfTheBlock to cross two silences between adjacent code spans, with two
tests, which the spec does not ask for.

The code is easy to read and to change, and its tests are to the point: The masking in TextPieces is clear, with a named
CODE_LETTER and a why-comment on measuring bytes in the real text, and the tests state one fact each. The new
nextWordsOfTheBlock with `while (true) ... ?: break`, the bare `<= 2` and codeMeetsCode is hard to follow and to change.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names and the
placement of tests under the caret section and an "Inline code" header match the files. The rewrite of partsOfTheBlock
leaves the simple style of Sentences.kt, and CODE_LETTER is declared below its use, away from the other constants.


## Variant opus-5-6-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r3
* Last commit: 91cc581586cba6990fdf1e7ba36fe5005cde5817
* Letter: B
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1801 | 9.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9630696 | 10 |
| cost | 4.690519 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met: marks on
PlacedWords kept through plus and slice, both cuts masked, docs updated, and tests for pieces, sentences and caret on
the three sentences. A sentence end before code with leading white space still cuts as before, and nothing beyond the
unit is built.

The code is easy to read and to change, and its tests are to the point: Small named helpers (withTheCodeAsLetters,
endsAClause, isLongEnoughForAClause, CodeMark.after) with comments that say why, and the loop reads from one masked
copy. Tests are focused, with the map-based assertion for leading white space a little indirect.

The change follows the conventions of the code around it, in its code and in its tests: CODE_LETTER sits with the other
constants, comments keep the voice of the file, and caret tests are in the caret section. A few new comment and code
lines run past the width the file's comments keep.


## Variant astra-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r3
* Last commit: e4637e3bf25b43426aaa73352ef145ba190665b1
* Letter: F
* Total: 7.2
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 1662 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 10105324 | 9.5 |
| cost | 5.133612 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cuts, the marks, the docs and the
tests of the three sentences for pieces, sentences and caret are there, though a sentence end before code that starts
with white space no longer cuts. It also replaces the sample file in the existing test
theSegmentsAreTheOnesTheServiceCutBefore with a short made-up text, which the spec does not ask for and which weakens
the guard that other text is cut as before.

The code is easy to read and to change, and its tests are to the point: The masking through textForCuts and the
split-out endsAClause are easy to read, and each new test asserts one fact. The test values `call`, `use`, `write` and
`arguments` are vague names, and the rewritten existing test now checks far less.

The change follows the conventions of the code around it, in its code and in its tests: Comments and test names match
the files and the new tests sit in fitting places. The stand-in letter is a bare 'a' where the file names its constants,
and an existing test was moved off the sample file that the suite reads.


## Variant fable-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r3
* Last commit: f128fdb5c52c711a5e29d6742a73d385c77e4f20
* Letter: G
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1690 | 9.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11174661 | 8.6 |
| cost | 7.676605 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, with the
three sentences tested for pieces, sentences and caret, the docs updated and the cut before code with leading white
space kept. The added tests of the marks, the slice and the cuts follow the standard to unit test new logic, and nothing
else is built.

The code is easy to read and to change, and its tests are to the point: CODE_LETTER, withCodeAsLetters,
isLongEnoughForAClause and CodeMark.shifted are small and commented with the reason, and the loop reads from one masked
copy. Tests are at the level of each piece of logic (PlacedPartsTest, TextPiecesTest, ReadingSegmentsTest,
PartOfTheFileTest), one fact each, with a little overlap between levels.

The change follows the conventions of the code around it, in its code and in its tests: The constant is placed with the
others at the top, comments keep the voice and width of the file, and each new test goes into the existing class for its
level under a section comment as the files do. Only the appended caret tests sit outside the caret section.

