# Read inline code within its sentence

## Approach

`SpokenMarkdown` stops putting silences around inline code, so `PartsInARow` joins the code with the words around it.
The code stays marked by `CodeMark`, as since unit 0049. The quotation marks are added last, after the part of the file
is chosen, so that a selection or a caret inside the code has cut its mark first and the marks go around what is read:

- `SpokenMarkdown.addInline` adds only the words of a `Code`, with their `CodeMark`, and
  `PAUSE_AROUND_INLINE_CODE_MILLISECONDS` goes. `partsOfItem` keeps its `dropWhile`, which a horizontal rule at the
  start of an item still needs, and its comment names that case instead of inline code
- `QuotedCode.kt`, a new file, gets `internal fun withQuotedCode(words: PlacedWords): PlacedWords`, pure and built from
  `slice` and `plus`. `placedPartsForTheEngine` applies it to the words that `tidied` returns. For each code mark:
    - Code of white space only becomes one U+0020 at the offset of its first character, and keeps its `CodeMark`, so
      that code between two line breaks still makes no blank line
    - Other code gets U+201C before it and U+201D after it. The `CodeMark` covers the code and not the quotation marks
    - At a sentence or clause cut before nonblank code, leading white space stays inside the quotes. "Open
      `README.md`.` Then` go." gives "Open “README.md”." and "“ Then” go."
- An added quotation mark takes the offset of the character of the code next to it, and an `ends` equal to that offset,
  so that its place in the file is empty. `PlacedWords.standsForNothing(character)` says so, and `wordsOf` in
  `ReadingSegments.kt` treats such a character as it treats white space. The marks are then in no word, no highlight and
  no weight, and they separate the code from what touches it, as the silences did: "`npm`-based" stays the words "npm"
  and "-based"
- In `PartOfTheFile.kt`, `wordStart` and `wordEnd` stop at the start and the end of a code mark, by
  `PlacedWords.isAtAnEdgeOfCode(character)`. Today the parts end there. Without it, a selection of "based" in
  "`npm`-based" would read the code
- `TextPieces.kt` scans past an added opening quote when nonblank code starts with white space. If the scanner cuts
  there, the next piece takes the opening quote and the code's leading white space. The quotation marks count
  in the limit of a piece as any character does

`partsOfTheBlock`, `positionIn` and the block numbers stay as they are, though the words of one block are now nearly
always one part. An item of a numbered list without words still shares its block number with the next item, so taking
them out changes where a reading from the caret starts, which is outside this unit. Only the comment on
`partsOfTheBlock`, which names the silences of inline code, is corrected.

On the branch as it is at `bb35189`, `theSegmentsAreTheOnesTheServiceCutBefore` in `ReadingSegmentsTest.kt` fails: that
commit added "Call `a.b. c` and don't wait too long." to the sample file, and the test cuts its expected pieces without
the code marks. The first task repairs the test.

The approach was tried on that tree and taken out again. With the tests below, all tests of both modules passed, with
the models in place.

## Files

- `core/src/main/kotlin/com/ritenoar/aloudrite/core/QuotedCode.kt`: new, the quotation marks
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/SpokenMarkdown.kt`: no silences, and the call of `withQuotedCode`
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/PlacedPart.kt`: `standsForNothing` and `isAtAnEdgeOfCode`, and the
  comment on `offsets` and `ends`
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/ReadingSegments.kt`: `wordsOf` passes over the added marks
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/PartOfTheFile.kt`: a word ends at the edge of code
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/Sentences.kt`: the comment on `partsOfTheBlock`
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/TextPieces.kt`: preserve code-leading white space at sentence and
  clause cuts
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/`: `ReadingSegmentsTest.kt`, `PartOfTheFileTest.kt`,
  `SpokenMarkdownTest.kt`, `PlacedPartsTest.kt` and `HeardWordEstimateTest.kt`
- `src/test/kotlin/com/ritenoar/aloudrite/ReadFromTheCaretTest.kt`: the IDE action's speech call for a quoted sentence
- `README.md`, `docs/reading-markdown.md` and `samples/markdown-features.md`

## Tasks

- [x] In `ReadingSegmentsTest.kt`, repair `theSegmentsAreTheOnesTheServiceCutBefore`: take the parts from
  `whatToRead(markdown, PlaceInTheText.NoText).placedParts`, and cut each `PlacedWords` with
  `pieceRangesOf(part.text, part.code)`. It passes before and after the change (R7)
- [x] In `HeardWordEstimateTest.kt`, two tests use inline code of spaces to get a silence. Give
  `theSecondOfARunOfSilencesFinishesThePieceBeforeTheRun` the parts `Words("encyclopedia a.")`, `Silence(250)`,
  `Silence(250)`, `Words("Next.")`, and `aSilenceBeforeAnyPieceLeavesNoPlaces` the parts `Silence(250)`,
  `Words("Hello.")`, both through `wholeFile(...)` of the test fixtures. They pass before and after the change. Commit
  these two tasks (R1)
- [x] Update the assertions of the existing tests that state the silences or the separate pieces. Each fails until the
  code is written (R1, R2, R3, R5):
    - `ReadingSegmentsTest.kt`: "Call “isReady?” and then wait for the answer before you go on.", the sentences of
      `a.b. c` and of `foo(a, b, ..., t)` alike, each one piece. "1, “foo? bar” is it. " as the first piece of the
      numbered item. "Call “a.b. c”." for the list item. "“two. three,”" for the selection. "Open “README.md”. " and
      "Then go.". "Open “README.md”, then wait.". The code of 601 characters still gives two pieces that joined are the
      code between the marks, the first of 399 bytes
    - `PartOfTheFileTest.kt`: the five carets after or in inline code, without "|" and with the marks. The code
      of a no-break space gives "Alpha", a line break, U+0020, a line break and "Beta."
    - `SpokenMarkdownTest.kt`: "Call “x” now.", "“x” starts." after the pause between blocks, "Use “<!-- x -->” here."
      and "1, “Climb” the stairs.". Rename `inlineCodeHasAPauseBeforeAndAfterIt` to what it now states, and remove the
      constant `INLINE_CODE`
    - `PlacedPartsTest.kt`: `inlineCodeTakesTheOffsetsOfItsLiteral` gives the single words "Call run now today.", since
      `placedPartsOf` adds no marks
- [x] In `ReadingSegmentsTest.kt`, add tests that fail until the code is written:
    - each of the ten sentences of R7 is one piece, with “ and ” in place of its backticks (R1, R2, R3)
    - "one` `two" and the same with three spaces in the code give "one two" (R5)
    - "Run ` a` now." gives "Run “ a” now." and the words "Run", "a" and "now." (R2, R4)
    - "Open `README.md`.` Then` go." gives the pieces "Open “README.md”." and "“ Then” go." (R1, R2, R4)
    - "Use `“x”` now." gives "Use ““x”” now." (R2)
    - code of "a" 393 times before ". Go." gives two pieces, and 394 times gives the code in its marks, ". " and "Go."
      (R3)
    - selections: "pm" in "Use `npm`-based tools." gives "“npm”", "m`-b" gives "“npm”-based", "two" in "Say `one
      two` now." gives "“two”", and "x" in "- Call `x`" gives "“x”." (R2)
- [x] In `ReadingSegmentsTest.kt`, add two tests that pass before and after the change: "Use `npm`-based (`y z`)." has
  the words "Use", "npm", "-based", "(", "y", "z" and ").", by their places and by their `text`, with the weights 3, 3,
  5, 0, 1, 1 and 0, and a selection of "based" in "Use `npm`-based tools." gives "-based" (R2, R4)
- [x] Run `./gradlew :core:test`, check that exactly the tests named as failing fail, and commit the tests (R1, R2, R3,
  R4, R5)
- [x] Make the change in `QuotedCode.kt`, `SpokenMarkdown.kt`, `PlacedPart.kt`, `ReadingSegments.kt`, `PartOfTheFile.kt`
  and `Sentences.kt` as the approach says. Run `./gradlew :core:test`, see every test pass, and commit (R1, R2, R3, R4,
  R5)
- [x] In `README.md`, in the paragraph that begins "The text is read as Markdown", take inline code out of the sentence
  on the silences, and say that inline code is read within its sentence, between quotation marks that the plugin adds
  and that are neither in the file nor in the preview (R6)
- [x] In `docs/reading-markdown.md`, change the row "Before and after inline code" of the table of the pauses to say
  that there is none, since the code is read within its sentence between added quotation marks. Under "Inline code",
  keep the entries of unit 0006 and the decision on the symbols. Turn the silence in "Now" into "Until unit 0050", add
  "Heard in unit 0050" with what the spec records for each of the five ways and why the silence was dropped, and write
  "Now" with the quotation marks, the one space for code of white space only, and the cuts of unit 0049, which stay (R6)
- [x] In `samples/markdown-features.md`, add the five sentences with code of one word as a paragraph at the end of
  "Inline code", and the five with code with spaces at the end of "Inline code that is code", in the words of R7 and
  with no code broken over two lines. Keep what the two sections hold (R7)
- [x] Run `npx agentrite wrap` on the three files, and commit them. It also rewraps old lines of `README.md` and
  `docs/reading-markdown.md` that this unit does not touch: put those back, as unit 0049 did for its finding `P3`, and
  record it in `record.md` (R6, R7)

## Review follow-up

- [x] Match the Kotlin comment style and clarify that `partsOfTheBlock` returns the indices of the word parts in
  the block (C1, C2)
- [x] Remove the empty-code guard from `quotedCode`: parsed code spans are nonempty and slicing drops empty marks
  (C3)
- [x] Align the changed pause table row with its neighbors (C4)
- [x] Preserve marked trailing white space while adding list punctuation, and test the literal and white-space-only
  cases (S1)
- [x] Keep the leading white space of a nonblank code span inside its quotes, on the new piece's side of any sentence
  or clause cut. Mark the opening quote separately from the code range so the ordinary cut scanner can look through
  it. Test the sentence, clause and caret cases (S2)
- [x] Start a Markdown reading through the IDE action and assert the quoted sentence reaches the stand-in engine in
  one call (C5)

## Verification

- [x] `./gradlew test --parallel --continue` passes with the models in their folders, so that the tests with the real
  engine run, since this unit changes the text handed to the engine. Only the measurements and `RealModelDownloadTest`,
  which environment variables switch on, are skipped
- [x] `./gradlew buildPlugin` succeeds
- [x] Each of the ten sentences of R7 is in its section of `samples/markdown-features.md`, compared with the line breaks
  taken as spaces
- [x] `npm run check-changes` passes after the last commit
- [x] The developer is handed a check for after the run, on Linux x64: listen to the two sections on inline code in the
  sandbox IDE, and see that the highlights follow in the editor and in the preview with no quotation mark in either

## Commit Points

- [x] `feature-0050 Make the tests independent of the silences of inline code`: the first two tasks, all tests pass
- [x] `feature-0050 Test that inline code is read within its sentence`: the tests, of which those named above fail
- [x] `feature-0050 Read inline code within its sentence`: the code
- [x] `feature-0050 Describe how inline code is read`: `README.md`, the guide and the sample file
