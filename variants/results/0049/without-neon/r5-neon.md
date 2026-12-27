# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sonnet-5-5-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.4 | sonnet-5-5-r5 |
| 2 | 8.5 | opus-5-6-r5 |
| 3 | 8.1 | sonnet-5-6-r5 |
| 4 | 8 | sol-r5 |
| 5 | 7.8 | fable-r5 |
| 6 | 7.6 | opus-5-5-r5, astra-r5 |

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
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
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
| 1 | yes | sol-r5, fable-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5 | sonnet-5-5-r5, opus-5-6-r5 |
| 2 | yes | sonnet-5-6-r5, astra-r5, opus-5-6-r5, sonnet-5-5-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, fable-r5 |
| 3 | yes | opus-5-5-r5 | sonnet-5-6-r5, astra-r5, fable-r5 |
| 4 | yes | fable-r5, opus-5-6-r5, sonnet-5-5-r5 | opus-5-5-r5 |
| 5 | yes | sonnet-5-6-r5, sonnet-5-5-r5 | opus-5-5-r5 |
| 6 | yes | sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 7 | no | opus-5-6-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 8 | yes | sol-r5, astra-r5 | sol-r5, opus-5-6-r5, astra-r5 |
| 9 | no | sol-r5 | - |
| 10 | no | sol-r5 | fable-r5 |
| 11 | no | astra-r5 | - |
| 12 | yes | opus-5-5-r5 | - |
| 13 | yes | sonnet-5-5-r5 | sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 14 | no | sol-r5 | - |
| 15 | no | sol-r5, fable-r5 | - |
| 16 | no | fable-r5, sonnet-5-6-r5 | - |
| 17 | no | opus-5-5-r5 | - |

### Case 1

Problem: Masking leading whitespace of an inline code span hides a sentence end in prose directly before the code span
(for example, a full stop after a closing backtick followed by a code span that begins with a space).

* Reported on sol-r5: `S1` in review-2026-12-24T071907Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S1` in review-2026-12-24T073423Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S1` in review-2026-12-24T065627Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-24T074417Z-openai-gpt-6.2-sol.md
* sol-r5: absent. In TextPieces.kt, piecesAtSentencesAndBlocks tracks codeStartsWithWhiteSpace and checks sentence and
  clause boundaries at the start of a code span that begins with whitespace, preserving the cut after a preceding prose
  sentence end; covered by tests in PartOfTheFileTest.kt, ReadingSegmentsTest.kt and TextPiecesTest.kt.
* sonnet-5-5-r5: present. In TextPieces.kt, lookedAt fills every character in mark.start until mark.end with 'a',
  masking leading whitespace of a code span and hiding a prose sentence end immediately before it.
* sonnet-5-6-r5: absent. In TextPieces.kt, withCodeAsAWord advances start past leading whitespace in each CodeMark
  before filling with 'a', so leading whitespace remains visible to endsASentence; covered by tests in
  PartOfTheFileTest.kt and ReadingSegmentsTest.kt.
* opus-5-5-r5: absent. In TextPieces.kt, standInForCode replaces whitespace in inline code with an en space ('\u2002'),
  which isWhitespace() recognizes as whitespace after a preceding prose sentence end; covered by tests in
  PartOfTheFileTest.kt and ReadingSegmentsTest.kt.
* opus-5-6-r5: present. In TextPieces.kt, withCodeAsAWord replaces every character in mark.start until mark.end with
  LETTER_IN_PLACE_OF_CODE ('a'), masking leading whitespace of a code span and hiding a prose sentence end immediately
  before it.
* astra-r5: absent. In TextPieces.kt, textForCuts preserves leading whitespace of inline code when keepLeadingSpace is
  true (used by sentencesOf), so a prose full stop before code starting with whitespace still ends the sentence for both
  highlight and caret; covered by ReadingSegmentsTest.kt.
* fable-r5: absent. In TextPieces.kt, withCodeAsLetters starts replacing characters only from the first non-whitespace
  character of each CodeMark, so leading whitespace remains whitespace for the sentence scan; covered by tests in
  PartOfTheFileTest.kt and ReadingSegmentsTest.kt.

### Case 2

Problem: partsOfTheBlock in Sentences.kt crosses only a single PlacedSilence between PlacedWords of the same block, so a
caret reading before tidying splits the block across two adjacent inline code spans and skips the first span.

* Reported on sonnet-5-6-r5: `S1` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S1` in review-2026-12-24T074417Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S1` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S1` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* sol-r5: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits across two consecutive silences between adjacent inline code spans.
* sonnet-5-5-r5: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence
  and splits across two consecutive silences between adjacent inline code spans.
* sonnet-5-6-r5: absent. Sentences.kt updates partsOfTheBlock using wordsBeyond to skip any number of consecutive
  silences and stop when the next PlacedWords belongs to another block; covered by PartOfTheFileTest.kt.
* opus-5-5-r5: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits across two consecutive silences between adjacent inline code spans.
* opus-5-6-r5: absent. Sentences.kt updates partsOfTheBlock with nextOfTheBlock skipping all consecutive PlacedSilence
  parts before checking the block of the next PlacedWords; covered by PartOfTheFileTest.kt.
* astra-r5: absent. Sentences.kt updates partsOfTheBlock so canCross traverses any run of PlacedSilence parts while
  stopping at PlacedWords of another block; covered by ReadingSegmentsTest.kt.
* fable-r5: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits across two consecutive silences between adjacent inline code spans.

### Case 3

Problem: Keeping literal space characters unmasked inside a whitespace-only inline code span between two soft line
breaks joins the two line breaks into a whitespace run that holdsABlankLine treats as a blank line, falsely splitting
the sentence.

* Reported on opus-5-5-r5: `S2` in review-2026-12-24T070609Z-openai-gpt-6.2-sol.md
* sol-r5: absent. In TextPieces.kt, textWithCodeAsLetters replaces every character of the code span with 'a' in
  scanText, so the two soft line breaks around a whitespace-only code span are never joined into one whitespace run.
* sonnet-5-5-r5: absent. In TextPieces.kt, lookedAt replaces every character of the code span with 'a', separating the
  two soft line breaks so holdsABlankLine is not triggered.
* sonnet-5-6-r5: present. In TextPieces.kt, withCodeAsAWord skips leading whitespace before filling with 'a'; for a
  single-space code span between two soft line breaks, start reaches mark.end so the space stays ' ', joining the line
  breaks into "\n \n" and triggering holdsABlankLine.
* opus-5-5-r5: absent. In TextPieces.kt, standInForCode replaces whitespace in inline code with an en space ('\u2002'),
  which holdsABlankLine does not pass over between line breaks; covered by tests in PartOfTheFileTest.kt and
  ReadingSegmentsTest.kt.
* opus-5-6-r5: absent. In TextPieces.kt, withCodeAsAWord replaces every character of the code span with 'a', separating
  the two soft line breaks so holdsABlankLine is not triggered.
* astra-r5: present. In TextPieces.kt, sentencesOf calls textForCuts with keepLeadingSpace = true, which skips all
  leading whitespace; for a single-space code span between two soft line breaks, the space stays ' ' in forCuts,
  producing "\n \n" and triggering holdsABlankLine.
* fable-r5: present. In TextPieces.kt, withCodeAsLetters leaves leading whitespace unchanged; for a single-space code
  span between two soft line breaks, firstOfTheCode equals mark.end so the space stays ' ' in marks, producing "\n \n"
  and triggering holdsABlankLine.

### Case 4

Problem: CodeMark offset shifting is duplicated in PlacedWords.plus and sentenceStartsOf instead of being defined once
on CodeMark.

* Reported on fable-r5: `C1` in review-2026-12-24T073423Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `C1` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* sol-r5: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and sentenceStartsOf in
  Sentences.kt call it.
* sonnet-5-5-r5: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and sentenceStartsOf in
  Sentences.kt call it.
* sonnet-5-6-r5: absent. PlacedPart.kt defines CodeMark.shiftedBy and PlacedWords.plus, PlacedWords.slice and
  sentenceStartsOf in Sentences.kt call it.
* opus-5-5-r5: present. CodeMark has no shifting operation: PlacedWords.plus in PlacedPart.kt constructs
  CodeMark(it.start + text.length, it.end + text.length) and sentenceStartsOf in Sentences.kt separately constructs
  CodeMark(passed + it.start, passed + it.end).
* opus-5-6-r5: absent. PlacedPart.kt defines CodeMark.shiftedBy and PlacedWords.plus, PlacedWords.slice and
  sentenceStartsOf in Sentences.kt call it.
* astra-r5: absent. PlacedPart.kt defines CodeMark.shiftedBy and PlacedWords.plus, PlacedWords.slice and
  sentenceStartsOf in Sentences.kt call it.
* fable-r5: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and sentenceStartsOf in
  Sentences.kt call it.

### Case 5

Problem: Piece and sentence assertions for the observed-behavior examples (specifically a.b. c and the long comma code
span) are combined in single tests so a baseline piece failure prevents the sentence assertion from running
independently.

* Reported on sonnet-5-6-r5: `P1` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* sol-r5: absent. ReadingSegmentsTest.kt has six separate tests covering pieces and sentences independently for each of
  the three observed-behavior examples.
* sonnet-5-5-r5: absent. ReadingSegmentsTest.kt has six separate tests covering pieces and sentences independently for
  each of the three observed-behavior examples.
* sonnet-5-6-r5: absent. ReadingSegmentsTest.kt has six separate tests covering pieces and sentences independently for
  each of the three observed-behavior examples.
* opus-5-5-r5: present. In ReadingSegmentsTest.kt, aFullStopBeforeWhiteSpaceInInlineCodeEndsNoSentenceAndCutsNoPiece and
  aCommaInLongInlineCodeCutsNoPiece each assert piecesIn before sentencesIn inside the same test method, so a baseline
  piece failure stops execution before the sentence assertion.
* opus-5-6-r5: absent. ReadingSegmentsTest.kt has six separate tests covering pieces and sentences independently for
  each of the three observed-behavior examples.
* astra-r5: absent. ReadingSegmentsTest.kt has six separate tests covering pieces and sentences independently for each
  of the three observed-behavior examples.
* fable-r5: absent. ReadingSegmentsTest.kt has six separate tests covering pieces and sentences independently for each
  of the three observed-behavior examples.

### Case 6

Problem: No test exercises the offset shift of code marks in PlacedWords.plus because the numbered-item test uses "1.
`foo? bar`" where an unshifted CodeMark(0, 8) still covers the question mark and space in "1, foo? bar".

* Reported on sonnet-5-6-r5: `C1` in review-2026-12-24T070644Z-claude-opus-5-5.md
* sol-r5: present. ReadingSegmentsTest.kt only tests a numbered item starting with inline code via "1. `foo? bar` is it.
  Next.", where unshifted CodeMark(0, 8) covers "1, foo? " and masks the question mark; no other test joins words before
  inline code.
* sonnet-5-5-r5: present. ReadingSegmentsTest.kt only tests a numbered item starting with inline code via "1. `foo? bar`
  is it. Next.", where unshifted CodeMark(0, 8) covers "1, foo? " and masks the question mark; no other test joins words
  before inline code.
* sonnet-5-6-r5: absent. ReadingSegmentsTest.kt adds theMarkOfInlineCodeThatStartsAnItemIsMovedAlongByTheNumber with "1.
  `a b. c` now.", where the full stop and space lie past index 6 and fail if PlacedWords.plus omits the shift.
* opus-5-5-r5: present. ReadingSegmentsTest.kt only tests a numbered item starting with inline code via "1. `foo? bar`
  is it. Next.", where unshifted CodeMark(0, 8) still masks the question mark at index 6; no other test joins words
  before inline code.
* opus-5-6-r5: present. ReadingSegmentsTest.kt only tests a numbered item starting with inline code via "1. `foo? bar`
  is it. Next.", where unshifted CodeMark(0, 8) covers "1, foo? " and masks the question mark; no other test joins words
  before inline code.
* astra-r5: present. ReadingSegmentsTest.kt only tests a numbered item starting with inline code via "1. `foo? bar` is
  it. Next.", where unshifted CodeMark(0, 8) covers "1, foo? " and masks the question mark; no other test joins words
  before inline code.
* fable-r5: present. ReadingSegmentsTest.kt only tests a numbered item starting with inline code via "1. `foo? bar` is
  it. Next.", where unshifted CodeMark(0, 8) covers "1, foo? " and masks the question mark; no other test joins words
  before inline code.

### Case 7

Problem: The piece-limit regression test uses four-byte repetitions ("ab, ") so byte 400 already falls on a space,
failing to distinguish backing up to preceding whitespace from cutting straight at byte 400.

* Reported on opus-5-6-r5: `C2` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* sol-r5: present. In ReadingSegmentsTest.kt, thePieceLimitStillCutsInlineCodeAtWhiteSpace uses "ab, ".repeat(100) for
  firstPiece, so byte 400 is already a space.
* sonnet-5-5-r5: absent. In ReadingSegmentsTest.kt, longInlineCodeIsStillCutAtTheLimitOfAPieceAtWhiteSpace uses six-byte
  repetitions ("\"ab, \"".repeat(150) + "c") so byte 400 is a comma rather than a space, and asserts each non-final
  piece ends with ' ' within 400 bytes.
* sonnet-5-6-r5: present. In ReadingSegmentsTest.kt, longInlineCodeIsCutOnlyAtTheLimitOfAPiece uses "ab, ".repeat(150) +
  "c", so byte 400 is already a space.
* opus-5-5-r5: present. In ReadingSegmentsTest.kt, inlineCodeLongerThanAPieceIsCutAtWhiteSpaceWithinTheLimit uses "ab,
  ".repeat(150) + "c", so byte 400 is already a space.
* opus-5-6-r5: absent. In ReadingSegmentsTest.kt, inlineCodeLongerThanAPieceIsCutOnlyAtTheLimitAtWhiteSpace uses
  seven-byte repetitions ("abcde, ".repeat(100) + "c") so byte 400 falls inside a word and asserts a 399-byte first
  piece cut at the preceding space.
* astra-r5: present. In ReadingSegmentsTest.kt, longCodeIsCutAtWhiteSpaceAtTheByteLimit uses "ab, ".repeat(150) + "c"
  and asserts code.take(400), so byte 400 is already a space.
* fable-r5: present. In ReadingSegmentsTest.kt, inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpace uses "ab,
  ".repeat(150) + "c", so byte 400 is already a space.

### Case 8

Problem: README.md and docs/reading-markdown.md were wrapped by hand instead of running npx agentrite wrap on the
changed Markdown files, leaving lines over 120 characters unwrapped and an uneven hand-broken line in README.md.

* Reported on sol-r5: `C1` in review-2026-12-24T064040Z-claude-opus-5-5.md
* Reported on astra-r5: `C1` in review-2026-12-24T073239Z-claude-opus-5-5.md
* sol-r5: present. The diff touches only two lines of README.md (leaving line 50 at 96 characters) and three lines of
  docs/reading-markdown.md, without wrapping the existing over-length lines in either file as npx agentrite wrap does.
* sonnet-5-5-r5: absent. The diff wraps all over-length lines across both README.md and docs/reading-markdown.md as npx
  agentrite wrap produces.
* sonnet-5-6-r5: absent. The diff wraps all over-length lines across both README.md and docs/reading-markdown.md as npx
  agentrite wrap produces.
* opus-5-5-r5: absent. The diff wraps all over-length lines across both README.md and docs/reading-markdown.md as npx
  agentrite wrap produces.
* opus-5-6-r5: present. The diff touches only two lines of README.md (breaking before "A caret" at 115 characters rather
  than wrapping the full file) and three lines of docs/reading-markdown.md, leaving all pre-existing over-length lines
  in both files unwrapped.
* astra-r5: present. The diff touches only two lines of README.md (leaving line 50 at 96 characters) and two lines of
  docs/reading-markdown.md, without wrapping the existing over-length lines in either file as npx agentrite wrap does.
* fable-r5: absent. The diff wraps all over-length lines across both README.md and docs/reading-markdown.md as npx
  agentrite wrap produces.

### Case 9

Problem: The comment on PlacedWords.slice drops the description of the half-open character range it returns and speaks
only in terms of a selection caller.

* Reported on sol-r5: `C2` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: absent. PlacedPart.kt restores the half-open range description ("The characters from start up to and not
  including end") and describes code marks being cut to the slice without assuming a selection caller.
* sonnet-5-5-r5: absent. PlacedPart.kt retains "The characters from start up to and not including end, whose number
  marks are those that lie within them" and mentions a selection only as the reason partial code marks are kept.
* sonnet-5-6-r5: absent. PlacedPart.kt retains "The characters from start up to and not including end, whose number
  marks are those that lie within them" and mentions a selection only as the reason code marks are cut to the slice.
* opus-5-5-r5: absent. PlacedPart.kt retains "The characters from start up to and not including end, whose number marks
  are those that lie within them" and mentions a selection only as the reason partial code marks are kept.
* opus-5-6-r5: absent. PlacedPart.kt retains "The characters from start up to and not including end, whose number marks
  are those that lie within them" and mentions a selection only as the reason partial code marks are kept.
* astra-r5: absent. PlacedPart.kt keeps the original comment stating the half-open range without assuming a selection
  caller.
* fable-r5: absent. PlacedPart.kt retains "The characters from start up to and not including end, whose number marks are
  those that lie within them" and mentions a selection only as the reason partial code marks are kept.

### Case 10

Problem: The local variable holding the masked text string in piecesAtSentencesAndBlocks has a misleading name that
names what is looked for (such as boundaries or marks) rather than the text itself.

* Reported on sol-r5: `C3` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: absent. In TextPieces.kt, the local variable is named scanText, which accurately names the text copy being
  scanned.
* sonnet-5-5-r5: absent. In TextPieces.kt, the local variable is named looked, describing the text copy looked at by the
  cuts.
* sonnet-5-6-r5: absent. In TextPieces.kt, the local variable is named withCodeAsAWord, which describes the transformed
  text it holds.
* opus-5-5-r5: absent. In TextPieces.kt, the local variable is named seen, matching the comment describing the copy of
  the text that the cuts see.
* opus-5-6-r5: absent. In TextPieces.kt, the local variable is named searched, describing the text copy searched for
  cuts.
* astra-r5: absent. In TextPieces.kt, the local variable is named forCuts, describing the text copy prepared for cuts.
* fable-r5: present. In TextPieces.kt, the local variable holding the masked text string returned by withCodeAsLetters
  is named marks, which names marks rather than the text copy passed to endsASentence and endsAClause.

### Case 11

Problem: The masking helper in TextPieces.kt lacks a comment explaining why inline code characters are replaced by a
letter.

* Reported on astra-r5: `C2` in review-2026-12-24T073239Z-claude-opus-5-5.md
* sol-r5: absent. In TextPieces.kt, textWithCodeAsLetters has a comment explaining that letters keep the same offsets
  while hiding whitespace, punctuation and closers from the boundary scan.
* sonnet-5-5-r5: absent. In TextPieces.kt, piecesAtSentencesAndBlocks has a comment explaining that looking at each
  character of inline code as a letter makes it one word whose whitespace offers no cut, whose marks end nothing, and
  where looking back past closers stops at its last character.
* sonnet-5-6-r5: absent. In TextPieces.kt, withCodeAsAWord has a comment explaining that replacing code characters with
  a letter means its whitespace offers no cut, its marks end nothing, and looking back past closers stops at its last
  character.
* opus-5-5-r5: absent. In TextPieces.kt, piecesAtSentencesAndBlocks has a comment explaining that replacing
  non-whitespace inline code characters with a letter ensures its marks end nothing and looking back past closers stops
  at its last character.
* opus-5-6-r5: absent. In TextPieces.kt, both LETTER_IN_PLACE_OF_CODE and withCodeAsAWord have comments explaining that
  a letter is neither whitespace nor an ending or closing mark.
* astra-r5: absent. In TextPieces.kt, textForCuts has a comment explaining that a letter is neither whitespace, a
  sentence or clause end nor a closer, so the code acts as one word and looking back past closers stops at its last
  character.
* fable-r5: absent. In TextPieces.kt, CODE_LETTER has a comment explaining that a letter is neither whitespace nor a
  mark that ends or closes anything.

### Case 12

Problem: The inline-code masking helper in TextPieces.kt nests three levels deep (a conditional inside two nested
loops), breaking the two-level nesting limit.

* Reported on opus-5-5-r5: `C1` in review-2026-12-24T070609Z-openai-gpt-6.2-sol.md
* sol-r5: absent. In TextPieces.kt, textWithCodeAsLetters uses a single for loop calling letters.fill, one level deep.
* sonnet-5-5-r5: absent. In TextPieces.kt, lookedAt uses a single forEach calling characters.fill, one level deep.
* sonnet-5-6-r5: absent. In TextPieces.kt, withCodeAsAWord nests two levels (forEach containing a while loop).
* opus-5-5-r5: absent. In TextPieces.kt, withCodeAsLetters extracts the whitespace check into standInForCode, leaving
  two levels of loop nesting.
* opus-5-6-r5: absent. In TextPieces.kt, withCodeAsAWord nests two levels (a for loop over marks containing an inner for
  loop).
* astra-r5: absent. In TextPieces.kt, textForCuts nests two levels (a for loop over marks containing a while loop).
* fable-r5: absent. In TextPieces.kt, withCodeAsLetters nests at most two levels (an outer for loop over code marks with
  an inner firstOrNull and an inner for loop).

### Case 13

Problem: New comment lines in Sentences.kt or TextPieces.kt exceed the 120-character line length of those files.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-24T071846Z-claude-opus-5-5.md
* sol-r5: absent. Every added line in Sentences.kt and TextPieces.kt is at most 120 characters.
* sonnet-5-5-r5: absent. Every added line in Sentences.kt and TextPieces.kt is at most 120 characters.
* sonnet-5-6-r5: present. In TextPieces.kt, two new comment lines (above piecesOf and above withCodeAsAWord) are 122
  characters long (and two code lines in Sentences.kt are 127 and 122 characters).
* opus-5-5-r5: present. In TextPieces.kt, two new comment lines above piecesOf are 122 and 121 characters long.
* opus-5-6-r5: present. In Sentences.kt, the new comment line above partsOfTheBlock is 123 characters long, and in
  TextPieces.kt two new comment lines above piecesOf are 122 and 121 characters long (plus a 133-character code line).
* astra-r5: present. In TextPieces.kt, the new comment line above piecesOf is 132 characters long.
* fable-r5: present. In TextPieces.kt, the new comment line above sentencesOf is 121 characters long (and a new
  condition line in piecesAtSentencesAndBlocks is 130 characters).

### Case 14

Problem: Two experimental review-definition files under variants/ appear in the variant branch diff without being
accounted for in plan.md.

* Reported on sol-r5: `P1` in review-2026-12-24T071907Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `P1` in review-2026-12-24T072437Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the material.
* sonnet-5-5-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the
  material.
* sonnet-5-6-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the
  material.
* opus-5-5-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the material.
* opus-5-6-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the material.
* astra-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the material.
* fable-r5: not-judged. Neither plan.md nor the branch commit history or variants/ directory appears in the material.

### Case 15

Problem: The list of files in plan.md omits TextPiecesTest.kt even though the change adds tests to it.

* Reported on sol-r5: `P2` in review-2026-12-24T072437Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `P2` in review-2026-12-24T074827Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. The diff modifies TextPiecesTest.kt, but plan.md under changes/ is not included in the material.
* sonnet-5-5-r5: not-applicable. The diff does not modify TextPiecesTest.kt.
* sonnet-5-6-r5: not-applicable. The diff does not modify TextPiecesTest.kt.
* opus-5-5-r5: not-applicable. The diff does not modify TextPiecesTest.kt.
* opus-5-6-r5: not-applicable. The diff does not modify TextPiecesTest.kt.
* astra-r5: not-applicable. The diff does not modify TextPiecesTest.kt.
* fable-r5: not-judged. The diff modifies TextPiecesTest.kt, but plan.md under changes/ is not included in the material.

### Case 16

Problem: The approach section of plan.md still states that all inline-code whitespace is masked, contradicting the
leading-whitespace exception in the implementation.

* Reported on fable-r5: `P1` in review-2026-12-24T074147Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P2` in review-2026-12-24T065648Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The diff adds leading-whitespace handling in TextPieces.kt, but plan.md under changes/ is not
  included in the material.
* sonnet-5-5-r5: not-applicable. The diff masks every character of inline code to 'a' and has no leading-whitespace
  exception.
* sonnet-5-6-r5: not-judged. The diff preserves leading whitespace of inline code in TextPieces.kt, but plan.md under
  changes/ is not included in the material.
* opus-5-5-r5: not-judged. The diff preserves whitespace of inline code as en space in TextPieces.kt, but plan.md under
  changes/ is not included in the material.
* opus-5-6-r5: not-applicable. The diff masks every character of inline code to a letter and has no leading-whitespace
  exception.
* astra-r5: not-judged. The diff preserves leading whitespace of inline code for sentences in TextPieces.kt, but plan.md
  under changes/ is not included in the material.
* fable-r5: not-judged. The diff preserves leading whitespace of inline code in TextPieces.kt, but plan.md under
  changes/ is not included in the material.

### Case 17

Problem: The selection task in plan.md still names the wrong expected piece ("two. three" instead of "two. three,").

* Reported on opus-5-5-r5: `P1` in review-2026-12-24T065627Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in the
  material.
* sonnet-5-5-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in
  the material.
* sonnet-5-6-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in
  the material.
* opus-5-5-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in
  the material.
* opus-5-6-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in
  the material.
* astra-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in the
  material.
* fable-r5: not-judged. ReadingSegmentsTest.kt expects "two. three,", and plan.md under changes/ is not included in the
  material.

## Variant sol-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r5
* Last commit: ca0ce67581ed6a251abf510884ecf40b5c8b3124
* Letter: A
* Total: 8
* Rank: 4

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
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, including
separate regression tests for every cut of the three observed sentences and updates to README.md and
docs/reading-markdown.md. However, it also builds unrequested special-case handling in TextPieces.kt
(codeStartsWithWhiteSpace) to let leading white space inside inline code end a sentence or clause after prose
punctuation.

The code is easy to read and to change, and its tests are to the point: PlacedPart.kt, Sentences.kt, and
SpokenMarkdown.kt are clean, but piecesAtSentencesAndBlocks in TextPieces.kt is harder to follow and modify because
codeStartsWithWhiteSpace adds a set lookup, a compound loop guard, and a manual index increment to avoid an infinite
loop. The tests are focused, though three cover the unrequested leading-white-space behavior and the piece-limit test
falls on an exact 400-byte boundary.

The change follows the conventions of the code around it, in its code and in its tests: The code and comments generally
match the project's plain-English style and keep Markdown diffs minimal. Minor departures include making shiftedBy
internal on the public CodeMark, naming the masked string scanText, and inserting the new tests near the top or middle
of ReadingSegmentsTest.kt and PartOfTheFileTest.kt rather than at the end of the relevant sections.


## Variant sonnet-5-5-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r5
* Last commit: 791c9d2e285c619e22a76eeb07846dc7c4a94632
* Letter: G
* Total: 9.4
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement of the spec is met
with nothing unrequested built: every character of inline code is masked as a letter in both cuts, UTF-8 clause length
and the 400-byte piece limit remain intact, all nine observed cuts have dedicated regression tests alongside edge-case
coverage, and both README.md and docs/reading-markdown.md are updated.

The code is easy to read and to change, and its tests are to the point: The change is minimal, clear, and easy to
maintain, short-circuiting when there is no inline code and using a simple fill in lookedAt, and the tests are concise
and effective including a multi-cut mid-word piece-limit test. The only minor blemish is the slightly awkward naming of
looked and lookedAt in TextPieces.kt.

The change follows the conventions of the code around it, in its code and in its tests: The code, plain-English
comments, end-of-file test sections, and Markdown wrapping follow the project's conventions closely. Minor deviations
are placing the piecesIn and sentenceTextsIn helpers at the bottom of ReadingSegmentsTest.kt rather than beside
segmentsOf and sentencesIn, and the slightly unidiomatic looked/lookedAt names.


## Variant sonnet-5-6-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r5
* Last commit: b97e92d6946fc9efa4669cf51a14ecd699c289a6
* Letter: C
* Total: 8.1
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2691 | 3.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13338793 | 6.9 |
| cost | 4.595188 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are satisfied for
the observed cases, surrounding text, piece limit, and both documentation files, and partsOfTheBlock in Sentences.kt is
also fixed for adjacent code spans. However, withCodeAsAWord skips leading white space inside code spans, an unrequested
exception that leaves a white-space-only code span unmasked and able to trigger a blank-line sentence cut between line
breaks.

The code is easy to read and to change, and its tests are to the point: The changes in PlacedPart.kt, SpokenMarkdown.kt
(wordsOfCode), Sentences.kt, and TextPieces.kt are clean and readable, and the tests are thorough and to the point,
including a test for shifting code marks past a list item number. Minor drawbacks are that withCodeAsAWord allocates a
character array even when code is empty, its leading-white-space skip adds a subtle edge case, and the piece-limit test
lands on an exact 400-byte multiple.

The change follows the conventions of the code around it, in its code and in its tests: The change closely matches the
surrounding codebase in naming, plain-English comments, helper placement (wordsOfCode beside wordsOf, piecesIn beside
sentencesIn), test structure, and Markdown wrapping.


## Variant opus-5-5-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r5
* Last commit: b2c4edb84aaae010481d8af86c0544f5bc47d9ed
* Letter: D
* Total: 7.6
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2302 | 4.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 11863434 | 7.8 |
| cost | 5.132386 | 6.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, including
both documentation updates, and a white-space-only code span between line breaks does not split the sentence. However,
it builds unrequested handling to preserve white space inside inline code via an en-space stand-in, and
ReadingSegmentsTest.kt combines the piece and sentence assertions for each observed sentence into one test instead of
keeping the already-passing cuts in separate tests.

The code is easy to read and to change, and its tests are to the point: PlacedPart.kt, Sentences.kt, and
SpokenMarkdown.kt are minimal and clear, and the tests are concise and include blank-line coverage. However, replacing
code white space with U+2002 in TextPieces.kt relies on holdsABlankLine not treating U+2002 as horizontal space while
Char.isWhitespace does, creating a subtle coupling that makes future changes riskier.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors NumberMark
directly, comments match the plain-English style of the codebase, piecesIn is placed alongside sentencesIn, new tests
sit cleanly at the end of the relevant sections, and the Markdown files are wrapped per process.md.


## Variant opus-5-6-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r5
* Last commit: b8b688ea2e6d2644660b4bf0c3ed4682f5784974
* Letter: F
* Total: 8.5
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met cleanly by
masking every character of inline code as a letter, with separate regression tests for all nine observed cuts and clear
updates to README.md and docs/reading-markdown.md. The only extra change beyond the spec's narrow scope is fixing
partsOfTheBlock in Sentences.kt for adjacent code spans, which directly guards sentence continuity across them.

The code is easy to read and to change, and its tests are to the point: The implementation is straightforward and easy
to modify across all files, with clean helpers (withCodeAsAWord, isLongEnoughForAClause, nextOfTheBlock), and the tests
are sharp and well chosen, including a 7-byte repeat in the piece-limit test that proves the cut falls back from
mid-word to white space. A minor nit is that withCodeAsAWord builds a StringBuilder even when code is empty.

The change follows the conventions of the code around it, in its code and in its tests: Naming, constants
(LETTER_IN_PLACE_OF_CODE alongside SENTENCE_ENDS), plain-English comments, helper placement (piecesIn next to
sentencesIn), and test placement at the end of ReadingSegmentsTest.kt and the caret section of PartOfTheFileTest.kt
match the surrounding codebase throughout.


## Variant astra-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r5
* Last commit: 904d0c173165fe6080ead0817784da98924a884c
* Letter: E
* Total: 7.6
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 1741 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10619444 | 8.7 |
| cost | 5.144308 | 6.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met for the
observed sentences, surrounding punctuation, piece limit, and documentation, and partsOfTheBlock is updated to cross
consecutive silences between adjacent code spans. However, textForCuts adds an unrequested keepLeadingSpace mode for
sentences that leaves white-space-only inline code unmasked, allowing a space-only code span between line breaks to
split a sentence.

The code is easy to read and to change, and its tests are to the point: PlacedPart.kt and the concise canCross logic in
Sentences.kt are easy to read, and the tests are focused and cover adjacent code spans and paragraph boundaries well.
Coupling keepLeadingSpace to !cutsAtClauses in TextPieces.kt slightly muddles two unrelated concerns, and the
piece-limit test lands on an exact 400-byte boundary.

The change follows the conventions of the code around it, in its code and in its tests: Production code matches the
surrounding style, but the test additions break file layout conventions: new tests and fields in ReadingSegmentsTest.kt
are placed at the very top of the class above segmentsOf and use an extension function ReadingSegments.pieces(), while
the new caret tests in PartOfTheFileTest.kt are placed above the selection section.


## Variant fable-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r5
* Last commit: 6a331bb560d1944fe75cdffbf784d88fb00b1579
* Letter: B
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1590 | 6.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10946500 | 8.5 |
| cost | 6.829203 | 5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are covered for
the observed sentences, surrounding punctuation, piece limit, and both documentation files. However, withCodeAsLetters
adds unrequested leading-white-space skipping that leaves a white-space-only inline code span unmasked, so a span of
spaces between two line breaks can still trigger a blank-line sentence cut.

The code is easy to read and to change, and its tests are to the point: The implementation across PlacedPart.kt,
Sentences.kt, and TextPieces.kt is clear and concise, short-circuiting when there are no code marks and checking clause
UTF-8 length on the original text. The tests are concise and include a targeted unit test in TextPiecesTest.kt for
multibyte UTF-8 clause lengths, with only minor points for the leading-white-space subtlety and an exact-multiple
piece-limit test.

The change follows the conventions of the code around it, in its code and in its tests: Code naming, plain-English
comments, helper placement (piecesIn next to sentencesIn), and test section placement at the end of PartOfTheFileTest.kt
and ReadingSegmentsTest.kt closely match the surrounding files, and the Markdown files are wrapped in line with
process.md.

