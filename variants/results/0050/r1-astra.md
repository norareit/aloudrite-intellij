# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sol, opus-5-6

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | sol, opus-5-6 |
| 3 | 8.2 | sonnet-5-6 |
| 4 | 7.8 | opus, neon-junie |
| 6 | 7.6 | sonnet |
| 7 | 6.9 | neon-agy |

## Without each criterion

* Without `time`: opus-5-6 (differs from the recommended)
* Without `review-rounds`: sol, opus-5-6
* Without `open-findings`: sol (differs from the recommended)
* Without `checks`: sol, opus-5-6
* Without `tokens`: sol, opus-5-6
* Without `cost`: opus-5-6 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6 (differs
  from the recommended)

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-in-turn.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* Re-weighted from the report:
  .variants/0050-read-inline-code-within-its-sentence/r1-recheck/r1-astra-with-rerun-checks.json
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
| 1 | yes | neon-junie, sonnet-5-6, neon-agy, sol, opus-5-6, opus | sonnet, opus, neon-agy |
| 2 | yes | neon-junie, sonnet-5-6, neon-agy, sol, sonnet, opus-5-6, opus | sonnet, neon-junie |
| 3 | yes | neon-junie, sonnet | - |
| 4 | yes | sonnet-5-6 | sonnet, neon-junie, neon-agy |
| 5 | yes | sonnet | neon-junie, neon-agy |
| 6 | yes | sonnet-5-6 | neon-agy |
| 7 | no | neon-agy | - |
| 8 | yes | neon-junie, neon-agy | - |
| 9 | yes | neon-junie | sonnet, opus, sol, neon-agy, sonnet-5-6, opus-5-6 |
| 10 | yes | neon-junie | sonnet, opus, sol, neon-agy, sonnet-5-6, opus-5-6 |
| 11 | yes | neon-junie | - |
| 12 | no | neon-junie | - |
| 13 | yes | sonnet, opus | - |
| 14 | yes | opus | - |
| 15 | yes | sonnet, opus-5-6 | opus, sol, neon-junie, neon-agy, sonnet-5-6 |
| 16 | yes | opus-5-6 | sonnet |
| 17 | yes | sonnet | opus, sol, neon-junie, neon-agy, sonnet-5-6 |
| 18 | no | neon-agy, opus | sonnet, sol, neon-junie, neon-agy, sonnet-5-6, opus-5-6 |
| 19 | yes | neon-junie, sonnet-5-6, sol, sonnet, opus-5-6, opus | neon-agy |
| 20 | no | neon-agy, opus-5-6 | sonnet, opus, sol, neon-junie, sonnet-5-6 |
| 21 | no | neon-agy | sonnet, opus, sol, neon-junie, neon-agy, sonnet-5-6 |
| 22 | yes | neon-junie | - |
| 23 | no | neon-junie | neon-agy |
| 24 | no | neon-junie | neon-agy |
| 25 | no | sonnet-5-6, sonnet | - |
| 26 | yes | neon-agy | - |
| 27 | no | neon-agy | - |
| 28 | yes | sol | - |
| 29 | no | sol | - |
| 30 | no | sol | neon-junie |
| 31 | no | sol | - |
| 32 | no | opus | sonnet, neon-junie, neon-agy, sonnet-5-6, opus-5-6 |
| 33 | no | opus-5-6 | - |
| 34 | no | neon-junie, neon-agy, sonnet | - |
| 35 | no | opus-5-6 | - |
| 36 | no | sonnet | - |
| 37 | yes | neon-junie | - |

### Case 1

Problem: Adding a list item's full stop trims marked whitespace before quoting, losing trailing spaces in a literal or
deleting a whitespace-only span instead of reading it as one space.

* Reported on neon-junie: `S1` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6: `S1` in review-2026-12-21T231804Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6: `S4` in review-2026-12-21T232553Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S1` in review-2026-12-20T003636Z-openai-gpt-6.2-sol.md
* Reported on sol: `S1` in review-2026-12-20T005023Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S1` in review-2026-12-21T232219Z-openai-gpt-6.2-sol.md
* Reported on opus: `S2` in review-2026-12-20T003333Z-openai-gpt-6.2-sol.md
* sonnet: present. endOfTheCode considers only nonblank spans. The space in `x ` survives, but a final blank span is cut
  off before normalization.
* opus: present. The filter requires a mark to start before the trimmed length. That preserves `x ` but excludes a final
  whitespace-only span.
* sol: absent. The end is the maximum of the trimmed length and last mark's end. Tests cover both kinds of trailing
  space.
* neon-junie: absent. The trimming loop stops at any code mark. Tests retain both the space in echo and a blank span.
* neon-agy: present. isInNonBlankCode protects a nonblank literal but lets the loop trim all of the code in - Call ` `.
* sonnet-5-6: absent. The slice extends at least to the last mark's end, even for blank code. Both cases are tested.
* opus-5-6: absent. The slice preserves the last mark regardless of content, and the list test checks both `x ` and a
  final blank span.

### Case 2

Problem: When the only space after a sentence or long clause belongs to the following code, inserting the opening quote
hides the normal cut or moves the literal's leading space outside the quotes into the preceding piece.

* Reported on neon-junie: `S2` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6: `S2` in review-2026-12-21T231804Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S2` in review-2026-12-20T003636Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S4` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S5` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* Reported on sol: `S2` in review-2026-12-20T005023Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `S1` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `S2` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S2` in review-2026-12-21T232219Z-openai-gpt-6.2-sol.md
* Reported on opus: `S1` in review-2026-12-20T003333Z-openai-gpt-6.2-sol.md
* sonnet: present. movesTheMark puts the only separating space before the quote at a real cut. Tests expect both the
  sentence and long-clause pieces to end in that space. The separate trailing-space example with `x ` is fixed.
* opus: absent. startsOfCodeThatStartsWithWhiteSpace backs up one position for a quoted span. Both tested cuts precede
  the quote and leave the space inside.
* sol: absent. The scanner masks the added opening as whitespace and cuts at the recorded leadingCodeStarts position,
  keeping the mark and space together.
* neon-junie: present. quotedSpan prepends the leading slice to the quoted body when endsWhereAPieceCuts succeeds. Both
  sentence and long-clause tests put the space in the first piece.
* neon-agy: absent. The scanner cuts before the left mark followed by masked code whitespace for both sentence ends and
  long clauses. The full-reading tests keep the literal intact.
* sonnet-5-6: absent. The cutter tests endsAPiece at opensAt and cuts before the quote. The sentence and comma tests
  retain the space inside the second piece's quotes.
* opus-5-6: absent. startsWithWhiteSpace triggers the ordinary cut at the start of the entire quoted mark, not after its
  leading space.

### Case 3

Problem: A short clause that does not cause a cut still moves leading code whitespace outside the quotation marks.

* Reported on neon-junie: `S3` in review-2026-12-20T004517Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `S4` in review-2026-12-20T004505Z-openai-gpt-6.2-sol.md
* sonnet: absent. isCutAfter checks the actual cutter rather than just clause punctuation. The Then, test keeps the
  space inside.
* opus: absent. The quote precedes the complete literal and the code-start test still requires a qualifying boundary.
* sol: absent. quotedCode never peels off a leading space, and the scanner changes the cut position only when a cut
  qualifies.
* neon-junie: absent. endsWhereAPieceCuts checks the current clause length. The Choose: test retains the space inside
  the marks.
* neon-agy: absent. appendRange includes the whole nonblank span between the marks, including in the Short, regression
  test.
* sonnet-5-6: absent. quotedCode wraps the entire literal before the scanner decides whether the clause is long enough.
* opus-5-6: absent. The code is joined intact between the marks. A short clause fails endsALongEnoughClause.

### Case 4

Problem: Starting at a caret in code directly after a sentence terminator drops the literal's only leading space before
the quotation pass.

* Reported on sonnet-5-6: `S2` in review-2026-12-21T232553Z-openai-gpt-6.2-sol.md
* sonnet: present. startsInTheSpaceOf requires whitespace before the span. With a period immediately before it, the
  caret test still expects “Then”.
* opus: absent. The unquoted cut uses the actual code start and masks the space as part of the code. The caret test
  retains it.
* sol: absent. leadingCodeStarts uses mark.start for unquoted words, and the caret test retains the space.
* neon-junie: present. PartOfTheFileTest expects “Then” rather than “ Then” from the caret. The unquoted scanner
  consumes the space before the sentence starts.
* neon-agy: present. The new boundary depends on an added left quote not yet present for caret slicing. The caret test
  explicitly expects “Then” without the space.
* sonnet-5-6: absent. opensAt is the mark start before quoting, so caret slicing includes the space. The test expects “
  Then”.
* opus-5-6: absent. The unquoted mark already carries startsWithWhiteSpace. The caret test expects the quoted leading
  space.

### Case 5

Problem: When prose whitespace already supplies a cut, the leading space of the next code span is still moved outside
its quotes or skipped when starting from the caret.

* Reported on sonnet: `S6` in review-2026-12-20T005605Z-google-gemini-4-neon.md
* sonnet: absent. movesTheMark now checks that no cut already exists before the code. startsInTheSpaceOf restores the
  unquoted caret start, with tests for both paths.
* opus: absent. Masking nonblank code with CODE_PLACEHOLDER stops the prose whitespace run before the span in both
  quoted and unquoted text.
* sol: absent. The first leadingCodeStarts position inside the whitespace run becomes the cut, preserving prose space on
  one side and code space on the other.
* neon-junie: present. A trailing prose space prevents movement in quotedSpan, but the unquoted caret scan consumes the
  entire whitespace run, including the code space, with no start adjustment.
* neon-agy: present. Whole-file quoting protects the space, but there is no left mark during caret scanning. The
  ordinary whitespace loop consumes both spaces and Sentences adds no correction.
* sonnet-5-6: absent. The whitespace loop stops at a recorded opening even before quoting. A caret test covers a full
  stop followed by both spaces.
* opus-5-6: absent. All code characters are masked as nonspace, so a preceding run of prose whitespace cannot consume
  the code's first character.

### Case 6

Problem: A user-written left curly quote just before space-leading code is mistaken for a synthetic opening in the
unquoted caret scan, creating a false sentence start.

* Reported on sonnet-5-6: `S3` in review-2026-12-21T232553Z-openai-gpt-6.2-sol.md
* sonnet: absent. No cutter branch interprets an authored left quote as an added one. The caret adjustment only examines
  whitespace.
* opus: absent. The scanner steps back only for a mark with quoted set by quotedCode, not for unquoted caret input.
* sol: absent. Only hasOpeningQuote moves the boundary back from mark.start. A quote in the original prose does not set
  that flag.
* neon-junie: absent. The unquoted cutter does not infer a code opening from a curly quote. It looks for a boundary at
  whitespace.
* neon-agy: present. In Open.“` Then` the authored quote is outside the code and survives masking. It precedes
  CODE_WHITE_SPACE and follows a period, satisfying the special cut only before the synthetic quote is inserted.
* sonnet-5-6: absent. opensAt distinguishes an added mark from a preceding authored quote. The Open.“ example is covered
  by a caret test.
* opus-5-6: absent. The boundary is the recorded mark start, not a quote detected in the preceding prose.

### Case 7

Problem: A curly quote and space at the start of the code literal itself can be mistaken for an added opening and make a
caret reading skip the start of the sentence.

* Reported on neon-agy: `C5` in review-2026-12-20T010417Z-anthropic-claude-opus-5-5.md
* sonnet: absent. The cutter does not infer synthetic quotes from literal characters, and the leading substring
  containing a quote is not blank.
* opus: absent. The literal starts with a nonspace, so it is not in startsOfCode and its contents are masked.
* sol: absent. hasLeadingCodeSpace checks the actual first literal character, which is not whitespace here.
* neon-junie: absent. The code's quote is masked and no special quote-character test starts a new piece there.
* neon-agy: absent. The comparison uses scanned[index], where an internal quote is masked. The caret test retains Done.
  before the code.
* sonnet-5-6: absent. A literal beginning with a quote does not pass the leading-whitespace filter for openings.
* opus-5-6: absent. The first literal character makes startsWithWhiteSpace false, and masking hides the interior quote
  and space.

### Case 8

Problem: Whitespace-only code after an already complete list sentence hides its terminator and causes the list finalizer
to append a second full stop.

* Reported on neon-junie: `S4` in review-2026-12-20T004517Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S3` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* sonnet: absent. An existing stop on the trimmed text returns the original parts before any list punctuation is added.
* opus: absent. endsWithASentenceEnd sees the trimmed text before endOfTheCode is computed.
* sol: absent. The terminator check uses the trimmed text independently of the slice end.
* neon-junie: absent. endedAsASentence checks trimEnd before preserving marked whitespace. The Done. test expects no
  second stop.
* neon-agy: absent. The early return uses words.text.trimEnd(), and the two-item Done./Next. test checks the result.
* sonnet-5-6: absent. The trimmed text is checked for a sentence end before extending the retained range to the last
  mark.
* opus-5-6: absent. The trimEnd check precedes the mark-aware slice. The list regression includes Done. followed by
  blank code.

### Case 9

Problem: After a sentence end or long clause, whitespace-only code followed immediately by a period or comma leaves that
punctuation starting a new piece, sometimes as the only audible content.

* Reported on neon-junie: `S5` in review-2026-12-20T005720Z-anthropic-claude-opus-5-5.md
* sonnet: present. The added isCutAfter helper controls quote placement only. Blank code remains part of the preceding
  whitespace run and the next period starts a piece.
* opus: present. Blank code is masked as whitespace and excluded from startsOfCode. The ordinary boundary after that
  whitespace separates the period or comma.
* sol: present. hasLeadingCodeSpace excludes blank spans, so the cut falls at the end of the whitespace run directly
  before the punctuation.
* neon-junie: absent. scanPieces suppresses the cut when marked whitespace is immediately followed by continuing
  punctuation. Tests cover a list stop, authored stops and a comma.
* neon-agy: present. Blank code becomes a space without a left mark. The ordinary whitespace cut still splits the period
  off in Is it a space? ` `. Or not.
* sonnet-5-6: present. openings excludes blank literals. The normal scan consumes the marked space after a question mark
  and cuts before a following period.
* opus-5-6: present. The cut moves before blank code, not past the following punctuation. After a question and before
  the next sentence this still yields a separate space-plus-period call.

### Case 10

Problem: A closing straight single or double quote immediately after whitespace-only code can be split into a
punctuation-only call after a sentence or long clause.

* Reported on neon-junie: `S7` in review-2026-12-20T012053Z-google-gemini-4-neon.md
* sonnet: present. Blank code becomes one space, with no exception in the scanner for a closing straight quote
  immediately after it.
* opus: present. The scanner consumes blank code as whitespace after the question and cuts before the closing quote,
  even at the end of the text.
* sol: present. A blank span is not a leadingCodeStart, and the ordinary cut does not look ahead for a closing quote.
* neon-junie: absent. isFollowingPunctuation looks through straight quotes and recognizes end of text, whitespace and
  following punctuation. Both quote types have regression examples.
* neon-agy: present. The special cut handles an opening curly mark only. A closing straight quote after the blank run
  starts the next piece.
* sonnet-5-6: present. Blank code has no special opening, so the whitespace cut before a closing quote leaves the quote
  and stop as a separate piece.
* opus-5-6: present. The scanner cuts before the blank mark. In the quoted question example the next call contains just
  the space, closing quote and stop, without the question.

### Case 11

Problem: Treating a no-break space in prose as evidence of inline code suppresses a normal sentence or clause cut before
punctuation and merges highlights.

* Reported on neon-junie: `S6` in review-2026-12-20T010337Z-anthropic-claude-opus-5-5.md
* sonnet: absent. isCutAfter probes the ordinary cutter for quote placement and adds no punctuation exception for prose
  spaces.
* opus: absent. Blank code uses a no-break-space mask, but no punctuation rule infers code membership from that
  character or cancels the normal cut.
* sol: absent. Only recorded leadingCodeStarts affect the cut position. A prose no-break space remains ordinary
  whitespace.
* neon-junie: absent. punctuationAfterCode requires actual code-mark membership. Tests cover both a literal no-break
  space and the HTML entity in prose.
* neon-agy: absent. The CODE_WHITE_SPACE comparison can introduce a cut before a left quote, but it does not veto
  ordinary prose cuts before punctuation.
* sonnet-5-6: absent. The scanner derives openings from marks and has no rule suppressing a normal whitespace cut before
  punctuation.
* opus-5-6: absent. The scanner no longer uses a no-break-space sentinel and gets code starts from explicit flags.

### Case 12

Problem: The exception for punctuation after blank code lacks an explanation, duplicates punctuation categories and
treats an opening straight quote as closing punctuation.

* Reported on neon-junie: `C6` in review-2026-12-20T010337Z-anthropic-claude-opus-5-5.md
* sonnet: not-applicable. The cutter has no exception classifying punctuation after blank spans.
* opus: not-applicable. No special following-punctuation rule or duplicate category list is introduced.
* sol: not-applicable. The scanner relocates cuts using leadingCodeStarts and has no following-punctuation predicate.
* neon-junie: absent. The cut exception is documented, reuses isPunctuation and looks ahead past straight quotes. The
  opening quote before Yes starts a new piece in the test.
* neon-agy: not-applicable. The new scanner rule concerns leading code whitespace, not punctuation after blank code.
* sonnet-5-6: not-applicable. There is no following-punctuation exception or classifier in this scanner.
* opus-5-6: not-applicable. Cuts are based on code starts, without a classifier for punctuation after blank code.

### Case 13

Problem: Selecting only the nonspace text of list-ending code also selects a synthetic stop mapped back to that text,
pulling unselected trailing code spaces into the quoted payload.

* Reported on sonnet: `S5` in review-2026-12-20T004505Z-openai-gpt-6.2-sol.md
* Reported on opus: `S3` in review-2026-12-20T004002Z-openai-gpt-6.2-sol.md
* sonnet: absent. withoutCodeSpaceAfter removes unselected code spaces from the chosen tail. The selection test expects
  “x”. without the space.
* opus: absent. isAfterWhiteSpaceNotTouched excludes the back-mapped stop when its preceding space was not selected.
  Tests cover zero, one and two selected spaces.
* sol: absent. The mark-aware end is used both for the slice and for the stop's offset, leaving the stop outside an
  x-only selection.
* neon-junie: absent. The stop takes offsets[end - 1] after the code space is preserved, so selecting x alone does not
  touch the stop past it.
* neon-agy: absent. The protected trailing space of nonblank code supplies the stop's offset, and word expansion stops
  at whitespace.
* sonnet-5-6: absent. The stop is mapped to the last retained character, including a trailing space, not back to x.
* opus-5-6: absent. The list stop shares the final retained space's offset rather than the last nonspace offset.

### Case 14

Problem: Stopping at the first untouched character drops selected text after an address and a soft line break because
the mapped source ranges need not be contiguous.

* Reported on opus: `C2` in review-2026-12-20T004858Z-google-gemini-4-neon.md
* sonnet: absent. The selection cleanup removes only out-of-selection whitespace in code, not subsequent text after a
  gap in address offsets.
* opus: absent. The filter visits all indices and uses the first and last matches. Tests cover both bare and
  angle-bracketed addresses followed by text and code.
* sol: absent. The code-edge checks affect wordStart and wordEnd, not the scan across disjoint touched positions.
* neon-junie: absent. The selection changes only bound word expansion at code edges, leaving the full touched-index scan
  intact.
* neon-agy: absent. No early stop is added to charactersTouched. Word expansion alone changes.
* sonnet-5-6: absent. The selection diff retains the original first-to-last touched range and only changes word boundary
  loops.
* opus-5-6: absent. charactersTouched retains its full-range scan. Changes to lastOffset do not truncate the selected
  range at a gap.

### Case 15

Problem: A code literal beginning with a backtick matches the opening Markdown delimiter instead of its content, so the
editor's strong highlight includes delimiters and padding.

* Reported on sonnet: `S3` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S3` in review-2026-12-21T232219Z-openai-gpt-6.2-sol.md
* sonnet: absent. codeWords counts and skips the opening backticks before matching the literal. The double-backtick
  example checks the editor word.
* opus: present. The code branch still gets offsets from wordsOf without excluding the opening backticks before
  matching.
* sol: present. Code goes through unchanged wordsOf matching from the node start. hasOpeningQuote describes speech
  marks, not source delimiters.
* neon-junie: present. Code still uses wordsOf(inline.literal, inline) from the start of the source span. A literal
  backtick matches the first delimiter.
* neon-agy: present. appendRange copies the original wordsOf offsets, which can match the literal backtick at the
  opening delimiter.
* sonnet-5-6: present. The generic literal matcher runs before marking the code, without skipping the opening delimiter
  run.
* opus-5-6: absent. codeWordsOf computes content positions after the delimiter and padding. Tests check literal
  backticks at several delimiter lengths.

### Case 16

Problem: After the editor range is narrowed to the actual code, the preview still maps the first displayed literal
backtick to the opening delimiter, omitting it from the strong highlight.

* Reported on opus-5-6: `S3` in review-2026-12-21T233333Z-openai-gpt-6.2-sol.md
* sonnet: present. codeWords skips opening delimiters for the editor but PreviewPlaces is unchanged. The first displayed
  backtick still maps before the new content-only range.
* opus: absent. No narrowing of the source range excludes the preview's first backtick match. The editor still includes
  the delimiter instead.
* sol: absent. The generic source match and preview match both begin at the opening run. The overly broad editor range
  includes the preview's first match.
* neon-junie: absent. The editor range still begins at the delimiter, so the preview's first backtick mapping remains
  covered despite the editor over-highlight.
* neon-agy: absent. The copied source offsets still cover the delimiter, so the preview does not lose that first
  displayed character.
* sonnet-5-6: absent. The unchanged generic source range includes the opening delimiter where the preview matches the
  first backtick.
* opus-5-6: absent. PreviewPlaces.align skips paired delimiters using delimiterLengthOf. The preview and action tests
  require the complete literal backtick pair.

### Case 17

Problem: In multiline inline code, matching a normalized line break only to a literal space skips ahead to a later space
and shifts subsequent highlights onto other words or the closing backtick.

* Reported on sonnet: `S7` in review-2026-12-20T005605Z-google-gemini-4-neon.md
* sonnet: absent. isReadFrom accepts CR or LF for a space in a Code node. The tests cover trailing spaces, a command
  over two lines and a blockquote.
* opus: present. The original wordsOf search remains in the code branch, so a later literal space can absorb the
  normalized newline.
* sol: present. The inline branch still delegates to wordsOf without mapping source line breaks to literal spaces.
* neon-junie: present. wordsOf still uses the generic equal-character search; the normalized space in foo followed by a
  newline and bar can match the space after bar.
* neon-agy: present. The forward quoting pass copies wordsOf offsets without correcting a normalized line break matched
  too far ahead.
* sonnet-5-6: present. The unchanged generic matcher has no code-specific newline handling. The quote pass preserves
  those misaligned offsets.
* opus-5-6: absent. codeWordsOf builds positions from the actual source spans with one position per line break, rather
  than searching for a subsequent space.

### Case 18

Problem: Passing a standalone symbol such as = or >= unchanged to the aligner can cost the entire joined sentence its
alignment, leaving even the surrounding prose on estimated timing.

* Reported on neon-agy: `S6` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* Reported on opus: `S4` in review-2026-12-20T005819Z-anthropic-claude-opus-5-5.md
* sonnet: present. The merged sentence and normal word ranges retain standalone symbols, with no substitution for them
  in partsOf.
* opus: absent. isWithoutAnInterval substitutes WORD_FOR_A_SYMBOL for parts without letters or digits. Unit and
  real-aligner tests include the affected expressions.
* sol: present. The new splitter excludes sourceless marks but not a source-backed =, which still reaches the original
  alignment path with the prose.
* neon-junie: present. The max_threads example is one piece and = remains a word. The original aligner mapping only
  substitutes characters above U+FFFF.
* neon-agy: present. The one-piece sample retains = as a separate part and the original symbol handling in WordAlignment
  is unchanged.
* sonnet-5-6: present. The sample is joined and the word splitter skips quotation marks, not symbols. No change protects
  the shared alignment from a lone =.
* opus-5-6: present. The one-call code keeps standalone symbols as words. The existing emoji-only substitution does not
  cover = or >=.

### Case 19

Problem: The new behavior is tested only up to segment construction, with no end-to-end reading that checks the combined
quoted call at the engine.

* Reported on neon-junie: `C1` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6: `C1` in review-2026-12-21T231804Z-openai-gpt-6.2-sol.md
* Reported on sol: `C5` in review-2026-12-20T005023Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `C1` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `C1` in review-2026-12-21T232219Z-openai-gpt-6.2-sol.md
* Reported on opus: `C1` in review-2026-12-20T003333Z-openai-gpt-6.2-sol.md
* sonnet: absent. ReadingAloudWithoutThePlatformTest drives reading.read and checks both textsMade and heard for one
  quoted sentence.
* opus: absent. ReadAlongPreviewTest drives a reading and verifies the engine call, both highlights and unchanged editor
  and page text.
* sol: absent. ReadFromTheCaretTest presses the action and asserts the exact single call in standIns.textsMade.
* neon-junie: absent. ReadingAloudWithoutThePlatformTest checks textsMade and ReadAlongPreviewTest checks the engine and
  both sets of highlights during playback.
* neon-agy: present. The changed tests inspect parsing, selection, estimates and segments. None starts playback and
  observes the quoted sentence at the engine.
* sonnet-5-6: absent. ReadAlongHighlighterTest runs a reading, checks one quoted engine call and verifies the editor
  word and sentence ranges.
* opus-5-6: absent. ReadAlongPreviewTest checks the quoted call and editor and preview highlights during the same
  reading.

### Case 20

Problem: The quotation pass does quadratic work on the editor thread by repeatedly copying or rescanning the growing
prefix or filtering every code mark for each span.

* Reported on neon-agy: `C1` in review-2026-12-20T003636Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `C1` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `C2` in review-2026-12-21T232219Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `C2` in review-2026-12-21T233333Z-openai-gpt-6.2-sol.md
* sonnet: present. withTheCode rebuilds the prefix through several additions and can run isCutAfter over it twice per
  space-leading span.
* opus: present. Each span slices the marked input twice and appends to a growing immutable PlacedWords prefix.
* sol: present. The loop repeatedly concatenates quoted and slices the full marked input for both prose and code.
* neon-junie: present. withQuotedCode slices marked words and repeatedly adds to result. Leading spaces also cause
  endsWhereAPieceCuts to scan the entire prefix.
* neon-agy: absent. withQuotedCode appends ranges and marks to builders with forward-only text and number cursors,
  without rescanning the accumulated paragraph.
* sonnet-5-6: present. Each iteration adds two slices to immutable quoted, and slice maps across the input's code marks
  each time.
* opus-5-6: absent. The temporary unmarked view avoids per-slice mark filtering, and joinedWords combines the collected
  slices once.

### Case 21

Problem: Before quotation, joining adjacent Markdown parts copies the growing paragraph for each inline span because
silences no longer break the row.

* Reported on neon-agy: `C3` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* sonnet: present. codeWords changes offsets but is still added directly to the growing row, with no change to the
  original repeated joins.
* opus: present. The silence removal exposes the original last + part behavior for every span; no row accumulator
  replaces it.
* sol: present. The merged inline path still uses the original incremental PartsInARow and immutable PlacedWords.plus.
* neon-junie: present. The inline branch removes both silences and keeps the original PartsInARow.add join of last +
  part.
* neon-agy: present. The linear quote builder runs after placement. PartsInARow still concatenates the entire previous
  row on each add.
* sonnet-5-6: present. Every Code node now extends the prose row; the original row join still copies the preceding text
  and offsets.
* opus-5-6: absent. PartsInARow.add collects parts. joined flushes each row once through joinedWords instead of
  replacing its growing prefix.

### Case 22

Problem: A newly added selection test uses a prohibited one-character local name for the selection.

* Reported on neon-junie: `C2` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* sonnet: absent. The selecting helper uses place and constructs the selection directly.
* opus: absent. The table-driven selection tests use selected, pieces and selectionOf, not a variable named x.
* sol: absent. The selection cases use markdown, selected and range.
* neon-junie: absent. The list selection local is named codeSelection.
* neon-agy: absent. The position of x is named xStart and the selection is constructed inline.
* sonnet-5-6: absent. The test uses markdown, selected, heard and place rather than a single-letter local.
* opus-5-6: absent. selectionOf constructs the selection from the named text and its place without a one-character
  variable.

### Case 23

Problem: The word-boundary loops and related word-splitting conditions put several tests on single lines far beyond the
120-character guideline.

* Reported on neon-junie: `C3` in review-2026-12-20T005720Z-anthropic-claude-opus-5-5.md
* sonnet: absent. Both loops split the whitespace checks from the code-edge check, and the blank condition is wrapped.
* opus: absent. The loops have continuation lines and the word splitter uses separates for the added condition.
* sol: absent. The loop predicates and the standsForNothing check are wrapped.
* neon-junie: absent. Both loops call sameWordAt and the blank condition in ReadingSegments is split over several lines.
* neon-agy: present. The two PartOfTheFile loops still have the four conditions on single lines of 141 and 147
  characters.
* sonnet-5-6: absent. The edge checks and the blank expression are wrapped onto continuation lines.
* opus-5-6: absent. The loops span multiple lines and ReadingSegments uses the short inNoWord predicate.

### Case 24

Problem: The quote-placement repairs leave duplicate decisions about sentence versus long-clause cuts, a redundant
clause helper or a separately passed block already available from the code.

* Reported on neon-junie: `C4` in review-2026-12-20T005720Z-anthropic-claude-opus-5-5.md
* sonnet: absent. isCutAfter delegates to the existing cutter, and withTheCode receives no separate block argument.
* opus: absent. endsASentenceOrAClause is shared by both branches and quotedCode takes only the code.
* sol: absent. Masking adjusts the cut position within the one existing boundary decision. quotedCode receives no
  duplicate block.
* neon-junie: absent. cutsAtWhiteSpace centralizes the decision, endsAClause is gone and quotedSpan takes just code and
  before.
* neon-agy: present. The added left-mark branch repeats the sentence-or-long-clause decision still used at the ordinary
  whitespace cut.
* sonnet-5-6: absent. endsAPiece serves both openings and ordinary whitespace. quotedCode takes only code.
* opus-5-6: absent. endsASentenceOrClauseAt is shared by the two cut sites and quotedCode derives the block from code.

### Case 25

Problem: Extended comments on character offsets or word splitting were not rewrapped, leaving very long lines or an
awkward break in the middle of the paragraph.

* Reported on sonnet-5-6: `C2` in review-2026-12-21T234543Z-anthropic-claude-opus-5-5.md
* Reported on sonnet: `C2` in review-2026-12-20T011116Z-anthropic-claude-opus-5-5.md
* sonnet: absent. The updated wordsOf and offsets comments wrap continuously at about 120 characters.
* opus: absent. The two revised paragraphs wrap at the surrounding width without the reported long or prematurely broken
  lines.
* sol: absent. Both the PlacedWords and wordsOf paragraphs are rewrapped near the surrounding width.
* neon-junie: absent. The updated endOf and blank comments are split over lines of normal width.
* neon-agy: absent. The offsets paragraph and endOf explanation are reflowed and the blank comment is short.
* sonnet-5-6: absent. The offsets and ends explanation now flows across five lines rather than one extended line.
* opus-5-6: absent. The offsets paragraph is reflowed and the wordsOf addition continues onto a separate line.

### Case 26

Problem: The quotation function nests a conditional inside a branch inside the span loop, exceeding the two-level
nesting rule.

* Reported on neon-agy: `C2` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* sonnet: absent. The loop delegates to withTheCode, which returns early for blank code and computes movement
  separately.
* opus: absent. A single conditional inside the loop chooses oneSpaceFor or quotedCode without further nesting.
* sol: absent. withQuotedCode has a simple loop and leaves the blank check to quotedCode.
* neon-junie: absent. The loop delegates quoting to quotedSpan. There is no further conditional inside its nonempty
  guard.
* neon-agy: absent. The span loop has one blank/nonblank branch and no nested codeStart check inside it.
* sonnet-5-6: absent. The loop calls quotedCode, which handles the blank case with an early return.
* opus-5-6: absent. The loop only collects slices and calls quotedCode. Blank handling is separate.

### Case 27

Problem: The forward quotation builder redundantly checks the lower bound of already ordered number marks, and the
special cut before a space-leading quote lacks a rationale.

* Reported on neon-agy: `C4` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* sonnet: not-applicable. This uses slices and moves the mark rather than walking number marks or adding a pre-quote
  cut.
* opus: absent. No ordered-number lower-bound check is added, and the code-start helper documents why the quote and
  space stay together.
* sol: absent. There is no lower-bound check on ordered numbers, and comments explain masking the quote and retaining
  space with it.
* neon-junie: not-applicable. There is no number-mark cursor or scanner branch cutting before a left quote. The quote
  itself is moved.
* neon-agy: absent. appendRange advances numberIndex without checking number.start against from. The scanner comment
  explains why a cut after whitespace would be wrong.
* sonnet-5-6: absent. There is no redundant number check, and the openings helper explains that leading space belongs to
  the code.
* opus-5-6: absent. joinedWords shifts the supplied numbers directly. The scanner comment explains why the cut precedes
  the entire code.

### Case 28

Problem: New Kotlin comment blocks end with full stops, inconsistent with the surrounding comment style.

* Reported on sol: `C1` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. The added source-mapping, selection and quote-placement comments end without full stops.
* opus: absent. The new quotation and alignment explanations use periods between sentences, not at the ends of comment
  blocks.
* sol: absent. The revised partsOfTheBlock, list and quotation comments have no trailing full stops.
* neon-junie: absent. The added quotation, sentence and list comments finish without terminal full stops.
* neon-agy: absent. The new builder and scanner comments end without a full stop.
* sonnet-5-6: absent. The new code-mark and quotation comment blocks follow the existing unpunctuated endings.
* opus-5-6: absent. The period within the codeWordsOf explanation separates sentences; the block ends without a full
  stop.

### Case 29

Problem: The comment on partsOfTheBlock discusses silences without explaining which word parts the returned list
represents.

* Reported on sol: `C2` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. The comment explains which block's words are returned, including those separated by silence.
* opus: absent. The comment names the words of the block at that place and then gives a silence example.
* sol: absent. The comment explicitly says the result is the indices of word parts in the given part's block.
* neon-junie: absent. It identifies the words in the block of the words at the given place before discussing silences.
* neon-agy: absent. The comment still describes the words belonging to the block selected by the place.
* sonnet-5-6: absent. The comment retains the description of the block's words at that place.
* opus-5-6: absent. The first sentence describes the block's words before giving the numbered-list example.

### Case 30

Problem: The quotation path explicitly handles an empty code span even though the parser never supplies one and slicing
discards empty marks.

* Reported on sol: `C3` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. withTheCode handles whitespace with a one-character slice rather than adding an empty-span branch.
* opus: absent. The loop chooses blank versus nonblank code without an empty-code guard; oneSpaceFor takes a real
  character.
* sol: absent. quotedCode handles a blank span with slice(0, 1) and has no separate empty-code return.
* neon-junie: present. withQuotedCode guards quotedSpan with code.text.isNotEmpty() after slicing the marked range.
* neon-agy: absent. There is no empty-code case. The appendRange guard also serves genuinely empty prose gaps between
  marks.
* sonnet-5-6: absent. quotedCode handles whitespace-only content using the first offset and has no empty-literal guard.
* opus-5-6: absent. quotedCode assumes a nonempty marked span and uses its first character or a one-character slice.

### Case 31

Problem: The inline-code row in the Markdown pause table has its closing pipe one column short of the other rows.

* Reported on sol: `C4` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. The inline-code and adjacent rows end at column 107.
* opus: absent. The changed row has the same 107-character width as the surrounding rows.
* sol: absent. The changed row ends at column 107, matching its neighbors.
* neon-junie: absent. All widened table rows, including inline code, have 139 characters.
* neon-agy: absent. The resized table consistently ends at column 136.
* sonnet-5-6: absent. The inline-code row and adjacent rows are all 107 characters wide.
* opus-5-6: absent. The closing pipe is at column 107 like the surrounding rows.

### Case 32

Problem: The guide still promises to hand over code whole unless the code itself is too long, overlooking that preceding
prose consumes the same piece's byte allowance.

* Reported on opus: `C3` in review-2026-12-20T005819Z-anthropic-claude-opus-5-5.md
* sonnet: present. Now still says the code is handed over whole unless it is too long for one piece.
* opus: absent. The guide says the limit can fall inside code and explicitly counts earlier words in the sentence.
* sol: absent. The whole-code wording is historical under Until unit 0050. Now says the sentence is cut at the usual
  piece limits.
* neon-junie: present. The Now paragraph still says the code is handed over whole unless it is too long for one piece.
* neon-agy: present. The last sentence of Now conditions a split on the code itself being too long.
* sonnet-5-6: present. The current description retains the whole-code promise without counting the words before it.
* opus-5-6: present. The current behavior paragraph retains the whole-code claim rather than referring to the remaining
  sentence budget.

### Case 33

Problem: CodeMark.startsWithWhiteSpace has an unused production default of false, allowing a caller to silently omit the
flag needed to preserve cuts.

* Reported on opus-5-6: `C3` in review-2026-12-21T235345Z-anthropic-claude-opus-5-5.md
* sonnet: not-applicable. The quotation helper computes spaceAtTheStart without adding a flag to CodeMark.
* opus: not-applicable. The quoted flag describes an added mark and the scanner checks whitespace directly. There is no
  startsWithWhiteSpace field.
* sol: not-applicable. hasOpeningQuote represents quote presence, not leading whitespace, which is computed from the
  text.
* neon-junie: not-applicable. CodeMark has no startsWithWhiteSpace parameter. quotedSpan examines the text.
* neon-agy: not-applicable. This uses the masked character after the quote and has no whitespace flag.
* sonnet-5-6: not-applicable. CodeMark records opensAt, not a defaulted whitespace flag. The scanner examines the
  literal.
* opus-5-6: absent. startsWithWhiteSpace is a required Boolean, and the TextPiecesTest constructors now supply it
  explicitly.

### Case 34

Problem: The plan's approach or file list still describes the original cutter as unchanged or omits files touched by the
later cutting and testing repairs.

* Reported on neon-junie: `P1` in review-2026-12-20T004517Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `P1` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `P1` in review-2026-12-20T004505Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `P1` in review-2026-12-20T005605Z-google-gemini-4-neon.md
* sonnet: not-judged. Neither the plan's Files section nor its description of TextPieces is included.
* opus: not-judged. The final plan and its file inventory are outside the diff.
* sol: not-judged. The cutter and action test are visible but the plan's file list is not.
* neon-junie: not-judged. The scanner changes are visible but the plan's Approach and Tasks are excluded.
* neon-agy: not-judged. The plan's approach and file inventory are not in the supplied diff.
* sonnet-5-6: not-judged. The diff shows TextPieces and test changes, not the plan's account of them.
* opus-5-6: not-judged. The diff excludes the plan needed to compare the changed files with the stated approach.

### Case 35

Problem: The plan describes both repeated prefix concatenation and a single collected join as the quotation
implementation.

* Reported on opus-5-6: `P1` in review-2026-12-21T233333Z-openai-gpt-6.2-sol.md
* sonnet: not-judged. The diff excludes the plan and cannot show whether it gives two accounts.
* opus: not-judged. The code cannot establish consistency between paragraphs of the omitted plan.
* sol: not-judged. Only the implementation is visible, not the plan's joining description.
* neon-junie: not-judged. The code shows repeated concatenation but no plan prose is supplied.
* neon-agy: not-judged. The builder is visible but the plan's descriptions of it are not.
* sonnet-5-6: not-judged. The excluded plan is needed to check for contradictory joining descriptions.
* opus-5-6: not-judged. joinedWords is visible, but the plan paragraphs that might contradict each other are omitted.

### Case 36

Problem: The plan's opening-quote rule omits the condition that no cut already exists before the span, contradicting the
later repair task.

* Reported on sonnet: `P2` in review-2026-12-20T011116Z-anthropic-claude-opus-5-5.md
* sonnet: not-judged. The code shows both isCutAfter checks, but the plan wording cannot be inspected.
* opus: not-judged. The final plan is unavailable, so its placement rule cannot be compared to its tasks.
* sol: not-judged. The plan's opening-mark rule and repair tasks are not supplied.
* neon-junie: not-judged. The plan's description of when to move the quote is excluded.
* neon-agy: not-judged. The diff shows the cut implementation but not what the plan claims.
* sonnet-5-6: not-judged. No Approach or Tasks section is available for comparison with the opening-position rule.
* opus-5-6: not-judged. The unit documents needed to compare the approach and tasks are omitted.

### Case 37

Problem: A single commit mixes the behavioral punctuation fix with unrelated refactorings, contrary to the rule
separating the two.

* Reported on neon-junie: `C5` in review-2026-12-20T010337Z-anthropic-claude-opus-5-5.md
* sonnet: not-judged. The supplied diff does not distinguish behavior commits from refactoring commits.
* opus: not-judged. The combined diff cannot show which changes were committed together.
* sol: not-judged. There is no commit-level breakdown of the production changes.
* neon-junie: not-judged. The cumulative diff shows the changes but not their commit boundaries or recorded exceptions.
* neon-agy: not-judged. Commit grouping cannot be inferred from the final tree diff.
* sonnet-5-6: not-judged. The aggregate diff contains no per-commit history.
* opus-5-6: not-judged. Only the cumulative changes, not the contents of individual commits, are supplied.

## Variant sonnet

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet
* Last commit: 097a87422a66cdbec3f91e485ffe591a934f06cf
* Letter: E
* Total: 7.6
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2962 | 7.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 8 | 5.6 |
| open-findings | 6 | 4.3 |
| checks | true | 10 |
| tokens | 19027900 | 10 |
| cost | 7.4852 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The engine and playback assertions,
source-offset fixes, guide and samples cover much of the spec. But withTheCode deliberately moves the leading space of
` Then` outside the quotes at a sentence cut, and endedAsASentence drops trailing whitespace-only code when adding a
list full stop.

The code is easy to read and to change, and its tests are to the point: The tests usefully cover multiline code, literal
backticks and selections. Predicting a cut by appending a dummy follower and splitting the prefix twice, then separately
adjusting sentence starts and selected whitespace, spreads the same boundary problem across several files.

The change follows the conventions of the code around it, in its code and in its tests: The change follows the existing
placed-text operations, private helper style and descriptive test naming, and uses the established playback stand-ins. A
few new nested calls, notably the silence fixture in HeardWordEstimateTest, are more densely formatted than the
surrounding tests.


## Variant opus

* Branch: feature-0050-read-inline-code-within-its-sentence--opus
* Last commit: 1a4eeb9a05159aeccfb2a2d2004572c77dc9305c
* Letter: G
* Total: 7.8
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2511 | 9.1 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 8.3 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 19964043 | 9.5 |
| cost | 10.000587 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The preview test checks the call,
highlights and unchanged source and page, and the guide and samples are complete. But WordAlignment changes even
ordinary prose symbols such as a heart to the aligner's emoji placeholder, beyond the requested inline-code behavior,
and the list-ending filter discards trailing blank code before adding a full stop.

The code is easy to read and to change, and its tests are to the point: The quoting helpers are short, and the selection
and preview cases make the expected behavior concrete. Inferring an added list full stop from a decrease in source
offsets makes selection depend on a subtle ordering assumption, and withQuotedCode rebuilds even parts without code.

The change follows the conventions of the code around it, in its code and in its tests: The diff follows the existing
CodeMark copy and slice patterns, uses the suite's named byte limit and extends the existing real-aligner and preview
fixtures. The compressed closing calls in the Code branch depart slightly from the surrounding multiline style.


## Variant sol

* Branch: feature-0050-read-inline-code-within-its-sentence--sol
* Last commit: c731e99323b5d09bfe37802eceb72c325afd65e0
* Letter: D
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2291 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 22286579 | 8.5 |
| cost | 6.216614 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff preserves leading code spaces
across cuts, tests the byte limit and selection boundaries, and supplies the guide and all ten samples. However,
hasLeadingCodeSpace excludes blank code, so a long clause ending in a colon followed by space and ` `. can still leave
the full stop alone in the next piece without hitting the byte limit.

The code is easy to read and to change, and its tests are to the point: CutText keeps the information needed for a cut
together, and the small quoting helpers reuse existing placement operations. The action test checks the actual engine
input, though the selection test makes readers pair two separate lists of inputs and expected results by position.

The change follows the conventions of the code around it, in its code and in its tests: The change extends CodeMark's
existing validation, shifting and clipping in place and keeps helpers narrowly scoped. It uses the surrounding multiline
Kotlin style, descriptive JUnit names, placement helpers and the existing button and engine stand-ins.


## Variant neon-junie

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie
* Last commit: 64af8d002aa010d76d359ec1c62314814a93f2b2
* Letter: A
* Total: 7.8
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3653 | 6.3 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 4.5 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 21343555 | 8.9 |
| cost | 10.659048 | 5.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the ten samples,
speech-only marks, both highlight surfaces and punctuation after blank code. But quotedSpan moves leading code
whitespace outside the quotes at a cut: the test for ` Then` expects “Then” rather than the unchanged “ Then” required
by R2.

The code is easy to read and to change, and its tests are to the point: The shared sameWordAt predicate and tests of
actual engine calls, weights and preview ranges are clear. Quoting now needs to rescan the preceding text to predict
cuts, and the scanner checks every code mark at each whitespace run, adding complexity and repeated work.

The change follows the conventions of the code around it, in its code and in its tests: The change uses PlacedWords
slicing and joining, named constants, descriptive test names and the existing readAndCheckAtEachSlice fixture. Some new
comments, such as the one above sameWordAt, repeat the function name rather than explaining the boundary rule.


## Variant neon-agy

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy
* Last commit: 7d74d99ae2a6ab6eb1ea6159a45d7974aecc3da9
* Letter: C
* Total: 6.9
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3011 | 7.6 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 9 | 3 |
| checks | true | 10 |
| tokens | 28506162 | 6.7 |
| cost | 10.059953 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The normal speech path, word weights,
samples and guide are covered, but endedAsASentence trims blank code from a list item such as - one`   ` before it can
become one space. The caret test also expects “Then” where the full-reading test preserves “ Then” for the same code.

The code is easy to read and to change, and its tests are to the point: The forward pass avoids repeated concatenation,
but withQuotedCode manually synchronizes text, offsets, ends, number marks and code marks. TextPieces infers an inserted
mark from a curly quote followed by a nonbreaking space whenever any code exists, and the tests do not exercise an
engine call or the preview.

The change follows the conventions of the code around it, in its code and in its tests: The tests retain the suite's
descriptive names and assertions, but the new parallel arrays duplicate placement work otherwise handled by
PlacedWords.slice and plus. The selection loops and several test expressions are also noticeably longer than the
surrounding code.


## Variant sonnet-5-6

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6
* Last commit: 090fcad58fbb908f09d2df05673b0da557e71c35
* Letter: B
* Total: 8.2
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2541 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 19829877 | 9.6 |
| cost | 7.253847 | 8.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The engine, selection, editor highlight,
documentation and listening-sample changes cover the main requirements. The openings filter excludes blank spans, so
after a long clause ending in a colon followed by space and ` `., the whitespace scan can consume the code and leave the
full stop as its own call, contrary to R3.

The code is easy to read and to change, and its tests are to the point: Tracking opensAt explicitly distinguishes an
inserted quote from a literal one, and the caret tests exercise that distinction. Rebuilding the accumulated PlacedWords
for each span and even slicing and joining text with no code adds avoidable copying, and the editor test depends on
exactly six playback slices.

The change follows the conventions of the code around it, in its code and in its tests: The helpers and tests follow the
existing naming and assertion patterns, but the diff turns several multiline assertions in PartOfTheFileTest and
ReadingSegmentsTest into very long single lines. The Code branch similarly compresses nested calls that were laid out
over several lines.


## Variant opus-5-6

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6
* Last commit: c99ef96be47cf4d4c5789e349cded4fc493c7ce1
* Letter: F
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3052 | 7.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 8.3 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 23057088 | 8.3 |
| cost | 10.750112 | 5.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers speech, selections, both
highlight surfaces including literal backticks, and the required documentation and samples. A remaining R3 edge case is
a long clause ending in a colon followed by space and ` `.: the scanner can cut before the blank code, leaving only a
space and full stop for the next call.

The code is easy to read and to change, and its tests are to the point: The one-pass join avoids repeatedly copying
large paragraphs, and tests check source spans, preview text and engine input together. The source-index calculation is
dense, and a three-second timeout on 40,000 repetitions depends on machine speed rather than directly testing how work
scales.

The change follows the conventions of the code around it, in its code and in its tests: The code retains the placed-part
model and operator, and the new tests match the distinct naming and fixture styles of PreviewPlacesTest and
ReadAlongPreviewTest. The tightly nested return in codeWordsOf is less consistent with the multiline constructors
elsewhere in the diff.

