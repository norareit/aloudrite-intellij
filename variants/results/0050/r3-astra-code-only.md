# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: opus-5-6-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | opus-5-6-r3 |
| 2 | 8.8 | sonnet-5-6-r3 |
| 3 | 8.6 | sol-r3 |
| 4 | 7.9 | neon-junie-r3 |
| 5 | 7.6 | sonnet-5-5-r3 |
| 6 | 7.5 | neon-agy-r3 |
| 7 | 7.3 | opus-5-5-r3 |

## Without each criterion

* Without `open-findings`: sol-r3 (differs from the recommended)
* Without `checks`: opus-5-6-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r3
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3, opus-5-6-r3 (differs
  from the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r3

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
* Re-weighted from the report: .variants/0050-read-inline-code-within-its-sentence/r3-astra.json
* The variants were cut from: c0354387123a4b2c95023ab55e17550033aaeb32

## Weights

* time: 0
* review-rounds: 0
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 0
* cost: 0
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | opus-5-5-r3, neon-agy-r3, opus-5-6-r3, neon-junie-r3, sol-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 2 | yes | sonnet-5-5-r3 | opus-5-5-r3 |
| 3 | yes | sonnet-5-6-r3, neon-junie-r3, sol-r3, sonnet-5-5-r3 | opus-5-6-r3, neon-agy-r3 |
| 4 | yes | sonnet-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3 |
| 5 | yes | opus-5-5-r3, sonnet-5-5-r3 | - |
| 6 | yes | opus-5-5-r3 | - |
| 7 | no | opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 8 | yes | sonnet-5-6-r3, neon-junie-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 9 | yes | sonnet-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 10 | yes | sonnet-5-6-r3, neon-junie-r3 | - |
| 11 | yes | opus-5-5-r3, neon-agy-r3, sonnet-5-6-r3, opus-5-6-r3, neon-junie-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, neon-agy-r3 |
| 12 | yes | opus-5-5-r3, neon-junie-r3 | - |
| 13 | yes | neon-agy-r3 | sonnet-5-6-r3, opus-5-6-r3 |
| 14 | yes | sonnet-5-6-r3 | sol-r3, opus-5-5-r3, neon-junie-r3, neon-agy-r3 |
| 15 | yes | sol-r3 | opus-5-5-r3, neon-junie-r3 |
| 16 | yes | neon-agy-r3, sonnet-5-6-r3, opus-5-6-r3, sonnet-5-5-r3 | opus-5-5-r3, neon-junie-r3 |
| 17 | yes | neon-agy-r3, sonnet-5-6-r3, sonnet-5-5-r3 | sol-r3, opus-5-5-r3, neon-junie-r3 |
| 18 | yes | neon-agy-r3 | sol-r3, opus-5-5-r3, neon-junie-r3 |
| 19 | yes | neon-agy-r3 | - |
| 20 | yes | opus-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, sonnet-5-5-r3 | neon-junie-r3, neon-agy-r3 |
| 21 | yes | sonnet-5-5-r3 | sol-r3, sonnet-5-6-r3, opus-5-5-r3 |
| 22 | no | sonnet-5-5-r3 | - |
| 23 | yes | opus-5-5-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 24 | no | sonnet-5-6-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 25 | yes | sonnet-5-5-r3 | - |
| 26 | yes | sonnet-5-5-r3 | - |
| 27 | no | sonnet-5-5-r3 | - |
| 28 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 29 | yes | sol-r3 | - |
| 30 | no | sonnet-5-6-r3, sonnet-5-5-r3 | sonnet-5-6-r3 |
| 31 | no | neon-junie-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-agy-r3 |
| 32 | no | sonnet-5-5-r3 | - |
| 33 | no | opus-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, sol-r3, sonnet-5-5-r3 | - |
| 34 | no | sonnet-5-6-r3 | - |
| 35 | no | sonnet-5-5-r3 | - |
| 36 | no | sol-r3, sonnet-5-5-r3 | - |
| 37 | yes | sonnet-5-5-r3 | - |

### Case 1

Problem: When the only space after a sentence end belongs to the next code span, the cut moves it outside the opening
quote into the preceding call.

* Reported on opus-5-5-r3: `S1` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S2` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S1` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S2` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: absent. boundariesBeforeCode places the sentence cut before the opening quote, not after the code space.
* sonnet-5-5-r3: present. isCutAtItsWhiteSpace moves the space outside when the prefix ends directly in a full stop. The
  Then test expects this.
* sonnet-5-6-r3: absent. TextPieces cuts before the added mark and the regression expects “ Then” in the second piece.
* opus-5-5-r3: present. The sentence-end test expects the first piece to end in a space and the second to start with
  “Then”, not “ Then”.
* opus-5-6-r3: absent. quotedCode supplies a separate synthetic separator before the quote and retains the complete
  literal inside.
* neon-junie-r3: absent. The quoted mark moves the cut back one character, leaving the space inside “ Then”.
* neon-agy-r3: present. quotedSpan emits the leading slice before the opening mark when afterSentenceEnd is true.

### Case 2

Problem: Even when prose already supplies the sentence separator, whole-file quoting moves the code's own leading space
before its opening mark.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. quotedLiteral encloses the whole literal and the splitter stops scanning prose spaces at the opening
  mark.
* sonnet-5-5-r3: absent. isCutAtItsWhiteSpace rejects a whitespace-ending prefix. The Open example expects one space
  outside and one inside.
* sonnet-5-6-r3: absent. withTheCodeAfter always puts the opening mark before the complete nonblank code.
* opus-5-5-r3: present. The trial placement puts both spaces before the mark. The cut after that run matches leftMark,
  so starts retains the displacement.
* opus-5-6-r3: absent. The literal is never sliced to supply a separator, even when prose ends in whitespace.
* neon-junie-r3: absent. quotedCodeSpan surrounds the entire slice, and a preceding prose space remains outside it.
* neon-agy-r3: absent. The prefix passed to endsWithASentenceEnd is not trimmed. A final prose space prevents the
  displacement.

### Case 3

Problem: An inserted opening quote hides the only whitespace after long-clause punctuation, suppressing the usual clause
cut.

* Reported on sonnet-5-6-r3: `S3` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S3` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The splitter tests the long-clause rule at the boundary before the quote. The npm example splits
  there.
* sonnet-5-5-r3: absent. cutsAtWhiteSpaceAfter enables clause cuts and the long-clause test expects a separate quoted
  piece.
* sonnet-5-6-r3: absent. endsALongEnoughClause checks the position before the added mark.
* opus-5-5-r3: absent. cutsOf uses piecesOf and the long-comma test expects two pieces.
* opus-5-6-r3: present. The additional separator is conditional on a sentence end, not a clause end, and the splitter is
  unchanged.
* neon-junie-r3: absent. The clause check uses checkAt before the opening quote, with a two-piece regression.
* neon-agy-r3: present. Only endsWithASentenceEnd permits a separator before the mark. A comma remains adjacent to the
  quote, not the space.

### Case 4

Problem: A long-clause cut is preserved by moving the code's leading whitespace outside its quotation marks.

* Reported on sonnet-5-6-r3: `S4` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The regression expects the second piece to start with “ npm”, including its space.
* sonnet-5-5-r3: present. The long-clause test expressly puts the code space after the comma in the first piece, outside
  “run”.
* sonnet-5-6-r3: absent. The long-clause fixture now cuts before the mark and keeps the space inside the next quoted
  literal.
* opus-5-5-r3: present. The long-clause test expects the first piece to end in comma-space and the next to start with
  “then”.
* opus-5-6-r3: absent. The clause cut is missed, but quotedCode does not move the literal space.
* neon-junie-r3: absent. The long-clause check and cut both precede the added mark, not the first nonblank code
  character.
* neon-agy-r3: absent. A comma does not trigger leadingWhiteSpace extraction. The cut is lost instead, but the literal
  stays intact.

### Case 5

Problem: Clause punctuation moves leading code whitespace outside the quotes even when the clause is too short to cut.

* Reported on opus-5-5-r3: `S3` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S2` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The short Check example explicitly retains the space inside “ npm” in one piece.
* sonnet-5-5-r3: absent. cutsAtWhiteSpaceAfter uses the actual clause threshold and the short-clause test keeps “ noun”.
* sonnet-5-6-r3: absent. The splitter checks clause length without changing the order of the mark and literal.
* opus-5-5-r3: absent. The tentative shift is undone when cutsOf has no cut there. The short-clause test keeps “ next”.
* opus-5-6-r3: absent. quotedCode encloses the complete code after a comma.
* neon-junie-r3: absent. Quote placement never extracts a prefix, regardless of clause length.
* neon-agy-r3: absent. A short comma clause does not satisfy the sentence-end check for moving whitespace.

### Case 6

Problem: Predicting quote placement from cuts on unquoted text ignores the byte changes from earlier spans, shifting the
400-byte limit or missing a 60-byte clause threshold.

* Reported on opus-5-5-r3: `S5` in review-2026-12-23T021154Z-google-gemini-4-neon.md
* sol-r3: absent. boundariesBeforeCode supplies positions, not advance length decisions. The clause check measures the
  text being split.
* sonnet-5-5-r3: absent. The boundary probe uses joined(pieces) with earlier spans already quoted or normalized, not the
  raw prefix.
* sonnet-5-6-r3: absent. Engine cuts use the quoted text and its marked positions directly, with no stale precomputed
  cut set.
* opus-5-5-r3: absent. cutsOf now receives quoted.words. Tests cover both the shifted limit and the clause made long
  enough by earlier quotes.
* opus-5-6-r3: not-applicable. The separator decision tests sentence punctuation only and has no byte-cut prediction
  step.
* neon-junie-r3: absent. TextPieces evaluates the actual engine text, including earlier quote bytes, rather than
  relocating marks from raw cuts.
* neon-agy-r3: not-applicable. quotedSpan uses only a sentence-end predicate, not a prediction of byte cuts on unquoted
  input.

### Case 7

Problem: At the hard byte limit a cut inside leading code whitespace can leave the opening quotation mark in a different
piece from the first code word.

* Reported on opus-5-5-r3: `C3` in review-2026-12-23T022249Z-google-gemini-4-neon.md
* sol-r3: present. boundariesBeforeCode changes sentence and clause scanning, not the subsequent byte-limit cut through
  the spaces.
* sonnet-5-5-r3: present. cutsAtWhiteSpaceAfter probes sentence and clause cuts only, so near byte 400 the quote can
  precede a split whitespace run.
* sonnet-5-6-r3: present. The 396-character test explicitly expects a left quote and space at the end of one piece and
  abcdef in the next.
* opus-5-5-r3: present. starts tests only after the whole leading run or before it and never revisits earlier marks. A
  limit inside the run can still isolate the mark.
* opus-5-6-r3: present. The added separator addresses sentence ends only. A byte cut can still follow whitespace
  immediately inside the mark.
* neon-junie-r3: present. The adjusted cut is in the sentence, clause and blank-line pass only. The limit can split the
  quoted leading spaces.
* neon-agy-r3: present. After ordinary prose the quote precedes the leading spaces, with no handling for a byte cut
  partway through them.

### Case 8

Problem: Reading from the caret after a sentence end slices past the leading space of nonblank inline code before
quoting it.

* Reported on sonnet-5-6-r3: `S7` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on neon-junie-r3: `S2` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. boundariesBeforeCode uses the mark start on raw text, and the caret regression expects “ Then”.
* sonnet-5-5-r3: present. The Then caret assertion drops the space. The new helper affects quote placement only after
  the raw selection.
* sonnet-5-6-r3: absent. beforeTheCode uses the raw code start before quoting. Caret tests cover both adjacent
  punctuation and a prose separator.
* opus-5-5-r3: present. The caret test on Then expects “Then” without its initial space. No raw sentence-start
  adjustment is added.
* opus-5-6-r3: absent. sentenceStartsOf moves starts inside a code mark back to its start. The caret test expects “
  Then”.
* neon-junie-r3: absent. The raw splitter cuts at nonBlankCodeInWhiteSpace.start and the caret tests retain the space
  with or without a prose space.
* neon-agy-r3: present. The caret test still expects the quote directly before Then, with the original leading space
  missing.

### Case 9

Problem: A blank line formed by consecutive breaks in one paragraph makes caret reading skip the next code span's
initial whitespace.

* Reported on sonnet-5-6-r3: `S9` in review-2026-12-23T020813Z-google-gemini-4-neon.md
* sol-r3: absent. The raw whitespace scan stops at the code boundary, so the two breaks do not consume the code's
  leading space.
* sonnet-5-5-r3: present. The raw blank-line scanner and sentence starts are unchanged. The later quotation probe cannot
  recover a space already sliced away.
* sonnet-5-6-r3: absent. holdsABlankLine shares the beforeTheCode cut. A two-break caret regression expects “ world”.
* opus-5-5-r3: present. The raw blank-line cut still consumes the whitespace run and sentenceStartsOf does not restore
  the code start.
* opus-5-6-r3: absent. The sentenceStartsOf correction rewinds any start inside a code mark, including one produced by a
  blank line.
* neon-junie-r3: absent. The blank-line branch uses the same cut at nonBlankCodeInWhiteSpace.start as the sentence
  branch.
* neon-agy-r3: present. No change to the blank-line cut or caret starts prevents the raw slice from starting after the
  code space.

### Case 10

Problem: The splitter mistakes a literal left curly quote in prose for a plugin-added mark and introduces a cut before
blank or not-yet-quoted code.

* Reported on sonnet-5-6-r3: `S8` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on neon-junie-r3: `S4` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Only hasOpeningQuote moves the boundary back, and blank code is excluded from boundariesBeforeCode.
* sonnet-5-5-r3: absent. The probe passes the actual prefix to the ordinary splitter, which has no special rule for a
  literal left quote.
* sonnet-5-6-r3: absent. The cutter uses followsAnAddedMark and excludes blank spans. Both prose-quote regressions are
  present.
* opus-5-5-r3: absent. Quote positions are recorded during assembly, not inferred from a prose character. The ordinary
  splitter does not skip literal curly quotes.
* opus-5-6-r3: absent. The sentence check examines the actual prefix and does not skip a prose left quote.
* neon-junie-r3: absent. Only a CodeMark with quoted set permits looking behind the opening mark. Tests cover raw caret
  and blank-code readings.
* neon-agy-r3: absent. No scan treats a literal opening quote as transparent to sentence punctuation.

### Case 11

Problem: Adding list-item punctuation trims code characters before quoting, losing a literal trailing space or an entire
whitespace-only code span before it can become one space.

* Reported on opus-5-5-r3: `S2` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S1` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S1` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* sol-r3: present. The nonblank x-space case is kept, but the trailing blank-code test explicitly expects Say. with no
  intervening space.
* sonnet-5-5-r3: present. The diff joins code to prose but leaves the original trimEnd-based list termination unchanged,
  so even a nonblank code literal can lose its last space.
* sonnet-5-6-r3: present. codeEnd preserves a nonblank literal's trailing space but explicitly excludes blank marks, so
  the final blank span in one followed by blank code disappears.
* opus-5-5-r3: absent. kept includes any character inside a code mark. Tests require both Use “x ”. and one .
* opus-5-6-r3: present. lastCode must start before the trimmed length. This retains foo's final space but drops a wholly
  blank trailing code span.
* neon-junie-r3: absent. Trimming stops at any marked character. Tests assert both the literal x-space and one
  normalized space before the stop.
* neon-agy-r3: present. keepEnd preserves the space in echo but only extends a mark containing the trim point in its
  interior. A trailing entirely blank mark is discarded.

### Case 12

Problem: Whitespace-only code after an already terminated list item hides the sentence end, causing a second full stop
in its own call.

* Reported on opus-5-5-r3: `S4` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S5` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The function returns on a sentence end in trimmed before appending punctuation.
* sonnet-5-5-r3: absent. The shared original list logic still checks the trimmed text for a terminator before appending
  a stop.
* sonnet-5-6-r3: absent. The early return checks the trimmed text before extending the retained range.
* opus-5-5-r3: absent. The terminator check uses trimEnd before preserving the code. Done. with blank code has one
  piece.
* opus-5-6-r3: absent. The existing stop is detected on trimEnd before lastCode is consulted.
* neon-junie-r3: absent. The check trims only for detection. Close. with one or several code spaces yields one piece.
* neon-agy-r3: absent. endsWithASentenceEnd checks the trimmed text before keepEnd is computed.

### Case 13

Problem: Selecting only the last code word of a list item pulls unselected trailing code whitespace into the quoted
reading because the added stop shares the word's offset.

* Reported on neon-agy-r3: `S5` in review-2026-12-23T020054Z-openai-gpt-6.2-sol.md
* sol-r3: absent. For nonblank code the stop is anchored at the retained end, not at the last letter before a space.
* sonnet-5-5-r3: absent. The unchanged trim removes the space entirely, so the added stop cannot pull it into the word
  selection.
* sonnet-5-6-r3: present. The slice extends to codeEnd but the stop uses text.length - 1 in trimmed text, so selecting
  the final letter also reaches past the space.
* opus-5-5-r3: absent. The stop takes offsets[kept], the space's offset when a trailing space is retained, not the
  preceding word's.
* opus-5-6-r3: present. The range extends to lastCode.end while the stop still uses the last nonblank offset, enclosing
  the intervening space in the selection.
* neon-junie-r3: absent. The added stop takes offsets[end - 1] from the preserved code space, outside the selected word.
* neon-agy-r3: absent. The stop uses keepEnd - 1. The echo-only selection explicitly expects “echo” without the space.

### Case 14

Problem: Selecting just the trailing space of a nonblank code literal at the end of a list item speaks the synthetic
full stop.

* Reported on sonnet-5-6-r3: `S6` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* sol-r3: present. The blank-span fix still preserves x-space and uses offsets[end - 1] for its stop, tying the stop to
  that literal space.
* sonnet-5-5-r3: absent. The original trim removes the space and anchors the stop to the preceding nonblank character.
* sonnet-5-6-r3: absent. The stop uses the trimmed last letter. The test selecting only the space after x expects no
  pieces.
* opus-5-5-r3: present. The retained final space and the stop both take offsets[kept], so the space selection reaches
  punctuation.
* opus-5-6-r3: absent. The stop uses text.length - 1 from trimmed text even when the slice retains the code's last
  space.
* neon-junie-r3: present. end retains the code space and the stop takes that same end - 1 offset.
* neon-agy-r3: present. For echo followed by a literal space, keepEnd - 1 points to that space and supplies the stop's
  offset too.

### Case 15

Problem: A wholly blank code span at a list item's end takes the synthetic stop's source range, so selecting only the
blank span speaks punctuation.

* Reported on sol-r3: `S3` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: absent. A blank trailing mark cannot extend the trimmed end. The Say test selects all three spaces and expects
  no pieces.
* sonnet-5-5-r3: absent. The unchanged list trim leaves the synthetic stop attached to the preceding word rather than
  the blank code.
* sonnet-5-6-r3: absent. Blank marks do not extend codeEnd and the stop uses the last nonblank offset.
* opus-5-5-r3: present. kept includes the last space of blank code and supplies the appended stop's offset.
* opus-5-6-r3: absent. The stop always takes the last non-whitespace offset, not an offset from the blank span.
* neon-junie-r3: present. The trimming loop preserves even wholly blank code and assigns its last space's offset to the
  stop.
* neon-agy-r3: absent. A wholly blank trailing span does not contain the trimmed endpoint in its interior, so the stop
  stays on the preceding word.

### Case 16

Problem: A literal backtick at the start of multi-backtick code maps to the opening delimiter, highlighting it and
making delimiter-only selections read code.

* Reported on neon-agy-r3: `S3` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S2` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S3` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S3` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. literalRangeOf excludes the opening run and its matching closing run. The literal-backticks test
  checks the source word.
* sonnet-5-5-r3: absent. rangeOfTheLiteral strips both runs and the double-backtick test checks the exact source
  substring.
* sonnet-5-6-r3: absent. The offset cursor skips the counted opening backticks before matching the literal.
* opus-5-5-r3: present. Code still passes its literal and the complete node to generic wordsOf, with no exclusion of the
  opening fence.
* opus-5-6-r3: absent. withinTheDelimiters bounds the code search on both sides. Tests check the word and the delimiter
  selection.
* neon-junie-r3: present. The Code branch still calls wordsOf on the whole node. The generic search can match the
  literal backtick to the first delimiter.
* neon-agy-r3: absent. codeWordsOf removes the delimiter runs from the source spans before mapping the literal. Tests
  reject a delimiter-only selection.

### Case 17

Problem: A code newline normalized to a space matches a later source space, shifting word highlights and losing
selections after the break.

* Reported on neon-agy-r3: `S4` in review-2026-12-23T020054Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S5` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S5` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: present. literalRangeOf narrows the search to inside the delimiters but leaves the exact-character search for
  a space unchanged.
* sonnet-5-5-r3: absent. isTheSourceOf accepts CR and LF when lineBreaksAreSpaces is true. The first/second/third test
  checks all three source words.
* sonnet-5-6-r3: absent. isReadFrom matches the normalized space to CR or LF. Tests select run after either line ending.
* opus-5-5-r3: present. The unchanged generic literal search has no newline-to-space match, so it can skip the word
  following a newline.
* opus-5-6-r3: absent. For Code, isReadFrom accepts LINE_BREAKS for a literal space. The multiline word-range test
  covers the result.
* neon-junie-r3: present. Code still uses the generic whole-node matcher without matching a normalized space to a source
  break.
* neon-agy-r3: absent. The source-span walk inserts a space mapped to the previous line's end. LF and CRLF selection
  tests cover the following word.

### Case 18

Problem: In multiline code inside a block quote, a continuation marker with no following space can cause the word after
the break to map to padding or a later word.

* Reported on neon-agy-r3: `S6` in review-2026-12-23T020952Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The bounded search still needs a literal source space and can consume the padding after second on an
  unspaced quote continuation.
* sonnet-5-5-r3: absent. Code offsets accept the source newline for the separator, so no space after the container
  marker is needed for the reported words.
* sonnet-5-6-r3: absent. The newline itself satisfies the space match, and the next letter search passes over the
  block-quote marker without consuming the word.
* opus-5-5-r3: present. The generic search for the normalized space skips the newline and the unspaced container prefix,
  reaching the space after the next word.
* opus-5-6-r3: absent. Matching a code space to LINE_BREAKS prevents the search from advancing to the space after the
  continuation word.
* neon-junie-r3: present. There is neither a per-line mapping nor a line-break match. In the a/newline/>b c example the
  first space matched follows b.
* neon-agy-r3: absent. codeWordsOf walks per-line spans without container prefixes and inserts the separator itself. The
  tests cover both forms of the block quote.

### Case 19

Problem: The code-offset mapper adds special CRLF normalization and a length-mismatch fallback for container lines
without unit tests covering those branches.

* Reported on neon-agy-r3: `C1` in review-2026-12-23T020952Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. The only new mapping step bounds the literal range, with no CRLF or container fallback branch.
* sonnet-5-5-r3: not-applicable. The ordinary search accepts line-break characters directly; there is no separate CRLF
  count or length fallback.
* sonnet-5-6-r3: not-applicable. There is no separate CRLF counter or length-based fallback. The uniform matcher also
  has a CRLF test.
* opus-5-5-r3: not-applicable. No dedicated normalization or fallback branch is introduced.
* opus-5-6-r3: not-applicable. A single LINE_BREAKS predicate handles individual characters without either special
  branch.
* neon-junie-r3: not-applicable. The generic mapper is unchanged and has neither new branch.
* neon-agy-r3: absent. The span walk replaces both branches. New tests exercise CRLF and block quotes with and without a
  space after the marker.

### Case 20

Problem: No automated end-to-end test drives a reading with inline code through the action or service and checks the
single quoted engine call.

* Reported on opus-5-5-r3: `C1` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `C1` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C1` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. ReadAlongHighlighterTest drives playback and checks both the single quoted call and the highlighted
  npm word.
* sonnet-5-5-r3: absent. ReadAlongPreviewTest drives a reading, checks one quoted engine input and observes both editor
  and page.
* sonnet-5-6-r3: absent. ReadingAloudWithoutThePlatformTest runs reading.read, checks textsMade and heard, and verifies
  completion.
* opus-5-5-r3: absent. ReadAloudActionTest presses the button and compares textsMade to one quoted README.md sentence.
* opus-5-6-r3: absent. ReadAlongHighlighterTest runs the service and asserts one quoted npm ci call and editor
  highlights. A preview test also exercises the reading.
* neon-junie-r3: present. The diff checks constructed words and segments but adds no action or service reading with an
  engine assertion.
* neon-agy-r3: present. The added feature tests stop at core parsing, selection and ReadingSegments. None drives a
  reading to the engine stand-in.

### Case 21

Problem: The end-to-end reading test can pass without ever observing an inline-code word highlighted in the preview.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: present. The integration test requires npm in the editor but checks no preview highlight.
* sonnet-5-5-r3: absent. In addition to rejecting marks, the test positively requires npm in wordsInThePage.
* sonnet-5-6-r3: present. The platform-free end-to-end test checks audio and completion without requiring a preview
  word.
* opus-5-5-r3: present. The action test checks textsMade only. It would pass if the preview drew no code word.
* opus-5-6-r3: absent. ReadAlongPreviewTest requires the drawn word set to include both npm and ci and checks the
  sentence.
* neon-junie-r3: not-applicable. The change has no end-to-end reading test to evaluate for a vacuous preview assertion.
* neon-agy-r3: not-applicable. There is no new end-to-end reading test whose preview assertions can be examined.

### Case 22

Problem: The regression test for unchanged word ranges and weights assumes a single segment, so it fails on the previous
multi-segment reading before reaching its assertions.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The highlighted-word and weight assertions operate on a flattened word list.
* sonnet-5-5-r3: absent. theWordsAroundInlineCodeAreTheSameWithTheQuotationMarksAndTheirWeights now flattens segments
  and checks each source substring.
* sonnet-5-6-r3: absent. theWordsOfInlineCodeAreApartFromWhatTouchesIt uses flatMap before checking words and weights.
* opus-5-5-r3: absent. The touching-words and weights test uses segments.flatMap. The single() assertion is in a
  different quote-specific test.
* opus-5-6-r3: absent. The touching-code test flattens every segment's words before checking ranges and weights.
* neon-junie-r3: absent. The no-weight test uses segments.flatMap rather than requiring a single segment.
* neon-agy-r3: absent. addedQuotationMarksAreNoWordAndCountForNothingInWeights gathers words across all segments.

### Case 23

Problem: The backward and forward selection scans independently encode the same word-boundary decision about adjacent
whitespace and code edges.

* Reported on opus-5-5-r3: `C2` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: present. Each scan spells out the same code-edge and two whitespace conditions.
* sonnet-5-5-r3: absent. isBetweenWords holds the decision once and both loops call it.
* sonnet-5-6-r3: present. The two loops repeat the full conjunction. Only the code-edge subcheck is shared.
* opus-5-5-r3: absent. Both loops call isInAWord for the full boundary decision.
* opus-5-6-r3: absent. Both scans delegate the combined rule to separatesWords.
* neon-junie-r3: present. Both loops independently test isAtAnEdgeOfCode and whitespace on either side.
* neon-agy-r3: present. wordStart and wordEnd each combine both whitespace checks and isAtAnEdgeOfCode.

### Case 24

Problem: Preparing a code-dense paragraph performs quadratic or worse work before playback by repeatedly copying growing
prefixes or scanning all code marks for every span.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: present. withQuotedCode repeatedly concatenates the accumulated prefix and slice maps over the whole mark
  list.
* sonnet-5-5-r3: present. Bulk joining removes one source of copying, but every span still slices the marked input and
  leading-space spans call joined(pieces) on the prefix.
* sonnet-5-6-r3: present. The quote loop repeatedly adds to the prefix and slice filters the entire code list on each
  call.
* opus-5-5-r3: present. quoted repeatedly adds to an immutable prefix, and withQuotedCode rebuilds the entire candidate
  for each leading-space mark.
* opus-5-6-r3: present. Each pass through words.code appends slices to the growing quoted value via PlacedWords.plus.
* neon-junie-r3: present. The result += loop copies growing text and offsets. Each slice also walks all marks.
* neon-agy-r3: present. Each span slices the original and uses result += to copy the accumulated PlacedWords.

### Case 25

Problem: The two-part plus operator and the bulk join independently implement the same rules for offsets, ends, blocks
and shifted marks.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. There is only the existing pairwise join.
* sonnet-5-5-r3: absent. plus delegates to joined(listOf(this, more)), leaving the metadata rules in one place.
* sonnet-5-6-r3: not-applicable. There is no second bulk join for PlacedWords metadata.
* opus-5-5-r3: not-applicable. No bulk PlacedWords join is added alongside plus.
* opus-5-6-r3: not-applicable. The quoted pieces are assembled with plus alone.
* neon-junie-r3: not-applicable. No bulk metadata join is introduced.
* neon-agy-r3: not-applicable. Assembly uses plus without a bulk join implementation.

### Case 26

Problem: An empty inline at the end of a pending run hides the last real offset, mapping a following soft break to zero
and extending selections incorrectly.

* Reported on sonnet-5-5-r3: `C5` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. The pending-run implementation is not part of this diff.
* sonnet-5-5-r3: absent. lastOffset finds the last running entry with nonempty offsets. The comment followed by a line
  break has a selection regression.
* sonnet-5-6-r3: not-applicable. The change does not add pending-run offset handling.
* opus-5-5-r3: not-applicable. PartsInARow still joins adjacent words immediately and has no pending-run lookup.
* opus-5-6-r3: not-applicable. There is no new pending-run buffer in PartsInARow.
* neon-junie-r3: not-applicable. Adjacent words are still joined eagerly rather than searched as pending entries.
* neon-agy-r3: not-applicable. No buffered list of unjoined inlines is introduced.

### Case 27

Problem: A public cutsAtWhiteSpaceAfter helper accepts marks beyond the original text because validation sees the
appended separator and sentinel.

* Reported on sonnet-5-5-r3: `C6` in review-2026-12-23T014616Z-google-gemini-4-neon.md
* sol-r3: not-applicable. The private boundariesBeforeCode works on the original text, not an extended probe.
* sonnet-5-5-r3: absent. cutsAtWhiteSpaceAfter is now internal rather than a public entry point.
* sonnet-5-6-r3: not-applicable. The splitter uses code metadata directly, with no such helper.
* opus-5-5-r3: not-applicable. cutsOf is private and uses the quoted words without appending a sentinel.
* opus-5-6-r3: not-applicable. There is no cutsAtWhiteSpaceAfter helper.
* neon-junie-r3: not-applicable. No synthetic suffix is used to probe a cut.
* neon-agy-r3: not-applicable. No sentinel-based boundary probe is added.

### Case 28

Problem: The new bulk join repeats the text concatenation and running-length shifts of code and number marks already
used to compute sentence starts.

* Reported on sonnet-5-5-r3: `C9` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. No list-based PlacedWords join is introduced.
* sonnet-5-5-r3: present. joined concatenates texts and shifts both mark lists by passed. Sentences.kt changes only a
  comment, leaving sentenceStartsOf's independent join in place.
* sonnet-5-6-r3: not-applicable. The change assembles pairs rather than adding a running-length bulk join.
* opus-5-5-r3: not-applicable. No bulk join of PlacedWords is added.
* opus-5-6-r3: not-applicable. sentenceStartsOf changes but there is no new bulk metadata join.
* neon-junie-r3: not-applicable. The quotation loop adds no joined helper for lists of placed words.
* neon-agy-r3: not-applicable. There is no new joined function for sentenceStartsOf to share.

### Case 29

Problem: New Kotlin comments depart from the surrounding declarative style by giving an instruction or ending the final
sentence with a full stop.

* Reported on sol-r3: `C1` in review-2026-12-23T004213Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The horizontal-rule comment is declarative without a final period. The former quote-placement
  instruction is gone.
* sonnet-5-5-r3: absent. The new comments explain the conditions for the cut and join in declarative prose without
  terminal periods.
* sonnet-5-6-r3: absent. The new comments describe the boundary and source rules without issuing instructions or ending
  in full stops.
* opus-5-5-r3: absent. The quote-placement and list comments state facts. Periods inside the longer paragraph do not end
  the comment.
* opus-5-6-r3: absent. The separator explanation continues after its first sentence and ends without a full stop, as do
  the other changed comments.
* neon-junie-r3: absent. The quotation and list comments describe the resulting behavior and omit final full stops.
* neon-agy-r3: absent. The new comments describe the wrapping, mapping and list behavior without terminal full stops.

### Case 30

Problem: The expanded wordsOf comment in ReadingSegments.kt is left with an unwrapped first line well beyond the
120-character limit.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-23T021804Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C8` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The word-separation code changes without an overlong addition to the wordsOf comment.
* sonnet-5-5-r3: absent. The diff rewraps the complete wordsOf paragraph across four lines rather than extending its
  first line.
* sonnet-5-6-r3: present. The first wordsOf comment line is 153 characters, with the old continuation lines still in
  place.
* opus-5-5-r3: absent. The wordsOf header is not lengthened. The new explanation is inside the character scan.
* opus-5-6-r3: absent. The expanded wordsOf explanation is reflowed across five lines.
* neon-junie-r3: absent. The added explanation is local to the whitespace test and does not lengthen the wordsOf header.
* neon-agy-r3: absent. The change edits the local whitespace comment rather than extending the first line of the wordsOf
  header.

### Case 31

Problem: The reading guide omits the distinction between hearing no pause from the quotes and not having measured a
possible short pause within the sentence.

* Reported on neon-junie-r3: `P1` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The guide states that the developer heard no pause from quotes and that an internal pause was not
  measured.
* sonnet-5-5-r3: present. The comparison covers naturalness and inserted silences but not the two observations about a
  pause from the marks themselves.
* sonnet-5-6-r3: present. The guide reports the preference for quotes but not the absence of an audible pause or the
  lack of a local measurement.
* opus-5-5-r3: present. The guide says the developer heard no pause but omits that a short within-sentence pause was not
  measured.
* opus-5-6-r3: present. The guide describes the old silences and preferred versions without distinguishing an inaudible
  pause from an unmeasured one.
* neon-junie-r3: absent. The curly-quote bullet explicitly records both what the developer heard and what was not
  measured.
* neon-agy-r3: present. The five-way comparison and no-added-silence statement give neither the listening observation
  about a pause nor the measurement caveat.

### Case 32

Problem: An intermediate .orig backup of the reading guide is tracked alongside the canonical guide.

* Reported on sonnet-5-5-r3: `S4` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The guide changes introduce no .orig file.
* sonnet-5-5-r3: absent. The final diff edits reading-markdown.md without adding the reported backup.
* sonnet-5-6-r3: absent. The documentation diff adds no backup copy.
* opus-5-5-r3: absent. The only changed guide is docs/reading-markdown.md.
* opus-5-6-r3: absent. There is no reading-markdown.md.orig path in the diff.
* neon-junie-r3: absent. Only the canonical reading guide is changed under docs.
* neon-agy-r3: absent. The guide is edited in place with no .orig addition.

### Case 33

Problem: The plan's file list or approach is stale after review fixes, omitting changed files or retaining superseded
descriptions of splitting, quoting or tests.

* Reported on opus-5-5-r3: `P1` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P2` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-23T012635Z-google-gemini-4-neon.md
* Reported on sol-r3: `P1` in review-2026-12-23T005521Z-google-gemini-4-neon.md
* Reported on sonnet-5-5-r3: `P4` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P4` in review-2026-12-23T014616Z-google-gemini-4-neon.md
* sol-r3: not-judged. The highlighter test appears in the diff but the plan's inventory does not.
* sonnet-5-5-r3: not-judged. The final plan is not supplied, so its approach and inventory cannot be checked against the
  splitter and preview test.
* sonnet-5-6-r3: not-judged. TextPieces and its tests are visible, but the plan's file list and ticked expectations are
  not.
* opus-5-5-r3: not-judged. The diff shows the action test and quote logic but excludes the final plan's approach and
  file list.
* opus-5-6-r3: not-judged. The changed plugin tests are visible but their inclusion in plan.md is not.
* neon-junie-r3: not-judged. The supplied diff omits plan.md and its description of the splitter.
* neon-agy-r3: not-judged. The final plan is excluded, so its file list cannot be compared to the change.

### Case 34

Problem: The plan describes quotation placement at sentence and clause boundaries without accounting for relocation at
the hard byte limit.

* Reported on sonnet-5-6-r3: `P1` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. No final plan is supplied for comparison with the cut logic.
* sonnet-5-5-r3: not-judged. The diff shows the boundary probe, not the plan's description of its scope.
* sonnet-5-6-r3: not-judged. The hard-limit test is visible, but the final wording of plan.md cannot be checked.
* opus-5-5-r3: not-judged. The quote-placement algorithm is visible but the plan's explanation of byte-limit cuts is
  excluded.
* opus-5-6-r3: not-judged. The plan's coverage of hard-limit behavior is outside the diff.
* neon-junie-r3: not-judged. The implementation cannot establish what the excluded plan says about byte limits.
* neon-agy-r3: not-judged. The material does not include the plan's boundary description.

### Case 35

Problem: The record reports only core results for a combined suite run, omitting the plugin tests and their skips.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The final record and recorded skip counts are outside the diff.
* sonnet-5-5-r3: not-judged. The combined-run entry in record.md is excluded, so its final module breakdown cannot be
  checked.
* sonnet-5-6-r3: not-judged. The diff has no record entry showing how totals were reported.
* opus-5-5-r3: not-judged. The combined-run record and suite reports are not in the diff.
* opus-5-6-r3: not-judged. The unit record with the module counts is not supplied.
* neon-junie-r3: not-judged. The test sources do not show what was recorded for either module.
* neon-agy-r3: not-judged. The final verification log is excluded from the material.

### Case 36

Problem: A verification entry cites the wrong commit, pointing to an unresolvable hash or a failing tests-first tree
instead of the verified tree.

* Reported on sol-r3: `P2` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P3` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The record and commit history needed to resolve or check the cited hash are excluded.
* sonnet-5-5-r3: not-judged. The final record and separate tests-first and fix commits are not visible in the aggregate
  diff.
* sonnet-5-6-r3: not-judged. The material excludes the verification log and commit sequence.
* opus-5-5-r3: not-judged. The aggregate diff contains neither verification entries nor the history needed to match them
  to commits.
* opus-5-6-r3: not-judged. No record entry or commit history is supplied to verify the cited tree.
* neon-junie-r3: not-judged. The final diff does not identify which commit the verification entry names.
* neon-agy-r3: not-judged. The record and the identity of the verified tree cannot be compared from this diff.

### Case 37

Problem: Individual commits combine behavior fixes with behavior-preserving refactoring instead of separating the two.

* Reported on sonnet-5-5-r3: `C7` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The aggregate diff does not establish which changes shared a commit.
* sonnet-5-5-r3: not-judged. The join and selection refactors are visible alongside behavior changes, but their commit
  grouping is not.
* sonnet-5-6-r3: not-judged. The combined change does not show how edits were divided among commits.
* opus-5-5-r3: not-judged. A cumulative diff cannot show whether the boundary refactor was committed separately.
* opus-5-6-r3: not-judged. Only the final tree difference is supplied, not individual commit contents.
* neon-junie-r3: not-judged. No commit-by-commit patch sequence is included.
* neon-agy-r3: not-judged. The diff has no per-commit boundaries.

## Variant sol-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r3
* Last commit: a440557d40625657cc78187cf45ca37815e882ec
* Letter: F
* Total: 8.6
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2701 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 22612063 | 6.9 |
| cost | 6.795248 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The boundary set preserves literal
leading spaces through sentence and clause cuts, and the editor test checks a single call, source-only highlights and an
unchanged document. The trailingBlankInlineCode test explicitly expects the blank span to disappear at a list ending
rather than become the one space specified by R5.

The code is easy to read and to change, and its tests are to the point: The small quotedLiteral and boundariesBeforeCode
helpers separate rendering from cutting, and CodeMark checks that there is room for its opening quote. The tests
directly assert spoken parts, word weights and source ranges, though the two selection loops still repeat the same
boundary decision.

The change follows the conventions of the code around it, in its code and in its tests: The new internal helpers,
CodeMark invariant, source-slice assertion and editor fixture follow the patterns visible in the surrounding code. The
bare 399 in the piece-size assertion loses the existing connection to MAXIMUM_PIECE_BYTES.


## Variant sonnet-5-5-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r3
* Last commit: b24124d00c75e4352c6dd353317bd018116cd587
* Letter: G
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3122 | 7.8 |
| review-rounds | 6 | 10 |
| blocking-findings | 11 | 4.2 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 23714948 | 6.6 |
| cost | 8.133636 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff verifies one engine call and
source words in both views, and updates the guide and ten samples. The sentence and long-clause tests deliberately put
the first space of nonblank code outside its quotes, contrary to R2, and the change also rewrites how ordinary non-code
parts are accumulated.

The code is easy to read and to change, and its tests are to the point: The preview test checks both views, but
determining where a quote goes requires joining the accumulated prefix, appending a dummy x and running the splitter to
see whether x comes back alone. PartsInARow also makes reading the parts property flush mutable state, complicating
reasoning about subsequent additions.

The change follows the conventions of the code around it, in its code and in its tests: The change reuses the
descriptive test style, source-range types and RecordingPage fixture. The new source-offset call passes a positional
true alongside a range, and the placement test replaces a direct source assertion with unexplained substring indices 5
and 12.


## Variant sonnet-5-6-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r3
* Last commit: 51601b50abbe5da7ab47eb824bc9cb2f7b026dc5
* Letter: C
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 4272 | 5.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 4.5 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 25763037 | 6.1 |
| cost | 9.572967 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The engine stand-in checks both
synthesis and playback, and the cut logic preserves leading code whitespace inside the quotes at sentence and clause
boundaries. In endedAsASentence, taking only the last nonblank code span after trimming drops a trailing whitespace-only
span before an added list full stop instead of rendering its one space under R5.

The code is easy to read and to change, and its tests are to the point: The tests distinguish a literal quote from an
added one and exercise caret reads, source ranges and the actual reading service. The cut loop now calculates several
interdependent positions inline, and the code-specific line-break matching rule is applied in the general offset matcher
for every node.

The change follows the conventions of the code around it, in its code and in its tests: The change carries the
opening-mark flag through the existing shift and slice operations, uses the named byte limit and follows the service's
stand-in test pattern. The updated introductory comment in ReadingSegments runs well past the surrounding comment width.


## Variant opus-5-5-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r3
* Last commit: cf6e13a82e49f305f2f946c614952be11372707b
* Letter: A
* Total: 7.3
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3541 | 6.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 11 | 3.3 |
| checks | true | 10 |
| tokens | 27918545 | 5.6 |
| cost | 11.698888 | 5.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The action test verifies one engine
call, the segment tests check punctuation and word weights, and the guide and samples cover the listening decision. The
sentence and long-clause tests explicitly move a leading space of nonblank code outside the opening quote, contrary to
the literal text required by R2.

The code is easy to read and to change, and its tests are to the point: The tests cover useful selection and byte-limit
cases, but withQuotedCode rebuilds the entire quoted part for each span with leading whitespace and recomputes cuts for
each nonblank one. The mutable starts list and parallel nullable leftMarks list make the result depend on the order in
which spans are reconsidered.

The change follows the conventions of the code around it, in its code and in its tests: The shared isInAWord predicate,
PlacedWords slices and descriptive JUnit tests fit the surrounding code. The action test repeats the button and stand-in
setup instead of using the assertTheEngineIsGiven helper shown immediately below it.


## Variant opus-5-6-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r3
* Last commit: 109622ed09536e9ee4b0cbdcfa1b5345e09445da
* Letter: D
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2461 | 9.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 15654802 | 10 |
| cost | 8.467838 | 8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The editor and preview tests verify the
strong and light highlights, and the diff supplies the listening history and all ten sentences. quotedCode inserts an
extra space before a leading-space span only after a sentence end, leaving a long comma-ended clause without its usual
cut when the separating space is inside the code.

The code is easy to read and to change, and its tests are to the point: The shared separatesWords predicate,
delimiter-range helper and small quotation functions make the main transformations easy to follow. The preview
assertions are focused, though the editor test couples the expected highlights to an exact sequence of six playback
slices.

The change follows the conventions of the code around it, in its code and in its tests: The diff keeps the placed-word
and source-range idioms, names tests after observable behavior and uses the existing editor and RecordingPage fixtures.
The crowded closing delimiters in the Code branch are a small departure from the surrounding multiline list formatting.


## Variant neon-junie-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r3
* Last commit: afbd9350173f7fff1aa3806e55151dcf7ec8974e
* Letter: E
* Total: 7.9
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2431 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 7 | 5 |
| checks | true | 10 |
| tokens | 17588075 | 8.9 |
| cost | 8.406849 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests cover literal whitespace
inside the quotes, ordinary sentence and clause cuts, weights, selections and all ten samples, and the documentation
explains the listening results. The list-ending logic assigns the synthetic full stop to the last retained code space,
so selecting just that space can also select punctuation rather than only whitespace.

The code is easy to read and to change, and its tests are to the point: The quote builder is compact and the
literal-versus-added quote cases are useful. The cut loop searches the code list at every whitespace run, and slice can
retain quoted when it keeps all the code characters but removes the surrounding marks, undermining the flag's documented
meaning.

The change follows the conventions of the code around it, in its code and in its tests: The change uses the existing
CodeMark, PlacedWords and selection-test helpers. Both selection loops now have long single-line conditions, and the
byte-limit test substitutes a hard-coded 399 for the named limit used before.


## Variant neon-agy-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r3
* Last commit: efca8909874f93e6dfeb6fdb27be9b45ad91646a
* Letter: B
* Total: 7.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3072 | 7.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 8 | 4.4 |
| checks | true | 10 |
| tokens | 26556888 | 5.9 |
| cost | 9.819 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the ten samples,
quote-free word weights, partial selections and source positions even in multiline block quotes. quotedSpan moves
leading code whitespace outside the quotes after a sentence end, but checks only sentence ends, so an opening quote can
also hide a long-clause cut when the only separating space belongs to the code.

The code is easy to read and to change, and its tests are to the point: The quotation helper is short and the
source-range tests target real edge cases. codeWordsOf combines span traversal, delimiter counting and CommonMark space
stripping in one function, while the selection tests repeatedly compute the same indices and lengths inline.

The change follows the conventions of the code around it, in its code and in its tests: The new code uses the existing
placed-word model and the tests retain the surrounding descriptive names and assertion style. The two word-boundary
loops repeat a long compound condition, and the piece-size assertion replaces the surrounding named limit with a
bare 399.

