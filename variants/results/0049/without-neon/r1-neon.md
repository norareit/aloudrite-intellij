# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: opus-5-6-r1, fable-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.1 | opus-5-6-r1, fable-r1 |
| 3 | 8.5 | sol-r1 |
| 4 | 8.1 | sonnet-5-5-r1 |
| 5 | 7.8 | opus-5-5-r1 |
| 6 | 7.7 | astra-r1 |
| 7 | 7.5 | sonnet-5-6-r1 |

## Without each criterion

* Without `time`: opus-5-6-r1 (differs from the recommended)
* Without `review-rounds`: opus-5-6-r1 (differs from the recommended)
* Without `open-findings`: opus-5-6-r1 (differs from the recommended)
* Without `checks`: opus-5-6-r1 (differs from the recommended)
* Without `tokens`: fable-r1 (differs from the recommended)
* Without `cost`: fable-r1 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r1 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r1 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r1 (differs
  from the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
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
| 1 | yes | astra-r1, fable-r1, sonnet-5-6-r1, sol-r1, sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1 | - |
| 2 | yes | fable-r1, opus-5-6-r1 | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1 |
| 3 | yes | opus-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 4 | yes | fable-r1, sonnet-5-6-r1, sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1 | - |
| 5 | no | fable-r1 | sonnet-5-6-r1, opus-5-6-r1 |
| 6 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 7 | no | astra-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, fable-r1 |
| 8 | no | sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 9 | no | sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 10 | yes | sol-r1, sonnet-5-5-r1 | sonnet-5-5-r1, astra-r1 |
| 11 | no | astra-r1 | - |
| 12 | no | opus-5-5-r1 | - |
| 13 | no | sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1 | - |
| 14 | no | sonnet-5-5-r1 | - |
| 15 | no | sol-r1 | - |
| 16 | no | sonnet-5-5-r1 | - |
| 17 | no | sonnet-5-5-r1 | - |
| 18 | yes | sonnet-5-5-r1 | - |
| 19 | no | opus-5-5-r1 | - |
| 20 | yes | sonnet-5-5-r1 | - |

### Case 1

Problem: Masking leading whitespace in an inline code span hides a sentence end in prose directly before it, so the
outside punctuation no longer ends the sentence.

* Reported on astra-r1: `S1` in review-2026-12-23T133749Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S1` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* Reported on sol-r1: `S1` in review-2026-12-23T131614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S2` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. String.withCodeAsWords in TextPieces.kt leaves leading whitespace of a CodeMark unmasked during
  sentence scanning whenever endsASentence(masked, start) holds, preserving prose sentence ends directly before code.
* sonnet-5-5-r1: absent. withCodeAsLetters in TextPieces.kt starts filling with 'a' at the first non-whitespace
  character of each CodeMark, leaving leading whitespace and whitespace-only spans unmasked.
* sonnet-5-6-r1: absent. withCodeAsLetters in TextPieces.kt leaves whitespace inside code spans unchanged, so a prose
  sentence end before a space-led or whitespace-only code span still sees whitespace.
* opus-5-5-r1: absent. withTheCodeAsLetters in TextPieces.kt masks only from the first to the last non-whitespace
  character of each CodeMark, leaving leading whitespace and whitespace-only spans unmasked.
* opus-5-6-r1: absent. withCodeAsLetters in TextPieces.kt replaces leading whitespace in each CodeMark with
  WHITE_SPACE_FOR_CODE ('\u00A0'), which Char.isWhitespace() matches, preserving sentence ends in preceding prose.
* astra-r1: absent. withCodeAsWords in TextPieces.kt skips leading whitespace in each CodeMark before filling with 'a',
  so a prose sentence end before a space-led or whitespace-only code span still sees whitespace.
* fable-r1: absent. withCodeAsLetters in TextPieces.kt replaces leading whitespace in each CodeMark with
  CODE_WHITE_SPACE ('\u00A0'), which Char.isWhitespace() matches, preserving sentence ends in preceding prose.

### Case 2

Problem: Leaving a whitespace-only inline code span on a line of its own unmasked as ordinary whitespace causes two
surrounding soft line breaks to be scanned as one blank line, splitting the sentence.

* Reported on fable-r1: `S2` in review-2026-12-23T142024Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S3` in review-2026-12-23T134526Z-openai-gpt-6.2-sol.md
* sol-r1: absent. String.withCodeAsWords in TextPieces.kt only preserves leading whitespace when endsASentence(masked,
  start) is true; after a soft line break the preceding character is a newline, so a whitespace-only code span on its
  own line is masked to 'a' and does not join the line breaks.
* sonnet-5-5-r1: present. withCodeAsLetters in TextPieces.kt leaves a whitespace-only CodeMark untouched in looked, so
  piecesAtSentencesAndBlocks scans across both surrounding soft line breaks and passes the combined run to
  holdsABlankLine.
* sonnet-5-6-r1: present. withCodeAsLetters leaves whitespace unmasked and piecesAtSentencesAndBlocks scans whitespace
  runs directly in text, so a whitespace-only code span between two soft line breaks forms a blank line for
  holdsABlankLine.
* opus-5-5-r1: present. withTheCodeAsLetters in TextPieces.kt skips whitespace-only code spans with continue, leaving
  their spaces in textToFindCutsIn so the surrounding soft line breaks merge into a single run that triggers
  holdsABlankLine.
* opus-5-6-r1: absent. withCodeAsLetters in TextPieces.kt replaces leading whitespace (and whitespace-only spans) with
  WHITE_SPACE_FOR_CODE ('\u00A0'), which prevents holdsABlankLine from treating the surrounding line breaks as a blank
  line.
* astra-r1: present. withCodeAsWords in TextPieces.kt leaves a whitespace-only CodeMark as plain spaces in boundaries,
  so a soft line break before and after it forms a single whitespace run containing two line breaks that holdsABlankLine
  treats as a blank line.
* fable-r1: absent. withCodeAsLetters in TextPieces.kt replaces leading whitespace (and whitespace-only spans) with
  CODE_WHITE_SPACE ('\u00A0'), which prevents holdsABlankLine from treating the surrounding line breaks as a blank line.

### Case 3

Problem: partsOfTheBlock in Sentences.kt only steps past a single PlacedSilence at a time, so two adjacent inline code
spans with consecutive silences split the block and make a caret reading start in the middle of the highlighted
sentence.

* Reported on opus-5-6-r1: `S1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock unchanged, so it still crosses
  only one PlacedSilence at a time.
* sonnet-5-5-r1: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock unchanged, so it still
  crosses only one PlacedSilence at a time.
* sonnet-5-6-r1: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock unchanged, so it still
  crosses only one PlacedSilence at a time.
* opus-5-5-r1: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock unchanged, so it still
  crosses only one PlacedSilence at a time.
* opus-5-6-r1: absent. partsOfTheBlock in Sentences.kt loops past any number of consecutive PlacedSilence parts before
  checking whether the next PlacedWords belongs to the same block.
* astra-r1: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock unchanged, so it still
  crosses only one PlacedSilence at a time.
* fable-r1: present. Sentences.kt only changes sentenceStartsOf and leaves partsOfTheBlock unchanged, so it still
  crosses only one PlacedSilence at a time.

### Case 4

Problem: The coordinate shift for CodeMark is implemented twice, in PlacedWords.plus and in sentenceStartsOf, instead of
in one method on CodeMark.

* Reported on fable-r1: `C1` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `C1` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `C1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `C1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. CodeMark.shiftedBy is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.
* sonnet-5-5-r1: absent. CodeMark.shiftedBy is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.
* sonnet-5-6-r1: absent. CodeMark.shiftedBy is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.
* opus-5-5-r1: absent. CodeMark.shiftedBy is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.
* opus-5-6-r1: absent. CodeMark.shiftedBy is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.
* astra-r1: absent. CodeMark.shiftedBy is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.
* fable-r1: absent. CodeMark.shifted is defined in PlacedPart.kt and called in both PlacedWords.plus and
  sentenceStartsOf.

### Case 5

Problem: The code-masking helper in TextPieces.kt allocates a copy of the text even when there are no code marks.

* Reported on fable-r1: `C2` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* sol-r1: absent. String.withCodeAsWords in TextPieces.kt returns this immediately when code.isEmpty().
* sonnet-5-5-r1: absent. withCodeAsLetters in TextPieces.kt returns text immediately when code.isEmpty().
* sonnet-5-6-r1: present. withCodeAsLetters in TextPieces.kt unconditionally allocates StringBuilder(text) and calls
  outline.toString() without returning early when code is empty.
* opus-5-5-r1: absent. withTheCodeAsLetters in TextPieces.kt returns text immediately when code.isEmpty().
* opus-5-6-r1: present. withCodeAsLetters in TextPieces.kt unconditionally allocates StringBuilder(text) and calls
  letters.toString() without returning early when code is empty.
* astra-r1: absent. withCodeAsWords in TextPieces.kt returns text immediately when code.isEmpty().
* fable-r1: absent. withCodeAsLetters in TextPieces.kt returns text immediately when code.isEmpty().

### Case 6

Problem: No test checks the shift of more.code in PlacedWords.plus, because the only numbered-item test puts its
punctuation within the unshifted mark range.

* Reported on fable-r1: `C3` in review-2026-12-23T143331Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The only numbered-item code test uses "1. `foo? bar` is it. Next.", where '?' still lies inside an
  unshifted CodeMark(0, 8).
* sonnet-5-5-r1: present. The only numbered-item code test uses "1. `foo? bar` is it. Next.", where '?' still lies
  inside an unshifted CodeMark(0, 8).
* sonnet-5-6-r1: present. The only numbered-item code test uses "1. `foo? bar` is it. Next.", where '?' still lies
  inside an unshifted CodeMark(0, 8).
* opus-5-5-r1: present. The only numbered-item code test uses "1. `foo? bar` is it. Next.", where '?' still lies inside
  an unshifted CodeMark(0, 8).
* opus-5-6-r1: present. The only numbered-item code test uses "1. `foo? bar` is it. Next.", where '?' still lies inside
  an unshifted CodeMark(0, 8).
* astra-r1: present. The only numbered-item code test uses "1. `foo? bar` is it. Next.", where '?' at index 6 of "1,
  foo? bar" still lies inside an unshifted CodeMark(0, 8).
* fable-r1: absent. ReadingSegmentsTest.kt includes
  aSentenceEndAtTheEndOfCodeThatStartsANumberedItemEndsNoPieceAndNoSentence and
  aSelectionWithinCodeThatStartsANumberedItemIsOnePieceWithTheNumber, placing "a. b" at the end of the code where
  unshifted marks would miss the full stop.

### Case 7

Problem: The test of the 400-byte piece limit inside inline code puts a space at byte 400, so it does not distinguish
backing up to preceding whitespace from cutting at byte 400 itself.

* Reported on astra-r1: `C2` in review-2026-12-23T133036Z-claude-opus-5-5.md
* sol-r1: present. codePastTheByteLimitIsCutAtWhiteSpace uses "ab, ".repeat(150) + "c", whose 400th byte is a space, so
  it does not distinguish backing up to whitespace from cutting at byte 400.
* sonnet-5-5-r1: present. inlineCodeLongerThanThePieceLimitIsCutAtWhiteSpaceInIt uses "ab, ".repeat(150) + "c", whose
  400th byte is a space, so it does not distinguish backing up to whitespace from cutting at byte 400.
* sonnet-5-6-r1: present. codeLongerThanAPieceIsCutAtWhiteSpaceAtTheLimit uses "ab, ".repeat(150) + "c", whose 400th
  byte is a space, so it does not distinguish backing up to whitespace from cutting at byte 400.
* opus-5-5-r1: present. inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpace uses "ab, ".repeat(150) + "c", whose 400th
  byte is a space, so it does not distinguish backing up to whitespace from cutting at byte 400.
* opus-5-6-r1: present. inlineCodeOverTheLimitOfAPieceIsCutAtWhiteSpaceOnlyWhereTheLimitFalls uses "ab, ".repeat(150) +
  "c", whose 400th byte is a space, so it does not distinguish backing up to whitespace from cutting at byte 400.
* astra-r1: absent. aLimitInsideACodeWordCutsAtThePrecedingSpace in ReadingSegmentsTest.kt uses 396 bytes of "abcd, "
  followed by "abcdefgh", so byte 400 lands inside the final word and only a cut backed up to byte 396 passes.
* fable-r1: present. codeLongerThanAPieceIsCutOnlyAtTheLimitAndThereAtWhiteSpace uses "ab, ".repeat(150) + "c", whose
  400th byte is a space, so a cut at byte 400 gives the same pieces as backing up to whitespace.

### Case 8

Problem: The public core cutting functions pieceRangesOf, piecesOf, and sentencesOf in TextPieces.kt lose their
one-argument JVM signatures, and pieceRangesOf also loses its one-argument Kotlin call form.

* Reported on sonnet-5-6-r1: `C2` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* sol-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with two-argument
  methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.
* sonnet-5-5-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with
  two-argument methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.
* sonnet-5-6-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with
  two-argument methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.
* opus-5-5-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with
  two-argument methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.
* opus-5-6-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with
  two-argument methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.
* astra-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with two-argument
  methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.
* fable-r1: present. TextPieces.kt replaces the one-argument pieceRangesOf, piecesOf, and sentencesOf with two-argument
  methods without @JvmOverloads or one-argument overloads, and pieceRangesOf has no default parameter.

### Case 9

Problem: theSegmentsAreTheOnesTheServiceCutBefore in ReadingSegmentsTest.kt still calls piecesOf(part.text) without code
marks, pinning the pre-fix cutting rule.

* Reported on sonnet-5-6-r1: `C3` in review-2026-12-23T135413Z-anthropic-claude-opus-5-5.md
* sol-r1: present. ReadingSegmentsTest.kt does not update theSegmentsAreTheOnesTheServiceCutBefore, leaving its call to
  piecesOf(part.text) without code marks.
* sonnet-5-5-r1: present. ReadingSegmentsTest.kt does not update theSegmentsAreTheOnesTheServiceCutBefore, leaving its
  call to piecesOf(part.text) without code marks.
* sonnet-5-6-r1: absent. theSegmentsAreTheOnesTheServiceCutBefore now builds placed parts with
  placedPartsForTheEngine(placedPartsOf(markdown).parts) and passes part.code to piecesOf(part.text, part.code), also
  checking "Use `a. b` here.".
* opus-5-5-r1: present. ReadingSegmentsTest.kt does not update theSegmentsAreTheOnesTheServiceCutBefore, leaving its
  call to piecesOf(part.text) without code marks.
* opus-5-6-r1: present. ReadingSegmentsTest.kt does not update theSegmentsAreTheOnesTheServiceCutBefore, leaving its
  call to piecesOf(part.text) without code marks.
* astra-r1: present. ReadingSegmentsTest.kt does not update theSegmentsAreTheOnesTheServiceCutBefore, leaving its call
  to piecesOf(part.text) without code marks.
* fable-r1: present. ReadingSegmentsTest.kt does not update theSegmentsAreTheOnesTheServiceCutBefore, leaving its call
  to piecesOf(part.text) without code marks.

### Case 10

Problem: README.md and docs/reading-markdown.md were not wrapped whole with npx agentrite wrap, leaving lines over the
120-character wrap width.

* Reported on sol-r1: `C1` in review-2026-12-23T130837Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r1: `C4` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The diff wraps all overlong lines across README.md and docs/reading-markdown.md, including the added
  sentences.
* sonnet-5-5-r1: present. The diff only wraps the edited paragraph of README.md and the edited entry of
  docs/reading-markdown.md, leaving all other overlong lines in both files unwrapped.
* sonnet-5-6-r1: absent. The diff wraps all overlong lines across README.md and docs/reading-markdown.md, including the
  added sentences.
* opus-5-5-r1: absent. The diff wraps all overlong lines across README.md and docs/reading-markdown.md, including the
  added sentences.
* opus-5-6-r1: absent. The diff wraps all overlong lines across README.md and docs/reading-markdown.md, including the
  added sentences.
* astra-r1: present. The diff only modifies the single target paragraph in README.md and entry in
  docs/reading-markdown.md, leaving lines over 120 characters unwrapped in both files.
* fable-r1: absent. The diff wraps all overlong lines across README.md and docs/reading-markdown.md, including the added
  sentences.

### Case 11

Problem: Shared package-level sample sentence constants in ReadingSegmentsTest.kt have opaque names taken from their
opening words rather than describing what they hold.

* Reported on astra-r1: `C1` in review-2026-12-23T133036Z-claude-opus-5-5.md
* sol-r1: not-applicable. ReadingSegmentsTest.kt defines no shared package-level sample sentence constants.
* sonnet-5-5-r1: not-applicable. ReadingSegmentsTest.kt defines no shared package-level sample sentence constants.
* sonnet-5-6-r1: not-applicable. ReadingSegmentsTest.kt defines no shared package-level sample sentence constants.
* opus-5-5-r1: not-applicable. ReadingSegmentsTest.kt defines no shared package-level sample sentence constants.
* opus-5-6-r1: not-applicable. ReadingSegmentsTest.kt defines no shared package-level sample sentence constants.
* astra-r1: absent. The shared top-level constants are named QUESTION_MARK_IN_CODE, FULL_STOP_IN_CODE,
  COMMAS_IN_LONG_CODE, and PROSE_PERIOD_BEFORE_CODE_SPACE, and CALL_WITH_MANY_ARGUMENTS is private to
  ReadingSegmentsTest.kt.
* fable-r1: not-applicable. ReadingSegmentsTest.kt defines no shared package-level sample sentence constants.

### Case 12

Problem: The local variable holding the masked copy of the text in piecesAtSentencesAndBlocks is misleadingly named
marks.

* Reported on opus-5-5-r1: `C2` in review-2026-12-23T135255Z-claude-opus-5-5.md
* sol-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy boundaryText.
* sonnet-5-5-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy looked.
* sonnet-5-6-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy outline.
* opus-5-5-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy textToFindCutsIn.
* opus-5-6-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy searched.
* astra-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy boundaries.
* fable-r1: absent. piecesAtSentencesAndBlocks in TextPieces.kt names the masked text copy codeAsWords.

### Case 13

Problem: Piece and sentence assertions for the three observed-behavior examples are combined into one test per example
in ReadingSegmentsTest.kt instead of running in separate tests.

* Reported on sonnet-5-5-r1: `P1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `P1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec examples in
  six separate tests.
* sonnet-5-5-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec
  examples in six separate tests.
* sonnet-5-6-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec
  examples in six separate tests.
* opus-5-5-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec examples
  in six separate tests.
* opus-5-6-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec examples
  in six separate tests.
* astra-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec examples in
  six separate tests.
* fable-r1: absent. ReadingSegmentsTest.kt puts the piece and sentence assertions for each of the three spec examples in
  six separate tests.

### Case 14

Problem: Caret tests for a prose sentence end before a code span starting with whitespace use weak negative assertions
instead of asserting the exact reading.

* Reported on sonnet-5-5-r1: `C5` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. Both boundary caret tests in PartOfTheFileTest.kt assert the exact readings "--help? now| Then go." and "Then go." with assertEquals.
* sonnet-5-5-r1: absent. Both boundary caret tests in PartOfTheFileTest.kt assert the exact readings "Next." and "--help| Next." with assertEquals.
* sonnet-5-6-r1: not-applicable. PartOfTheFileTest.kt has no caret test for a prose sentence end before a code span
  starting with whitespace.
* opus-5-5-r1: absent. aCaretAfterInlineCodeThatStartsWithASpaceAfterASentenceEndReadsFromTheCode in PartOfTheFileTest.kt asserts the exact reading "Then go | now." with assertEquals.
* opus-5-6-r1: absent. aCaretInInlineCodeThatStartsWithWhiteSpaceAfterASentenceEndStartsAtTheCode in PartOfTheFileTest.kt asserts the exact reading "Then go| now." with assertEquals.
* astra-r1: absent. aCaretAfterASpaceInsideTheNextCodeSpanStartsAfterTheProsePeriod in PartOfTheFileTest.kt asserts the exact reading "Next| task." with assertEquals.
* fable-r1: absent. aCaretInCodeThatStartsWithWhiteSpaceAfterASentenceEndReadsFromTheCode in PartOfTheFileTest.kt asserts the exact reading "Then go| when ready." with assertEquals.

### Case 15

Problem: Tasks added to plan.md do not name the spec requirements they cover.

* Reported on sol-r1: `P1` in review-2026-12-23T132204Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* astra-r1: not-judged. plan.md under changes/ is not included in the diff.
* fable-r1: not-judged. plan.md under changes/ is not included in the diff.

### Case 16

Problem: plan.md does not reflect the leading-whitespace boundary correction and its regression tests.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* astra-r1: not-judged. plan.md under changes/ is not included in the diff.
* fable-r1: not-judged. plan.md under changes/ is not included in the diff.

### Case 17

Problem: The verification box in plan.md for running the suite with the speech models in place is ticked while record.md
says the real-engine tests were skipped.

* Reported on sonnet-5-5-r1: `P3` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* astra-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* fable-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.

### Case 18

Problem: plan.md is not wrapped with npx agentrite wrap, leaving a line wider than 120 characters.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* astra-r1: not-judged. plan.md under changes/ is not included in the diff.
* fable-r1: not-judged. plan.md under changes/ is not included in the diff.

### Case 19

Problem: Rewrapping the rest of README.md and docs/reading-markdown.md outside the R5 additions is not covered by a task
in plan.md, which says to leave the rest of both documents as it is.

* Reported on opus-5-5-r1: `P2` in review-2026-12-23T135255Z-claude-opus-5-5.md
* sol-r1: not-judged. The diff rewraps the rest of README.md and docs/reading-markdown.md, and plan.md under changes/ is
  not included in the diff.
* sonnet-5-5-r1: not-applicable. The diff only wraps the edited paragraph of README.md and the edited entry of
  docs/reading-markdown.md, not the rest of either document.
* sonnet-5-6-r1: not-judged. The diff rewraps the rest of README.md and docs/reading-markdown.md, and plan.md under
  changes/ is not included in the diff.
* opus-5-5-r1: not-judged. The diff rewraps the rest of README.md and docs/reading-markdown.md, and plan.md under
  changes/ is not included in the diff.
* opus-5-6-r1: not-judged. The diff rewraps the rest of README.md and docs/reading-markdown.md, and plan.md under
  changes/ is not included in the diff.
* astra-r1: not-applicable. The diff does not rewrap the rest of README.md or docs/reading-markdown.md outside the R5
  edits.
* fable-r1: not-judged. The diff rewraps the rest of README.md and docs/reading-markdown.md, and plan.md under changes/
  is not included in the diff.

### Case 20

Problem: A single commit combines a behavior change in TextPieces.kt with an unrelated refactoring of CodeMark
translation in PlacedPart.kt and Sentences.kt.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.
* sonnet-5-5-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.
* sonnet-5-6-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.
* opus-5-5-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.
* opus-5-6-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.
* astra-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.
* fable-r1: not-judged. The diff shows only the combined changes from the base commit and not individual commits.

## Variant sol-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r1
* Last commit: 2c08960d4fc72515502cba4f956ff8f7cd1ce8eb
* Letter: D
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1611 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 11229930 | 8.8 |
| cost | 3.461385 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all five requirements and handles
subtle edge cases including prose punctuation before leading-space code, whitespace-only code on its own line, and a
closing quote inside code after prose punctuation. Passing `keepSpaceAfterSentenceEnd = !cutsAtClauses` makes direct
`piecesOf` calls disagree with `sentencesOf` on leading-space code after a period, and `CodeMark.within` is an extra
single-caller helper.

The code is easy to read and to change, and its tests are to the point: The code is concise and the tests are focused
and thorough across all observed sentences and edge cases. Coupling leading-space preservation to `!cutsAtClauses` and
widening only `endsASentence` and `lastBeforeTheClosers` (but not `endsAClause`) to `CharSequence` makes `TextPieces.kt`
slightly harder to follow and change.

The change follows the conventions of the code around it, in its code and in its tests: Applies `npx agentrite wrap` to
both Markdown files and uses clear test names, but diverges from local style in `TextPieces.kt` by using an extension
function `String.withCodeAsWords` where sibling helpers take `text: String`. It also places test fields between helpers
in `ReadingSegmentsTest.kt`, adds trailing commas in `assertEquals`, and ends single-line comments with periods.


## Variant sonnet-5-5-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r1
* Last commit: 70b789293aba25cf6a0466a4af41edb0af88dc8b
* Letter: E
* Total: 8.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1340 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 2.9 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 11796708 | 8.4 |
| cost | 4.071109 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all five requirements with all
nine regression checks and both documentation updates, and builds nothing extraneous. Like other variants that leave
leading code whitespace as ordinary space, whitespace-only inline code on a line of its own still produces a blank line
and cuts the sentence.

The code is easy to read and to change, and its tests are to the point: The production diff is minimal and easy to read,
keeping `endsALongEnoughClause` intact and returning early when `code` is empty. The tests cover the required scenarios
cleanly, with only minor duplication in the two whitespace-code tests in `ReadingSegmentsTest.kt` that invoke
`sentencesIn(markdown, segmentsOf(markdown))` twice instead of asserting the expected list.

The change follows the conventions of the code around it, in its code and in its tests: Code style, comments, and
block-body test formatting without trailing commas match the surrounding files well. However, `piecesIn` is placed at
the bottom of `ReadingSegmentsTest.kt` rather than with the other helpers at the top, and `README.md` only wraps the
edited paragraph while leaving the rest of both Markdown files unwrapped by `npx agentrite wrap`.


## Variant sonnet-5-6-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r1
* Last commit: 8e769aa3b12e0538b5ea4cc173cd741a0eeb7d9e
* Letter: C
* Total: 7.5
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2100 | 6.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 12781605 | 7.7 |
| cost | 4.553991 | 7.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Covers the five requirements and all
nine regression checks for the observed sentences, but `withCodeAsLetters` leaves all whitespace inside inline code
unmasked, so whitespace-only inline code on its own line or a blank line inside code still triggers a blank-line cut. It
also modifies the existing `theSegmentsAreTheOnesTheServiceCutBefore` test unnecessarily.

The code is easy to read and to change, and its tests are to the point: The logic is straightforward, though
`withCodeAsLetters` allocates a `StringBuilder` even when `code` is empty and `codeWordsOf` in `SpokenMarkdown.kt` is a
single-caller one-line helper. Altering an existing test blurs its original coverage, and
`codeLongerThanAPieceIsCutAtWhiteSpaceAtTheLimit` checks only count, byte size, and trailing space rather than the
resulting piece texts.

The change follows the conventions of the code around it, in its code and in its tests: Places `piecesIn` alongside
`sentencesIn`, matches comment phrasing, and applies `npx agentrite wrap` to both edited Markdown files. However,
multi-line `assertEquals` calls in both test files add trailing commas that surrounding tests do not use.


## Variant opus-5-5-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r1
* Last commit: 6705dceb693d90be957835d98b11ca747068a7ad
* Letter: F
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2281 | 5.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 14336239 | 6.9 |
| cost | 6.166614 | 5.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all five requirements, including
all nine regression checks and both documentation updates, and adds nothing outside the spec. Because
`withTheCodeAsLetters` skips whitespace-only code spans with `?: continue`, whitespace-only inline code on a line of its
own still forms a blank line and splits the sentence.

The code is easy to read and to change, and its tests are to the point: The code is clear, returns early when `code` is
empty, and the tests are self-contained and directly exercise each requirement, with a cleanly reflowed `README.md`
paragraph. Scanning backward for `last` in `withTheCodeAsLetters` to preserve trailing whitespace inside code adds small
unnecessary complexity without handling an extra case.

The change follows the conventions of the code around it, in its code and in its tests: Follows the surrounding style
closely in both production and test files, placing `piecesIn` next to `sentencesIn`, using block-body tests without
trailing commas, and applying `npx agentrite wrap` to both Markdown files. The only minor mismatch is declaring
`LETTER_FOR_CODE` mid-file in `TextPieces.kt` rather than with the other constants at the top.


## Variant opus-5-6-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r1
* Last commit: b6a49ab37380430e924fde3da61d85efb235b1ab
* Letter: G
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2291 | 5.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 9956376 | 9.9 |
| cost | 5.086412 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all five requirements, all nine
regression checks, both documentation updates, and edge cases including leading-space code and whitespace-only code on
its own line via `WHITE_SPACE_FOR_CODE = '\u00A0'`. It also rewrites `partsOfTheBlock` in `Sentences.kt` to skip
consecutive silences between adjacent inline codes, fixing a real pre-existing bug that goes slightly beyond the
punctuation-in-code root cause.

The code is easy to read and to change, and its tests are to the point: The implementation is clean and well structured,
including reusing `shiftedBy(-start)` in `PlacedWords.slice` and concise `generateSequence` traversal in `Sentences.kt`,
and the tests are focused and clear. `withCodeAsLetters` omits an early return when `code` is empty, allocating a
`StringBuilder` unnecessarily on plain text.

The change follows the conventions of the code around it, in its code and in its tests: Matches surrounding conventions
throughout: constants are grouped at the top of `TextPieces.kt`, `piecesIn` sits beside `sentencesIn`, tests use the
local block-body style without trailing commas, comments match the repository's voice, and `npx agentrite wrap` was
applied to both Markdown files.


## Variant astra-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r1
* Last commit: 8e2fefcded871468f53544dea076ef98e79de5fc
* Letter: A
* Total: 7.7
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 1521 | 8.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 9856298 | 10 |
| cost | 5.067476 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all five requirements, including
all nine regression checks for the three observed sentences and both documentation updates, without adding unused
abstractions. However, `withCodeAsWords` leaves leading whitespace of inline code as ordinary whitespace, so
whitespace-only inline code on a line of its own still forms a blank line and splits the sentence.

The code is easy to read and to change, and its tests are to the point: The production changes in `PlacedPart.kt`, `Sentences.kt`, `ReadingSegments.kt`, `SpokenMarkdown.kt`, and `TextPieces.kt` are concise and clear, with an early return when no code marks are present. Sharing top-level test constants from `ReadingSegmentsTest.kt` into `PartOfTheFileTest.kt` and encoding expectations with `sentence.replace('`', '|')` makes the caret tests slightly less self-contained.

The change follows the conventions of the code around it, in its code and in its tests: In `ReadingSegmentsTest.kt`, new
tests are inserted between helper functions (`sentencesIn` and `placeOf`), constants are shared across test files, and
tests use an extension helper and expression bodies unlike the surrounding block-body tests. In addition, the comment on
`PlacedWords.slice` is not updated for code marks, and `README.md` and `docs/reading-markdown.md` were not run through
`npx agentrite wrap`.


## Variant fable-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r1
* Last commit: 7f349fd844f5d037b27394b333ab8785cf30046b
* Letter: B
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2241 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 14005959 | 7 |
| cost | 8.765482 | 3.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets every requirement in the spec,
including all nine regression checks, both documentation updates, and subtle edge cases such as prose punctuation before
leading-space code and whitespace-only code on its own line via `CODE_WHITE_SPACE = '\u00A0'`. Builds nothing beyond
what the spec asks for.

The code is easy to read and to change, and its tests are to the point: The implementation is clean and well documented,
with named constants, an early return on empty code marks, and a concise `slice` projection in `PlacedPart.kt`. The
tests are focused and thorough, including strong checks for numbered-item mark shifting, selections inside code,
leading-space code, and whitespace-only code on its own line.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding codebase
across code, tests, comments, and documentation: constants sit at the top of `TextPieces.kt`, `piecesIn` sits beside
`wordsIn` and `sentencesIn`, tests use the same block-body style without trailing commas, and `npx agentrite wrap` was
applied to both Markdown files.

