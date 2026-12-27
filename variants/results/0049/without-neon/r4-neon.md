# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.3 | sol-r4 |
| 2 | 9.1 | sonnet-5-6-r4, opus-5-6-r4 |
| 4 | 9 | astra-r4 |
| 5 | 8.6 | sonnet-5-5-r4, fable-r4 |
| 7 | 8.3 | opus-5-5-r4 |

## Without each criterion

* Without `time`: sol-r4
* Without `review-rounds`: sol-r4
* Without `open-findings`: opus-5-6-r4 (differs from the recommended)
* Without `checks`: sol-r4
* Without `tokens`: sol-r4
* Without `cost`: sol-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-r4, opus-5-6-r4 (differs
  from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r4

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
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
| 1 | yes | sonnet-5-5-r4, opus-5-5-r4, astra-r4, fable-r4, sonnet-5-6-r4, sol-r4, opus-5-6-r4 | - |
| 2 | yes | opus-5-5-r4, sonnet-5-6-r4 | sonnet-5-5-r4, opus-5-6-r4, fable-r4 |
| 3 | yes | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 4 | yes | sonnet-5-5-r4, opus-5-5-r4, fable-r4, sonnet-5-6-r4, opus-5-6-r4 | - |
| 5 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 6 | no | opus-5-5-r4 | sonnet-5-5-r4 |
| 7 | yes | opus-5-5-r4 | - |
| 8 | yes | opus-5-5-r4 | - |
| 9 | no | opus-5-5-r4 | - |
| 10 | no | sonnet-5-5-r4 | - |
| 11 | yes | astra-r4 | - |
| 12 | no | astra-r4 | - |
| 13 | no | sol-r4 | - |
| 14 | yes | sol-r4 | astra-r4 |
| 15 | yes | opus-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, fable-r4 |
| 16 | no | sonnet-5-5-r4 | sonnet-5-6-r4 |
| 17 | no | sonnet-5-5-r4, opus-5-5-r4 | - |
| 18 | no | sonnet-5-5-r4 | - |
| 19 | no | sonnet-5-5-r4, opus-5-5-r4, fable-r4, sonnet-5-6-r4 | - |
| 20 | yes | sonnet-5-5-r4 | - |
| 21 | no | opus-5-6-r4 | - |

### Case 1

Problem: Masking leading whitespace inside inline code removes a sentence cut after prose punctuation that immediately
precedes the code span.

* Reported on sonnet-5-5-r4: `S1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `S1` in review-2026-12-24T050120Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S1` in review-2026-12-24T052650Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-24T041809Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S1` in review-2026-12-24T041940Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* sol-r4: absent. piecesAtSentencesAndBlocks in TextPieces.kt finds whitespace in the original text while checking
  sentence and clause punctuation in forCuts, so leading code whitespace still allows a preceding prose sentence end to
  cut.
* sonnet-5-5-r4: absent. withCodeAsLetters in TextPieces.kt starts filling letters at the first non-whitespace character
  of each CodeMark, leaving leading code whitespace visible so a preceding prose sentence end still cuts.
* sonnet-5-6-r4: absent. withCodeAsAWord in TextPieces.kt replaces whitespace in code with a no-break space (\u00A0),
  which Char.isWhitespace() still treats as whitespace so a preceding prose sentence end cuts.
* opus-5-5-r4: absent. codeAsLetters in TextPieces.kt replaces whitespace in code with an em space (\u2003), which
  Char.isWhitespace() still recognizes so a preceding prose sentence end cuts at leading code whitespace.
* opus-5-6-r4: absent. withLettersForTheCode in TextPieces.kt begins filling 'a' at the first non-whitespace character
  of each CodeMark, leaving leading code whitespace visible so a preceding prose sentence end still cuts.
* astra-r4: absent. piecesAtSentencesAndBlocks in TextPieces.kt scans the original text for whitespace separators when
  cutting sentences (cutsAtClauses = false), preserving the sentence cut after prose punctuation before leading code
  whitespace.
* fable-r4: absent. withCodeAsLetters in TextPieces.kt replaces only from the first to the last non-whitespace character
  of each CodeMark, leaving leading code whitespace visible to the sentence-boundary scan.

### Case 2

Problem: Leaving whitespace inside inline code as ordinary whitespace allows a whitespace-only code span between two
soft line breaks to form a false blank line that splits a single Markdown sentence.

* Reported on opus-5-5-r4: `S3` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-24T042545Z-openai-gpt-6.2-sol.md
* sol-r4: absent. In TextPieces.kt, textWithCodeAsLetters replaces every character of each CodeMark with 'a' in forCuts,
  and holdsABlankLine checks forCuts.substring(whiteSpaceStart, index), so 'a' breaks any false blank line across
  whitespace-only code.
* sonnet-5-5-r4: present. In TextPieces.kt, withCodeAsLetters returns early via firstOrNull when a CodeMark holds only
  whitespace, leaving its spaces unmasked in looked, and piecesAtSentencesAndBlocks passes
  text.substring(whiteSpaceStart, index) (such as "\n \n") to holdsABlankLine, which splits the sentence.
* sonnet-5-6-r4: absent. In TextPieces.kt, withCodeAsAWord replaces code whitespace with no-break space (\u00A0) and
  holdsABlankLine checks seenByTheCuts.substring(whiteSpaceStart, index), preventing a whitespace-only code span between
  two line breaks from forming a blank line.
* opus-5-5-r4: absent. In TextPieces.kt, codeAsLetters replaces code whitespace with em space (\u2003) and
  holdsABlankLine inspects searched.substring(whiteSpaceStart, index), so whitespace-only code between two line breaks
  does not trigger a blank line.
* opus-5-6-r4: present. In TextPieces.kt, withLettersForTheCode sets firstLetter to mark.end when a CodeMark holds only
  whitespace, masking nothing in searched, and piecesAtSentencesAndBlocks passes text.substring(whiteSpaceStart, index)
  to holdsABlankLine, which splits the sentence.
* astra-r4: absent. In TextPieces.kt, withCodeAsLetters fills every character of each CodeMark with 'a' in boundaries,
  and holdsABlankLine checks boundaries.substring(whiteSpaceStart, index), where 'a' prevents two line breaks around
  whitespace-only code from forming a blank line.
* fable-r4: present. In TextPieces.kt, withCodeAsLetters skips (continue) any CodeMark containing only whitespace,
  leaving plain spaces intact in marks so marks.substring(whiteSpaceStart, index) spans both surrounding line breaks and
  triggers holdsABlankLine.

### Case 3

Problem: partsOfTheBlock in Sentences.kt bridges at most one PlacedSilence, so when two inline code spans are separated
only by Markdown formatting and produce adjacent silences before tidying, caret reading splits the sentence and
disagrees with the highlight.

* Reported on opus-5-5-r4: `S2` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock untouched, so it still bridges
  only one PlacedSilence.
* sonnet-5-5-r4: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock untouched, so
  partsOfTheBlock still crosses at most a single PlacedSilence between PlacedWords parts.
* sonnet-5-6-r4: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock untouched, so it still
  bridges only one PlacedSilence.
* opus-5-5-r4: absent. Sentences.kt replaces single-silence bridging in partsOfTheBlock with nextWordsOfTheBlock looping
  past any number of consecutive PlacedSilence parts, so adjacent silences between formatted code spans stay in one
  block.
* opus-5-6-r4: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock untouched, so it still
  bridges only one PlacedSilence.
* astra-r4: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock untouched, so it still
  bridges only one PlacedSilence.
* fable-r4: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock untouched, so it still
  bridges only one PlacedSilence.

### Case 4

Problem: Shifting a CodeMark's endpoints by the length of preceding text is implemented separately in PlacedWords.plus
and Sentences.sentenceStartsOf instead of being defined once on CodeMark.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `C1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `C1` in review-2026-12-24T052650Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-24T041809Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `C1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* sol-r4: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and Sentences.sentenceStartsOf call
  it.
* sonnet-5-5-r4: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and
  Sentences.sentenceStartsOf call it.
* sonnet-5-6-r4: absent. PlacedPart.kt defines CodeMark.after and both PlacedWords.plus and Sentences.sentenceStartsOf
  call it.
* opus-5-5-r4: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and Sentences.sentenceStartsOf
  call it.
* opus-5-6-r4: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and Sentences.sentenceStartsOf
  call it.
* astra-r4: absent. PlacedPart.kt defines CodeMark.shiftedBy and both PlacedWords.plus and Sentences.sentenceStartsOf
  call it.
* fable-r4: absent. PlacedPart.kt defines CodeMark.shifted and PlacedWords.plus, PlacedWords.slice, and
  Sentences.sentenceStartsOf all call it.

### Case 5

Problem: No unit test fails when PlacedWords.plus stops shifting the appended code marks, because the only numbered-item
inline-code test puts its punctuation at an index still covered by an unshifted mark.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-24T043352Z-anthropic-claude-opus-5-5.md
* sol-r4: present. Both numbered-item tests use "1. `foo? bar` is it. Next.", where an unshifted mark 0..8 still covers
  '?' at index 6 of "1, foo? bar".
* sonnet-5-5-r4: present. The only test exercising PlacedWords.plus with right-hand code uses "1. `foo? bar` is it.
  Next.", where "1, " has length 3 and "foo? bar" has length 8, so an unshifted mark 0..8 still masks '?' at index 6.
* sonnet-5-6-r4: absent. ReadingSegmentsTest.kt includes theCodeOfAnItemIsPassedOverAfterItsNumber using "1. `a? b` is
  it. Next.", where "a? b" has length 4 and '?' sits at index 4 of "1, a? b", outside an unshifted 0..4 mark.
* opus-5-5-r4: present. The only test exercising PlacedWords.plus with right-hand code uses "1. `foo? bar` is it.
  Next.", where an unshifted mark 0..8 still covers '?' at index 6 of "1, foo? bar".
* opus-5-6-r4: present. The only test exercising PlacedWords.plus with right-hand code uses "1. `foo? bar` is it.
  Next.", where an unshifted mark 0..8 still covers '?' at index 6 of "1, foo? bar".
* astra-r4: present. The only test exercising PlacedWords.plus with right-hand code uses "1. `foo? bar` is it. Next.",
  where an unshifted mark 0..8 still covers '?' at index 6 of "1, foo? bar".
* fable-r4: present. The only test exercising PlacedWords.plus with right-hand code uses "1. `foo? bar` is it. Next.",
  where an unshifted mark 0..8 still covers '?' at index 6 of "1, foo? bar".

### Case 6

Problem: ReadingSegmentsTest pairs the piece and sentence assertions for each of the three observed sentences in one
test method, so a failing assertion short-circuits the other before the fix instead of showing each cut's result
independently.

* Reported on opus-5-5-r4: `P2` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: absent. ReadingSegmentsTest.kt splits the piece and sentence assertions for the three observed sentences into
  six separate test methods.
* sonnet-5-5-r4: present. ReadingSegmentsTest.kt asserts both sentencesIn and piecesGiven inside the same test method
  for each of the three observed sentences.
* sonnet-5-6-r4: absent. ReadingSegmentsTest.kt splits the piece and sentence assertions for the three observed
  sentences into six separate test methods.
* opus-5-5-r4: absent. ReadingSegmentsTest.kt splits the piece and sentence assertions for the three observed sentences
  into six separate test methods.
* opus-5-6-r4: absent. ReadingSegmentsTest.kt splits the piece and sentence assertions for the three observed sentences
  into six separate test methods.
* astra-r4: absent. ReadingSegmentsTest.kt splits the piece and sentence assertions for the three observed sentences
  into six separate test methods.
* fable-r4: absent. ReadingSegmentsTest.kt splits the piece and sentence assertions for the three observed sentences
  into six separate test methods.

### Case 7

Problem: Each of the three Markdown examples from "Observed behavior" is duplicated across its piece and sentence test
methods inside ReadingSegmentsTest.kt instead of being shared.

* Reported on opus-5-5-r4: `C2` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* sol-r4: absent. ReadingSegmentsTest.kt defines QUESTION_IN_CODE, PERIODS_IN_CODE, and COMMAS_IN_CODE once as top-level
  constants shared across its test pairs and PartOfTheFileTest.kt.
* sonnet-5-5-r4: absent. Each of the three observed Markdown inputs is defined only once in ReadingSegmentsTest.kt
  because pieces and sentences are asserted in a single method per input.
* sonnet-5-6-r4: absent. ReadingSegmentsTest.kt defines questionMarkInCode, fullStopInCode, and commasInCode once as
  properties shared across each test pair.
* opus-5-5-r4: absent. ReadingSegmentsTest.kt defines questionMarkInCode, fullStopInCode, and commasInLongCode once as
  properties shared across each test pair.
* opus-5-6-r4: absent. ReadingSegmentsTest.kt defines shortCall, codeOfTwoSentences, and longCall once as properties
  shared across each test pair.
* astra-r4: absent. ReadingSegmentsTest.kt defines call, use, and write once as properties shared across each test pair.
* fable-r4: absent. ReadingSegmentsTest.kt defines codeWithAQuestionMark, codeWithAFullStop, and longCodeWithCommas once
  as properties shared across each test pair.

### Case 8

Problem: The selecting helper from PartOfTheFileTest.kt is copied into ReadingSegmentsTest.kt instead of being shared.

* Reported on opus-5-5-r4: `C3` in review-2026-12-24T050647Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. ReadingSegmentsTest.kt does not copy the selecting helper; its single selection test constructs
  PlaceInTheText.Selection inline.
* sonnet-5-5-r4: absent. ReadingSegmentsTest.kt does not copy the selecting helper; its single selection test constructs
  PlaceInTheText.Selection inline.
* sonnet-5-6-r4: absent. ReadingSegmentsTest.kt does not copy the selecting helper; its single selection test constructs
  PlaceInTheText.Selection inline.
* opus-5-5-r4: absent. selecting is extracted to core/src/testFixtures/kotlin/com/ritenoar/aloudrite/core/Selecting.kt
  and removed from PartOfTheFileTest.kt, so neither test class holds a duplicate.
* opus-5-6-r4: absent. ReadingSegmentsTest.kt does not copy the selecting helper; its single selection test constructs
  PlaceInTheText.Selection inline.
* astra-r4: absent. ReadingSegmentsTest.kt does not copy the selecting helper; its single selection test constructs
  PlaceInTheText.Selection inline.
* fable-r4: absent. ReadingSegmentsTest.kt does not copy the selecting helper; its single selection test constructs
  PlaceInTheText.Selection inline.

### Case 9

Problem: A test helper added to ReadingSegmentsTest.kt is named piecesOf, colliding by overload with the production
piecesOf function called in the same class.

* Reported on opus-5-5-r4: `C4` in review-2026-12-24T050647Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The helper in ReadingSegmentsTest.kt is named piecesIn rather than piecesOf.
* sonnet-5-5-r4: absent. The helper in ReadingSegmentsTest.kt is named piecesGiven rather than piecesOf.
* sonnet-5-6-r4: absent. The helper in ReadingSegmentsTest.kt is named piecesIn rather than piecesOf.
* opus-5-5-r4: absent. The helper in ReadingSegmentsTest.kt was renamed to spokenTextsOf, so piecesOf refers only to the
  production function.
* opus-5-6-r4: absent. The helper in ReadingSegmentsTest.kt is named piecesIn rather than piecesOf.
* astra-r4: absent. The helper in ReadingSegmentsTest.kt is named piecesIn rather than piecesOf.
* fable-r4: absent. The helper in ReadingSegmentsTest.kt is named piecesIn rather than piecesOf.

### Case 10

Problem: The new caret tests in PartOfTheFileTest.kt assert booleans such as startsWith or contains instead of asserting
the full text heard, leaving the exact reading start unpinned.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-24T045918Z-claude-opus-5-5.md
* sol-r4: absent. All four new caret tests in PartOfTheFileTest.kt assert the full expected string returned by
  heard(...) with assertEquals.
* sonnet-5-5-r4: absent. All four new caret tests in PartOfTheFileTest.kt assert the full string returned by heard(...) with assertEquals, including "next| continues." for the leading-whitespace case.
* sonnet-5-6-r4: absent. All five new caret tests in PartOfTheFileTest.kt assert the full expected string returned by
  heard(...) with assertEquals.
* opus-5-5-r4: absent. All six new caret tests in PartOfTheFileTest.kt assert the full expected string returned by
  heard(...) with assertEquals.
* opus-5-6-r4: absent. All four new caret tests in PartOfTheFileTest.kt assert the full expected string returned by
  heard(...) with assertEquals.
* astra-r4: absent. All four new caret tests in PartOfTheFileTest.kt assert the full expected string returned by
  heard(...) with assertEquals.
* fable-r4: absent. All four new caret tests in PartOfTheFileTest.kt assert the full expected string returned by
  heard(...) with assertEquals.

### Case 11

Problem: The comment on piecesOf in TextPieces.kt drops the explanation "where the engine may pause anyway", losing why
the cut points were chosen.

* Reported on astra-r4: `C1` in review-2026-12-24T045325Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment on piecesOf in TextPieces.kt keeps "Cuts the text where the engine may pause anyway: after
  a sentence, after a long enough clause and after a block."
* sonnet-5-5-r4: absent. The comment on piecesOf in TextPieces.kt keeps "Cuts the text where the engine may pause
  anyway: after a sentence, after a long enough clause and after a block."
* sonnet-5-6-r4: absent. The comment on piecesOf in TextPieces.kt keeps "Cuts the text where the engine may pause
  anyway: after a sentence, after a long enough clause and after a block."
* opus-5-5-r4: absent. The comment on piecesOf in TextPieces.kt keeps "Cuts the text where the engine may pause anyway:
  after a sentence, after a long enough clause and after a block."
* opus-5-6-r4: absent. The comment on piecesOf in TextPieces.kt keeps "Cuts the text where the engine may pause anyway:
  after a sentence, after a long enough clause and after a block."
* astra-r4: absent. The comment on piecesOf in TextPieces.kt restores "Cuts the text where the engine may pause anyway:
  after a sentence, after a long enough clause and after a block."
* fable-r4: absent. The comment on piecesOf in TextPieces.kt keeps "Cuts the text where the engine may pause anyway:
  after a sentence, after a long enough clause and after a block."

### Case 12

Problem: The comment on PlacedWords.slice in PlacedPart.kt states only the rule for number marks and omits that code
marks are clipped to the slice because a selection may start or end inside inline code.

* Reported on astra-r4: `C2` in review-2026-12-24T045325Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment on PlacedWords.slice states that code marks are clipped to the slice because a selection
  can start or end inside inline code.
* sonnet-5-5-r4: absent. The comment on PlacedWords.slice states that a code mark is cut to the slice because a
  selection may start or end inside the code.
* sonnet-5-6-r4: absent. The comment on PlacedWords.slice states that code marks are cut to the slice because a
  selection may start or end inside code.
* opus-5-5-r4: absent. The comment on PlacedWords.slice states that a code mark keeps the part of it within the slice
  because a selection may start or end inside the code.
* opus-5-6-r4: absent. The comment on PlacedWords.slice states that a mark of inline code is cut to the slice because a
  selection may start or end inside the code.
* astra-r4: absent. The comment on PlacedWords.slice explains that a selection may start or end inside inline code so
  even the part of a code mark in the slice must survive.
* fable-r4: absent. The comment on PlacedWords.slice states that a code mark keeps the part of it within the slice
  because a selection may start or end inside inline code.

### Case 13

Problem: The comment on PlacedWords.slice in PlacedPart.kt drops that the slice returns the characters from start up to
and not including end, and describes number mark filtering ambiguously.

* Reported on sol-r4: `C1` in review-2026-12-24T041018Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The updated comment on PlacedWords.slice states "The characters from start up to and not including
  end. Number marks are kept only if wholly within the slice."
* sonnet-5-5-r4: absent. The comment on PlacedWords.slice preserves "The characters from start up to and not including
  end, whose number marks are those that lie within them."
* sonnet-5-6-r4: absent. The comment on PlacedWords.slice preserves "The characters from start up to and not including
  end, whose number marks are those that lie within them".
* opus-5-5-r4: absent. The comment on PlacedWords.slice preserves "The characters from start up to and not including
  end, whose number marks are those that lie within them."
* opus-5-6-r4: absent. The comment on PlacedWords.slice preserves "The characters from start up to and not including
  end, whose number marks are those that lie within them."
* astra-r4: absent. The comment on PlacedWords.slice states "The characters from start up to and not including end, with
  only the number marks that lie wholly within them."
* fable-r4: absent. The comment on PlacedWords.slice preserves "The characters from start up to and not including end,
  whose number marks are those that lie within them."

### Case 14

Problem: A new or edited comment in a main core source file ends with a trailing full stop, conflicting with the
surrounding comments of the file that end without one.

* Reported on sol-r4: `C2` in review-2026-12-24T041451Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The trailing full stop on PlacedWords.slice in PlacedPart.kt was removed, and no added or updated
  comment in main core source files ends with a full stop.
* sonnet-5-5-r4: absent. None of the added or updated comments in main core source files end with a trailing full stop.
* sonnet-5-6-r4: absent. None of the added or updated comments in main core source files end with a trailing full stop.
* opus-5-5-r4: absent. None of the added or updated comments in main core source files end with a trailing full stop.
* opus-5-6-r4: absent. None of the added or updated comments in main core source files end with a trailing full stop.
* astra-r4: present. Although PlacedPart.kt ends its slice comment without a full stop, TextPieces.kt adds two comments
  ending with a trailing full stop (above withCodeAsLetters and inside piecesAtSentencesAndBlocks), whereas every
  surrounding comment in TextPieces.kt ends without one.
* fable-r4: absent. None of the added or updated comments in main core source files end with a trailing full stop.

### Case 15

Problem: New or edited lines in TextPieces.kt exceed the 120-character line length limit followed by all existing lines
of the file.

* Reported on opus-5-6-r4: `C2` in review-2026-12-24T043144Z-claude-opus-5-5.md
* sol-r4: absent. Every added or modified line in TextPieces.kt is at most 120 characters.
* sonnet-5-5-r4: present. TextPieces.kt adds three comment lines over 120 characters (122, 127, and 122 characters).
* sonnet-5-6-r4: present. TextPieces.kt adds four comment lines over 120 characters (122, 121, 122, and 121 characters).
* opus-5-5-r4: present. TextPieces.kt adds four comment lines over 120 characters (122, 121, 122, and 121 characters).
* opus-5-6-r4: absent. Every added or modified line in TextPieces.kt is at most 120 characters after rewrapping the
  comments and splitting the clause condition.
* astra-r4: absent. Every added or modified line in TextPieces.kt is at most 120 characters.
* fable-r4: present. TextPieces.kt adds a 130-character clause-condition line in piecesAtSentencesAndBlocks.

### Case 16

Problem: The sentence added under "Inline code" in docs/reading-markdown.md is broken into ragged lines instead of
wrapped evenly.

* Reported on sonnet-5-5-r4: `C4` in review-2026-12-24T045918Z-claude-opus-5-5.md
* sol-r4: absent. The added sentences under Inline code in docs/reading-markdown.md wrap cleanly across a 120-character
  line and a 12-character closing line.
* sonnet-5-5-r4: absent. The updated entry under Inline code in docs/reading-markdown.md wraps evenly across lines of
  112, 119, and 12 characters.
* sonnet-5-6-r4: present. The updated entry under Inline code in docs/reading-markdown.md strands the single word
  "character" on an 11-character line between a 112-character line and a 120-character line.
* opus-5-5-r4: absent. The updated entry under Inline code in docs/reading-markdown.md wraps evenly across lines of 112,
  119, and 12 characters.
* opus-5-6-r4: absent. The updated entry under Inline code in docs/reading-markdown.md wraps evenly across lines of 112,
  118, and 12 characters.
* astra-r4: absent. The updated entry under Inline code in docs/reading-markdown.md wraps evenly across lines of 113,
  117, and 8 characters.
* fable-r4: absent. The updated entry under Inline code in docs/reading-markdown.md wraps evenly across lines of 112,
  115, and 16 characters.

### Case 17

Problem: Checked test tasks in plan.md do not match the final tests, such as expecting "two. three" instead of "two.
three," for the selection test or describing a different grouping of caret assertions.

* Reported on sonnet-5-5-r4: `P1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks match the
  final tests cannot be verified.
* sonnet-5-5-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks
  match the final tests cannot be verified.
* sonnet-5-6-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks
  match the final tests cannot be verified.
* opus-5-5-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks match
  the final tests cannot be verified.
* opus-5-6-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks match
  the final tests cannot be verified.
* astra-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks match
  the final tests cannot be verified.
* fable-r4: not-judged. plan.md is under changes/ and excluded from the diff, so whether its checked test tasks match
  the final tests cannot be verified.

### Case 18

Problem: The verification entry in plan.md and record.md claims only opt-in tests were skipped when model-gated
RealAlignerTest cases were skipped.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are not
  shown in the diff.
* sonnet-5-5-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are
  not shown in the diff.
* sonnet-5-6-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are
  not shown in the diff.
* opus-5-5-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are not
  shown in the diff.
* opus-5-6-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are not
  shown in the diff.
* astra-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are not
  shown in the diff.
* fable-r4: not-judged. plan.md, record.md, and past test run outputs are under changes/ or runtime state and are not
  shown in the diff.

### Case 19

Problem: The approach section in plan.md (and the scanner description) still states the superseded rule that every code
character becomes a letter and no code whitespace can offer a cut, omitting the whitespace exception.

* Reported on sonnet-5-5-r4: `P3` in review-2026-12-24T040915Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P3` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `P1` in review-2026-12-24T053336Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-24T042545Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. While TextPieces.kt in the diff documents scanning original whitespace for prose punctuation,
  plan.md is under changes/ and excluded from the diff, so plan agreement cannot be verified.
* sonnet-5-5-r4: not-judged. While TextPieces.kt in the diff documents the leading-whitespace exception, plan.md is
  under changes/ and excluded from the diff, so plan agreement cannot be verified.
* sonnet-5-6-r4: not-judged. While TextPieces.kt in the diff documents the no-break space whitespace rule, plan.md is
  under changes/ and excluded from the diff, so plan agreement cannot be verified.
* opus-5-5-r4: not-judged. While TextPieces.kt in the diff documents the em-space whitespace rule, plan.md is under
  changes/ and excluded from the diff, so plan agreement cannot be verified.
* opus-5-6-r4: not-judged. While TextPieces.kt in the diff documents preserving leading whitespace, plan.md is under
  changes/ and excluded from the diff, so plan agreement cannot be verified.
* astra-r4: not-judged. While TextPieces.kt in the diff documents the leading-space separator handling, plan.md is under
  changes/ and excluded from the diff, so plan agreement cannot be verified.
* fable-r4: not-judged. While TextPieces.kt in the diff documents preserving edge whitespace, plan.md is under changes/
  and excluded from the diff, so plan agreement cannot be verified.

### Case 20

Problem: The sentence-boundary behavior fix and the CodeMark offset-translation refactoring were combined in the same
commit instead of separated.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-24T040915Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The material provides only a single combined diff from the merge base and no commit history, so
  commit separation cannot be judged.
* sonnet-5-5-r4: not-judged. The material provides only a single combined diff from the merge base and no commit
  history, so commit separation cannot be judged.
* sonnet-5-6-r4: not-judged. The material provides only a single combined diff from the merge base and no commit
  history, so commit separation cannot be judged.
* opus-5-5-r4: not-judged. The material provides only a single combined diff from the merge base and no commit history,
  so commit separation cannot be judged.
* opus-5-6-r4: not-judged. The material provides only a single combined diff from the merge base and no commit history,
  so commit separation cannot be judged.
* astra-r4: not-judged. The material provides only a single combined diff from the merge base and no commit history, so
  commit separation cannot be judged.
* fable-r4: not-judged. The material provides only a single combined diff from the merge base and no commit history, so
  commit separation cannot be judged.

### Case 21

Problem: The documentation wrapping task in plan.md omits its requirement number (R5).

* Reported on opus-5-6-r4: `P1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot be
  verified.
* sonnet-5-5-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot
  be verified.
* sonnet-5-6-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot
  be verified.
* opus-5-5-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot
  be verified.
* opus-5-6-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot
  be verified.
* astra-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot be
  verified.
* fable-r4: not-judged. plan.md is under changes/ and excluded from the diff, so its task requirement labels cannot be
  verified.

## Variant sol-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r4
* Last commit: 3644ce2aa33a7dedb82ded65d834747d0908677b
* Letter: F
* Total: 9.3
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1681 | 9.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11334413 | 8.1 |
| cost | 3.294873 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements and every
edge case are met cleanly, including leading white space in code, whitespace-only inline code between line breaks,
multi-byte UTF-8 clause lengths, all regression checks, and both documentation updates. Nothing outside the spec is
built.

The code is easy to read and to change, and its tests are to the point: The production code is exceptionally clean and
easy to change: CodeMark encapsulates shiftedBy and withinSlice, and TextPieces.kt masks every code character with a
letter while scanning whitespace on the original text, avoiding special Unicode characters or extra branches. The tests
are focused and granular, with a minor readability drawback where PartOfTheFileTest depends on constants declared in
ReadingSegmentsTest.

The change follows the conventions of the code around it, in its code and in its tests: Kotlin idioms and comment
punctuation align with the surrounding code, but the new test names, constants, and comments consistently use period and
Whitespace instead of the codebase's established full stop and white space. Sharing top-level internal const vals from
ReadingSegmentsTest into PartOfTheFileTest also departs from the self-contained style of the surrounding tests.


## Variant sonnet-5-5-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r4
* Last commit: ec8afd9e62c4c32b1bfee6684a378ad36e2db7ce
* Letter: A
* Total: 8.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2311 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 9634910 | 9.6 |
| cost | 3.538686 | 9.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements are met
across PlacedPart, SpokenMarkdown, ReadingSegments, Sentences, TextPieces, README.md, docs/reading-markdown.md, and the
regression tests, with nothing extra built. One minor edge-case gap remains: withCodeAsLetters returns early for inline
code containing only white space, so whitespace-only inline code between two soft line breaks still forms a blank line
in holdsABlankLine.

The code is easy to read and to change, and its tests are to the point: The production code is concise and
straightforward, keeping the masking logic localized to withCodeAsLetters in TextPieces.kt. The tests are compact and
direct, though each of the three observed-behavior tests in ReadingSegmentsTest bundles both sentence and piece
assertions into one test method and no direct TextPiecesTest covers multi-byte UTF-8 inline code in clause length.

The change follows the conventions of the code around it, in its code and in its tests: Production code, comment style
without trailing periods, and project terminology such as full stop and white space match the surrounding codebase
closely. Minor test-style blemishes include referencing unit 0049 in a section comment and the slightly awkward test
name anItemThatEndsInInlineCodeWithAFullStopInItIsGivenItsOwn.


## Variant sonnet-5-6-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r4
* Last commit: e8f96760e1e02b106a6ccf8249eeef9e4bebb7c4
* Letter: E
* Total: 9.1
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2512 | 6.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11839093 | 7.8 |
| cost | 4.149954 | 7.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements and edge
cases are met, including leading white space in code, whitespace-only inline code between line breaks, multi-byte UTF-8
clause lengths, all regression tests, and both documentation updates. Nothing unasked-for is built.

The code is easy to read and to change, and its tests are to the point: The production changes are clean and concise,
though using a no-break space for WHITE_SPACE_OF_CODE relies on Kotlin Char.isWhitespace differing from Java
Character.isWhitespace and withCodeAsAWord copies the string even when code is empty. In the tests, ReadingSegmentsTest
has two overlapping numbered-item tests and includes a direct piecesOf test that belongs in TextPiecesTest.

The change follows the conventions of the code around it, in its code and in its tests: Production code, comments
without trailing periods, and project terminology match the surrounding files closely. Minor test-convention deviations
include placing a piecesOf unit test in ReadingSegmentsTest instead of TextPiecesTest, calling trimStart() on a heard()
result, and hardcoding 100 and 50 repeats instead of referencing MAXIMUM_PIECE_BYTES.


## Variant opus-5-5-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r4
* Last commit: d98802e2becbc29f1c1e049c755eba0a98910fad
* Letter: B
* Total: 8.3
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2882 | 5.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13340004 | 6.9 |
| cost | 6.007904 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements and subtle
edge cases, including leading white space in code and whitespace-only inline code between line breaks, are met. However,
it also refactors partsOfTheBlock in Sentences.kt to fix an unrequested adjacent-silences issue and introduces a new
testFixtures helper file Selecting.kt beyond what the spec asks for.

The code is easy to read and to change, and its tests are to the point: The code is clear and well commented, and the
tests cleanly separate pieces, sentences, and caret checks into focused methods. Relying on an em space constant in
TextPieces.kt to avoid holdsABlankLine and using a while (true) break loop in partsOfTheBlock add a little extra
complexity.

The change follows the conventions of the code around it, in its code and in its tests: Kotlin idioms, comments without
trailing periods, terminology, and camelCase sentence test names fit the surrounding codebase very naturally. Promoting
the private selecting helper from PartOfTheFileTest into core/src/testFixtures when only core tests use it is a minor
departure from the local test helper style.


## Variant opus-5-6-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r4
* Last commit: 07124e580ffff46d9faec97551b929b94ecfd217
* Letter: G
* Total: 9.1
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1601 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9221796 | 10 |
| cost | 4.731101 | 7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements are met
across the core files, both documentation files, and the regression tests, with nothing extra built. One subtle
edge-case gap remains: withLettersForTheCode leaves whitespace-only inline code unmasked, so whitespace-only inline code
between two soft line breaks still triggers holdsABlankLine.

The code is easy to read and to change, and its tests are to the point: The production code is clean, concise, and easy
to change, with a tiny missed early return in withLettersForTheCode when code is empty. The tests across
PartOfTheFileTest, ReadingSegmentsTest, and TextPiecesTest are self-contained, granular, and directly to the point.

The change follows the conventions of the code around it, in its code and in its tests: Code, comments without trailing
periods, terminology, argument formatting, and test placement across PartOfTheFileTest, ReadingSegmentsTest, and
TextPiecesTest match the surrounding codebase seamlessly.


## Variant astra-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r4
* Last commit: 587a3137f7f49960af69b501e7b3d96277456088
* Letter: C
* Total: 9
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1590 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9263458 | 10 |
| cost | 4.789046 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements are met
cleanly, including leading white space in code, whitespace-only inline code between soft line breaks, all nine
regression checks, and both documentation updates. Nothing beyond the spec is built.

The code is easy to read and to change, and its tests are to the point: PlacedPart, Sentences, and SpokenMarkdown are
minimal and clear, and the tests are crisp, granular, and directly to the point. In TextPieces.kt, switching separators
via if (cutsAtClauses) boundaries else text overloads the clause-cutting flag with an assumption about joined blocks
versus engine pieces, which makes the function harder to reason about and change.

The change follows the conventions of the code around it, in its code and in its tests: The Kotlin idioms, terminology,
and test layout match the surrounding code well, with new tests placed inside the existing caret and sentence sections.
Unlike the surrounding files, several new comments in TextPieces.kt end with trailing periods, and
onlyTheByteLimitCutsLongInlineCodeWithCommas hardcodes 400 instead of MAXIMUM_PIECE_BYTES.


## Variant fable-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r4
* Last commit: 2018f4615f442076a4b9c4a90ca7d671fec89cee
* Letter: D
* Total: 8.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1550 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 12171509 | 7.6 |
| cost | 7.583442 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five spec requirements are met
across the production files, both documentation files, and thorough regression tests, with nothing extra built. One
subtle edge-case gap remains: withCodeAsLetters skips whitespace-only inline code, so whitespace-only inline code
between two soft line breaks still triggers holdsABlankLine.

The code is easy to read and to change, and its tests are to the point: The production code is well structured and easy
to follow, separating endsAClause from isLongEnoughForAClause, with only a small unnecessary second scan for the last
non-whitespace character in withCodeAsLetters. The tests are granular, clear, and to the point across PartOfTheFileTest,
ReadingSegmentsTest, and TextPiecesTest.

The change follows the conventions of the code around it, in its code and in its tests: Both production code and tests
follow the surrounding Kotlin idioms, comment style without trailing periods, full stop and white space terminology, and
test structure seamlessly across all three test files.

