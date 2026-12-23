# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sol-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.1 | sol-r2 |
| 2 | 8.9 | opus-5-6-r2, neon-junie-r2 |
| 4 | 8.3 | sonnet-5-6-r2 |
| 5 | 8 | neon-agy-r2 |
| 6 | 7.8 | sonnet-5-5-r2 |
| 7 | 7.5 | opus-5-5-r2 |

## Without each criterion

* Without `open-findings`: sol-r2, opus-5-6-r2, neon-junie-r2 (differs from the recommended)
* Without `checks`: sol-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r2
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r2

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
* Re-weighted from the report: .variants/0050-read-inline-code-within-its-sentence/r2-astra.json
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
| 1 | yes | opus-5-6-r2, sol-r2, sonnet-5-6-r2, opus-5-5-r2, neon-agy-r2, sonnet-5-5-r2, neon-junie-r2 | sonnet-5-5-r2, opus-5-5-r2 |
| 2 | yes | opus-5-6-r2, sonnet-5-6-r2, neon-junie-r2 | sonnet-5-5-r2, opus-5-5-r2 |
| 3 | yes | opus-5-5-r2, neon-agy-r2, sonnet-5-5-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 4 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, neon-junie-r2 |
| 5 | yes | opus-5-6-r2 | opus-5-5-r2 |
| 6 | yes | opus-5-5-r2 | sol-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 7 | yes | neon-agy-r2 | - |
| 8 | yes | opus-5-6-r2, neon-agy-r2, neon-junie-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2 |
| 9 | yes | neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, neon-agy-r2 |
| 10 | yes | opus-5-6-r2, neon-agy-r2, neon-junie-r2 | - |
| 11 | yes | opus-5-6-r2, neon-agy-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, neon-junie-r2 |
| 12 | yes | sonnet-5-6-r2, neon-agy-r2, sonnet-5-5-r2, neon-junie-r2 | sol-r2, opus-5-5-r2, opus-5-6-r2 |
| 13 | yes | sonnet-5-6-r2, sonnet-5-5-r2 | sol-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 14 | yes | opus-5-6-r2, opus-5-5-r2, neon-junie-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, neon-agy-r2 |
| 15 | no | opus-5-5-r2 | - |
| 16 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 17 | no | sonnet-5-5-r2 | - |
| 18 | no | opus-5-6-r2 | - |
| 19 | no | opus-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2 |
| 20 | no | opus-5-5-r2, neon-agy-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2 |
| 21 | yes | sonnet-5-6-r2, sonnet-5-5-r2 | - |
| 22 | no | neon-agy-r2 | opus-5-6-r2, neon-junie-r2 |
| 23 | no | neon-agy-r2 | neon-agy-r2 |
| 24 | yes | neon-agy-r2 | - |
| 25 | yes | sonnet-5-5-r2 | sonnet-5-6-r2, opus-5-5-r2, neon-junie-r2, neon-agy-r2 |
| 26 | yes | neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2 |
| 27 | yes | neon-agy-r2 | opus-5-6-r2 |
| 28 | yes | neon-agy-r2 | - |
| 29 | yes | neon-agy-r2 | opus-5-6-r2 |
| 30 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 31 | no | sol-r2 | opus-5-5-r2 |
| 32 | no | sonnet-5-5-r2 | - |
| 33 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 34 | no | opus-5-5-r2 | - |
| 35 | yes | sonnet-5-5-r2 | - |
| 36 | no | sol-r2 | - |
| 37 | yes | opus-5-6-r2, sonnet-5-5-r2 | - |
| 38 | no | opus-5-6-r2, opus-5-5-r2 | - |
| 39 | no | sonnet-5-6-r2, neon-agy-r2, neon-junie-r2 | - |
| 40 | no | sonnet-5-6-r2, sonnet-5-5-r2 | - |
| 41 | yes | sonnet-5-6-r2 | - |
| 42 | no | opus-5-5-r2 | - |
| 43 | yes | neon-agy-r2, sonnet-5-5-r2 | - |
| 44 | yes | sonnet-5-5-r2 | - |
| 45 | yes | sonnet-5-5-r2 | - |

### Case 1

Problem: When nonblank code immediately follows a sentence end, the opening quote goes after the literal's leading
whitespace, leaving that whitespace in the preceding call.

* Reported on opus-5-6-r2: `S1` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-22T131906Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S2` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* sol-r2: absent. quotedLiteral keeps the complete literal and leadingCodeEdges locates the cut before its opening mark.
* sonnet-5-5-r2: present. When startsASentence is true, quoted puts the leadingWhiteSpace slice before the opening mark;
  the test expects the space in the first piece.
* sonnet-5-6-r2: absent. between inserts a separate synthetic space before the quote rather than moving the literal's
  space. The second call contains “ Then”.
* opus-5-5-r2: present. quotedCode emits code.slice(0, lead) before the left mark after sentence punctuation. The test
  expects “Then” rather than “ Then”.
* opus-5-6-r2: absent. quotedCode wraps the complete slice, and the cut moves to the start of the added quote.
* neon-junie-r2: absent. quotedSpan encloses the whole literal and openingQuoteBeforeCode permits the cut before the
  added mark.
* neon-agy-r2: absent. appendQuotedCode copies the entire marked range after the left mark. The sentence test expects “
  Then”.

### Case 2

Problem: An opening quotation mark between long-clause punctuation and a code span's initial whitespace hides a
qualifying clause break.

* Reported on opus-5-6-r2: `S2` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S1` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The cutter checks the clause at a leadingCodeEdges position before the opening quote even without a
  prose space.
* sonnet-5-5-r2: present. The startsASentence special case does not cover a comma, colon or semicolon. No cutter change
  makes the inserted quote transparent.
* sonnet-5-6-r2: absent. between supplies a synthetic space before the quote when it would hide the whitespace from the
  clause scanner.
* opus-5-5-r2: present. Only endsWithASentenceEnd affects quote placement. After a comma the mark hides the comma from
  the unchanged whitespace scanner.
* opus-5-6-r2: absent. maskedForCuts treats the added mark as code whitespace in this case, exposing the comma to the
  clause check.
* neon-junie-r2: absent. The beforeQuote branch checks endsALongEnoughClause immediately before the synthetic quote.
* neon-agy-r2: absent. punctuationEndBefore backs up over the added mark for the endsALongEnoughClause check.

### Case 3

Problem: List termination trims trailing whitespace from a nonblank inline code literal before quoting it.

* Reported on opus-5-5-r2: `S2` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S3` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S2` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The slice extends to the last code end even if trimEnd stops earlier.
* sonnet-5-5-r2: present. The original list-ending trim and slice are unchanged; quoted receives the already shortened
  item text.
* sonnet-5-6-r2: present. Code is joined into the item's words before quoting, with no change to the original
  trimEnd-based list slice to protect the literal.
* opus-5-5-r2: absent. kept includes the maximum code end, and the whole-item test retains the trailing space.
* opus-5-6-r2: absent. The retained end is at least the end of the last code mark starting before the trimmed end. The
  list test keeps the space in “x ”.
* neon-junie-r2: absent. lastCodeEnd includes the final nonblank span's trailing whitespace and bounds the slice.
* neon-agy-r2: absent. The trimming loop stops at endOfCode. Both numbered and bulleted item tests expect “x ”.

### Case 4

Problem: A whitespace-only code span at the end of a list item disappears instead of contributing one space.

* Reported on opus-5-6-r2: `S6` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The end calculation includes the last mark even when blank, and a test checks one space before the
  stop.
* sonnet-5-5-r2: present. No code-aware list-ending slice was added, so terminal blank code is trimmed before the
  blank-code branch runs.
* sonnet-5-6-r2: present. The unchanged list trim removes the final blank span before asOneSpace runs.
* opus-5-5-r2: absent. The maximum code end includes blank spans, so quotedCode receives and normalizes the space.
* opus-5-6-r2: absent. endedAsASentence appends the remaining marked whitespace after the stop. The test expects Run
  followed by a stop and a space.
* neon-junie-r2: present. lastCodeEnd explicitly excludes blank literals, so the slice for a stop after Run drops the
  final blank mark.
* neon-agy-r2: absent. endOfCode includes blank code, preventing the trim loop from consuming it.

### Case 5

Problem: Selecting only the nonblank character of list-final code also reads its unselected trailing whitespace because
the synthetic stop maps back to that character.

* Reported on opus-5-6-r2: `S5` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The stop uses the last retained offset, not the earlier x offset. Selecting x cannot extend to the
  stop across the space.
* sonnet-5-5-r2: absent. The trailing space is trimmed before selection, so it cannot be included by selecting x.
* sonnet-5-6-r2: absent. The list trim discards the space entirely, so selecting x cannot pull it into the slice.
* opus-5-5-r2: present. The stop is after kept but maps to text.length - 1 in trimmed text. The test explicitly expects
  “x ”. when selecting just x.
* opus-5-6-r2: absent. The stop uses end - 1, and the selection test distinguishes “x” from “x ” with a stop.
* neon-junie-r2: absent. The stop maps to the end of the retained code, so it does not share the x offset when a space
  follows x.
* neon-agy-r2: absent. The stop takes words.offsets[end - 1] at the retained end, not the earlier nonblank offset.

### Case 6

Problem: Selecting only whitespace in list-final code can select the item's synthesized full stop and produce speech.

* Reported on opus-5-5-r2: `S3` in review-2026-12-22T143443Z-openai-gpt-6.2-sol.md
* sol-r2: present. The last mark, blank or not, sets the retained end and the stop takes its last space's offset.
* sonnet-5-5-r2: absent. The unmodified list trim places the stop on the last nonblank offset, not on a space.
* sonnet-5-6-r2: absent. The unchanged trim removes terminal whitespace and attaches the stop to a nonblank character.
* opus-5-5-r2: absent. The stop takes the last nonblank offset, and the two whitespace-only selection assertions expect
  no pieces.
* opus-5-6-r2: present. For nonblank code ending in a space, end includes that space and the stop gets its offset. The
  separate handling of wholly blank code does not cover this case.
* neon-junie-r2: present. A nonblank literal ending in a space sets lastCodeEnd beyond the trimmed text. The synthetic
  stop takes that space's offset.
* neon-agy-r2: present. The trim stops at the last code end and the stop maps to end - 1 even when that is the selected
  space.

### Case 7

Problem: An existing sentence end before blank inline code in a list item goes undetected, adding a second full stop in
a call of its own.

* Reported on neon-agy-r2: `S6` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The punctuation check uses trimmed, independently of the retained code end.
* sonnet-5-5-r2: absent. The unchanged sentence-end test uses trimmed text and does not add another stop here.
* sonnet-5-6-r2: absent. The existing trimmed punctuation check is unchanged and sees the stop before the blank span.
* opus-5-5-r2: absent. The check uses trimmed text, not the longer kept range.
* opus-5-6-r2: absent. The sentence-end check uses trimEnd before restoring any marked whitespace.
* neon-junie-r2: absent. Blank marks do not extend lastCodeEnd, so the punctuation check sees the existing stop.
* neon-agy-r2: absent. The check uses words.text.trimEnd(), and the regression test expects just one piece ending in a
  stop and a space.

### Case 8

Problem: Reading from the caret cuts past the initial whitespace of sentence-leading code before quoting it, including
when prose whitespace or blank code precedes the span.

* Reported on opus-5-6-r2: `S7` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T142035Z-claude-opus-5-5.md
* Reported on neon-agy-r2: `S7` in review-2026-12-22T144140Z-google-gemini-4-neon.md
* Reported on neon-junie-r2: `S5` in review-2026-12-22T142239Z-google-gemini-4-neon.md
* sol-r2: absent. leadingCodeEdges includes unquoted nonblank starts, and the whitespace scan stops there even after
  other spaces or a blank mark.
* sonnet-5-5-r2: present. No change protects the unquoted code start during caret slicing. The caret test expects “Then”
  without its initial space.
* sonnet-5-6-r2: present. Only the post-selection quoting path inserts a separator. PartOfTheFileTest expects “Then”
  from the caret while the whole-file test expects “ Then”.
* opus-5-5-r2: present. The raw sentence cutter is unchanged and the caret assertion omits the space of the literal
  beginning with a space.
* opus-5-6-r2: absent. startsOfCodeWithWhiteSpaceFirst collects every nonblank start and the raw sentence cut uses the
  first such position in the whitespace run.
* neon-junie-r2: absent. nonBlankCodeStartIn checks all marks in the run, ignores blank spans and locates the first
  nonblank start before slicing.
* neon-agy-r2: absent. isPassedOrBlankCode skips blank marks, and the cut uses a nonblank start anywhere in the run.
  Tests cover immediate, spaced and intervening blank-code cases.

### Case 9

Problem: Across two line breaks after code ending in whitespace, a caret reading can lose the next code span's leading
whitespace because the previous span overlaps the start of the whitespace run.

* Reported on neon-agy-r2: `S8` in review-2026-12-22T145117Z-google-gemini-4-neon.md
* sol-r2: absent. The raw whitespace scan stops at the next leadingCodeEdges position, regardless of which span supplied
  the run's first space.
* sonnet-5-5-r2: present. No raw blank-line boundary adjustment precedes the caret slice, so the run consumes the second
  span's initial whitespace.
* sonnet-5-6-r2: present. The raw blank-line cut still consumes the entire run including the second span's space. The
  synthetic separator is inserted only after caret slicing.
* opus-5-5-r2: present. The raw cutter still advances to the end of a blank-line whitespace run without checking the
  next code start.
* opus-5-6-r2: absent. The set of eligible code starts is independent of the preceding mark's end, so the blank-line cut
  finds the next span.
* neon-junie-r2: absent. At a blank line nonBlankCodeStartIn searches all starts in the run. The overlapping earlier
  mark cannot hide the later one.
* neon-agy-r2: present. isPassedOrBlankCode tests mark.end <= whiteSpaceStart. A preceding nonblank mark ending inside
  the run remains nextCode, hiding the later start from cutAfterWhiteSpace.

### Case 10

Problem: The cutter mistakes an authored left curly quote for a synthetic one, causing a false sentence cut or skipping
the sentence start on a caret reading.

* Reported on opus-5-6-r2: `S4` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S5` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S4` in review-2026-12-22T140206Z-openai-gpt-6.2-sol.md
* sol-r2: absent. openingCodeQuotes requires both the quote character and an empty source range via standsForNothing.
* sonnet-5-5-r2: absent. No quote-skipping rule was added to the scanner, so an authored opening quote does not expose a
  preceding stop.
* sonnet-5-6-r2: absent. The cutter does not look through curly quotes; between supplies a separator only for a newly
  quoted literal.
* opus-5-5-r2: absent. The unchanged cut scanner does not treat an authored opening quote as transparent.
* opus-5-6-r2: absent. The masking of the preceding character requires mark.isQuoted, which raw and blank spans lack.
* neon-junie-r2: absent. openingQuoteBeforeCode requires it.quoted as well as a matching position and character.
* neon-agy-r2: absent. punctuationEndBefore steps back only for a quoted mark. Tests cover both authored-quote inputs.

### Case 11

Problem: Spoken punctuation-only code in a shared piece can be skipped by the strong highlight because its estimated
weight is zero, including punctuation separated by a no-break space.

* Reported on opus-5-6-r2: `S3` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S3` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S1` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. wordsOf separates the quotes but the ordinary punctuation-excluding weight is unchanged, so a hash
  between prose words still has zero weight.
* sonnet-5-5-r2: present. Synthetic marks become separators, but no code-specific weight is supplied for
  punctuation-only words.
* sonnet-5-6-r2: present. The new blank test separates synthetic marks but gives no positive weight to punctuation-only
  code in the shared piece.
* opus-5-5-r2: present. Only the word separators change in ReadingSegments. A spoken punctuation word still contributes
  zero to the estimate.
* opus-5-6-r2: absent. Punctuation-only code gets character weight, both whitespace checks include space characters, and
  partsOf provides an aligner word. Tests include two hashes separated by U+00A0.
* neon-junie-r2: present. The change excludes synthetic characters from words but leaves source punctuation at zero
  weight in a shared piece.
* neon-agy-r2: absent. weightOfWord gives otherwise zero-weight words overlapping code a weight of one, including each
  hash split by a no-break space. This fixes the estimate, not the separate aligner filter.

### Case 12

Problem: Matching a literal backtick against the opening delimiter of a multi-backtick span includes delimiter
characters in the strong highlight or reads them on selection.

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S4` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S3` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S3` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* sol-r2: present. The Code branch retains generic whole-node character matching without excluding the opening run.
* sonnet-5-5-r2: absent. withoutBackticks restricts the match to the content range before the offset search.
* sonnet-5-6-r2: absent. offsetsOfCode removes the delimiter runs and optional padding before mapping literal positions.
* opus-5-5-r2: present. The Code branch still calls generic wordsOf on the entire node, allowing the first delimiter to
  satisfy the literal backtick.
* opus-5-6-r2: present. Code still goes through wordsOf(inline.literal, inline) with the full node range, so the first
  literal backtick can match the opener.
* neon-junie-r2: absent. codeWordsOf advances start past the opening run and subtracts that width from the end.
* neon-agy-r2: absent. codeContentRangeOf moves the search start past the opener and bounds the other end before the
  closer.

### Case 13

Problem: Matching a normalized line break in multiline code to a later source space skips the following word, mapping it
to padding or a closing delimiter and breaking selection.

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S5` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: present. wordsOf still uses the original exact-character matcher for code, with no correspondence between a
  literal space and a source newline.
* sonnet-5-5-r2: absent. isTheSourceOf matches a literal space to a newline in a Code node, and the multiline test
  checks the second word.
* sonnet-5-6-r2: absent. offsetsOfCode builds positions from parser line spans, inserting an offset for each line ending
  rather than searching for a later space.
* opus-5-5-r2: present. The generic code mapping neither accounts for normalized line endings nor bounds the search
  before the closing delimiter.
* opus-5-6-r2: present. The generic full-node literal search is unchanged; it can advance past the second word to a
  later space and then the closing run.
* neon-junie-r2: present. offsetsIn searches unchanged source characters within the narrowed range. It can skip the word
  to the padding space even though the delimiters are excluded.
* neon-agy-r2: present. codeContentRangeOf excludes delimiters, but offsetsOf still searches for an actual space and can
  map the following word to trailing padding.

### Case 14

Problem: The feature lacks an end-to-end IDE action test observing the quoted engine call and the resulting editor and
preview highlights.

* Reported on opus-5-6-r2: `C1` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `C1` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* sol-r2: present. The added reading tests stop at core segments and do not drive an IDE reading.
* sonnet-5-5-r2: present. No changed IDE test observes inline code through the action and playback harness.
* sonnet-5-6-r2: present. The diff adds core tests but no IDE action, engine and highlight test.
* opus-5-5-r2: absent. ReadAlongPreviewTest drives a reading and checks textsMade and both editor and preview code
  highlights.
* opus-5-6-r2: absent. ReadAlongHighlighterTest and ReadAlongPreviewTest drive playback and check the quoted call and
  original highlights.
* neon-junie-r2: absent. ReadAlongPreviewTest checks one synthesized and played call, unchanged editor text and word and
  sentence highlights in both views.
* neon-agy-r2: present. The tests exercise core reading and estimation, not action-driven playback and the two highlight
  surfaces.

### Case 15

Problem: The end-to-end preview test can pass without ever observing a highlighted code word in the preview.

* Reported on opus-5-5-r2: `C4` in review-2026-12-22T144651Z-google-gemini-4-neon.md
* sol-r2: not-applicable. No inline-code playback test in ReadAlongPreviewTest is added.
* sonnet-5-5-r2: not-applicable. There is no new playback preview test.
* sonnet-5-6-r2: not-applicable. There is no new end-to-end preview assertion to inspect.
* opus-5-5-r2: absent. inThePreview.any explicitly requires npm or ci in addition to the allowed-word check.
* opus-5-6-r2: absent. The expected preview word sequence explicitly includes npm.
* neon-junie-r2: absent. The expected distinct preview words include npm between Run and now.
* neon-agy-r2: not-applicable. No inline-code IDE preview test is added.

### Case 16

Problem: The sample-file regression test derives the expected quotes and cuts through the same production path it
checks, without an independent check of actual sample-file passages.

* Reported on sol-r2: `C3` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The shared-path test is scoped to ordering; a second test reads the two actual sample paragraphs and
  compares them with ten literal engine expectations.
* sonnet-5-5-r2: present. The file comparison uses production placed parts and ranges, and the separate sentence list
  does not check the file's actual passages.
* sonnet-5-6-r2: present. The file test uses the same placed parts and pieceRangesOf. Separate examples use a hardcoded
  list, not the sample file.
* opus-5-5-r2: present. The file expectation uses whatToRead and pieceRangesOf. The independent sampleSentences inputs
  are not extracted from the file.
* opus-5-6-r2: present. The file test derives before from whatToRead and pieceRangesOf. The ten-sentence test uses
  copied strings rather than passages read from the file.
* neon-junie-r2: present. The file test computes before using whatToRead and pieceRangesOf; the quoted examples
  elsewhere use copied Markdown.
* neon-agy-r2: present. The whole-file comparison repeats the production cut, while the literal speech pairs are tested
  on separate hardcoded inputs.

### Case 17

Problem: A test name says leading space is omitted from spoken code even though its assertions retain it in speech and
omit it only from highlights.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-22T144136Z-google-gemini-4-neon.md
* sol-r2: absent. The leadingWhiteSpace test names the actual expectation that the space stays inside the quotes.
* sonnet-5-5-r2: absent. The renamed test explicitly distinguishes read with it from highlighted without it.
* sonnet-5-6-r2: absent. The whitespace test describes keeping the space between the quotation marks.
* opus-5-5-r2: absent. The test about marks being no word of their own makes no claim that speech omits the space.
* opus-5-6-r2: absent. The test name explicitly says the space stays inside the quotation marks.
* neon-junie-r2: absent. The test name says the space stays inside the marks without adding a word.
* neon-agy-r2: absent. The test name distinguishes the retained space from the exclusion of marks from words.

### Case 18

Problem: The piece cutter indexes the first character of a valid empty code mark at the end of the text and throws.

* Reported on opus-5-6-r2: `C2` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. leadingCodeEdges checks start < end before accessing text[start].
* sonnet-5-5-r2: absent. The cutter is unchanged and has no new access at mark.start.
* sonnet-5-6-r2: absent. The original piece cutter is unchanged; no first-character access for an empty mark is
  introduced.
* opus-5-5-r2: absent. Quote placement changes outside the cutter. piecesOf retains its original empty-range handling.
* opus-5-6-r2: absent. Only nonempty marks may be quoted, the first-character check is guarded by isQuoted, and
  literal.isNotBlank guards first().
* neon-junie-r2: absent. The new cut checks use a bounded substring and mark positions, not text[mark.start] at the end.
* neon-agy-r2: absent. The new checks iterate start until end or compare bounds rather than indexing the first character
  of an empty range.

### Case 19

Problem: Engine preparation treats an empty code mark as blank text and tries to take a nonexistent first character or
offset.

* Reported on opus-5-6-r2: `C3` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* sol-r2: present. quotedLiteral calls literal.slice(0, 1) for an empty string because isBlank is true.
* sonnet-5-5-r2: present. quoted takes code.offsets.first() for an empty blank slice with no offsets.
* sonnet-5-6-r2: present. An empty slice takes the isBlank branch to asOneSpace, which slices 0 to 1.
* opus-5-5-r2: present. quotedCode uses code.offsets.first() for blank code without excluding an empty slice.
* opus-5-6-r2: absent. quotedCode returns an empty slice unchanged before the blank branch.
* neon-junie-r2: absent. quotedSpan checks isEmpty before isBlank and returns the empty slice.
* neon-agy-r2: absent. QuotedCodeBuilder.build skips marks with identical start and end before indexing offsets.

### Case 20

Problem: Joining and quoting many inline spans repeatedly scans marks and copies the growing paragraph and its source
metadata, making preparation quadratic.

* Reported on opus-5-5-r2: `C3` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `C1` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. withQuotedCode repeatedly adds slices to immutable PlacedWords, copying the growing prefix and
  metadata.
* sonnet-5-5-r2: present. Repeated result += and words.slice calls rebuild an increasingly large placed prefix per span.
* sonnet-5-6-r2: present. The loop slices words and rebuilds quoted with += for prose and code on each iteration.
* opus-5-5-r2: present. forEachIndexed repeatedly slices the paragraph and appends to quoted using PlacedWords.plus.
* opus-5-6-r2: present. Each mark slices the original words and uses plus twice on the accumulated quoted prefix.
* neon-junie-r2: present. The loop still combines immutable PlacedWords for each code span and intervening slice,
  copying the accumulated result.
* neon-agy-r2: absent. PartsInARow batches runs for joinPlacedWords, and QuotedCodeBuilder appends text and metadata
  into preallocated buffers.

### Case 21

Problem: Counting opening backticks copies the entire remaining document once per code span.

* Reported on sonnet-5-6-r2: `C1` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C2` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The code mapping does not count delimiter runs.
* sonnet-5-5-r2: absent. withoutBackticks counts with source.getOrNull(range.start + delimiter), without dropping a
  prefix.
* sonnet-5-6-r2: absent. offsetsOfCode counts via source indices from the current node's spans, not a document suffix.
* opus-5-5-r2: not-applicable. The Code branch uses generic literal mapping without a delimiter counter.
* opus-5-6-r2: not-applicable. There is no delimiter-counting step in the generic wordsOf path.
* neon-junie-r2: absent. codeWordsOf increments a source index within the node range.
* neon-agy-r2: absent. codeContentRangeOf indexes source directly and stops at the end of the run or range.

### Case 22

Problem: New punctuation weighting or leading-space boundary checks scan the code-mark list again for each word or
candidate boundary, giving quadratic work.

* Reported on neon-agy-r2: `C4` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. leadingCodeEdges and openingCodeQuotes build lookup sets once per cut pass; no per-word code scan is
  added for weights.
* sonnet-5-5-r2: not-applicable. The change does not add either mark-based weight checks or leading-code lookups in the
  cutter.
* sonnet-5-6-r2: not-applicable. No new mark-based weighting or cut scan is used. A separator is added during quoting
  instead.
* opus-5-5-r2: not-applicable. Neither the weight computation nor the boundary scanner gains a code-mark lookup.
* opus-5-6-r2: present. Every WordInAPiece calls isInCodeOfPunctuationOnly, which starts a words.code.any scan even for
  positive-weight prose.
* neon-junie-r2: present. openingQuoteBeforeCode calls code.any at candidate marks and nonBlankCodeStartIn filters the
  full list at each ordinary cut.
* neon-agy-r2: absent. CodeCursor advances for zero-weight words and nextCode advances through marks rather than
  rescanning the list for each boundary.

### Case 23

Problem: The raw cutter rechecks a long code span's leading whitespace for every internal whitespace run, producing
quadratic work within a single span.

* Reported on neon-agy-r2: `C9` in review-2026-12-22T145117Z-google-gemini-4-neon.md
* sol-r2: absent. The nonblank test runs once per mark in leadingCodeEdges, not for each internal space.
* sonnet-5-5-r2: not-applicable. No new blank-code scan is used in the raw cutter.
* sonnet-5-6-r2: not-applicable. No raw cutter logic for checking whether a pending code mark is blank is added.
* opus-5-5-r2: not-applicable. The unchanged raw cutter has no pending-mark blankness scan.
* opus-5-6-r2: absent. The nonblank leading-space test is performed once per mark while constructing codeStarts.
* neon-junie-r2: absent. nonBlankCodeStartIn tests whether the mark starts in the run before examining its text, so
  later runs do not rescan its prefix.
* neon-agy-r2: present. Until mark.end passes the run start, isPassedOrBlankCode repeatedly evaluates all from
  mark.start, rereading the same long whitespace prefix.

### Case 24

Problem: Separate placed-word joining paths duplicate the rules for preserving block and end metadata and shifting
number and code marks.

* Reported on neon-agy-r2: `C3` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The change keeps the existing plus path and adds no second run assembler.
* sonnet-5-5-r2: not-applicable. There is no additional batching implementation of placed-word joins.
* sonnet-5-6-r2: not-applicable. No separate multi-part metadata join is introduced.
* opus-5-5-r2: not-applicable. The parser has no new alternative to the existing placed-word concatenation.
* opus-5-6-r2: not-applicable. There is no new batch join parallel to PlacedWords.plus.
* neon-junie-r2: not-applicable. The diff does not introduce a second metadata assembly path for joining runs.
* neon-agy-r2: absent. Both plus and PartsInARow.flushWords delegate the metadata rules to joinPlacedWords.

### Case 25

Problem: The left and right selection scans independently encode the same whitespace and code-edge boundary decision.

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Both directions call the same isWordBoundary predicate.
* sonnet-5-5-r2: absent. Both scans delegate the decision to isInOneWordWithTheOneBefore.
* sonnet-5-6-r2: present. Each while condition independently combines isAtAnEdgeOfCode with both character whitespace
  tests.
* opus-5-5-r2: present. wordStart and wordEnd repeat both whitespace checks and the code-edge condition.
* opus-5-6-r2: absent. wordStart and wordEnd both use isWithinAWord.
* neon-junie-r2: present. Each scan separately tests the adjacent characters and calls isAtAnEdgeOfCode.
* neon-agy-r2: present. Both loops spell out the same three tests instead of sharing the complete predicate.

### Case 26

Problem: New comments merely restate the quoting branches or the code-edge predicate instead of explaining a reason.

* Reported on neon-agy-r2: `C2` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Neither withQuotedCode nor isAtAnEdgeOfCode has a redundant summary comment.
* sonnet-5-5-r2: present. The edge comment describes the first character of or after a mark, exactly the two checks
  below it.
* sonnet-5-6-r2: present. The comment immediately above isAtAnEdgeOfCode paraphrases the predicate's two comparisons.
* opus-5-5-r2: present. The comment on isAtAnEdgeOfCode only says code starts or ends at the boundary.
* opus-5-6-r2: present. The comment on isAtAnEdgeOfCode repeats the start-or-end comparison without explaining why the
  boundary matters.
* neon-junie-r2: present. The comment above withQuotedCode repeats the quote and single-space outcomes without a
  rationale.
* neon-agy-r2: absent. The quoting comment explains the effect of empty source ranges, and the edge predicate has no
  restating comment.

### Case 27

Problem: New weight, quoting or join logic nests control flow more than two levels deep.

* Reported on neon-agy-r2: `C5` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: absent. The quote loop calls a separate quotedLiteral function and no new nested weight or join branch is
  added.
* sonnet-5-5-r2: absent. The top-level quote loop delegates the conditional handling to quoted, and no new nested
  weighting is added.
* sonnet-5-6-r2: absent. The quote loop has a single conditional choosing helpers, with no nested third-level loop or
  branch.
* opus-5-5-r2: absent. The iteration delegates blank and leading-space handling to quotedCode, outside the loop body.
* opus-5-6-r2: present. The new weight-selection if expression is inside the word map within the piece map in
  pendingSegmentsOf.
* neon-junie-r2: absent. The iteration and quotedSpan separate accumulation from blank handling and mark conversion.
* neon-agy-r2: absent. The weight, blank-code fill and end-offset loops moved to weightOfWord and CodeCursor,
  appendBlankCode and appendEnds.

### Case 28

Problem: The whitespace scanner in piecesAtSentencesAndBlocks embeds a multi-step code-boundary choice that needs a
comment explaining what the block does.

* Reported on neon-agy-r2: `C6` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: absent. leadingCodeEdges computes the positions separately. The scanner stops at set membership rather than
  resolving multiple kinds of marks inline.
* sonnet-5-5-r2: not-applicable. There is no new code-boundary logic in the cutter.
* sonnet-5-6-r2: not-applicable. No code-boundary block was added to piecesAtSentencesAndBlocks.
* opus-5-5-r2: not-applicable. The whitespace scanner is unchanged.
* opus-5-6-r2: absent. Eligible positions are computed by startsOfCodeWithWhiteSpaceFirst; the scanner only takes the
  first matching position or the end.
* neon-junie-r2: absent. openingQuoteBeforeCode and nonBlankCodeStartIn name the two searches; the scanner calls them
  without an explanatory block comment.
* neon-agy-r2: absent. cutAfterWhiteSpace, punctuationEndBefore and cutBeforeCodeOrEnd extract the choice from the
  scanning loop.

### Case 29

Problem: New lines in TextPieces.kt exceed the file's established 120-character width.

* Reported on neon-agy-r2: `C8` in review-2026-12-22T143005Z-claude-opus-5-5.md
* sol-r2: absent. The added leadingCodeEdges and scanner lines stay within 120 characters.
* sonnet-5-5-r2: not-applicable. TextPieces.kt is untouched.
* sonnet-5-6-r2: not-applicable. TextPieces.kt is not changed.
* opus-5-5-r2: not-applicable. There is no TextPieces.kt diff.
* opus-5-6-r2: present. Two added TextPieces comments about the whitespace cut and masking the opening quote are 123 and
  121 characters including indentation.
* neon-junie-r2: absent. No added TextPieces line exceeds 120 characters.
* neon-agy-r2: absent. The cut helpers and their calls are wrapped within 120 characters in the final diff.

### Case 30

Problem: The word-splitting and quoting changes have poorly wrapped or misplaced explanatory comments or lines longer
than 120 characters in ReadingSegments, its tests or QuotedCode.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-22T132910Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The changed blank expression is split over two lines, with no intervening comment or added overlong
  lines in the cited files.
* sonnet-5-5-r2: present. Two added QuotedCode comment lines and several ReadingSegmentsTest assertions exceed 120
  characters.
* sonnet-5-6-r2: absent. The wordsOf comment is refilled, the blank comment follows the order of its tests, and the
  changed lines in all three files fit.
* opus-5-5-r2: present. The blank-code return in QuotedCode is 125 characters and several new ReadingSegmentsTest lines
  exceed 120.
* opus-5-6-r2: present. The wordsOf comment has added lines of 124 characters, and the quote expression and sample-test
  line also exceed 120.
* neon-junie-r2: present. Several added ReadingSegmentsTest lines exceed 120, including the 130-character long-clause
  expectation.
* neon-agy-r2: present. The new blank expression in ReadingSegments is 143 characters, and new test lines also
  exceed 120.

### Case 31

Problem: The offsets and ends comment in PlacedPart has an unnecessarily short line in the middle of otherwise
full-width prose.

* Reported on sol-r2: `C2` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The refilled comment has consistently full interior lines, with only the final example on a short
  line.
* sonnet-5-5-r2: not-applicable. The class-level offsets paragraph is not rewrapped; the change is to the separate endOf
  comment.
* sonnet-5-6-r2: absent. The new middle lines continue the offset and block explanations at similar widths.
* opus-5-5-r2: present. The inserted line ending in paragraph, heading, code stops well short of its neighbors before
  the next line resumes with block or other block.
* opus-5-6-r2: absent. The revised PlacedWords paragraph fills the interior lines through the block description.
* neon-junie-r2: absent. The revised paragraph keeps its interior lines full and only the last line short.
* neon-agy-r2: absent. The inserted offset explanation and following block text occupy near-full lines, without the
  short interior break.

### Case 32

Problem: The placed-word source-range contract does not document that an added quote's end equals its offset, leaving
the empty-range convention unexplained outside the predicate.

* Reported on sonnet-5-5-r2: `P4` in review-2026-12-22T145505Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The offsets paragraph says that an added quote has an empty source range because its end equals its
  offset.
* sonnet-5-5-r2: absent. The endOf comment now lists the offset itself as the third case and gives an inline quotation
  mark as the example.
* sonnet-5-6-r2: absent. The class comment specifies that the added quote ends at its offset because it represents no
  source character.
* opus-5-5-r2: absent. The ends description explains that an added quote reaches no further than its own offset.
* opus-5-6-r2: absent. The PlacedWords contract explicitly says an added quotation mark ends where it starts and has an
  empty place in the file.
* neon-junie-r2: absent. Both the class contract and endOf describe the empty range of synthetic characters.
* neon-agy-r2: absent. The PlacedWords documentation explicitly covers an end equal to the offset for added quotes.

### Case 33

Problem: The guide says inline code stays whole unless the code itself is too long, overlooking a limit reached partway
through short code after preceding prose.

* Reported on sonnet-5-6-r2: `S4` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The current rule says the usual piece limit applies; the whole-code wording is historical.
* sonnet-5-5-r2: present. The guide retains the whole-code promise, qualifying only punctuation after the code.
* sonnet-5-6-r2: absent. The guide says the code is cut at the limit of a piece as any words are.
* opus-5-5-r2: present. The current rule still conditions splitting on code being too long, despite the separate
  punctuation exception.
* opus-5-6-r2: present. The current rule promises whole delivery unless the code is too long for one piece.
* neon-junie-r2: present. The current rule says code is handed over whole unless it is too long for one piece.
* neon-agy-r2: present. The Now paragraph still promises whole code unless it is too long for one piece.

### Case 34

Problem: The guide promises punctuation always stays with the code without allowing for a piece limit immediately after
the code.

* Reported on opus-5-5-r2: `C2` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The guide retains the usual piece limit and makes no absolute promise about a following stop.
* sonnet-5-5-r2: absent. The punctuation sentence explicitly excepts a limit falling directly after the code.
* sonnet-5-6-r2: absent. The text explicitly leaves cuts at the piece limit possible and gives no unconditional
  punctuation guarantee.
* opus-5-5-r2: absent. The sentence on a following stop or comma now gives the adjacent-limit exception and a
  394-character example.
* opus-5-6-r2: absent. The current paragraph does not make an unconditional claim about following punctuation.
* neon-junie-r2: absent. The guide does not state that punctuation must always remain in the same piece.
* neon-agy-r2: absent. The current rule makes no promise that adjacent punctuation always fits.

### Case 35

Problem: The guide's pause-table row describes in-sentence reading but omits the added quotation marks.

* Reported on sonnet-5-5-r2: `S4` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The row explicitly mentions added quotes.
* sonnet-5-5-r2: absent. The final row says within its sentence between added quotation marks.
* sonnet-5-6-r2: absent. The row says the reading is between added quotes.
* opus-5-5-r2: absent. The expanded row explicitly names added quotation marks.
* opus-5-6-r2: absent. The row specifies reading in added quotation marks.
* neon-junie-r2: absent. The row states that code is read between added quotation marks.
* neon-agy-r2: absent. The row specifies in-sentence reading between added quotation marks.

### Case 36

Problem: The listening guide has an isolated word in the middle of the aligner bullet or a new inline-code row that
breaks the pause table's column alignment.

* Reported on sol-r2: `C1` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The final bullet keeps dot in the sentence and the added row is padded to match its neighbors.
* sonnet-5-5-r2: absent. The new row fits the original columns and the word dot remains within a full line.
* sonnet-5-6-r2: absent. The aligner bullet has no isolated dot line and the table row matches the surrounding width.
* opus-5-5-r2: absent. The whole table is padded to 117 characters and the aligner text has no isolated middle word.
* opus-5-6-r2: absent. The dot explanation flows over two lines and the row matches the 107-character table width.
* neon-junie-r2: absent. All table rows are widened together and the bullet keeps dot with surrounding prose.
* neon-agy-r2: absent. The table is consistently widened to 109 characters and the dot explanation is continuous.

### Case 37

Problem: An edited README prose line exceeds the 120-character wrap width.

* Reported on opus-5-6-r2: `C4` in review-2026-12-22T140154Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r2: `P2` in review-2026-12-22T144136Z-google-gemini-4-neon.md
* sol-r2: absent. All added README lines in the speech and pause paragraph fit within 120 characters.
* sonnet-5-5-r2: absent. The final README puts speed. on its own line and all added lines fit within 120.
* sonnet-5-6-r2: absent. The changed README paragraph has no added line over 120 characters.
* opus-5-5-r2: absent. The added README lines describing code and list pauses fit the width.
* opus-5-6-r2: absent. The estimate paragraph now breaks after The audio, and no added README line exceeds 120.
* neon-junie-r2: absent. The new README text about quoting and pauses stays within 120 characters.
* neon-agy-r2: absent. The reflowed speech paragraph has no new over-width README line.

### Case 38

Problem: The plan's file inventory omits a test file changed during review repairs.

* Reported on opus-5-6-r2: `P1` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* Reported on opus-5-5-r2: `P2` in review-2026-12-22T144651Z-google-gemini-4-neon.md
* sol-r2: not-judged. The plan's file inventory is excluded from the diff.
* sonnet-5-5-r2: not-judged. The final plan inventory is outside the supplied diff.
* sonnet-5-6-r2: not-judged. The changed tests are visible but the plan's file list is not.
* opus-5-5-r2: not-judged. ReadAlongPreviewTest is visible but the plan's file list is excluded.
* opus-5-6-r2: not-judged. The diff shows TextPiecesTest but excludes the plan's file inventory.
* neon-junie-r2: not-judged. The final plan's list of test files is not supplied.
* neon-agy-r2: not-judged. The unit plan is not included for comparison with the test files.

### Case 39

Problem: The plan retains a superseded approach or test expectation that places leading code whitespace outside the
quotes, contradicting the repair tasks.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `P1` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `P1` in review-2026-12-22T140206Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The final test is visible but the planned expectation is not.
* sonnet-5-5-r2: not-judged. The plan's statements about leading space are unavailable.
* sonnet-5-6-r2: not-judged. The supplied diff excludes the task describing the second piece.
* opus-5-5-r2: not-judged. No plan text is supplied to compare with the implementation.
* opus-5-6-r2: not-judged. The plan's approach and checked tasks are excluded.
* neon-junie-r2: not-judged. The changed assertion does not show whether the checked plan task agrees.
* neon-agy-r2: not-judged. Neither the approach nor the added repair tasks appear in the diff.

### Case 40

Problem: Review repairs and their tests were made without a corresponding plan task.

* Reported on sonnet-5-6-r2: `P3` in review-2026-12-22T133508Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. No final plan tasks are available for comparison.
* sonnet-5-5-r2: not-judged. The source-mapping changes are visible but their plan tasks are not.
* sonnet-5-6-r2: not-judged. The diff cannot show whether the formatting repair was added to plan.md.
* opus-5-5-r2: not-judged. The material excludes the plan and its additions.
* opus-5-6-r2: not-judged. The unit's repair task list is not in the diff.
* neon-junie-r2: not-judged. The final task list is not part of the diff.
* neon-agy-r2: not-judged. The plan is excluded, so task coverage cannot be checked.

### Case 41

Problem: The unit plan contains an over-width line and fails the required Markdown wrap check.

* Reported on sonnet-5-6-r2: `P2` in review-2026-12-22T131833Z-google-gemini-4-neon.md
* sol-r2: not-judged. The supplied material omits the plan's lines.
* sonnet-5-5-r2: not-judged. The diff omits the unit's plan.
* sonnet-5-6-r2: not-judged. The final plan is not supplied, including the reported line 18.
* opus-5-5-r2: not-judged. The plan is outside the supplied diff.
* opus-5-6-r2: not-judged. plan.md is excluded from the diff.
* neon-junie-r2: not-judged. The plan's Markdown is not included.
* neon-agy-r2: not-judged. No final plan text is available to measure.

### Case 42

Problem: The record omits the pre-fix regression run's commit or result.

* Reported on opus-5-5-r2: `P1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The final regression log is not part of the diff.
* sonnet-5-5-r2: not-judged. The supplied diff does not contain the pre-fix test log.
* sonnet-5-6-r2: not-judged. The test changes do not show what was recorded before the fix.
* opus-5-5-r2: not-judged. The final record containing or omitting the pre-fix result is unavailable.
* opus-5-6-r2: not-judged. The record and run log are excluded.
* neon-junie-r2: not-judged. The regression run's record entry is not supplied.
* neon-agy-r2: not-judged. The unit's record is excluded from the material.

### Case 43

Problem: A commit mixes behavior changes with behavior-preserving refactoring.

* Reported on neon-agy-r2: `C7` in review-2026-12-22T142035Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r2: `C3` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The diff does not show how changes were partitioned among commits.
* sonnet-5-5-r2: not-judged. The final diff does not separate the mapping fix from the selection refactor by commit.
* sonnet-5-6-r2: not-judged. Only the net change is supplied, not individual commits.
* opus-5-5-r2: not-judged. The material cannot establish which edits were committed together.
* opus-5-6-r2: not-judged. The aggregate diff has no commit boundaries.
* neon-junie-r2: not-judged. Commit-level changes are not provided.
* neon-agy-r2: not-judged. The combined diff cannot establish whether the assembly refactor and behavior fixes shared a
  commit.

### Case 44

Problem: The README was wrapped manually and corrected in a later commit that the record does not identify accurately.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-22T144744Z-google-gemini-4-neon.md
* sol-r2: not-judged. Intermediate wraps, commit ordering and the record are unavailable.
* sonnet-5-5-r2: not-judged. The final speed line is visible, but the prior wrap, correction commits and final record
  are not.
* sonnet-5-6-r2: not-judged. The material lacks the intermediate commits and unit log.
* opus-5-5-r2: not-judged. No commit-by-commit README history or record is supplied.
* opus-5-6-r2: not-judged. The final README diff cannot show the wrapping method or record entries.
* neon-junie-r2: not-judged. The net README change cannot establish how the edits were made and recorded.
* neon-agy-r2: not-judged. Final line breaks do not identify the editing method or what was logged.

### Case 45

Problem: The implementer did not run and log the full suites on the final tree after the last edit.

* Reported on sonnet-5-5-r2: `C5` in review-2026-12-22T144744Z-google-gemini-4-neon.md
* sol-r2: not-judged. No final-tree execution log is included in the diff.
* sonnet-5-5-r2: not-judged. Neither the final implementer run nor its record entry can be verified from the net change.
* sonnet-5-6-r2: not-judged. The material cannot establish which suites the implementer ran after the last edit.
* opus-5-5-r2: not-judged. The run history and unit log are outside the diff.
* opus-5-6-r2: not-judged. The diff shows tests, not their execution or the final record.
* neon-junie-r2: not-judged. The supplied diff omits run evidence and the record.
* neon-agy-r2: not-judged. The supplied tests do not establish that the final suites ran or were logged.

## Variant sol-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r2
* Last commit: 7131c8872d291dcb74de6b7a7474e155db98cddc
* Letter: B
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2761 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 25334643 | 8.3 |
| cost | 7.487565 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The engine path quotes after selection,
preserves leading spaces at cuts and excludes synthetic marks from words, and a test checks both actual sample sections.
At a list end, endedAsASentence assigns the added stop to the last code space, so selecting just that space can pick up
punctuation instead of only whitespace.

The code is easy to read and to change, and its tests are to the point: The compact quoting helper and tests of the
listening file, source ranges and byte boundaries are effective. Passing opening-quote positions separately through
several overloads makes the cut depend on which API is used: pieceRangesOf(text, code) lacks information available to
pieceRangesOf(words).

The change follows the conventions of the code around it, in its code and in its tests: The code keeps source placement
in PlacedWords, shares the boundary check between the two selection loops and uses the existing Kotlin test helpers and
descriptive test names. The sample test also reuses the file-reading setup rather than introducing a new fixture.


## Variant sonnet-5-5-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r2
* Last commit: f0f275698eb7ade42765353b4bada7a28533ca1a
* Letter: F
* Total: 7.8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3071 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 1.8 |
| open-findings | 9 | 6 |
| checks | true | 10 |
| tokens | 23097588 | 9.1 |
| cost | 8.467049 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers ordinary speech,
selections, literal backticks, multiline code, documentation and the ten examples. The cut test explicitly places the
space in ` Then` in the previous piece outside the quotes, and the sentence-only special case does not protect the
equivalent cut after a long clause.

The code is easy to read and to change, and its tests are to the point: The shared selection predicate and small
source-mapping helpers make the change easy to follow, with focused tests of positions, weights and byte limits. The
selection test's local read helper has separate from and to arguments although no case uses different values.

The change follows the conventions of the code around it, in its code and in its tests: The implementation retains the
existing offset search and PlacedWords composition, and the tests use the familiar segmentsOf, wordsIn and assertHeard
style. The hard-coded 399 replaces a named limit in an existing boundary assertion.


## Variant sonnet-5-6-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r2
* Last commit: e1b59f890b7eba7d370882c59f7f81e659e66012
* Letter: C
* Total: 8.3
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3352 | 8.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 25120949 | 8.4 |
| cost | 8.428319 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff handles the samples,
punctuation, delimiter-free highlights and multiline source positions. However, between adds an extra space before the
opening quote whenever leading code whitespace touches prose, and the caret test expects “Then” rather than preserving
the literal “ Then”.

The code is easy to read and to change, and its tests are to the point: The source-span tests exercise line endings,
list and quote prefixes, literal backticks and delimiter-only selections. The quoting helper works around the cutter by
altering engine text, and offsetsOfCode relies on positional assumptions about delimiters and padding that must stay in
sync with the parser.

The change follows the conventions of the code around it, in its code and in its tests: The new codeWordsOf helper fits
the other inline handlers, and the tests use the established piecesIn, wordsIn and caretIn assertions. The selection
loops repeat the same extended boundary rule in two directions rather than naming it once.


## Variant opus-5-5-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r2
* Last commit: e3bf4b74e6104a3e92a157b952d20727e6e7927c
* Letter: D
* Total: 7.5
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2931 | 9.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 10 | 5.5 |
| checks | true | 10 |
| tokens | 28365889 | 7.4 |
| cost | 11.086074 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The main examples, list endings, sample
file and guide are covered, but quotedCode explicitly puts leading code whitespace outside the quotes after a sentence
end. It checks only endsWithASentenceEnd, so the opening quote can also hide a long-clause cut when the comma directly
precedes space-leading code.

The code is easy to read and to change, and its tests are to the point: The selection helper and list-item cases are
useful, but the quote builder takes on sentence-cut logic and the sample test implements its own stateful backtick
conversion. The preview test accepts either code word and never checks the light sentence highlight.

The change follows the conventions of the code around it, in its code and in its tests: The implementation composes
existing placed slices and source offsets, and the integration test uses RecordingPage and readAndCheckAtEachSlice. The
expanded wordStart and wordEnd loops duplicate the same whitespace and code-edge decision.


## Variant opus-5-6-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r2
* Last commit: a8fb1d6dd0f6410e5628ea844a52027a721fffde
* Letter: A
* Total: 8.9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 4052 | 6.8 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 1.8 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 23300594 | 9 |
| cost | 11.13976 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the ten sentences, cuts,
selections, whitespace, documentation and both highlight surfaces. It also changes the weighting of punctuation-only
code and sends the aligner a substitute word, a broader change to timing policy than excluding the added quotes.

The code is easy to read and to change, and its tests are to the point: The zero-length source ranges and shared
selection predicate are clear, and the editor and preview tests check actual highlights. However,
isInCodeOfPunctuationOnly searches the marks for every word and recomputes the weight of the entire enclosing span for
each word in it.

The change follows the conventions of the code around it, in its code and in its tests: The change uses
PlacedWords.slice and plus, preserves the CodeMark invariant through copying, and extends the existing
readAndCheckAtEachSlice fixtures. The hard-coded 399 in the long-piece test loses the surrounding test's reference to
MAXIMUM_PIECE_BYTES.


## Variant neon-junie-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r2
* Last commit: acf9029085cd1319611410c810cf32e6f1cb89c7
* Letter: G
* Total: 8.9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3342 | 8.3 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 2.9 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 21003161 | 10 |
| cost | 10.052732 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff preserves cuts and literal
backticks, checks both highlights in the editor and preview, and supplies the documentation and samples. In
endedAsASentence, lastCodeEnd excludes blank spans, so an item such as - Run` ` loses the required single space when the
added stop is appended.

The code is easy to read and to change, and its tests are to the point: The preview test checks engine calls, document
contents and both highlight layers together, and the caret tests distinguish authored from added quotes. The cutter
repeats the sentence and clause checks at two positions and filters the entire mark list at each ordinary cut.

The change follows the conventions of the code around it, in its code and in its tests: The code extends CodeMark and
the existing slice and shift operations, and the tests use the established segment and preview fixtures. Several
selection assertions repeat indexOf and hard-coded lengths instead of using the range helpers used elsewhere in the
tests.


## Variant neon-agy-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r2
* Last commit: 0439c9cc02bc1503aa6d0daa8537a4284f61822d
* Letter: E
* Total: 8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3812 | 7.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 16 | 1.2 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 31228100 | 6.7 |
| cost | 12.195811 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the samples, quote-aware
cuts, whitespace, selections and literal backticks. It also rewrites general part assembly and gives every
punctuation-only token inside code a weight of one, including punctuation in mixed code, changing the estimate beyond
ignoring the added marks.

The code is easy to read and to change, and its tests are to the point: The tests give clear expected speech and cover
difficult caret positions. Maintaining parallel offsets, ends, shiftAt and number marks in QuotedCodeBuilder, plus
separate cursors in segmentation and cutting, makes the mapping difficult to verify and change.

The change follows the conventions of the code around it, in its code and in its tests: The tests retain the surrounding
descriptive names and assertion helpers. The new stateful parts getter flushes pending words on a read, and the builder
manually reconstructs metadata that the surrounding code manages through PlacedWords operations.

