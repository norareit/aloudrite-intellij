# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sonnet-5-6-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.2 | sonnet-5-6-r3 |
| 2 | 9.1 | opus-5-6-r3 |
| 3 | 8.8 | sol-r3 |
| 4 | 7.9 | neon-junie-r3 |
| 5 | 7.6 | sonnet-5-5-r3 |
| 6 | 7.4 | opus-5-5-r3 |
| 7 | 7.1 | neon-agy-r3 |

## Without each criterion

* Without `time`: sonnet-5-6-r3
* Without `review-rounds`: sonnet-5-6-r3
* Without `open-findings`: opus-5-6-r3 (differs from the recommended)
* Without `checks`: sonnet-5-6-r3
* Without `tokens`: sonnet-5-6-r3
* Without `cost`: sonnet-5-6-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r3 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r3,
  opus-5-6-r3 (differs from the recommended)

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
* The variants were cut from: c0354387123a4b2c95023ab55e17550033aaeb32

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
| 1 | yes | sonnet-5-6-r3, neon-junie-r3, neon-agy-r3, opus-5-5-r3, opus-5-6-r3 | sonnet-5-5-r3 |
| 2 | yes | sonnet-5-6-r3 | sol-r3, opus-5-5-r3, neon-junie-r3, neon-agy-r3 |
| 3 | yes | neon-agy-r3 | sonnet-5-6-r3, opus-5-6-r3 |
| 4 | yes | sol-r3 | opus-5-5-r3, neon-junie-r3 |
| 5 | yes | neon-junie-r3, opus-5-5-r3 | - |
| 6 | yes | neon-junie-r3, neon-agy-r3, opus-5-5-r3, sol-r3, opus-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 7 | yes | sonnet-5-5-r3 | opus-5-5-r3 |
| 8 | yes | sonnet-5-6-r3, neon-junie-r3, sol-r3, sonnet-5-5-r3 | opus-5-6-r3, neon-agy-r3 |
| 9 | yes | sonnet-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3 |
| 10 | yes | opus-5-5-r3, sonnet-5-5-r3 | - |
| 11 | yes | sonnet-5-6-r3, neon-junie-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 12 | yes | sonnet-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 13 | yes | sonnet-5-6-r3, neon-junie-r3 | - |
| 14 | yes | opus-5-5-r3 | - |
| 15 | no | opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 16 | yes | sonnet-5-6-r3, neon-agy-r3, sonnet-5-5-r3, opus-5-6-r3 | opus-5-5-r3, neon-junie-r3 |
| 17 | yes | sonnet-5-6-r3, neon-agy-r3, sonnet-5-5-r3 | sol-r3, opus-5-5-r3, neon-junie-r3 |
| 18 | yes | sonnet-5-6-r3, opus-5-5-r3, sonnet-5-5-r3, opus-5-6-r3 | neon-junie-r3, neon-agy-r3 |
| 19 | yes | sonnet-5-5-r3 | - |
| 20 | yes | opus-5-5-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 21 | no | sonnet-5-6-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 22 | yes | sonnet-5-5-r3 | - |
| 23 | yes | sonnet-5-5-r3 | - |
| 24 | no | sonnet-5-5-r3 | - |
| 25 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 26 | no | sonnet-5-6-r3, sonnet-5-5-r3 | sonnet-5-6-r3, opus-5-5-r3 |
| 27 | yes | sol-r3 | neon-junie-r3 |
| 28 | yes | neon-agy-r3 | sonnet-5-5-r3, opus-5-6-r3 |
| 29 | no | neon-junie-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-agy-r3 |
| 30 | no | sonnet-5-5-r3 | - |
| 31 | no | sonnet-5-5-r3 | - |
| 32 | no | sonnet-5-6-r3, opus-5-5-r3, sol-r3, sonnet-5-5-r3, opus-5-6-r3 | - |
| 33 | no | sonnet-5-5-r3 | - |
| 34 | no | sol-r3, sonnet-5-5-r3 | - |
| 35 | yes | sonnet-5-5-r3 | - |

### Case 1

Problem: List-item termination trims literal trailing white space from inline code before adding a synthetic full stop.

* Reported on sonnet-5-6-r3: `S1` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S1` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S1` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* sol-r3: absent. endedAsASentence in SpokenMarkdown.kt extends the kept prefix to the end of the last CodeMark starting
  before trimmed.length, preserving literal trailing white space in inline code.
* sonnet-5-5-r3: present. SpokenMarkdown.kt does not modify endedAsASentence, so it still slices to
  words.text.trimEnd().length and strips literal trailing white space from inline code at the end of a list item.
* sonnet-5-6-r3: absent. endedAsASentence in SpokenMarkdown.kt extends the kept prefix through the end of the last
  non-blank CodeMark, preserving literal trailing white space in inline code at the end of a list item.
* opus-5-5-r3: absent. endedAsASentence in SpokenMarkdown.kt retains characters up to the last non-whitespace or
  CodeMark character, preserving literal trailing white space in inline code.
* opus-5-6-r3: absent. endedAsASentence in SpokenMarkdown.kt extends the slice to lastCode.end for any CodeMark starting
  before text.length, preserving literal trailing white space in inline code.
* neon-junie-r3: absent. endedAsASentence in SpokenMarkdown.kt stops trimming trailing white space at any character
  inside a CodeMark, preserving literal trailing white space in inline code at the end of a list item.
* neon-agy-r3: absent. endedAsASentence in SpokenMarkdown.kt extends keepEnd to the end of a CodeMark spanning the last
  non-whitespace character, preserving literal trailing white space in inline code.

### Case 2

Problem: Selecting only a trailing space inside non-blank inline code at the end of a list item sends the synthetic full
stop to the engine.

* Reported on sonnet-5-6-r3: `S6` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* sol-r3: present. endedAsASentence anchors the synthetic full stop to words.offsets[end - 1], which is the offset of
  the trailing code space, so selecting only that space touches the full stop and yields " .".
* sonnet-5-5-r3: absent. endedAsASentence trims trailing code space and anchors the full stop to
  words.offsets[text.length - 1], so selecting only the trailing code space touches nothing.
* sonnet-5-6-r3: absent. endedAsASentence anchors the synthetic full stop to words.offsets[text.length - 1], the last
  non-whitespace character, so selecting only the trailing code space touches no full stop and yields no words.
* opus-5-5-r3: present. endedAsASentence anchors the synthetic full stop to words.offsets[kept], which is the offset of
  the trailing code space, so selecting only that space touches the full stop and yields " .".
* opus-5-6-r3: absent. endedAsASentence anchors the synthetic full stop to words.offsets[text.length - 1], the last
  non-whitespace character, so selecting only the trailing code space touches no full stop.
* neon-junie-r3: present. endedAsASentence anchors the synthetic full stop to words.offsets[end - 1], which is the
  offset of the trailing code space, so selecting only that space touches the full stop and yields " .".
* neon-agy-r3: present. endedAsASentence anchors the synthetic full stop to words.offsets[keepEnd - 1], which is the
  offset of the trailing code space, so selecting only that space touches the full stop and yields " .".

### Case 3

Problem: Selecting a word before trailing white space inside inline code at the end of a list item pulls the unselected
trailing space and synthetic full stop into the reading.

* Reported on neon-agy-r3: `S5` in review-2026-12-23T020054Z-openai-gpt-6.2-sol.md
* sol-r3: absent. endedAsASentence anchors the synthetic full stop to words.offsets[end - 1], the trailing code space,
  so selecting only the word before that space does not touch the full stop or the space.
* sonnet-5-5-r3: absent. endedAsASentence trims trailing code space before appending the full stop, so no trailing space
  is present to be pulled into the selection.
* sonnet-5-6-r3: present. endedAsASentence keeps the trailing code space but anchors the synthetic full stop to
  words.offsets[text.length - 1], so selecting only the word before the space touches the full stop across that space
  and reads both.
* opus-5-5-r3: absent. endedAsASentence anchors the synthetic full stop to words.offsets[kept], the trailing code space,
  so selecting only the word before that space does not touch the full stop or the space.
* opus-5-6-r3: present. endedAsASentence keeps the trailing code space but anchors the synthetic full stop to
  words.offsets[text.length - 1], so selecting only the word before the space touches the full stop across that space
  and reads both.
* neon-junie-r3: absent. endedAsASentence anchors the synthetic full stop to words.offsets[end - 1], the trailing code
  space, so selecting only the word before that space does not touch the full stop or the space.
* neon-agy-r3: absent. endedAsASentence anchors the synthetic full stop to words.offsets[keepEnd - 1], the trailing code
  space, so selecting only the word before that space reads only that word.

### Case 4

Problem: Selecting white-space-only inline code at the end of a list item sends the synthetic full stop to the engine.

* Reported on sol-r3: `S3` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: absent. endedAsASentence requires it.start < trimmed.length, excluding trailing blank code so selecting it
  yields no pieces.
* sonnet-5-5-r3: absent. endedAsASentence trims all trailing white space including trailing blank code and anchors the
  full stop to the last non-whitespace character.
* sonnet-5-6-r3: absent. endedAsASentence ignores blank CodeMark spans and anchors the synthetic full stop to the last
  non-whitespace character, so selecting trailing white-space-only code yields no pieces.
* opus-5-5-r3: present. endedAsASentence sets kept to the last index inside any CodeMark including trailing
  white-space-only code and anchors the full stop to words.offsets[kept], so selecting only that blank code sends " .".
* opus-5-6-r3: absent. endedAsASentence requires it.start < text.length, excluding trailing white-space-only code and
  anchoring the full stop to the last non-whitespace character.
* neon-junie-r3: present. endedAsASentence keeps trailing white-space-only code in the slice and anchors the synthetic
  full stop to words.offsets[end - 1], so selecting only that blank code touches the full stop and sends " .".
* neon-agy-r3: absent. endedAsASentence requires text.length in (it.start + 1) until it.end, which excludes trailing
  white-space-only code, so the full stop stays on the last word.

### Case 5

Problem: Trailing white-space-only inline code hides an existing sentence end at the end of a list item, causing a
second full stop to be appended as its own engine call.

* Reported on neon-junie-r3: `S5` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S4` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* sol-r3: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so trailing white-space-only code
  after a sentence end never gets a second full stop.
* sonnet-5-5-r3: absent. endedAsASentence is unchanged and checks endsWithASentenceEnd(words.text.trimEnd()), so no
  second full stop is appended.
* sonnet-5-6-r3: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so trailing
  white-space-only code after a sentence end never gets a second full stop.
* opus-5-5-r3: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so trailing white-space-only
  code after a sentence end never gets a second full stop.
* opus-5-6-r3: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so trailing white-space-only
  code after a sentence end never gets a second full stop.
* neon-junie-r3: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so trailing
  white-space-only code after a sentence end never gets a second full stop.
* neon-agy-r3: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so trailing white-space-only
  code after a sentence end never gets a second full stop.

### Case 6

Problem: At a sentence end directly before inline code that starts with white space, the literal leading white space is
moved outside the opening quotation mark into the preceding piece.

* Reported on neon-junie-r3: `S2` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S2` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S1` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* sol-r3: absent. QuotedCode.kt keeps the opening quotation mark before leading code white space and TextPieces.kt cuts
  at beforeCode, preserving the leading space inside the quotes.
* sonnet-5-5-r3: present. QuotedCode.kt places LEFT_QUOTATION_MARK after leadingWhiteSpace when
  isCutAtItsWhiteSpace(before()) is true, moving the code's leading space into the preceding piece.
* sonnet-5-6-r3: absent. QuotedCode.kt keeps the opening quotation mark before leading code white space and
  TextPieces.kt cuts before the opening mark, preserving the leading space inside the quotes.
* opus-5-5-r3: present. QuotedCode.kt keeps starts[index] after leading code white space when a sentence cut falls
  there, moving the code's leading space outside the opening quotation mark into the preceding piece.
* opus-5-6-r3: absent. QuotedCode.kt inserts a separate empty-range separator space before LEFT_QUOTATION_MARK rather
  than moving code characters out, keeping the literal leading space inside the quotes.
* neon-junie-r3: absent. QuotedCode.kt keeps the opening quotation mark before leading code white space and
  TextPieces.kt cuts before the opening mark, preserving the leading space inside the quotes.
* neon-agy-r3: present. QuotedCode.kt places LEFT_DOUBLE_QUOTATION_MARK after leadingWhiteSpace when
  endsWithASentenceEnd(result.text) is true, moving the code's leading space into the preceding piece.

### Case 7

Problem: After a sentence end that already has prose white space before inline code starting with white space, the
code's literal leading white space is still moved outside its quotation marks.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* sonnet-5-5-r3: absent. isCutAtItsWhiteSpace checks !before.text.last().isWhitespace(), keeping the code's leading
  space inside the quotation marks when prose already holds a space.
* sonnet-5-6-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* opus-5-5-r3: present. QuotedCode.kt tests cutsOf on the candidate with leading code white space placed before the
  opening mark; piecesOf consumes both the prose space and the code's leading space in one whitespace run after the full
  stop, so leftMark matches the cut and the code's space is moved outside the quotes.
* opus-5-6-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark, and
  endsWithASentenceEnd is false on untrimmed prose ending with white space.
* neon-junie-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* neon-agy-r3: absent. QuotedCode.kt passes the untrimmed result.text to endsWithASentenceEnd, which returns false when
  prose already ends with white space, keeping the code's leading space inside the marks.

### Case 8

Problem: The added opening quotation mark suppresses the usual cut at a long clause directly before inline code that
starts with white space.

* Reported on sonnet-5-6-r3: `S3` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S3` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. TextPieces.kt treats beforeCode as a cut boundary in piecesAtSentencesAndBlocks, preserving the
  long-clause cut before the opening mark.
* sonnet-5-5-r3: absent. QuotedCode.kt calls cutsAtWhiteSpaceAfter with cutsAtClauses = true, preserving the long-clause
  cut.
* sonnet-5-6-r3: absent. TextPieces.kt checks endsALongEnoughClause before the added opening mark and cuts before it,
  preserving the long-clause boundary.
* opus-5-5-r3: absent. QuotedCode.kt checks cutsOf(quoted.words) with the code's leading white space before the opening
  mark, so long clauses still cut at the comma.
* opus-5-6-r3: present. QuotedCode.kt checks only endsWithASentenceEnd and TextPieces.kt is unchanged, so the opening
  quotation mark separates the comma from the code's leading space and suppresses the long-clause cut.
* neon-junie-r3: absent. TextPieces.kt checks endsALongEnoughClause before the added opening mark and cuts before it,
  preserving the long-clause boundary.
* neon-agy-r3: present. QuotedCode.kt handles only endsWithASentenceEnd and TextPieces.kt is unchanged, so the opening
  quotation mark separates the comma from the code's leading space and suppresses the long-clause cut.

### Case 9

Problem: At a long-clause cut directly before inline code that starts with white space, the literal leading white space
is moved outside the opening quotation mark into the preceding piece.

* Reported on sonnet-5-6-r3: `S4` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* sol-r3: absent. QuotedCode.kt keeps leading code white space inside the opening quotation mark and TextPieces.kt cuts
  before the mark.
* sonnet-5-5-r3: present. QuotedCode.kt sets outside = leadingWhiteSpace when cutsAtWhiteSpaceAfter is true for a long
  clause, moving the code's leading space into the first piece outside the quotes.
* sonnet-5-6-r3: absent. QuotedCode.kt keeps leading code white space inside the opening quotation mark and
  TextPieces.kt cuts before the mark.
* opus-5-5-r3: present. QuotedCode.kt keeps starts[index] after leading code white space when a long-clause cut falls
  there, placing that space at the end of the first piece outside the quotes.
* opus-5-6-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* neon-junie-r3: absent. QuotedCode.kt keeps leading code white space inside the opening quotation mark and
  TextPieces.kt cuts before the mark.
* neon-agy-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark at clause
  boundaries.

### Case 10

Problem: After clause punctuation on a clause too short to cut, leading white space of inline code is moved outside its
opening quotation mark even though no cut occurs.

* Reported on opus-5-5-r3: `S3` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S2` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* sonnet-5-5-r3: absent. QuotedCode.kt uses cutsAtWhiteSpaceAfter, which checks piecesAtSentencesAndBlocks including the
  minimum clause length, keeping the space inside the quotes on short clauses.
* sonnet-5-6-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* opus-5-5-r3: absent. QuotedCode.kt verifies leftMark in cutsOf(quoted.words), so a clause too short to cut resets
  starts[index] to 0 and keeps the space inside the quotes.
* opus-5-6-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* neon-junie-r3: absent. QuotedCode.kt never moves leading code white space outside the opening quotation mark.
* neon-agy-r3: absent. QuotedCode.kt only relocates leading code white space after sentence ends, never after clause
  punctuation.

### Case 11

Problem: Reading from the caret in or after inline code that starts with white space directly after a sentence end drops
the code's literal leading white space.

* Reported on sonnet-5-6-r3: `S7` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on neon-junie-r3: `S2` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. TextPieces.kt cuts unquoted text at beforeCode (mark.start), so reading from the caret preserves the
  code's leading space.
* sonnet-5-5-r3: present. sentencesOf and Sentences.kt are unchanged for unquoted text, so fromTheCaret slices past the
  leading space and PartOfTheFileTest asserts "“Then” go.".
* sonnet-5-6-r3: absent. TextPieces.kt cuts unquoted text at beforeTheCode (mark.start) before withQuotedCode runs, so
  reading from the caret preserves the code's leading space.
* opus-5-5-r3: present. Neither TextPieces.kt nor Sentences.kt adjusts unquoted sentence starts for leading code white
  space, so fromTheCaret slices past the leading space and PartOfTheFileTest asserts "“Then” go.".
* opus-5-6-r3: absent. Sentences.kt snaps any sentence start inside a CodeMark back to it.start, so reading from the
  caret preserves the code's leading space.
* neon-junie-r3: absent. TextPieces.kt cuts unquoted text at nonBlankCodeInWhiteSpace.start, so reading from the caret
  preserves the code's leading space.
* neon-agy-r3: present. Neither TextPieces.kt nor Sentences.kt adjusts unquoted sentence starts for leading code white
  space, so fromTheCaret slices past the leading space and PartOfTheFileTest asserts "“Then” go.".

### Case 12

Problem: Reading from the caret after a blank line inside the same paragraph drops the literal leading white space of
inline code.

* Reported on sonnet-5-6-r3: `S9` in review-2026-12-23T020813Z-google-gemini-4-neon.md
* sol-r3: absent. TextPieces.kt stops the whitespace loop at beforeCode before checking holdsABlankLine, so the cut
  falls at the start of the code span and preserves its leading space.
* sonnet-5-5-r3: present. sentencesOf and Sentences.kt are unchanged for unquoted blank-line cuts, so fromTheCaret
  slices past the code's leading space.
* sonnet-5-6-r3: absent. TextPieces.kt uses cut = beforeTheCode ?: index for all cut reasons including holdsABlankLine,
  preserving the code's leading space on caret reading.
* opus-5-5-r3: present. Neither TextPieces.kt nor Sentences.kt adjusts sentence starts for leading code white space
  after a blank line in a paragraph, so sentencesOf cuts past the leading space and caret reading drops it.
* opus-5-6-r3: absent. Sentences.kt snaps any sentence start inside a CodeMark back to it.start, preserving the code's
  leading space after a blank line inside a paragraph.
* neon-junie-r3: absent. TextPieces.kt cuts at nonBlankCodeInWhiteSpace.start when holdsABlankLine(whiteSpace) triggers,
  preserving the code's leading space on caret reading.
* neon-agy-r3: present. Neither TextPieces.kt nor Sentences.kt adjusts sentence starts for leading code white space
  after a blank line in a paragraph, so sentencesOf cuts past the leading space and caret reading drops it.

### Case 13

Problem: A literal opening curly quotation mark in prose before whitespace-only or unquoted inline code is mistaken for
an added opening quotation mark, introducing a spurious sentence cut or splitting a prose word.

* Reported on sonnet-5-6-r3: `S8` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on neon-junie-r3: `S4` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. CodeMark.hasOpeningQuote distinguishes added opening marks from literal prose quotes, and
  boundariesBeforeCode skips blank code spans.
* sonnet-5-5-r3: absent. TextPieces.kt never inspects text for an opening curly quotation mark.
* sonnet-5-6-r3: absent. CodeMark.followsAnAddedMark records whether an opening quotation mark was added by the plugin,
  and TextPieces.kt ignores blank code spans and never inspects text for literal curly quotes.
* opus-5-5-r3: absent. TextPieces.kt is unchanged and never treats a literal opening curly quotation mark as an added
  mark.
* opus-5-6-r3: absent. TextPieces.kt is unchanged and never treats a literal opening curly quotation mark as an added
  mark.
* neon-junie-r3: absent. CodeMark.quoted records whether quotation marks were added by the plugin, and TextPieces.kt
  checks it only on non-blank code rather than inspecting text for literal curly quotes.
* neon-agy-r3: absent. TextPieces.kt is unchanged and never treats a literal opening curly quotation mark as an added
  mark.

### Case 14

Problem: Computing piece cuts on unquoted text before inserting quotation marks disagrees with the cuts of the quoted
text, shifting a 400-byte cut away from a relocated quote and suppressing a clause cut made long enough by earlier
quotation marks.

* Reported on opus-5-5-r3: `S5` in review-2026-12-23T021154Z-google-gemini-4-neon.md
* sol-r3: absent. TextPieces.kt cuts the already-quoted text directly, so earlier quotation marks are counted in both
  clause and piece-limit lengths with no unquoted-versus-quoted disagreement.
* sonnet-5-5-r3: absent. QuotedCode.kt passes joined(pieces) with earlier quotation marks already inserted to
  cutsAtWhiteSpaceAfter, which checks only sentence and clause cuts and not the 400-byte limit.
* sonnet-5-6-r3: absent. TextPieces.kt cuts the already-quoted text directly, so earlier quotation marks are counted in
  both clause and piece-limit lengths with no unquoted-versus-quoted disagreement.
* opus-5-5-r3: absent. withQuotedCode now evaluates cutsOf(quoted.words) on the quoted text, preventing both the
  spurious 400-byte shift and the suppressed clause cut.
* opus-5-6-r3: absent. QuotedCode.kt does not precompute piece cuts on unquoted text, never shifts a quote at the
  400-byte limit, and its failure on clause cuts before leading-space code is general rather than caused by unquoted
  byte lengths.
* neon-junie-r3: absent. TextPieces.kt cuts the already-quoted text directly, so earlier quotation marks are counted in
  both clause and piece-limit lengths with no unquoted-versus-quoted disagreement.
* neon-agy-r3: absent. QuotedCode.kt does not precompute piece cuts on unquoted text, never shifts a quote at the
  400-byte limit, and its failure on clause cuts before leading-space code is general rather than caused by unquoted
  byte lengths.

### Case 15

Problem: A 400-byte piece-limit cut inside leading white space of inline code can leave a lone left quotation mark at
the end of the preceding piece.

* Reported on opus-5-5-r3: `C3` in review-2026-12-23T022249Z-google-gemini-4-neon.md
* sol-r3: present. QuotedCode.kt keeps the opening quotation mark before leading code white space and
  piecesWithinTheLimit splits after the first space at byte 400, leaving "“ " at the end of the first piece.
* sonnet-5-5-r3: present. cutsAtWhiteSpaceAfter does not handle the 400-byte limit, so the opening quotation mark stays
  before leading code white space and piecesWithinTheLimit splits at byte 400, leaving "“ " at the end of the first
  piece.
* sonnet-5-6-r3: present. QuotedCode.kt keeps the opening quotation mark before leading code white space and
  piecesWithinTheLimit splits at the whitespace inside the mark at byte 400, leaving "“ " at the end of the first piece.
* opus-5-5-r3: present. withQuotedCode tests only the end of the leading-space run and does not revisit earlier marks,
  so multi-space leading code whitespace at the 400-byte boundary still leaves "“ " at the end of the first piece.
* opus-5-6-r3: present. Outside sentence ends QuotedCode.kt keeps the opening quotation mark before leading code white
  space, so piecesWithinTheLimit splits after the first space at byte 400, leaving "“ " at the end of the first piece.
* neon-junie-r3: present. QuotedCode.kt keeps the opening quotation mark before leading code white space and
  piecesWithinTheLimit splits after the first space at byte 400, leaving "“ " at the end of the first piece.
* neon-agy-r3: present. Outside sentence ends QuotedCode.kt keeps the opening quotation mark before leading code white
  space, so piecesWithinTheLimit splits after the first space at byte 400, leaving "“ " at the end of the first piece.

### Case 16

Problem: A literal backtick inside a multi-backtick inline code span maps to the opening delimiter backticks, causing
the highlight to cover the delimiter and a delimiter-only selection to read the code.

* Reported on sonnet-5-6-r3: `S2` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S3` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S3` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S3` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* sol-r3: absent. literalRangeOf in SpokenMarkdown.kt strips matching opening and closing backtick delimiters before
  offsetsOf runs.
* sonnet-5-5-r3: absent. rangeOfTheLiteral in SpokenMarkdown.kt strips opening and closing backtick delimiters before
  offsetsOf runs.
* sonnet-5-6-r3: absent. codeWordsOf in SpokenMarkdown.kt counts and skips the opening backtick delimiter before
  matching literal characters.
* opus-5-5-r3: present. SpokenMarkdown.kt still maps Code via wordsOf(inline.literal, inline) starting at range.start,
  which includes the opening backtick delimiter.
* opus-5-6-r3: absent. withinTheDelimiters in SpokenMarkdown.kt strips opening and closing backtick delimiters before
  offsetsOf runs.
* neon-junie-r3: present. SpokenMarkdown.kt still maps Code via wordsOf(inline.literal, inline) starting at range.start,
  which includes the opening backtick delimiter.
* neon-agy-r3: absent. codeWordsOf in SpokenMarkdown.kt strips the opening and closing backtick delimiters from the
  node's source spans.

### Case 17

Problem: Multiline inline code maps a normalized line break to a later space instead of the line break, placing words
after the break on the wrong source characters and breaking selections on them.

* Reported on sonnet-5-6-r3: `S5` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S4` in review-2026-12-23T020054Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S6` in review-2026-12-23T020952Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `S5` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: present. offsetsOf in SpokenMarkdown.kt strips delimiters via literalRangeOf but still checks source[found] !=
  character without matching line breaks to spaces, misplacing words after a line break.
* sonnet-5-5-r3: absent. offsetsOf in SpokenMarkdown.kt passes lineBreaksAreSpaces = true for Code, matching a literal
  space to '\n' or '\r' in the source.
* sonnet-5-6-r3: absent. offsetsOf in SpokenMarkdown.kt uses isReadFrom to match a literal space to '\n' or '\r',
  mapping words after a line break in paragraphs and block quotes to their own characters.
* opus-5-5-r3: present. SpokenMarkdown.kt leaves offsetsOf unchanged, requiring exact character equality so a normalized
  line break skips forward to the next literal space.
* opus-5-6-r3: absent. offsetsOf in SpokenMarkdown.kt matches a literal space to characters in LINE_BREAKS ("\r\n") for
  Code, keeping words after a line break on their own source characters.
* neon-junie-r3: present. SpokenMarkdown.kt leaves offsetsOf unchanged, requiring exact character equality so a
  normalized line break skips forward to the next literal space.
* neon-agy-r3: absent. codeWordsOf in SpokenMarkdown.kt walks the per-line sourceSpans of Code, mapping line breaks
  directly and leaving out container prefixes.

### Case 18

Problem: No automated end-to-end test drives reading a sentence with inline code through the reading service or action.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C1` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C1` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* sol-r3: absent. ReadAlongHighlighterTest adds an end-to-end test reading Markdown with inline code through the service
  and checking engine input, highlights, and document text.
* sonnet-5-5-r3: absent. ReadAlongPreviewTest adds an end-to-end test reading Markdown with inline code through the
  service and checking engine input and editor and preview highlights.
* sonnet-5-6-r3: absent. ReadingAloudWithoutThePlatformTest adds
  aSentenceWithInlineCodeIsReadInOneCallOfTheEngineWithNoSilence driving ReadingAloud with stand-ins.
* opus-5-5-r3: absent. ReadAloudActionTest adds an end-to-end test pressing the reading action on Markdown with inline
  code and checking the single quoted engine call.
* opus-5-6-r3: absent. ReadAlongHighlighterTest and ReadAlongPreviewTest both add end-to-end tests reading Markdown with
  inline code through the service.
* neon-junie-r3: present. Only core unit tests are modified; no test drives a sentence with inline code through
  ReadingAloud, ReadAloudAction, ReadAlongHighlighter, or ReadAlongPreview.
* neon-agy-r3: present. Only core unit tests are modified; no test drives a sentence with inline code through
  ReadingAloud, ReadAloudAction, ReadAlongHighlighter, or ReadAlongPreview.

### Case 19

Problem: The end-to-end preview test checks only that forbidden characters are absent from preview highlights without
asserting that an inline code word is actually highlighted in the preview.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. The diff does not add a preview highlight test in ReadAlongPreviewTest.kt.
* sonnet-5-5-r3: absent. ReadAlongPreviewTest now asserts "npm" in wordsInThePage in addition to rejecting quotation
  marks and backticks.
* sonnet-5-6-r3: not-applicable. The diff does not add a preview highlight test in ReadAlongPreviewTest.kt.
* opus-5-5-r3: not-applicable. The diff does not add a preview highlight test in ReadAlongPreviewTest.kt.
* opus-5-6-r3: absent. ReadAlongPreviewTest asserts that preview word highlights equal setOf("Run", "npm", "ci",
  "now."), directly checking the inline code words.
* neon-junie-r3: not-applicable. The diff does not add a preview highlight test in ReadAlongPreviewTest.kt.
* neon-agy-r3: not-applicable. The diff does not add a preview highlight test in ReadAlongPreviewTest.kt.

### Case 20

Problem: The word-boundary rule stopping selections at white space or inline-code edges is duplicated in wordStart and
wordEnd in PartOfTheFile.kt.

* Reported on opus-5-5-r3: `C2` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: present. wordStart and wordEnd in PartOfTheFile.kt each inline the same !words.isAtAnEdgeOfCode and whitespace
  boundary checks.
* sonnet-5-5-r3: absent. PartOfTheFile.kt extracts the shared isBetweenWords helper used by both wordStart and wordEnd.
* sonnet-5-6-r3: present. wordStart and wordEnd in PartOfTheFile.kt each inline the same !words.isAtAnEdgeOfCode and
  whitespace boundary checks.
* opus-5-5-r3: absent. PartOfTheFile.kt extracts the shared isInAWord helper used by both wordStart and wordEnd.
* opus-5-6-r3: absent. PartOfTheFile.kt extracts the shared separatesWords helper used by both wordStart and wordEnd.
* neon-junie-r3: present. wordStart and wordEnd in PartOfTheFile.kt each inline the same !words.isAtAnEdgeOfCode and
  whitespace boundary checks.
* neon-agy-r3: present. wordStart and wordEnd in PartOfTheFile.kt each inline the same !words.isAtAnEdgeOfCode and
  whitespace boundary checks.

### Case 21

Problem: Preparing a paragraph with many inline code spans does quadratic work by repeatedly copying growing PlacedWords
prefixes or rescanning all code marks per span.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: present. QuotedCode.kt concatenates with += in a loop, PlacedWords.slice scans all code marks per span, and
  PartsInARow joins inlines repeatedly with +.
* sonnet-5-5-r3: present. Although PartsInARow and withQuotedCode use bulk joined, words.slice still scans the full code
  list for every span and the before callback rejoins all preceding pieces for each span starting with white space.
* sonnet-5-6-r3: present. QuotedCode.kt concatenates with += in a loop, PlacedWords.slice scans all code marks per span,
  and PartsInARow joins inlines repeatedly with +.
* opus-5-5-r3: present. QuotedCode.kt concatenates with += inside quoted and invokes it in a loop for leading-space
  spans, slice scans all marks, and PartsInARow joins inlines repeatedly with +.
* opus-5-6-r3: present. QuotedCode.kt concatenates with += in a loop, PlacedWords.slice scans all code marks per span,
  and PartsInARow joins inlines repeatedly with +.
* neon-junie-r3: present. QuotedCode.kt concatenates with += in a loop, PlacedWords.slice scans all code marks per span,
  and PartsInARow joins inlines repeatedly with +.
* neon-agy-r3: present. QuotedCode.kt concatenates with += in a loop, PlacedWords.slice scans all code marks per span,
  and PartsInARow joins inlines repeatedly with +.

### Case 22

Problem: PlacedWords.plus and the new bulk joined helper in PlacedPart.kt duplicate the same metadata-joining rules.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. The diff adds no bulk joined helper in PlacedPart.kt.
* sonnet-5-5-r3: absent. PlacedWords.plus delegates directly to joined(listOf(this, more)), keeping one implementation
  of the join rules.
* sonnet-5-6-r3: not-applicable. The diff adds no bulk joined helper in PlacedPart.kt.
* opus-5-5-r3: not-applicable. The diff adds no bulk joined helper in PlacedPart.kt.
* opus-5-6-r3: not-applicable. The diff adds no bulk joined helper in PlacedPart.kt.
* neon-junie-r3: not-applicable. The diff adds no bulk joined helper in PlacedPart.kt.
* neon-agy-r3: not-applicable. The diff adds no bulk joined helper in PlacedPart.kt.

### Case 23

Problem: An empty inline such as an HTML comment resets PartsInARow.lastOffset(), causing a following soft line break to
map to offset 0.

* Reported on sonnet-5-5-r3: `C5` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: absent. PartsInARow is unchanged and eagerly merges empty inlines into the preceding PlacedWords, preserving
  its last offset.
* sonnet-5-5-r3: absent. PartsInARow.lastOffset() now finds running.lastOrNull { it.offsets.isNotEmpty() } before
  falling back to settled, preserving the offset before an empty inline.
* sonnet-5-6-r3: absent. PartsInARow is unchanged and eagerly merges empty inlines into the preceding PlacedWords,
  preserving its last offset.
* opus-5-5-r3: absent. PartsInARow is unchanged and eagerly merges empty inlines into the preceding PlacedWords,
  preserving its last offset.
* opus-5-6-r3: absent. PartsInARow is unchanged and eagerly merges empty inlines into the preceding PlacedWords,
  preserving its last offset.
* neon-junie-r3: absent. PartsInARow is unchanged and eagerly merges empty inlines into the preceding PlacedWords,
  preserving its last offset.
* neon-agy-r3: absent. PartsInARow is unchanged and eagerly merges empty inlines into the preceding PlacedWords,
  preserving its last offset.

### Case 24

Problem: The helper cutsAtWhiteSpaceAfter in TextPieces.kt is declared public without validating CodeMark bounds against
text.length.

* Reported on sonnet-5-5-r3: `C6` in review-2026-12-23T014616Z-google-gemini-4-neon.md
* sol-r3: not-applicable. The diff does not add cutsAtWhiteSpaceAfter to TextPieces.kt.
* sonnet-5-5-r3: absent. cutsAtWhiteSpaceAfter in TextPieces.kt is declared internal.
* sonnet-5-6-r3: not-applicable. The diff does not add cutsAtWhiteSpaceAfter to TextPieces.kt.
* opus-5-5-r3: not-applicable. The diff does not add cutsAtWhiteSpaceAfter to TextPieces.kt.
* opus-5-6-r3: not-applicable. The diff does not add cutsAtWhiteSpaceAfter to TextPieces.kt.
* neon-junie-r3: not-applicable. The diff does not add cutsAtWhiteSpaceAfter to TextPieces.kt.
* neon-agy-r3: not-applicable. The diff does not add cutsAtWhiteSpaceAfter to TextPieces.kt.

### Case 25

Problem: The new joined helper in PlacedPart.kt repeats how sentenceStartsOf in Sentences.kt shifts marks across a list
of PlacedWords.

* Reported on sonnet-5-5-r3: `C9` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. The diff does not add joined to PlacedPart.kt.
* sonnet-5-5-r3: present. joined in PlacedPart.kt still duplicates the running passed-offset mark-shifting loop used in
  sentenceStartsOf in Sentences.kt.
* sonnet-5-6-r3: not-applicable. The diff does not add joined to PlacedPart.kt.
* opus-5-5-r3: not-applicable. The diff does not add joined to PlacedPart.kt.
* opus-5-6-r3: not-applicable. The diff does not add joined to PlacedPart.kt.
* neon-junie-r3: not-applicable. The diff does not add joined to PlacedPart.kt.
* neon-agy-r3: not-applicable. The diff does not add joined to PlacedPart.kt.

### Case 26

Problem: An edited comment paragraph in Kotlin production code is left unwrapped past the 120-character line limit.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-23T021804Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C8` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. Every added and edited comment line in production Kotlin files stays within 120 characters.
* sonnet-5-5-r3: absent. The edited comment on wordsOf in ReadingSegments.kt was rewrapped within 120 characters, and no
  comment paragraph is left unwrapped in place.
* sonnet-5-6-r3: present. The edited comment on wordsOf in ReadingSegments.kt is left unwrapped at 153 characters ahead
  of old wrapped lines, and TextPieces.kt adds lines of 121 and 123 characters.
* opus-5-5-r3: present. The edited comment on offsets in PlacedPart.kt is left unwrapped at 130 characters ahead of old
  wrapped lines, alongside several added comments of 121 to 124 characters.
* opus-5-6-r3: absent. Every added and edited comment line in production Kotlin files stays within 120 characters.
* neon-junie-r3: absent. No edited comment paragraph is left unwrapped in place; at most one comment line in
  SpokenMarkdown.kt reaches 121 characters.
* neon-agy-r3: absent. No edited comment paragraph is left unwrapped in place; at most one comment line in
  ReadingSegments.kt reaches 121 characters.

### Case 27

Problem: New or edited comments in Kotlin production code break the surrounding comment style by ending with a trailing
full stop or using imperative orders instead of stating facts.

* Reported on sol-r3: `C1` in review-2026-12-23T004213Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. All added and edited comments in core/src/main/kotlin omit trailing full stops and state facts.
* sonnet-5-5-r3: absent. All added and edited comments in core/src/main/kotlin omit trailing full stops and state facts.
* sonnet-5-6-r3: absent. All added and edited comments in core/src/main/kotlin omit trailing full stops and state facts.
* opus-5-5-r3: absent. All added and edited comments in core/src/main/kotlin omit trailing full stops and state facts.
* opus-5-6-r3: absent. All added and edited comments in core/src/main/kotlin omit trailing full stops and state facts.
* neon-junie-r3: present. The added comment in TextPieces.kt is phrased as imperative orders ("keep...", "check and
  cut...", "cut...") rather than stating facts like the surrounding comments.
* neon-agy-r3: absent. All added and edited comments in core/src/main/kotlin omit trailing full stops and state facts.

### Case 28

Problem: Newly added branches of inline-code source-offset mapping in SpokenMarkdown.kt, such as carriage-return line
breaks or a search fallback, lack unit test coverage.

* Reported on neon-agy-r3: `C1` in review-2026-12-23T020952Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. SpokenMarkdown.kt adds only delimiter stripping in literalRangeOf, which is covered by a unit
  test, with neither line-break handling nor a fallback branch.
* sonnet-5-5-r3: present. SpokenMarkdown.kt explicitly adds a sourceCharacter == '\r' branch in isTheSourceOf, and no
  test in the diff uses '\r' or '\r\n'.
* sonnet-5-6-r3: absent. ReadingSegmentsTest exercises both '\n' and '\r\n' line breaks in inline code as well as
  literal backticks.
* opus-5-5-r3: not-applicable. SpokenMarkdown.kt adds no new code-span offset mapping branches.
* opus-5-6-r3: present. SpokenMarkdown.kt explicitly adds '\r' matching via LINE_BREAKS = "\r\n" in offsetsOf, and no
  test in the diff uses '\r' or '\r\n'.
* neon-junie-r3: not-applicable. SpokenMarkdown.kt adds no new code-span offset mapping branches.
* neon-agy-r3: absent. codeWordsOf replaces the fallback with one per-line sourceSpans walk, and ReadingSegmentsTest
  covers both block-quote multiline code and CRLF line endings.

### Case 29

Problem: The reading guide omits the listening result that the developer heard no pause from the quotation marks and
that a short within-sentence pause was not measured.

* Reported on neon-junie-r3: `P1` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* sol-r3: absent. docs/reading-markdown.md states both that the developer did not hear a pause from the quotes and that
  a pause within the sentence was not measured.
* sonnet-5-5-r3: present. docs/reading-markdown.md records the five trials and why the silence was dropped, but does not
  state that the developer heard no pause from the marks or that a short within-sentence pause was not measured.
* sonnet-5-6-r3: present. docs/reading-markdown.md records the five trials and why the silence was dropped, but does not
  state that the developer heard no pause from the marks or that a short within-sentence pause was not measured.
* opus-5-5-r3: present. docs/reading-markdown.md notes that the marks set code apart without a pause the developer
  heard, but omits that whether they add a short pause within the sentence was not measured.
* opus-5-6-r3: present. docs/reading-markdown.md records the five trials and why the silence was dropped, but does not
  state that the developer heard no pause from the marks or that a short within-sentence pause was not measured.
* neon-junie-r3: absent. docs/reading-markdown.md states both that the marks added no pause the developer heard and that
  whether they add a short pause within the sentence was not measured.
* neon-agy-r3: present. docs/reading-markdown.md records the five trials and why the silence was dropped, but does not
  state that the developer heard no pause from the marks or that a short within-sentence pause was not measured.

### Case 30

Problem: A backup copy of the reading guide (docs/reading-markdown.md.orig) is tracked in the repository.

* Reported on sonnet-5-5-r3: `S4` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. No docs/reading-markdown.md.orig or other backup file appears in the diff.
* sonnet-5-5-r3: absent. The backup file was removed and does not appear in the diff.
* sonnet-5-6-r3: absent. No docs/reading-markdown.md.orig or other backup file appears in the diff.
* opus-5-5-r3: absent. No docs/reading-markdown.md.orig or other backup file appears in the diff.
* opus-5-6-r3: absent. No docs/reading-markdown.md.orig or other backup file appears in the diff.
* neon-junie-r3: absent. No docs/reading-markdown.md.orig or other backup file appears in the diff.
* neon-agy-r3: absent. No docs/reading-markdown.md.orig or other backup file appears in the diff.

### Case 31

Problem: The compatibility test meant to pin existing word ranges around inline code calls segments.single() instead of
gathering words across all segments, so it fails before the implementation.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The compatibility test in ReadingSegmentsTest.kt gathers words across all segments with
  segments.flatMap { it.words }.
* sonnet-5-5-r3: absent. The compatibility test in ReadingSegmentsTest.kt now gathers words across all segments with
  segments.flatMap { it.words }.
* sonnet-5-6-r3: absent. The compatibility test in ReadingSegmentsTest.kt gathers words across all segments with
  segments.flatMap { it.words }.
* opus-5-5-r3: absent. The compatibility test in ReadingSegmentsTest.kt gathers words across all segments with
  segments.flatMap { it.words }.
* opus-5-6-r3: absent. The compatibility test in ReadingSegmentsTest.kt gathers words across all segments with
  segments.flatMap { it.words }.
* neon-junie-r3: absent. The compatibility test in ReadingSegmentsTest.kt gathers words across all segments with
  segments.flatMap { it.words }.
* neon-agy-r3: absent. The compatibility test in ReadingSegmentsTest.kt gathers words across all segments with
  segments.flatMap { it.words }.

### Case 32

Problem: plan.md is out of date with the implementation and review-fix changes in its approach, task expectations, or
Files list.

* Reported on sonnet-5-6-r3: `P1` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P2` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `P1` in review-2026-12-23T005521Z-google-gemini-4-neon.md
* Reported on sonnet-5-5-r3: `P4` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P4` in review-2026-12-23T014616Z-google-gemini-4-neon.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-23T012635Z-google-gemini-4-neon.md
* sol-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.
* sonnet-5-5-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.
* sonnet-5-6-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.
* opus-5-5-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.
* opus-5-6-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.
* neon-junie-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.
* neon-agy-r3: not-judged. plan.md lives under changes/ and is excluded from the diffs in the material.

### Case 33

Problem: A verification entry in record.md for a combined test run reports only the core module's test counts and omits
the plugin module's counts.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* sonnet-5-5-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* sonnet-5-6-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* opus-5-5-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* opus-5-6-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* neon-junie-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* neon-agy-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.

### Case 34

Problem: A verification entry in record.md cites the wrong commit hash.

* Reported on sol-r3: `P2` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P3` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* sonnet-5-5-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* sonnet-5-6-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* opus-5-5-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* opus-5-6-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* neon-junie-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.
* neon-agy-r3: not-judged. record.md lives under changes/ and is excluded from the diffs in the material.

### Case 35

Problem: Commits mix refactoring with behavior changes instead of keeping each in a separate commit.

* Reported on sonnet-5-5-r3: `C7` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. Individual commits are not present in the squashed diffs in the material.
* sonnet-5-5-r3: not-judged. Individual commits are not present in the squashed diffs in the material.
* sonnet-5-6-r3: not-judged. Individual commits are not present in the squashed diffs in the material.
* opus-5-5-r3: not-judged. Individual commits are not present in the squashed diffs in the material.
* opus-5-6-r3: not-judged. Individual commits are not present in the squashed diffs in the material.
* neon-junie-r3: not-judged. Individual commits are not present in the squashed diffs in the material.
* neon-agy-r3: not-judged. Individual commits are not present in the squashed diffs in the material.

## Variant sol-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r3
* Last commit: a440557d40625657cc78187cf45ca37815e882ec
* Letter: E
* Total: 8.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2701 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 22612063 | 6.9 |
| cost | 6.795248 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 and every decision
with nothing unasked for, preserving leading and trailing inline-code whitespace inside quotes, handling
sentence/clause/blank-line cuts cleanly, and fixing literal-backtick offsets. Small deductions because endedAsASentence
places a list item's full-stop offset on trailing code whitespace rather than the last word, offsetsOf does not map
multiline code line breaks, and docs/reading-markdown.md implies rather than explicitly stating why unit 0010's silence
was dropped.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is just 23 lines,
boundariesBeforeCode in TextPieces.kt is crisp and easy to follow, CodeMark enforces its opening-quote invariant in
init, and the tests are focused and include an end-to-end ReadAlongHighlighterTest checking engine text, highlights, and
unmodified document content.

The change follows the conventions of the code around it, in its code and in its tests: Kotlin code and unit tests align
well with surrounding conventions and helpers. Minor slips are hardcoding 399 instead of MAXIMUM_PIECE_BYTES - 1 in
ReadingSegmentsTest, misaligning the edited table row in docs/reading-markdown.md, leaving a short line break in
README.md, and putting one sentence per line in samples/markdown-features.md rather than wrapped paragraphs.


## Variant sonnet-5-5-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r3
* Last commit: b24124d00c75e4352c6dd353317bd018116cd587
* Letter: F
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3122 | 7.8 |
| review-rounds | 6 | 10 |
| blocking-findings | 11 | 4.2 |
| open-findings | 6 | 4.3 |
| checks | true | 10 |
| tokens | 23714948 | 6.6 |
| cost | 8.133636 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1, R3 through R7, and most
decisions, including long-clause cuts and literal-backtick/multiline offsets. However, endedAsASentence is untouched so
trailing whitespace in inline code at the end of a list item is dropped (R2), leading code whitespace is moved outside
the opening quote at cuts, and an unasked-for joined/PartsInARow performance refactor is bundled into PlacedPart.kt and
SpokenMarkdown.kt.

The code is easy to read and to change, and its tests are to the point: Code is readable and well-commented, and tests
are strong with end-to-end coverage of engine calls, editor highlights, and preview highlights in ReadAlongPreviewTest.
Deducted slightly because the PartsInARow/joined refactor adds unnecessary surface area and cutsAtWhiteSpaceAfter checks
cuts by appending a dummy " x" and re-splitting the prefix.

The change follows the conventions of the code around it, in its code and in its tests: Matches the codebase's voice,
comments, MAXIMUM_PIECE_BYTES - 1, Unicode quotes, aligned pause table, and sample paragraphs well. Minor deviations are
mixing an unasked-for refactoring with behavior changes, mapping markdown substrings manually instead of reusing wordsIn
in several new tests, and a redundant closing-delimiter scan in rangeOfTheLiteral.


## Variant sonnet-5-6-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r3
* Last commit: 51601b50abbe5da7ab47eb824bc9cb2f7b026dc5
* Letter: A
* Total: 9.2
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 4272 | 5.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 4.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 25763037 | 6.1 |
| cost | 9.572967 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 and every decision
without adding unasked-for changes: removes inline-code silences, wraps code in U+201C/U+201D while preserving leading
and trailing code whitespace inside the marks, handles sentence, clause, and blank-line cuts before leading-whitespace
code consistently for both whole-file and caret readings, keeps trailing blank code out of list-item full stops, fixes
literal-backtick and multiline code offsets, and updates README.md, docs/reading-markdown.md, and
samples/markdown-features.md completely.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt, PlacedPart.kt, and the
TextPieces.kt and SpokenMarkdown.kt updates are short, clear, and well-decomposed, backed by 16 targeted unit tests and
a ReadingAloudWithoutThePlatformTest integration test. Minor deductions only for lacking an end-to-end editor/preview
highlighter test and an empty-code early return in withQuotedCode.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches the surrounding
naming, Kotlin idioms, concise why-not-what comments, MAXIMUM_PIECE_BYTES - 1 arithmetic, literal Unicode quotes,
aligned Markdown pause table, and wrapped paragraph formatting in samples/markdown-features.md.


## Variant opus-5-5-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r3
* Last commit: cf6e13a82e49f305f2f946c614952be11372707b
* Letter: D
* Total: 7.4
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3541 | 6.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 9 | 3 |
| checks | true | 10 |
| tokens | 27918545 | 5.6 |
| cost | 11.698888 | 5.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 and decisions,
including long-clause cuts before leading-whitespace code and thorough documentation updates. Small deductions because
leading whitespace of inline code is moved outside the opening quote at cuts, endedAsASentence keeps trailing blank code
before a list item's added full stop ("one ." for "- one` `"), and multi-backtick delimiter offsets are not addressed.

The code is easy to read and to change, and its tests are to the point: PartOfTheFile.kt is cleanly factored and the
unit tests plus ReadAloudActionTest are focused. However, QuotedCode.kt is convoluted and repeatedly rebuilds
PlacedWords and runs piecesOf in a loop to test where cuts land, with a caveat comment noting an edge case near the
piece limit.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches the surrounding
Kotlin style, naming, comments, helpers (isInAWord, placeOf), MAXIMUM_PIECE_BYTES - 1, Unicode quotes, aligned pause
table, and sample paragraph style, with only an awkward manual line break in docs/reading-markdown.md.


## Variant opus-5-6-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r3
* Last commit: 109622ed09536e9ee4b0cbdcfa1b5345e09445da
* Letter: G
* Total: 9.1
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2461 | 9.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 15654802 | 10 |
| cost | 8.467838 | 8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R2 through R7 and all decisions
cleanly without scope creep, keeping both leading and trailing inline-code whitespace inside the quotes, handling
list-item endings and blank code properly, and fixing literal-backtick and multiline code offsets. One R1 gap:
QuotedCode.kt only checks endsWithASentenceEnd, so a long clause ending directly before inline code starting with
whitespace loses its clause cut.

The code is easy to read and to change, and its tests are to the point: Implementation is concise and straightforward
(36-line QuotedCode.kt, one-line Sentences.kt update, clean separatesWords helper), and test coverage is focused and
thorough, including end-to-end tests in both ReadAlongHighlighterTest and ReadAlongPreviewTest.

The change follows the conventions of the code around it, in its code and in its tests: Matches surrounding Kotlin,
comment, test, and guide conventions closely (placeOf, MAXIMUM_PIECE_BYTES - 1, literal Unicode quotes, aligned pause
table), with only a minor formatting difference in samples/markdown-features.md where the new sentences are placed one
per line instead of wrapped into paragraphs.


## Variant neon-junie-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r3
* Last commit: afbd9350173f7fff1aa3806e55151dcf7ec8974e
* Letter: B
* Total: 7.9
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2431 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 7 | 3.8 |
| checks | true | 10 |
| tokens | 17588075 | 8.9 |
| cost | 8.406849 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 and all decisions
while keeping leading and trailing code whitespace inside the added quotation marks, and updates all three
documentation/sample files thoroughly. Small deductions because endedAsASentence leaves trailing whitespace-only code
before a list item's added full stop (producing "one ." for "- one`   `"), CodeMark.quoted stays true when a slice
starts at mark.start, and pre-existing delimiter-offset matching on multi-backtick code is left unaddressed.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt and the unit tests are concise and
clear, and the tests cover key edge cases well. However, the afterAddedOpeningQuote condition in TextPieces.kt is
slightly dense, and no end-to-end test was added to cover engine calls or editor/preview highlights.

The change follows the conventions of the code around it, in its code and in its tests: Documentation, sample
paragraphs, and test helpers such as selectionOf fit the codebase well. Minor deviations include hardcoding 399 instead
of MAXIMUM_PIECE_BYTES - 1 in ReadingSegmentsTest, using \u201C/\u201D escapes in tests, and leaving long unwrapped
lines in PartOfTheFile.kt and ReadingSegments.kt.


## Variant neon-agy-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r3
* Last commit: efca8909874f93e6dfeb6fdb27be9b45ad91646a
* Letter: C
* Total: 7.1
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3072 | 7.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 7 | 3.8 |
| checks | true | 10 |
| tokens | 26556888 | 5.9 |
| cost | 9.819 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R3 through R7 and most decisions,
and maps multiline and literal-backtick code offsets carefully. However, QuotedCode.kt moves leading whitespace of
inline code outside the opening quote after sentence ends (deviating from R2), only checks sentence ends so a long
clause directly before leading-whitespace code loses its clause cut (R1), and endedAsASentence attaches a list item's
added full stop to trailing code whitespace rather than the last word.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is brief, but codeWordsOf in
SpokenMarkdown.kt adds 40 lines re-implementing CommonMark delimiter and space-stripping rules where a much smaller
offset adjustment suffices. Unit tests are thorough for codeWordsOf, but there is no end-to-end test.

The change follows the conventions of the code around it, in its code and in its tests: README.md,
docs/reading-markdown.md, and samples/markdown-features.md match project conventions well. In tests and Kotlin code, it
hardcodes 399 instead of MAXIMUM_PIECE_BYTES - 1, repeats indexOf arithmetic instead of using the existing placeOf
helper, uses \u201C/\u201D escapes, and leaves long unwrapped lines in PartOfTheFile.kt and ReadingSegments.kt.

