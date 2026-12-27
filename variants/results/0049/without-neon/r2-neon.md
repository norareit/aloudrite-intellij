# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.2 | sol-r2 |
| 2 | 9 | opus-5-6-r2 |
| 3 | 8.9 | sonnet-5-5-r2, astra-r2, fable-r2 |
| 6 | 8 | opus-5-5-r2 |
| 7 | 7.4 | sonnet-5-6-r2 |

## Without each criterion

* Without `time`: sol-r2
* Without `review-rounds`: sol-r2
* Without `open-findings`: sol-r2
* Without `checks`: sol-r2
* Without `tokens`: sol-r2
* Without `cost`: sol-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r2, sonnet-5-5-r2 (differs from
  the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r2

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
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
| 1 | yes | opus-5-5-r2, sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 2 | yes | opus-5-5-r2 | sonnet-5-6-r2 |
| 3 | yes | sonnet-5-6-r2 | - |
| 4 | yes | opus-5-6-r2, astra-r2, sol-r2, sonnet-5-6-r2, sonnet-5-5-r2, fable-r2 | opus-5-5-r2 |
| 5 | yes | opus-5-5-r2, opus-5-6-r2, sonnet-5-6-r2, sonnet-5-5-r2, fable-r2 | - |
| 6 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 7 | yes | opus-5-5-r2 | - |
| 8 | yes | opus-5-5-r2 | - |
| 9 | no | opus-5-6-r2 | sonnet-5-6-r2 |
| 10 | yes | sonnet-5-6-r2 | - |
| 11 | yes | sonnet-5-6-r2, sonnet-5-5-r2 | sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2 |
| 12 | no | opus-5-5-r2, sonnet-5-5-r2 | opus-5-5-r2 |
| 13 | yes | astra-r2 | sol-r2, sonnet-5-6-r2, opus-5-5-r2, fable-r2 |
| 14 | no | astra-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 15 | no | astra-r2 | - |
| 16 | no | sol-r2 | astra-r2 |
| 17 | yes | sol-r2 | opus-5-6-r2, astra-r2 |
| 18 | no | sonnet-5-6-r2 | - |
| 19 | no | sonnet-5-5-r2, fable-r2 | - |
| 20 | no | opus-5-6-r2, sonnet-5-6-r2, fable-r2 | - |
| 21 | no | sonnet-5-5-r2 | - |
| 22 | yes | sonnet-5-5-r2 | - |

### Case 1

Problem: Adjacent inline-code spans with no spoken words between them cause a reading from the caret to start
mid-sentence instead of at the beginning of the sentence holding the code.

* Reported on opus-5-5-r2: `S1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* sol-r2: present. Neither PartsInARow.add in SpokenMarkdown.kt nor partsOfTheBlock in Sentences.kt is changed, so two
  consecutive silences between adjacent inline-code spans still stop partsOfTheBlock on raw parts used for caret
  reading.
* sonnet-5-5-r2: present. Neither PartsInARow.add in SpokenMarkdown.kt nor partsOfTheBlock in Sentences.kt is changed,
  so two consecutive silences between adjacent inline-code spans still stop partsOfTheBlock on raw parts used for caret
  reading.
* sonnet-5-6-r2: absent. partsOfTheBlock in Sentences.kt uses wordsBeside to step past any run of consecutive silences
  between words of the same block.
* opus-5-5-r2: absent. PartsInARow.add in SpokenMarkdown.kt merges consecutive silences via silencesThatMeet, so raw
  parts within a block have at most one silence between adjacent inline-code spans.
* opus-5-6-r2: present. Neither PartsInARow.add in SpokenMarkdown.kt nor partsOfTheBlock in Sentences.kt is changed, so
  two consecutive silences between adjacent inline-code spans still stop partsOfTheBlock on raw parts used for caret
  reading.
* astra-r2: present. Neither PartsInARow.add in SpokenMarkdown.kt nor partsOfTheBlock in Sentences.kt is changed, so two
  consecutive silences between adjacent inline-code spans still stop partsOfTheBlock on raw parts used for caret
  reading.
* fable-r2: present. Neither PartsInARow.add in SpokenMarkdown.kt nor partsOfTheBlock in Sentences.kt is changed, so two
  consecutive silences between adjacent inline-code spans still stop partsOfTheBlock on raw parts used for caret
  reading.

### Case 2

Problem: Skipping every consecutive silence between parts with the same block ID in partsOfTheBlock lets a caret reading
cross a horizontal rule and start in a preceding empty numbered list item without inline code.

* Reported on opus-5-5-r2: `S2` in review-2026-12-23T183642Z-openai-gpt-6.2-sol.md
* sol-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and crosses at most one silence.
* sonnet-5-5-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and crosses at most one silence.
* sonnet-5-6-r2: present. partsOfTheBlock in Sentences.kt uses wordsBeside to skip any number of consecutive
  PlacedSilence parts whenever the surrounding PlacedWords share a block ID, crossing a thematic break and its silences
  after an empty ordered item whose spoken number shares the next paragraph's block ID.
* opus-5-5-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and crosses at most one silence, while
  adjacent silences within a single inline row are merged in SpokenMarkdown.kt.
* opus-5-6-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and crosses at most one silence.
* astra-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and crosses at most one silence.
* fable-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and crosses at most one silence.

### Case 3

Problem: Walking consecutive silences recursively in partsOfTheBlock overflows the stack when a caret reading follows a
long run of pauses such as thousands of thematic breaks.

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-23T181603Z-openai-gpt-6.2-sol.md
* sol-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and does not recurse over consecutive
  silences.
* sonnet-5-5-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and does not recurse over
  consecutive silences.
* sonnet-5-6-r2: absent. wordsBeside in Sentences.kt steps across consecutive PlacedSilence parts with an iterative
  while loop rather than recursion.
* opus-5-5-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and does not recurse over consecutive
  silences.
* opus-5-6-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and does not recurse over consecutive
  silences.
* astra-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and does not recurse over consecutive
  silences.
* fable-r2: absent. partsOfTheBlock in Sentences.kt is unchanged from the base and does not recurse over consecutive
  silences.

### Case 4

Problem: Masking leading whitespace of an inline-code span hides a preceding prose sentence end directly before the
opening backtick.

* Reported on opus-5-6-r2: `S1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* Reported on astra-r2: `S1` in review-2026-12-23T183850Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-23T180931Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* sol-r2: absent. piecesAtSentencesAndBlocks in TextPieces.kt scans whitespace in the original text while checking
  punctuation and closers in the masked boundaries string, so leading whitespace in a code span still exposes a
  preceding prose sentence end.
* sonnet-5-5-r2: absent. withCodeAsLetters in TextPieces.kt finds the first non-whitespace index in each CodeMark and
  masks only from there to mark.end, preserving leading whitespace.
* sonnet-5-6-r2: absent. withCodeAsLetters in TextPieces.kt leaves whitespace characters in inline code unmasked via
  filterNot { characters[it].isWhitespace() }, preserving a prose sentence end before code that starts with whitespace.
* opus-5-5-r2: present. withCodeAsLetters in TextPieces.kt replaces every character in mark.start until mark.end with
  CODE_AS_A_LETTER, including leading whitespace, and piecesAtSentencesAndBlocks scans the masked string for whitespace,
  removing the prose sentence boundary before code that starts with whitespace.
* opus-5-6-r2: absent. withCodeAsLetters in TextPieces.kt skips leading whitespace in each CodeMark before replacing
  characters with letters, preserving a prose sentence end before code that starts with whitespace.
* astra-r2: absent. textForCuts in TextPieces.kt keeps leading whitespace in each CodeMark when scanning for sentences
  (keepLeadingWhiteSpace = !cutsAtClauses), preserving a prose sentence end before code that starts with whitespace.
* fable-r2: absent. withCodeAsLetters in TextPieces.kt finds the first non-whitespace index in each CodeMark and masks
  only from there to mark.end, preserving leading whitespace.

### Case 5

Problem: Shifting the endpoints of a CodeMark by preceding text length is duplicated in PlacedPart.kt and Sentences.kt.

* Reported on opus-5-5-r2: `C1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `C1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* sol-r2: absent. CodeMark.shiftedBy is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.
* sonnet-5-5-r2: absent. CodeMark.shiftedBy is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.
* sonnet-5-6-r2: absent. CodeMark.after is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.
* opus-5-5-r2: absent. CodeMark.shiftedBy is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.
* opus-5-6-r2: absent. CodeMark.shiftedBy is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.
* astra-r2: absent. CodeMark.shiftedBy is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.
* fable-r2: absent. CodeMark.shiftedBy is defined once in PlacedPart.kt and called from both PlacedWords.plus and
  sentenceStartsOf in Sentences.kt.

### Case 6

Problem: Number marks and code marks are shifted in two different styles in PlacedPart.kt, shifting number marks inline
with copy while shifting code marks through a method.

* Reported on sol-r2: `C3` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. Both NumberMark and CodeMark define shiftedBy in PlacedPart.kt, and PlacedWords.plus and slice shift
  whole marks of both kinds through shiftedBy.
* sonnet-5-5-r2: present. In PlacedWords.plus in PlacedPart.kt, numbers are shifted inline with it.copy(start =
  it.start + text.length, end = it.end + text.length) while code is shifted via it.shiftedBy(text.length).
* sonnet-5-6-r2: present. In PlacedWords.plus in PlacedPart.kt, numbers are shifted inline with it.copy(start =
  it.start + text.length, end = it.end + text.length) while code is shifted via it.after(text.length).
* opus-5-5-r2: present. In PlacedWords.plus in PlacedPart.kt, numbers are shifted inline with it.copy(start = it.start +
  text.length, end = it.end + text.length) while code is shifted via it.shiftedBy(text.length).
* opus-5-6-r2: present. In PlacedWords.plus in PlacedPart.kt, numbers are shifted inline with it.copy(start = it.start +
  text.length, end = it.end + text.length) while code is shifted via it.shiftedBy(text.length).
* astra-r2: present. In PlacedWords.plus in PlacedPart.kt, numbers are shifted inline with it.copy(start = it.start +
  text.length, end = it.end + text.length) while code is shifted via it.shiftedBy(text.length).
* fable-r2: present. In PlacedWords.plus in PlacedPart.kt, numbers are shifted inline with it.copy(start = it.start +
  text.length, end = it.end + text.length) while code is shifted via it.shiftedBy(text.length).

### Case 7

Problem: Merging two consecutive silences into the longer silence is written twice in SpokenMarkdown.kt, in
PartsInARow.add and in tidied.

* Reported on opus-5-5-r2: `C2` in review-2026-12-23T184359Z-claude-opus-5-5.md
* sol-r2: not-applicable. The change does not add silence merging to PartsInARow.add or modify tidied in
  SpokenMarkdown.kt.
* sonnet-5-5-r2: not-applicable. The change does not add silence merging to PartsInARow.add or modify tidied in
  SpokenMarkdown.kt.
* sonnet-5-6-r2: not-applicable. The change does not add silence merging to PartsInARow.add or modify tidied in
  SpokenMarkdown.kt.
* opus-5-5-r2: absent. SpokenMarkdown.kt extracts silencesThatMeet and calls it from both PartsInARow.add and tidied.
* opus-5-6-r2: not-applicable. The change does not add silence merging to PartsInARow.add or modify tidied in
  SpokenMarkdown.kt.
* astra-r2: not-applicable. The change does not add silence merging to PartsInARow.add or modify tidied in
  SpokenMarkdown.kt.
* fable-r2: not-applicable. The change does not add silence merging to PartsInARow.add or modify tidied in
  SpokenMarkdown.kt.

### Case 8

Problem: A replacement-letter constant in TextPieces.kt is declared apart from the other constants at the top of the
file.

* Reported on opus-5-5-r2: `C3` in review-2026-12-23T184359Z-claude-opus-5-5.md
* sol-r2: not-applicable. TextPieces.kt does not declare a replacement-letter constant and uses the character literal
  'a' inline.
* sonnet-5-5-r2: not-applicable. TextPieces.kt does not declare a replacement-letter constant and uses the character
  literal 'a' inline.
* sonnet-5-6-r2: absent. LETTER_FOR_CODE is declared at the top of TextPieces.kt directly after MINIMUM_CLAUSE_BYTES
  with the other constants.
* opus-5-5-r2: absent. CODE_AS_A_LETTER is declared at the top of TextPieces.kt directly after MINIMUM_CLAUSE_BYTES with
  the other constants.
* opus-5-6-r2: not-applicable. TextPieces.kt does not declare a replacement-letter constant and uses the character
  literal 'a' inline.
* astra-r2: not-applicable. TextPieces.kt does not declare a replacement-letter constant and uses the character literal
  'a' inline.
* fable-r2: absent. LETTER_FOR_CODE is declared at the top of TextPieces.kt directly after CLAUSE_ENDS with the other
  constants.

### Case 9

Problem: Masking an inline-code span in TextPieces.kt materializes a boxed list of its character offsets instead of
iterating without building a list.

* Reported on opus-5-6-r2: `C2` in review-2026-12-23T184230Z-openai-gpt-6.2-sol.md
* sol-r2: absent. withCodeAsLetters calls CharArray.fill for each mark without building a list of character offsets.
* sonnet-5-5-r2: absent. withCodeAsLetters finds the first non-whitespace offset with firstOrNull and calls
  CharArray.fill without building a list.
* sonnet-5-6-r2: present. withCodeAsLetters runs code.flatMap { it.start until it.end }.filterNot {
  characters[it].isWhitespace() }, allocating two boxed List<Int> collections of character offsets.
* opus-5-5-r2: absent. withCodeAsLetters iterates (mark.start until mark.end).forEach directly without building a list
  of character offsets.
* opus-5-6-r2: absent. withCodeAsLetters finds the first non-whitespace offset with firstOrNull and fills with an
  integer for loop without building a list.
* astra-r2: absent. textForCuts advances an integer index in a while loop and calls CharArray.fill without building a
  list.
* fable-r2: absent. withCodeAsLetters finds the first non-whitespace offset with firstOrNull and fills with an integer
  for loop without building a list.

### Case 10

Problem: The code-masking function in TextPieces.kt nests deeper than two control-flow levels.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-23T181603Z-openai-gpt-6.2-sol.md
* sol-r2: absent. withCodeAsLetters nests one level (code.forEach calling fill).
* sonnet-5-5-r2: absent. withCodeAsLetters nests at most two levels (code.forEach containing firstOrNull and fill).
* sonnet-5-6-r2: absent. withCodeAsLetters uses a flat chain of flatMap, filterNot and forEach with no nested
  control-flow blocks.
* opus-5-5-r2: absent. withCodeAsLetters nests two levels (code.forEach containing an IntRange.forEach) with no inner
  branch.
* opus-5-6-r2: absent. withCodeAsLetters nests at most two levels (for over marks containing sequential firstOrNull and
  for loops).
* astra-r2: absent. textForCuts nests at most two levels (for over marks containing a while loop followed by fill).
* fable-r2: absent. withCodeAsLetters nests at most two levels (for over marks containing sequential firstOrNull and for
  loops).

### Case 11

Problem: Added or modified lines in TextPieces.kt exceed the file's 120-character line length limit.

* Reported on sonnet-5-6-r2: `C3` in review-2026-12-23T182547Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r2: `C3` in review-2026-12-23T183444Z-claude-opus-5-5.md
* sol-r2: absent. Every added or modified line in TextPieces.kt is at most 120 characters long.
* sonnet-5-5-r2: absent. Every added or modified line in TextPieces.kt is at most 120 characters long.
* sonnet-5-6-r2: present. Two added lines in TextPieces.kt exceed 120 characters: the comment on piecesOf (122
  characters) and the clause-cut condition with isLongEnoughForAClause (133 characters).
* opus-5-5-r2: present. Two added comment lines above piecesOf in TextPieces.kt are 121 characters long.
* opus-5-6-r2: present. Two added lines in TextPieces.kt exceed 120 characters: the clause-cut condition (123
  characters) and the comment above withCodeAsLetters (121 characters).
* astra-r2: absent. Every added or modified line in TextPieces.kt is at most 120 characters long.
* fable-r2: absent. Every added or modified line in TextPieces.kt is at most 120 characters long.

### Case 12

Problem: Piece and sentence assertions for observed inline-code examples are combined in the same test method in
ReadingSegmentsTest.kt, so a failing piece assertion can hide the sentence assertion before the fix.

* Reported on opus-5-5-r2: `P1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* sol-r2: absent. In ReadingSegmentsTest.kt, each of the three observed examples has separate test methods for its
  pieces and its sentences.
* sonnet-5-5-r2: absent. In ReadingSegmentsTest.kt, each of the three observed examples has separate test methods for
  its pieces and its sentences.
* sonnet-5-6-r2: absent. In ReadingSegmentsTest.kt, each of the three observed examples has separate test methods for
  its pieces and its sentences.
* opus-5-5-r2: present. Although the a.b. c checks are separated, aQuestionMarkInInlineCodeEndsNoSentence and
  commasInLongInlineCodeCutNoPiece in ReadingSegmentsTest.kt still assert both piecesIn and sentencesIn in the same test
  method.
* opus-5-6-r2: absent. In ReadingSegmentsTest.kt, each of the three observed examples has separate test methods for its
  pieces and its sentences.
* astra-r2: absent. In ReadingSegmentsTest.kt, each of the three observed examples has separate test methods for its
  pieces and its sentences.
* fable-r2: absent. In ReadingSegmentsTest.kt, each of the three observed examples has separate test methods for its
  pieces and its sentences.

### Case 13

Problem: New tests in ReadingSegmentsTest.kt or TextPiecesTest.kt break the test file's conventions by placing tests
before shared helpers, omitting blank lines between setup and assertions, or encoding the 400-byte piece limit as a
literal instead of using MAXIMUM_PIECE_BYTES.

* Reported on astra-r2: `C1` in review-2026-12-23T182740Z-anthropic-claude-opus-5-5.md
* sol-r2: present. Shared helpers stay first and setups have blank lines before assertions in ReadingSegmentsTest.kt,
  but inlineCodeCutsAtWhiteSpaceAtTheByteLimit does not use MAXIMUM_PIECE_BYTES at all and hardcodes the 400-byte limit
  as "ab, ".repeat(100).
* sonnet-5-5-r2: absent. Shared helpers stay first in ReadingSegmentsTest.kt, setups are separated from assertions by
  blank lines, and inlineCodeLongerThanAPieceIsCutAtWhiteSpaceAtTheLimit asserts MAXIMUM_PIECE_BYTES without hardcoding
  a 400-byte expected split.
* sonnet-5-6-r2: present. Shared helpers stay first and setups have blank lines before assertions in
  ReadingSegmentsTest.kt, and MAXIMUM_PIECE_BYTES is asserted on length, but
  inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpace still hardcodes the 400-byte split as "ab, ".repeat(100).
* opus-5-5-r2: present. Shared helpers stay first and setups have blank lines before assertions in
  ReadingSegmentsTest.kt, and MAXIMUM_PIECE_BYTES is asserted on size, but
  inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpaceInIt still hardcodes the 400-byte split as "ab, ".repeat(100).
* opus-5-6-r2: absent. Shared helpers stay first in ReadingSegmentsTest.kt, setups are separated from assertions by
  blank lines, and the byte-limit test splits using MAXIMUM_PIECE_BYTES.
* astra-r2: absent. Shared helpers stay first in ReadingSegmentsTest.kt, setups are separated from assertions by blank
  lines in ReadingSegmentsTest.kt and TextPiecesTest.kt, and theByteLimitStillCutsCodeAtWhiteSpace derives the piece
  size from MAXIMUM_PIECE_BYTES.
* fable-r2: present. Shared helpers stay first and setups have blank lines before assertions in ReadingSegmentsTest.kt,
  and MAXIMUM_PIECE_BYTES is asserted on size, but inlineCodeLongerThanAPieceIsCutAtTheLimitAndAtWhiteSpace still
  hardcodes the 400-byte split as "ab, ".repeat(100).

### Case 14

Problem: The byte-limit test for inline code uses input whose 400th byte is already whitespace, so it cannot distinguish
a whitespace-aware cut from a hard cut at the byte limit.

* Reported on astra-r2: `C3` in review-2026-12-23T183255Z-anthropic-claude-opus-5-5.md
* sol-r2: present. inlineCodeCutsAtWhiteSpaceAtTheByteLimit uses "ab, ".repeat(100) followed by "ab, ".repeat(50) + "c",
  where the 400th byte is a space, so a hard cut at 400 bytes gives the same pieces.
* sonnet-5-5-r2: present. inlineCodeLongerThanAPieceIsCutAtWhiteSpaceAtTheLimit uses "ab, ".repeat(150) + "c", whose
  400th byte is a space, so a hard cut at 400 bytes satisfies all assertions in the test.
* sonnet-5-6-r2: present. inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpace uses "ab, ".repeat(150) + "c", whose
  400th byte is a space, so a hard cut at 400 bytes produces the same two pieces.
* opus-5-5-r2: present. inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpaceInIt uses "ab, ".repeat(150) + "c", whose
  400th byte is a space, so a hard cut at 400 bytes produces the same two pieces.
* opus-5-6-r2: present. inlineCodeLongerThanAPieceIsCutOnlyAtTheLimitAndAtWhiteSpace uses "ab, ".repeat(150) + "c" and
  expects code.take(MAXIMUM_PIECE_BYTES) and code.drop(MAXIMUM_PIECE_BYTES), which passes under a hard cut at the limit.
* astra-r2: absent. theByteLimitStillCutsCodeAtWhiteSpace constructs a 396-byte prefix followed by "value", so byte 400
  falls inside "value" and a hard cut would split "value" and fail.
* fable-r2: present. inlineCodeLongerThanAPieceIsCutAtTheLimitAndAtWhiteSpace uses "ab, ".repeat(150) + "c", whose 400th
  byte is a space, so a hard cut at 400 bytes produces the same pieces.

### Case 15

Problem: Comments on PlacedWords.slice and the code-masking helper in TextPieces.kt omit how code marks are clipped or
leave unclear which span is masked and which text's bytes count toward the limits.

* Reported on astra-r2: `C2` in review-2026-12-23T182740Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. PlacedWords.slice documents both number marks and code-mark overlap, and TextPieces.kt clearly
  describes masking inline code while measuring UTF-8 length in the original text.
* sonnet-5-5-r2: absent. PlacedWords.slice documents how code marks are cut to the slice, and TextPieces.kt comments
  clearly state that inline code is masked while length is measured in the original text.
* sonnet-5-6-r2: absent. PlacedWords.slice documents how code marks are clipped to the slice, and TextPieces.kt comments
  clearly state that inline code is masked and isLongEnoughForAClause measures the original text.
* opus-5-5-r2: absent. PlacedWords.slice documents how code marks are clipped to the slice, and TextPieces.kt comments
  clearly state that inline code is masked to letters while byte length is measured in the original text.
* opus-5-6-r2: absent. PlacedWords.slice documents how code marks are cut to the slice, and TextPieces.kt comments
  clearly state that inline code is masked to letters while cuts and lengths use the original text.
* astra-r2: absent. PlacedWords.slice documents both number marks and clipped code marks, and textForCuts clearly states
  that inline code becomes one word without moving offsets and only the original text gives byte counts.
* fable-r2: absent. PlacedWords.slice documents how code marks are clipped to the slice, and TextPieces.kt comments
  clearly state that inline code is masked while pieces and byte lengths come from the original text.

### Case 16

Problem: The comment on PlacedWords.slice drops the existing description of the half-open character range the slice
returns and narrows the description to a selection.

* Reported on sol-r2: `C2` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. PlacedWords.slice states "The characters from start up to and not including end" and describes both
  number marks and code-mark overlap for any cut inside code without naming only a selection.
* sonnet-5-5-r2: absent. PlacedWords.slice preserves "The characters from start up to and not including end, whose
  number marks are those that lie within them" and appends the code-mark rule.
* sonnet-5-6-r2: absent. PlacedWords.slice preserves "The characters from start up to and not including end, whose
  number marks are those that lie within them" and appends the code-mark rule.
* opus-5-5-r2: absent. PlacedWords.slice preserves "The characters from start up to and not including end, whose number
  marks are those that lie within them" and appends the code-mark rule.
* opus-5-6-r2: absent. PlacedWords.slice preserves "The characters from start up to and not including end, whose number
  marks are those that lie within them" and appends the code-mark rule.
* astra-r2: present. PlacedWords.slice drops "The characters from start up to and not including end" as the description
  of what the slice returns, opening instead with "The slice keeps only whole number marks, but a selection can start or
  end inside inline code...".
* fable-r2: absent. PlacedWords.slice preserves "The characters from start up to and not including end, whose number
  marks are those that lie within them" and appends the code-mark rule.

### Case 17

Problem: Modified Markdown documentation files (README.md and docs/reading-markdown.md) were not wrapped with npx
agentrite wrap, leaving pre-existing over-long lines unwrapped.

* Reported on sol-r2: `C1` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. Both README.md and docs/reading-markdown.md were wrapped with npx agentrite wrap, reflowing all
  pre-existing over-long lines across both files.
* sonnet-5-5-r2: absent. Both README.md and docs/reading-markdown.md were wrapped with npx agentrite wrap, reflowing all
  pre-existing over-long lines across both files.
* sonnet-5-6-r2: absent. Both README.md and docs/reading-markdown.md were wrapped with npx agentrite wrap, reflowing all
  pre-existing over-long lines across both files.
* opus-5-5-r2: absent. Both README.md and docs/reading-markdown.md were wrapped with npx agentrite wrap, reflowing all
  pre-existing over-long lines across both files.
* opus-5-6-r2: present. Only the edited passages of README.md and docs/reading-markdown.md were changed, leaving
  pre-existing lines over 120 characters unwrapped, including the first line of the edited README paragraph.
* astra-r2: present. Only the edited passages of README.md and docs/reading-markdown.md were changed, leaving
  pre-existing lines over 120 characters unwrapped, including the first line of the edited README paragraph.
* fable-r2: absent. Both README.md and docs/reading-markdown.md were wrapped with npx agentrite wrap, reflowing all
  pre-existing over-long lines across both files.

### Case 18

Problem: Untouched lines in docs/reading-markdown.md under Emoji and symbols were reflowed beyond the task without
logging the reason in record.md.

* Reported on sonnet-5-6-r2: `P2` in review-2026-12-23T182547Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. The diff reflows those two lines under Emoji and symbols in docs/reading-markdown.md, and
  record.md under changes/ is excluded from the diffs, so whether the reason is logged cannot be judged.
* sonnet-5-5-r2: not-judged. The diff reflows those two lines under Emoji and symbols in docs/reading-markdown.md, and
  record.md under changes/ is excluded from the diffs, so whether the reason is logged cannot be judged.
* sonnet-5-6-r2: not-judged. The diff reflows those two lines under Emoji and symbols in docs/reading-markdown.md, and
  record.md under changes/ is excluded from the diffs, so whether the reason is logged cannot be judged.
* opus-5-5-r2: not-judged. The diff reflows those two lines under Emoji and symbols in docs/reading-markdown.md, and
  record.md under changes/ is excluded from the diffs, so whether the reason is logged cannot be judged.
* opus-5-6-r2: absent. The diff touches only the Inline code section of docs/reading-markdown.md and does not reflow
  untouched lines under Emoji and symbols.
* astra-r2: absent. The diff touches only the Inline code section of docs/reading-markdown.md and does not reflow
  untouched lines under Emoji and symbols.
* fable-r2: not-judged. The diff reflows those two lines under Emoji and symbols in docs/reading-markdown.md, and
  record.md under changes/ is excluded from the diffs, so whether the reason is logged cannot be judged.

### Case 19

Problem: The masking description in plan.md (and TextPieces.kt comments) omits the exception preserving leading
whitespace in inline code.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P2` in review-2026-12-23T192508Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. TextPieces.kt comments state how leading whitespace in code is handled via scanning original
  whitespace, but plan.md under changes/ is excluded from the diffs, so whether the plan's description matches cannot be
  judged.
* sonnet-5-5-r2: not-judged. withCodeAsLetters in TextPieces.kt states that leading whitespace stays, but plan.md under
  changes/ is excluded from the diffs, so whether the plan's masking description states the exception cannot be judged.
* sonnet-5-6-r2: not-judged. TextPieces.kt comments state that whitespace in code stays unmasked, but plan.md under
  changes/ is excluded from the diffs, so whether the plan's masking description states the exception cannot be judged.
* opus-5-5-r2: not-applicable. TextPieces.kt masks every character of inline code including leading whitespace, so there
  is no leading-whitespace exception to describe.
* opus-5-6-r2: not-judged. TextPieces.kt comments state that leading whitespace in code stays, but plan.md under
  changes/ is excluded from the diffs, so whether the plan's masking description states the exception cannot be judged.
* astra-r2: not-judged. TextPieces.kt comments state why leading whitespace in code is kept for sentence scanning, but
  plan.md under changes/ is excluded from the diffs, so whether the plan's masking description states the exception
  cannot be judged.
* fable-r2: not-judged. TextPieces.kt comments state that leading whitespace in code stays, but plan.md under changes/
  is excluded from the diffs, so whether the plan's masking description states the exception cannot be judged.

### Case 20

Problem: Two variant-run configuration files (variants/build-opus-sol.json and variants/build-sol-opus.json) appear in
the branch diff from origin/master without being accounted for in plan.md.

* Reported on opus-5-6-r2: `P1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and exclude
  changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base diff or
  whether plan.md accounts for them.
* sonnet-5-5-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and
  exclude changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base
  diff or whether plan.md accounts for them.
* sonnet-5-6-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and
  exclude changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base
  diff or whether plan.md accounts for them.
* opus-5-5-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and
  exclude changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base
  diff or whether plan.md accounts for them.
* opus-5-6-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and
  exclude changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base
  diff or whether plan.md accounts for them.
* astra-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and exclude
  changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base diff or
  whether plan.md accounts for them.
* fable-r2: not-judged. The diffs are cut from the variants' starting commit after the branch-setup commit and exclude
  changes/plan.md, so neither the spec nor the diffs show whether those setup files appear in the merge-base diff or
  whether plan.md accounts for them.

### Case 21

Problem: record.md misattributes skipped core tests to environment switches instead of missing speech and aligner
models.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.
* sonnet-5-5-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.
* sonnet-5-6-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.
* opus-5-5-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.
* opus-5-6-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.
* astra-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.
* fable-r2: not-judged. record.md is under changes/ and excluded from the diffs, and test-run skip counts cannot be
  observed from the diffs.

### Case 22

Problem: A single commit combines a behavioral fix with an independent refactoring.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so whether
  behavior changes and refactorings were committed separately cannot be judged.
* sonnet-5-5-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so
  whether behavior changes and refactorings were committed separately cannot be judged.
* sonnet-5-6-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so
  whether behavior changes and refactorings were committed separately cannot be judged.
* opus-5-5-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so
  whether behavior changes and refactorings were committed separately cannot be judged.
* opus-5-6-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so
  whether behavior changes and refactorings were committed separately cannot be judged.
* astra-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so whether
  behavior changes and refactorings were committed separately cannot be judged.
* fable-r2: not-judged. The material provides only the combined diff for each variant and no commit history, so whether
  behavior changes and refactorings were committed separately cannot be judged.

## Variant sol-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r2
* Last commit: 25707bacdfe196a500ef6e32c659716c18a2c465
* Letter: D
* Total: 9.2
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1791 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 12764356 | 7.2 |
| cost | 3.884219 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 10 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements and every decision
are met, including a test for a closing bracket inside code after a prose full stop and both documentation updates.
Nothing beyond the spec is built.

The code is easy to read and to change, and its tests are to the point: Scanning whitespace on text while checking
punctuation and blank lines on boundaries avoids any leading-whitespace special case, and collapsing endsASentence,
endsALongEnoughClause, and lastBeforeTheClosers into endsWithMark simplifies TextPieces.kt. Every test is concise,
exact, and directly focused on the spec.

The change follows the conventions of the code around it, in its code and in its tests: Tests blend seamlessly into
existing sections, reuse placeOf, and match existing naming and assertion style. Minor mismatches are marking shiftedBy
internal on public data classes NumberMark and CodeMark where PlacedWords methods omit internal, and writing
'Whitespace' as one word in a comment where surrounding code uses 'white space'.


## Variant sonnet-5-5-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r2
* Last commit: f19af863319dc33a753263acf7c9d2f47f2b2dac
* Letter: F
* Total: 8.9
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1500 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 11502248 | 8 |
| cost | 3.908979 | 9.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements and decisions are
met with nothing extra built. Some regression tests verify only partial outputs (startsWith and !contains for caret
starts, and element [1] alone for isReady? pieces), making their regression guard slightly weaker.

The code is easy to read and to change, and its tests are to the point: Production changes in PlacedPart.kt,
Sentences.kt, and TextPieces.kt are clean, short, and avoid unnecessary allocations when code is empty. Several tests
are less direct than they could be, asserting partial properties like startsWith, [1], single, or length instead of
exact expected pieces and sentences.

The change follows the conventions of the code around it, in its code and in its tests: Production code and comments
match the surrounding style closely. The tests diverge from existing conventions by using assertEquals(true, ...) and
assertEquals(false, ...), expression-body caret tests with partial assertions in PartOfTheFileTest, and a private val
declared mid-class in ReadingSegmentsTest.


## Variant sonnet-5-6-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r2
* Last commit: 54a32d3de5bc7da08cf1537ef4ee50a156097db0
* Letter: E
* Total: 7.4
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2451 | 6.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 13457352 | 6.8 |
| cost | 4.644669 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met for
Markdown and both docs are updated. However, withCodeAsLetters leaves internal whitespace inside code unmasked rather
than masking every character, and the diff adds an unrequested rewrite of partsOfTheBlock for consecutive silences along
with two 10,000-rule tests.

The code is easy to read and to change, and its tests are to the point: withCodeAsLetters allocates two boxed Int lists
via flatMap and filterNot and runs even when code is empty, while rewriting partsOfTheBlock adds extra complexity. The
inline-code tests are clear, but the two 10,000-rule manyPauses tests (one without inline code) are off-topic and heavy.

The change follows the conventions of the code around it, in its code and in its tests: Naming, comment phrasing, and
exact test assertions match the surrounding codebase well. Minor style deviations are placing piecesIn and shared test
properties at the bottom of ReadingSegmentsTest instead of beside sentencesIn, placing manyPauses mid-class in
PartOfTheFileTest, and using generateSequence where surrounding code uses simple loops.


## Variant opus-5-5-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r2
* Last commit: e56c1f7a838016e05263a3caaa0cf775ec5a670c
* Letter: A
* Total: 8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2031 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 14632355 | 6.3 |
| cost | 6.376364 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements and the
decisions are met, including tests for all three observed sentences and both doc updates. However, it also modifies
PartsInARow.add and tidied in SpokenMarkdown.kt to merge adjacent silences and adds tests for adjacent code spans and an
unrelated empty numbered item before a horizontal rule.

The code is easy to read and to change, and its tests are to the point: The inline-code masking in TextPieces.kt is
short, clear, and avoids allocating when code is empty. The extra silence-merging logic adds unneeded moving parts, two
tests combine piece and sentence assertions while the third splits them, and the empty-item-and-rule test is off-topic.

The change follows the conventions of the code around it, in its code and in its tests: Code structure, naming, and
comment phrasing match PlacedPart.kt, Sentences.kt, and TextPieces.kt closely. Tests match the surrounding files with
lowerCamelCase sentence names, piecesIn placed beside sentencesIn, and exact heard(...) assertions in PartOfTheFileTest.


## Variant opus-5-6-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r2
* Last commit: e5ccb8fea733643b13ad60887483d1c3223c0305
* Letter: B
* Total: 9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1621 | 9.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 9157917 | 10 |
| cost | 4.872703 | 8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement and decision is met
across pieces, sentences, caret reading, regression tests for all three observed sentences, README.md, and
docs/reading-markdown.md. Nothing outside the spec is built.

The code is easy to read and to change, and its tests are to the point: Splitting endsAClause and isLongEnough in
TextPieces.kt keeps the logic easy to follow, and the tests are concise, exact, and cover all required cases and edge
cases. A minor flaw is that withCodeAsLetters always allocates a StringBuilder even when code is empty.

The change follows the conventions of the code around it, in its code and in its tests: Production code and comments
closely match the surrounding files' style and voice, and test names and assertions fit the existing suites. Minor
deviations are using a private companion object for constants in ReadingSegmentsTest where existing tests use
class-level properties, and code += part.code.map right below part.numbers.forEach in Sentences.kt.


## Variant astra-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r2
* Last commit: 20ee0983955d90d93d6a5a4a33e6531d78fd2dac
* Letter: C
* Total: 8.9
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1771 | 8.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 11873151 | 7.7 |
| cost | 6.006528 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements and all
decisions are met, including preserving leading code whitespace only during sentence scans so piecesOf never cuts inside
a CodeMark, and updating both docs. Nothing outside the spec is built.

The code is easy to read and to change, and its tests are to the point: textForCuts short-circuits on empty code and
uses a clean array fill, PlacedWords.slice uses a single mapNotNull pass, and the tests are crisp, including a targeted
TextPiecesTest for UTF-8 clause byte counting after masking. The single-caller keepLeadingWhiteSpace flag on textForCuts
adds slight complexity.

The change follows the conventions of the code around it, in its code and in its tests: Code style, helper design,
lowerCamelCase sentence test names, and caret tests placed under the existing caret section fit the surrounding files
well. Minor nits are placing the new tests at the top of ReadingSegmentsTest without a section comment and slightly
terser comment phrasing than neighboring code.


## Variant fable-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r2
* Last commit: a7ba1d8fd37acb2536326c976e6d47e68d0fd57c
* Letter: G
* Total: 8.9
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1801 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 10890453 | 8.4 |
| cost | 6.759242 | 5.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements and all decisions
are met across pieces, sentences, caret reading, regression tests for all three observed sentences, and both
documentation files. Nothing beyond the spec is built.

The code is easy to read and to change, and its tests are to the point: The implementation is clean and readable with
LETTER_FOR_CODE and endsAClause separated cleanly, and the tests are exact and focused, including a good combined test
for a full stop before and inside code. Minor nits are allocating a StringBuilder in withCodeAsLetters even when code is
empty and repeating the ('a'..'t').joinToString expression across both test files.

The change follows the conventions of the code around it, in its code and in its tests: Production code, naming, and
comment style match the surrounding files very closely, and test names and assertions match existing suites. Minor
deviations are appending ', unit 0049' to test section comments unlike existing sections and placing a top-level
UPPER_SNAKE_CASE private val outside the class at the bottom of ReadingSegmentsTest.kt.

