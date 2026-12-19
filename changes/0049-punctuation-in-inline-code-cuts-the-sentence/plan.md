# Punctuation in inline code cuts the sentence

## Approach

Both cuts are in `TextPieces.kt`, and see only a text. The words do not know which of their characters are inline code
once `PartsInARow` has joined them with the number of an item. So the words carry that knowledge, as they carry the
number of an item in `NumberMark`, and hand it to the cuts:

- `PlacedPart.kt` gets `data class CodeMark(val start: Int, val end: Int)`, the characters of the words that are inline
  code, from start up to and not including end, rejecting negative or inverted bounds at construction and providing
  `shiftedBy(offset: Int)`. `PlacedWords` gets `code: List<CodeMark> = emptyList()` as its last property. `plus` shifts
  the marks of the second words by the length of the first via `shiftedBy`. `slice` keeps the part of each mark that
  lies within the slice, cut to it, and not only the marks that lie wholly within it as `numbers` does, since a
  selection may start or end inside the code
- `SpokenMarkdown.addInline` marks the whole literal of a `Code`, and nothing else. A code block and a table are
  unaffected, and the full stop that `endedAsASentence` adds stays outside the mark
- In `TextPieces.kt`, `piecesOf` and `sentencesOf` take `code: List<CodeMark> = emptyList()`, whose default keeps the
  many tests that cut plain text, and `pieceRangesOf` takes it without a default. `maskedForCuts` rejects any
  `CodeMark` extending past the text and makes a copy of the text of the same length in which each non-white-space
  character of the code is a letter and each white-space character of the code is a nonbreaking space (`\u00a0`).
  `piecesAtSentencesAndBlocks` looks for white space, sentence ends, clause ends and closers in that copy.
  Non-white-space code characters become letters so their marks end nothing and looking back past closers stops at the
  code; white-space code characters become nonbreaking spaces so a sentence end directly before code starting with white
  space still ends the sentence, while no white space inside code can form a blank line in `holdsABlankLine`
- The pieces are still cut out of the text itself, and `utf8Length` for `MINIMUM_CLAUSE_BYTES` still measures the text
  itself and not the copy, whose letters are one byte each. So `endsALongEnoughClause` takes both texts: the mark is
  looked for in the copy, and the length is measured in the text
- `piecesWithinTheLimit` does not change and gets no code, so the limit still cuts at white space inside the code
- `pendingSegmentsOf` in `ReadingSegments.kt` passes `words.code` to `pieceRangesOf`. `sentenceStartsOf` in
  `Sentences.kt` collects the marks of the block's parts, shifted by the text passed, in the loop that already does so
  for the numbers, and passes them to `sentencesOf`. The highlights and the reading from the caret both use it, so
  `PartOfTheFile.kt` does not change

`endsWithASentenceEnd`, by which a list item gets its full stop, does not change: it makes no cut, and the guide says
that an item that ends with `.`, `!` or `?` is handed over as it is. An item that ends with `isReady?` in inline code is
so read as before.

This approach was tried on the tree at `61f2ca7` and taken out again. The three sentences of the spec came out as it
asks, and the existing tests of both modules passed without a change to any of them, with the models in place.

## Files

- `core/src/main/kotlin/com/ritenoar/aloudrite/core/PlacedPart.kt`: `CodeMark`, and `code` in `PlacedWords`, its `plus`
  and its `slice`
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/SpokenMarkdown.kt`: the mark on the words of inline code
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/TextPieces.kt`: the cuts pass over the code
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/ReadingSegments.kt`: hands the marks to the cut into pieces
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/Sentences.kt`: hands the marks to the cut into sentences
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/ReadingSegmentsTest.kt`: the pieces and the sentences
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/PartOfTheFileTest.kt`: the start from the caret
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/TextPiecesTest.kt`: invalid and out-of-bounds `CodeMark` ranges
- `README.md` and `docs/reading-markdown.md`: the rule on inline code

## Tasks

The tests go through `whatToRead` and `ReadingSegments` and use nothing that is yet to be written, so that they compile
and run before the fix. "Pieces" are the texts of the `Words` in `spoken`.

- [x] In `ReadingSegmentsTest.kt`, add tests of the three sentences under "Observed behavior" that assert the pieces and
  the sentences, each in a test of its own. After the fix, the code is one piece, `isReady?`, `a.b. c` and
  `foo(a, b, ..., t)`, and the whole line is the only sentence. The sentences of `isReady?`, the pieces and the
  sentences of `a.b. c` and the pieces of the long code fail before the fix, and the other two pass (R1, R2, R4)
- [x] In `PartOfTheFileTest.kt`, add tests of the same three sentences, each after a paragraph "Intro.", with the caret
  in "wait", "then" and "file", that assert a reading from "Call", "Use" and "Write". The first two fail before the fix,
  and the third passes (R1, R4)
- [x] In `ReadingSegmentsTest.kt`, add tests of the code in other places, which fail before the fix:
    - "1. `foo? bar` is it. Next." gives the first piece "1, foo? bar" and the sentences "1. `foo? bar` is it." and
      "Next."
    - the item "- Call `a.b. c`" gives the piece "a.b. c."
    - a selection from "two" to "three" in "Say `one two. three, four` now." gives the one piece "two. three,"
    - "Run `make test.` Then go." and "Run (`x?`) more." are one sentence each, and so is "Type `say "yes." now` here.",
      with a closer inside the code
    - code of `"ab, "` 150 times and then `c` gives two pieces, the first of 400 bytes, which ends in white space

  (R1, R2)
- [x] In `ReadingSegmentsTest.kt`, add tests that pass before the fix and after it: "Open `README.md`. Then go." gives
  the pieces "Open ", "README.md", ". " and "Then go." and two sentences, and "Open `README.md`, then wait." the pieces
  "Open ", "README.md" and ", then wait." and one sentence (R3)
- [x] Run `./gradlew :core:test`, check that exactly the tests named above as failing fail, and commit the tests
  (R4)
- [x] Make the change in `PlacedPart.kt`, `SpokenMarkdown.kt`, `TextPieces.kt`, `ReadingSegments.kt` and `Sentences.kt`
  as the approach says, with the comments on the two cuts in `TextPieces.kt` saying that inline code is passed over. Run
  `./gradlew :core:test`, see every test pass with no existing test changed, and commit (R1, R2, R3)
- [x] In `README.md`, in the paragraph that begins "What a press reads depends on", after the sentence that says what a
  sentence is, add that a character inside inline code ends no sentence and no clause, so that a sentence runs through
  the code (R5)
- [x] In `docs/reading-markdown.md`, under "Inline code", add to the "Now" entry that a character inside the code ends
  no sentence and no clause, and that the code is handed over whole unless it is too long for one piece. Leave
  the rest of both documents as it is, and commit the two (R5)
- [x] From the review of `d1d9bfd` (`S1`, `C1`, `C2`): add tests in `ReadingSegmentsTest.kt` and `PartOfTheFileTest.kt`
  for a sentence end directly before inline code starting with a space, add tests in `TextPiecesTest.kt` for invalid and
  out-of-bounds `CodeMark` ranges, extract `CodeMark.shiftedBy` for `PlacedWords.plus` and `Sentences.kt`, validate
  `CodeMark` bounds at construction and at `piecesAtSentencesAndBlocks`, and preserve white space inside code when
  masking
- [x] From the delta review of `f6806e8` (`S2`): add tests in `ReadingSegmentsTest.kt` and `PartOfTheFileTest.kt` for
  inline code containing a nonbreaking space (and an ASCII space) between line breaks so it does not create a blank line
  and split the sentence, and verify they fail before the fix
- [x] From the delta review of `f6806e8` (`S2`): mask white space inside inline code to a nonbreaking space (`\u00a0`)
  in `TextPieces.kt` so it preserves sentence ends before code without letting `holdsABlankLine` treat code white space
  as a blank line, and verify all tests pass
- [x] From the delta review of `f6806e8` (`C3`): rename the mask loop variable `i` to `index` in `TextPieces.kt` in a
  separate refactoring commit
- [x] From the full review of `8fb63b6` (`C5`, `C6`, `C7`): remove the unreachable empty-code guard in
  `SpokenMarkdown.kt`, document `CODE_WHITE_SPACE` in `TextPieces.kt`, move `CodeMark` bounds validation into
  `maskedForCuts`, and restore `endsALongEnoughClause` taking both texts
- [x] From the full review of `8fb63b6` (`P3`): restore the unrelated emoji lines in `docs/reading-markdown.md` and
  record in `record.md` that pre-existing unwrapped lines outside the unit in `README.md` and `docs/reading-markdown.md`
  stay untouched
- [x] From the delta review of `236d261` (`P4`): name `piecesAtSentencesAndBlocks` as what scans the masked copy in
  `plan.md`

## Verification

- [x] `./gradlew test` passes, with the models in their folders, so that the tests with the real engine run. Only the
  measurements and `RealModelDownloadTest`, which environment variables switch on, are skipped
- [x] `./gradlew buildPlugin` succeeds
- [x] `npm run check-changes` passes after the last commit
- [x] The steps to reproduce in the spec, which were never tried in the IDE, are handed to the developer as a check for
  after the run, since the sandbox cannot run `./gradlew runIde`. Linux x64 is enough

## Commit Points

- [x] `bugfix-0049 Test that inline code ends no sentence and no clause`: the tests, of which those named above fail
- [x] `bugfix-0049 Pass over inline code in the cuts`: the code
- [x] `bugfix-0049 Describe that inline code ends no sentence and no clause`: `README.md` and `docs/reading-markdown.md`
