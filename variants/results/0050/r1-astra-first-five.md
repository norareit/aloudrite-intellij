# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sol

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.5 | sol |
| 2 | 8.8 | neon-junie |
| 3 | 8.6 | sonnet, opus |
| 5 | 7.7 | neon-agy |

## Without each criterion

* Without `time`: sol
* Without `review-rounds`: sol
* Without `open-findings`: sol
* Without `checks`: sol
* Without `tokens`: sol
* Without `cost`: sol
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol
* Without `The code is easy to read and to change, and its tests are to the point`: sol
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-in-turn.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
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
| 1 | yes | sonnet, neon-junie, neon-agy | - |
| 2 | yes | sonnet, sol, neon-agy, opus | sonnet, neon-junie |
| 3 | yes | neon-junie, sol, neon-agy, opus | sonnet, opus, neon-agy |
| 4 | yes | sonnet | opus, sol, neon-junie, neon-agy |
| 5 | yes | sonnet, neon-junie, sol, opus | neon-agy |
| 6 | yes | sonnet, neon-junie | - |
| 7 | yes | sonnet, opus | - |
| 8 | no | sonnet, neon-junie, neon-agy | - |
| 9 | yes | sonnet | neon-junie, neon-agy |
| 10 | yes | sonnet | opus, sol, neon-junie, neon-agy |
| 11 | no | sonnet | - |
| 12 | no | sonnet | - |
| 13 | yes | neon-junie | - |
| 14 | yes | neon-junie, neon-agy | - |
| 15 | yes | neon-junie | sonnet, opus, sol, neon-agy |
| 16 | no | neon-junie | neon-agy |
| 17 | no | neon-junie | neon-agy |
| 18 | yes | neon-junie | - |
| 19 | yes | neon-junie | - |
| 20 | no | neon-junie | - |
| 21 | yes | neon-junie | sonnet, opus, sol, neon-agy |
| 22 | yes | sol | - |
| 23 | no | sol | - |
| 24 | no | sol | neon-junie |
| 25 | no | sol | - |
| 26 | no | neon-agy | sonnet, opus, sol, neon-junie |
| 27 | no | neon-agy, opus | sonnet, sol, neon-junie, neon-agy |
| 28 | yes | neon-agy | - |
| 29 | no | neon-agy | sonnet, opus, sol, neon-junie, neon-agy |
| 30 | no | neon-agy | - |
| 31 | no | neon-agy | - |
| 32 | yes | opus | - |
| 33 | no | opus | sonnet, neon-junie, neon-agy |

### Case 1

Problem: An opening quotation mark hides the only whitespace after a long clause, suppressing the ordinary clause cut.

* Reported on sonnet: `S1` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S2` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S2` in review-2026-12-20T003636Z-openai-gpt-6.2-sol.md
* sonnet: absent. isCutAfter probes the prefix with the leading space and moves the mark when needed. The long-comma
  test expects two pieces.
* opus: absent. The scanner checks endsASentenceOrAClause at the recorded start of the quoted span, before the mark can
  obscure the space.
* sol: absent. maskedForCuts makes the opening mark visible as whitespace and the cutter splits at the recorded code
  start.
* neon-junie: absent. endsWhereAPieceCuts checks the current clause length before quoting. The long-colon test expects a
  cut.
* neon-agy: absent. The scanner explicitly tests endsALongEnoughClause before a left mark followed by masked code
  whitespace.

### Case 2

Problem: When nonblank code supplies the only space for a sentence or long-clause cut, quote placement fails to keep
both the cut and the literal leading space inside the quotes.

* Reported on sonnet: `S2` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on sol: `S2` in review-2026-12-20T005023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S4` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S5` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* Reported on opus: `S1` in review-2026-12-20T003333Z-openai-gpt-6.2-sol.md
* sonnet: present. withTheCode appends the leading space before the left mark when it enables a cut. Both sentence and
  long-clause tests put it in the preceding piece. The separately reported trailing space in nonblank list code is
  retained.
* opus: absent. The code remains intact between addedMark calls, and startsOfCodeThatStartsWithWhiteSpace locates the
  cut before the opening mark for both boundaries.
* sol: absent. quotedCode wraps the entire literal. leadingCodeStarts moves the cut back to the opening mark, including
  for a long clause.
* neon-junie: present. quotedSpan prefixes the quoted body with code.slice(0, leadingWhiteSpace). Tests expect the first
  piece to take that space after both a full stop and a colon.
* neon-agy: absent. appendRange copies the entire code between marks. The scanner cuts before the mark at either
  qualifying boundary, as both segment tests assert.

### Case 3

Problem: Adding the full stop of a list item trims marked trailing whitespace, including a final whitespace-only span
that should contribute one space.

* Reported on neon-junie: `S1` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* Reported on sol: `S1` in review-2026-12-20T005023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S1` in review-2026-12-20T003636Z-openai-gpt-6.2-sol.md
* Reported on opus: `S2` in review-2026-12-20T003333Z-openai-gpt-6.2-sol.md
* sonnet: present. endOfTheCode protects only marks with nonblank text. It preserves the space in `x ` but trims the
  whole mark in - one` ` before quoting.
* opus: present. The filter it.start < text.length uses the trimmed length, excluding a final whitespace-only mark.
  Nonblank code keeps its trailing spaces, but - one` ` loses its space.
* sol: absent. The slice extends through the last code mark regardless of content. Tests check both Run “x ”. and one
  followed by a space and a full stop.
* neon-junie: absent. The trim loop stops at any marked character. Tests retain both the space in `echo ` and one space
  for an entirely blank span.
* neon-agy: present. isInNonBlankCode protects spaces in nonblank literals only. The loop still trims all of a final
  blank span when adding a stop.

### Case 4

Problem: A literal backtick at the start of code can map to an opening delimiter, extending the strong highlight onto
the delimiter.

* Reported on sonnet: `S3` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* sonnet: absent. codeWords counts and skips the opening backticks before matching offsets. The double-backtick test
  checks the literal backtick pair.
* opus: present. The Code branch retains the generic literal mapping over the whole node. The quoted flag does not
  change the source offset search.
* sol: present. CodeMark gains quote metadata but the literal still uses wordsOf from the node start without skipping
  the delimiter.
* neon-junie: present. The Code branch still calls wordsOf on the entire node, so the first literal backtick can match
  the first delimiter.
* neon-agy: present. The forward quoting pass copies offsets from wordsOf(inline.literal, inline), which still searches
  from the opening backticks.

### Case 5

Problem: No end-to-end reading test verifies that prose and inline code reach the engine in one quoted call.

* Reported on sonnet: `C1` in review-2026-12-20T003401Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `C1` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* Reported on sol: `C5` in review-2026-12-20T005023Z-openai-gpt-6.2-sol.md
* Reported on opus: `C1` in review-2026-12-20T003333Z-openai-gpt-6.2-sol.md
* sonnet: absent. ReadingAloudWithoutThePlatformTest drives reading.read and asserts the single quoted sentence in both
  textsMade and heard().
* opus: absent. ReadAlongPreviewTest runs a reading, checks the single quoted call and both highlight layers, and
  verifies unchanged document and page text.
* sol: absent. ReadFromTheCaretTest presses the action and checks that textsMade contains just the quoted sentence with
  its comma.
* neon-junie: absent. A core reading test asserts textsMade, and ReadAlongPreviewTest checks the engine call and both
  views during playback.
* neon-agy: present. The tests check placed parts, pieces, words and estimates, but none starts a reading and asserts
  calls recorded by an engine stand-in.

### Case 6

Problem: A short clause moves leading code whitespace outside the quotation marks even though no cut occurs.

* Reported on sonnet: `S4` in review-2026-12-20T004505Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S3` in review-2026-12-20T004517Z-openai-gpt-6.2-sol.md
* sonnet: absent. movesTheMark requires an actual cut. The short Then, example keeps the space inside.
* opus: absent. quotedCode wraps the whole span and the separate cut check does not move literal characters.
* sol: absent. quotedCode wraps the entire nonblank span regardless of clause length.
* neon-junie: absent. endsWhereAPieceCuts measures from the current piece start. Both short Choose: tests retain the
  space inside.
* neon-agy: absent. The short-clause test expects one piece with the leading space after the opening mark.

### Case 7

Problem: Selecting just the code word at a list item's end pulls unselected trailing code spaces into the selection
through the synthetic full stop.

* Reported on sonnet: `S5` in review-2026-12-20T004505Z-openai-gpt-6.2-sol.md
* Reported on opus: `S3` in review-2026-12-20T004002Z-openai-gpt-6.2-sol.md
* sonnet: absent. withoutCodeSpaceAfter removes marked spaces beyond selection.end while retaining the stop. The x-only
  test expects “x”.
* opus: absent. charactersTouched excludes the backward-mapped stop when its preceding space is untouched. Tests cover
  zero, one and two selected spaces.
* sol: absent. The stop maps to the last retained character of the mark, not back to x across trailing spaces.
* neon-junie: absent. The stop takes words.offsets[end - 1] after preserving marked spaces, so selecting x alone does
  not touch the stop past those spaces.
* neon-agy: absent. The trim loop stops at the last space of nonblank code and assigns that offset to the stop. A
  selection of x does not reach it.

### Case 8

Problem: The plan's approach or file list still describes the initial implementation, notably omitting the changes to
TextPieces.kt made during repairs.

* Reported on sonnet: `P1` in review-2026-12-20T004505Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `P1` in review-2026-12-20T005605Z-google-gemini-4-neon.md
* Reported on neon-junie: `P1` in review-2026-12-20T004517Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `P1` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* sonnet: not-judged. The diff shows cutter and reading test changes but excludes the plan's file list and approach.
* opus: not-judged. Neither the plan's approach nor its file list is supplied.
* sol: not-judged. The diff does not include plan.md to compare with the cutter changes.
* neon-junie: not-judged. The approach and repair tasks in plan.md are outside the diff.
* neon-agy: not-judged. The final plan is unavailable to compare with the forward pass and TextPieces.kt changes.

### Case 9

Problem: Where prose whitespace already separates a sentence or long clause from code, the code's own leading space is
still lost from the quotes in a whole or caret-started reading.

* Reported on sonnet: `S6` in review-2026-12-20T005605Z-google-gemini-4-neon.md
* sonnet: absent. movesTheMark excludes an existing cut and startsInTheSpaceOf restores the code start for a caret.
  Tests cover both paths.
* opus: absent. Nonblank code is masked entirely with placeholders. The prose whitespace run stops before the code on
  the caret path as well as after quoting.
* sol: absent. leadingCodeStarts records the unquoted start as well as the quoted one. A cut in a combined whitespace
  run stops at that start.
* neon-junie: present. endsWhereAPieceCuts protects a whole reading when prose ends in space, but the unquoted caret
  scan still consumes the combined whitespace run. Sentences.kt does not restore the code start.
* neon-agy: present. The special cut needs an added left mark. Before quoting, the caret scan still consumes prose and
  leading code space together, with no sentence-start adjustment.

### Case 10

Problem: A normalized line break in multiline code matches a later literal space, shifting strong highlights to other
words or the closing backtick.

* Reported on sonnet: `S7` in review-2026-12-20T005605Z-google-gemini-4-neon.md
* sonnet: absent. isReadFrom matches a code space to CR or LF. The multiline test checks source words across line breaks
  and a blockquote continuation.
* opus: present. The code literal still goes through wordsOf without matching a normalized space to a source newline.
* sol: present. The added opening-quote flag changes cutting, not wordsOf's source matching of normalized code spaces.
* neon-junie: present. Code still uses the generic exact-character offset search, so the normalized space can skip over
  run to the next source space.
* neon-agy: present. appendRange copies the generic literal offsets unchanged. The source matcher has no code-specific
  line-ending rule.

### Case 11

Problem: The plan's opening-mark rule omits the exception for a cut that already falls before the code.

* Reported on sonnet: `P2` in review-2026-12-20T011116Z-anthropic-claude-opus-5-5.md
* sonnet: not-judged. The implementation shows the exception, but plan.md is excluded.
* opus: not-judged. No plan text accompanies the implementation diff.
* sol: not-judged. The final approach text is not in the supplied material.
* neon-junie: not-judged. The diff cannot show which qualification the plan gives for moving the mark.
* neon-agy: not-judged. The spec and code do not show what the plan says about mark placement.

### Case 12

Problem: Extended comments on word splitting and source offsets were not rewrapped, leaving an overlong line or a stray
mid-line break.

* Reported on sonnet: `C2` in review-2026-12-20T011116Z-anthropic-claude-opus-5-5.md
* sonnet: absent. The wordsOf and PlacedWords comments are both reflowed across lines of surrounding width.
* opus: absent. The word-run and offsets paragraphs use wrapped lines, without the reported long line or break after
  heading, code.
* sol: absent. Both the new word-run description and the offsets paragraph are reflowed.
* neon-junie: absent. The blank-character and endOf explanations are wrapped over multiple lines.
* neon-agy: absent. The offset explanation is wrapped and the short blank-character comment fits on one line.

### Case 13

Problem: A new selection test uses a one-character variable name.

* Reported on neon-junie: `C2` in review-2026-12-20T003816Z-openai-gpt-6.2-sol.md
* sonnet: absent. The test passes selected text to selecting and uses named tuple elements, not a local named x.
* opus: absent. The test uses selectionOf with markdown and selected. The single character is fixture text only.
* sol: absent. The test constructs the selection from a local named range.
* neon-junie: absent. The list-item selection local is named codeSelection.
* neon-agy: absent. The test uses xStart for the offset and constructs the selection inline.

### Case 14

Problem: Whitespace-only code after an already complete list sentence hides its ending and causes a second, standalone
full stop.

* Reported on neon-junie: `S4` in review-2026-12-20T004517Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S3` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* sonnet: absent. endedAsASentence checks the trimmed text before deciding how much code to preserve.
* opus: absent. The check on words.text.trimEnd() sees the original stop and returns the existing parts.
* sol: absent. The existing sentence end is detected on trimmed text before extending the retained range to the code
  end.
* neon-junie: absent. The sentence-end check uses trimEnd() before the mark-aware trim loop. The Done. test expects no
  extra stop.
* neon-agy: absent. The trimEnd() check returns before appending punctuation. The two-item regression test expects just
  Done. and Next. with no extra call.

### Case 15

Problem: After a sentence end or long clause the cutter separates punctuation such as a comma or full stop from directly
preceding whitespace-only code.

* Reported on neon-junie: `S5` in review-2026-12-20T005720Z-anthropic-claude-opus-5-5.md
* sonnet: present. Blank code becomes one marked space. The ordinary whitespace scan still cuts after it in Is it a
  space? ` `. Or not.
* opus: present. Blank spans remain CODE_WHITE_SPACE and are excluded from startsOfCode. The whitespace branch still
  cuts without checking following punctuation.
* sol: present. hasLeadingCodeSpace excludes wholly blank spans, so the cut still falls at the end of the whitespace run
  before a following stop.
* neon-junie: absent. scanPieces suppresses a sentence or clause cut when marked whitespace ends immediately before
  following punctuation. Tests cover list, comma and full-stop cases.
* neon-agy: present. The exceptional cut handles quoted code only. A blank span has no mark around it and the ordinary
  run still cuts before following punctuation.

### Case 16

Problem: The word-boundary loops and word-splitting condition run far past the file's normal line width.

* Reported on neon-junie: `C3` in review-2026-12-20T005720Z-anthropic-claude-opus-5-5.md
* sonnet: absent. Both word-boundary loops and the blank predicate are split across lines.
* opus: absent. The loops are wrapped, and separates names the added condition in wordsOf.
* sol: absent. The loop conditions and standsForNothing check are each wrapped.
* neon-junie: absent. sameWordAt shortens both loops and the blank predicate is wrapped.
* neon-agy: present. wordStart and wordEnd each put the bound, code edge and two whitespace tests on a single line of
  over 140 characters.

### Case 17

Problem: Clause-cut repairs leave duplicated sentence-or-long-clause decisions, a redundant clause helper or a redundant
block argument to quoting.

* Reported on neon-junie: `C4` in review-2026-12-20T005720Z-anthropic-claude-opus-5-5.md
* sonnet: absent. isCutAfter delegates to the existing cutter and addedBeside takes the block from code.
* opus: absent. endsASentenceOrAClause is shared by the two branches. quotedCode does not take a separate copy of
  code.block.
* sol: absent. One cut condition serves both forms of text, and quoteAt obtains the block from its code argument.
* neon-junie: absent. Both paths call cutsAtWhiteSpace, there is no separate endsAClause extraction, and quotedSpan
  takes just code and before.
* neon-agy: present. The new left-mark branch repeats endsASentence or cutsAtClauses and endsALongEnoughClause from the
  ordinary whitespace branch. Both must track changes to the cut rule.

### Case 18

Problem: A no-break space in prose is mistaken for marked code whitespace, suppressing the normal sentence or clause cut
before punctuation.

* Reported on neon-junie: `S6` in review-2026-12-20T010337Z-anthropic-claude-opus-5-5.md
* sonnet: absent. The added cut probe does not exempt prose whitespace before punctuation from ordinary cuts.
* opus: absent. The new start set comes from code marks, and ordinary whitespace cuts are not skipped based on a
  no-break character.
* sol: absent. Only positions recorded from actual marks can move the cut. A prose no-break space alone is not such a
  position.
* neon-junie: absent. punctuationAfterCode requires membership in a CodeMark. Tests cover both literal and entity
  no-break spaces in prose.
* neon-agy: absent. The left-quote branch does not suppress ordinary cuts after prose no-break spaces before a dash or
  quote.

### Case 19

Problem: A single commit mixes the punctuation-cut behavior change with unrelated refactorings.

* Reported on neon-junie: `C5` in review-2026-12-20T010337Z-anthropic-claude-opus-5-5.md
* sonnet: not-judged. The cumulative diff does not identify individual commit contents.
* opus: not-judged. The aggregate changes do not establish commit separation.
* sol: not-judged. A tree diff cannot establish which changes shared a commit.
* neon-junie: not-judged. Both kinds of edits are visible, but their commit boundaries and any recorded exception are
  not.
* neon-agy: not-judged. The material supplies no per-commit diffs or record of exceptions.

### Case 20

Problem: The exception for punctuation after code whitespace is unexplained, duplicates punctuation categories and
treats an opening straight quote as following punctuation.

* Reported on neon-junie: `C6` in review-2026-12-20T010337Z-anthropic-claude-opus-5-5.md
* sonnet: not-applicable. The cutter has no punctuation-after-code exception or classifier.
* opus: not-applicable. The cutter records nonblank code starts but has no following-punctuation predicate.
* sol: not-applicable. The leading-code-start adjustment does not classify punctuation after blank code.
* neon-junie: absent. The cutter documents the exception, reuses isPunctuation and looks beyond straight quotes. A test
  keeps the opening quote of Yes with the new sentence.
* neon-agy: not-applicable. There is no rule suppressing cuts based on punctuation following blank code.

### Case 21

Problem: A closing straight single or double quote immediately after whitespace-only code can start a separate
punctuation-only piece.

* Reported on neon-junie: `S7` in review-2026-12-20T012053Z-google-gemini-4-neon.md
* sonnet: present. After a question mark the ordinary whitespace cut consumes the blank code and leaves the closing
  quote for the next piece.
* opus: present. The ordinary whitespace branch still cuts after blank code following a question mark, regardless of the
  closing quote ahead.
* sol: present. Blank spans are not leadingCodeStarts, so the scanner still cuts after their space and before a closing
  quote.
* neon-junie: absent. isFollowingPunctuation looks through straight quotes and recognizes end of text, whitespace and
  closing punctuation. Tests cover both quote characters.
* neon-agy: present. The special case for an added left mark cannot protect an unquoted blank span followed by a closing
  straight quote.

### Case 22

Problem: New Kotlin comments end with full stops contrary to the style of the surrounding comments.

* Reported on sol: `C1` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. The new and changed comment blocks end without full stops.
* opus: absent. No new comment block ends with a full stop. The period on the renamed constant line in RealAlignerTest
  is internal to an existing two-line comment.
* sol: absent. The comments in Sentences, SpokenMarkdown and QuotedCode now end without full stops.
* neon-junie: absent. The new quoting and cutting comments and revised block comments omit terminal full stops.
* neon-agy: absent. The added comments on the forward pass, cuts and offsets use the surrounding terminal style.

### Case 23

Problem: The comment on partsOfTheBlock discusses silences without explaining what the function returns.

* Reported on sol: `C2` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. The comment still describes the words of the block at the given place.
* opus: absent. The description of the block's words remains before the example about silence.
* sol: absent. The comment explicitly identifies the indices of word parts in the given block.
* neon-junie: absent. The comment retains the description of the block's words before mentioning intervening silence.
* neon-agy: absent. The comment identifies the words of the block at the requested place.

### Case 24

Problem: The quoting path guards against an empty code span even though parsing and clipping do not produce one.

* Reported on sol: `C3` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. withTheCode handles whitespace-only text without a separate empty-span guard. words.code.isEmpty()
  checks the list of marks.
* opus: absent. The quoting loop chooses oneSpaceFor or quotedCode without a separate empty-span branch.
* sol: absent. quotedCode goes directly to blank normalization or quoting, without the old empty-text return.
* neon-junie: present. Inside the mark loop, withQuotedCode calls quotedSpan only if code.text.isNotEmpty(), guarding
  the unreachable empty slice.
* neon-agy: absent. The mark loop has no empty-span guard. appendRange's empty-range check also serves real gaps of
  length zero between spans.

### Case 25

Problem: The updated inline-code row in the guide's pause table ends one column before the other rows.

* Reported on sol: `C4` in review-2026-12-20T003555Z-claude-opus-5-5.md
* sonnet: absent. The inline-code row and neighboring rows are all 107 characters wide.
* opus: absent. The inline-code and adjacent rows all end at column 107.
* sol: absent. The changed row matches the 107-character neighboring rows.
* neon-junie: absent. All rows of the widened table end at column 139.
* neon-agy: absent. The widened table consistently ends at column 136.

### Case 26

Problem: Quoting repeatedly copies or rescans the growing paragraph for each code span, making preparation quadratic on
code-heavy input.

* Reported on neon-agy: `C1` in review-2026-12-20T003636Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `C1` in review-2026-12-20T004534Z-openai-gpt-6.2-sol.md
* sonnet: present. Each iteration concatenates the accumulated PlacedWords with new slices. isCutAfter also rescans
  prefixes for code beginning with whitespace.
* opus: present. Each span adds slices to the growing quoted value using PlacedWords.plus, copying the text and offsets
  repeatedly.
* sol: present. The loop repeatedly adds slices to immutable quoted, and each slice maps over code marks.
* neon-junie: present. result += repeatedly copies the accumulated text and offsets. endsWhereAPieceCuts also masks and
  scans the prefix for qualifying spans.
* neon-agy: absent. withQuotedCode appends ranges and marks to preallocated buffers in a forward pass, without scanning
  the accumulated text for cuts.

### Case 27

Problem: A standalone symbol in code is passed literally to the aligner, so a missing interval costs the whole joined
sentence its word alignment.

* Reported on neon-agy: `S6` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* Reported on opus: `S4` in review-2026-12-20T005819Z-anthropic-claude-opus-5-5.md
* sonnet: present. The max_threads sample is one piece with a separate equals sign. The shared original partsOf mapping
  for basic-plane symbols is unchanged.
* opus: absent. partsOf maps parts without letters or digits to WORD_FOR_A_SYMBOL. Unit tests cover operators and
  RealAlignerTest includes both reported sentences.
* sol: present. The joined sample retains the standalone symbol and no WordAlignment change replaces it with an
  alignable token.
* neon-junie: present. The code and prose share a piece, and only added marks are skipped. The original aligner mapping
  still passes a standalone equals sign literally.
* neon-agy: present. The word splitter retains standalone symbols in the joined piece and the original
  supplementary-character-only substitution remains.

### Case 28

Problem: The withQuotedCode function nests a conditional inside another conditional inside its span loop, exceeding two
levels.

* Reported on neon-agy: `C2` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* sonnet: absent. The loop delegates span handling to withTheCode and contains no nested conditional.
* opus: absent. The loop contains one conditional expression choosing between oneSpaceFor and quotedCode.
* sol: absent. The loop delegates the blank-code decision to quotedCode.
* neon-junie: absent. The loop's two checks are siblings. quotedSpan handles the remaining decisions separately.
* neon-agy: absent. The loop has only the blank/nonblank branch. The nonblank path appends the entire marked range
  without a third-level check.

### Case 29

Problem: Before quoting, joining consecutive Markdown parts repeatedly copies the growing paragraph for every inline
span now that silences no longer break the row.

* Reported on neon-agy: `C3` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* sonnet: present. addInline feeds codeWords directly into the same row as prose. The existing row join and copying
  PlacedWords.plus remain; the single-part test confirms joining before quotes.
* opus: present. The Code branch now adds only marked words to the row. The original joining path and text and offset
  concatenation remain before withQuotedCode.
* sol: present. The placed-parts test shows one unquoted paragraph. The change removes the separators without replacing
  the row's repeated immutable concatenations.
* neon-junie: present. Removing both silence entries keeps each code span in the growing row. The join is unchanged and
  plus concatenates text and offset lists.
* neon-agy: present. The buffer optimization is in withQuotedCode, after placement. addInline still sends adjacent parts
  through the unchanged row join using copying plus.

### Case 30

Problem: The forward quoting pass checks an invariant that always holds for ordered number marks, and the special cut
before an opening quote lacks its rationale.

* Reported on neon-agy: `C4` in review-2026-12-20T005521Z-anthropic-claude-opus-5-5.md
* sonnet: not-applicable. There is no forward number-mark accumulator or special scanner branch before a left quote.
  Placement uses a prefix probe.
* opus: absent. There is no redundant number check, and the start-set comment explains why code whitespace requires a
  cut before the mark.
* sol: absent. There is no manual number check, and comments explain masking the quote and keeping leading whitespace
  with the next piece.
* neon-junie: not-applicable. The implementation slices placed words and moves marks using a cut predicate rather than
  manually shifting number marks and cutting at the quote.
* neon-agy: absent. appendRange copies each eligible number without checking number.start against from. The scanner
  explains why a cut after whitespace would be wrong.

### Case 31

Problem: A caret reading can mistake a literal curly quote followed by a space at the start of code for an added mark
and start halfway through the sentence.

* Reported on neon-agy: `C5` in review-2026-12-20T010417Z-anthropic-claude-opus-5-5.md
* sonnet: absent. No scanner branch recognizes a raw left mark. The caret adjustment requires an all-whitespace prefix,
  not a literal quote.
* opus: absent. The start set requires whitespace at the actual mark start and uses quoted metadata. A literal curly
  quote does not qualify.
* sol: absent. The special start requires actual leading whitespace and uses hasOpeningQuote metadata rather than the
  literal quote character.
* neon-junie: absent. scanPieces uses masked text for the whitespace boundary and does not infer a code start from a raw
  curly quote.
* neon-agy: absent. The scanner compares scanned[index], where the literal quote is masked. PartOfTheFileTest checks
  that the caret reading starts with Done.

### Case 32

Problem: A selection starting inside an address and crossing a soft line break loses the selected text after the break
because the touched characters are assumed contiguous.

* Reported on opus: `C2` in review-2026-12-20T004858Z-google-gemini-4-neon.md
* sonnet: absent. The original all-indices selection remains, and withoutCodeSpaceAfter removes only out-of-selection
  whitespace in code, not prose following an address.
* opus: absent. charactersTouched again filters all indices, excluding a backward-mapped stop only under a specific
  condition. Tests cover both bare and bracketed addresses across a break.
* sol: absent. The change adds code-edge checks to word expansion, not a contiguous-prefix restriction to
  charactersTouched.
* neon-junie: absent. Only the word-edge loops change in PartOfTheFile. The original first-to-last touched range still
  spans a gap.
* neon-agy: absent. The original selection filter remains. The new word-boundary checks do not stop the search for later
  touched characters.

### Case 33

Problem: The guide incorrectly promises that code stays whole unless the code itself exceeds the piece limit,
overlooking bytes used by preceding prose.

* Reported on opus: `C3` in review-2026-12-20T005819Z-anthropic-claude-opus-5-5.md
* sonnet: present. The current Inline code paragraph still says code is handed over whole unless it is too long for one
  piece.
* opus: absent. The guide says the limit can fall inside code and explicitly counts the words before it in the sentence.
* sol: absent. The whole-code wording is historical under Until unit 0050. The current text says the sentence is cut at
  the usual piece limits.
* neon-junie: present. The Now paragraph retains the whole-code promise despite the shared piece budget.
* neon-agy: present. The Now paragraph still conditions splitting on the code itself being too long for one piece.

## Variant sonnet

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet
* Last commit: 097a87422a66cdbec3f91e485ffe591a934f06cf
* Letter: A
* Total: 8.6
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2962 | 7.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 8 | 5.6 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 19027900 | 10 |
| cost | 7.4852 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff removes the silences, excludes
added marks from word weights, handles partial selections and supplies the guide and ten samples. At a sentence or
long-clause cut, withTheCode moves leading code space outside the quotes, and endedAsASentence drops a final
whitespace-only span from a list item such as - one`   ` instead of retaining one space before the added stop.

The code is easy to read and to change, and its tests are to the point: The engine-call test and the checks for
multiline offsets, literal backticks, selections and weights are useful and specific. Quoting is harder to change
because it probes the piece cutter twice with a dummy follower, then separately adjusts sentence starts and repairs
whitespace after selection.

The change follows the conventions of the code around it, in its code and in its tests: The change uses PlacedWords
slicing and addition, named constants, descriptive test names and the existing stand-ins and segment helpers. The new
code-edge rule is repeated in both word-boundary loops, and the offset test hard-codes slice positions rather than using
the code mark.


## Variant opus

* Branch: feature-0050-read-inline-code-within-its-sentence--opus
* Last commit: 1a4eeb9a05159aeccfb2a2d2004572c77dc9305c
* Letter: E
* Total: 8.6
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2511 | 9.1 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 8.3 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 19964043 | 9.5 |
| cost | 10.000587 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers quoted engine calls,
both highlight layers, unchanged file and preview text, selections, documentation and all ten samples. It also changes
alignment for symbol-only words outside inline code, explicitly replacing the prior heart behavior, and endedAsASentence
discards trailing whitespace-only code in an item such as - one`   `.

The code is easy to read and to change, and its tests are to the point: Small quoting helpers and explicit code metadata
keep the cut logic understandable, and the preview test checks the call, both ranges and unchanged content together.
Selection handling relies on a decreasing offset to identify an added stop, and withQuotedCode rebuilds even parts with
no code and repeatedly copies the accumulated prefix for multiple spans.

The change follows the conventions of the code around it, in its code and in its tests: The change follows the existing
placed-range, named-constant and helper-based testing patterns, including the real-aligner trial loop and RecordingPage
fixture. The repeated boundary conditions and the compressed nested calls in the Code branch are less consistent with
the surrounding small predicates and multiline formatting.


## Variant sol

* Branch: feature-0050-read-inline-code-within-its-sentence--sol
* Last commit: 3da57e2c5032ff35343bf7092a5382c70373d57a
* Letter: C
* Total: 9.5
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2291 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 22286579 | 8.5 |
| cost | 6.216614 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code preserves leading whitespace
inside the quotes across cuts, excludes added marks from words, retains blank code in list items and includes the
required documentation and samples. For a sentence end followed by whitespace-only code and a full stop, as in Is it a
space? ` `. Next., the scanner still cuts after the code space, leaving the stop in a separate call below the byte
limit.

The code is easy to read and to change, and its tests are to the point: Quoting is a short transformation after
selection, and CutText keeps the information needed to move a cut before an opening quote in the cutter itself. Tests
cover the button-to-engine path, offsets, weights and byte limits, though the selection test makes readers match
parallel lists of inputs and expected outputs.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark keeps its constructor
invariant and carries the new flag through shifting and clipping, while quotedCode composes the existing PlacedWords
operations. The tests use the actual code range, the established segment helpers and the existing button and engine
stand-ins with descriptive test names.


## Variant neon-junie

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie
* Last commit: 64af8d002aa010d76d359ec1c62314814a93f2b2
* Letter: B
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3653 | 6.3 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 4.5 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 21343555 | 8.9 |
| cost | 10.659048 | 5.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the ten samples,
documentation, one-call playback, editor and preview ranges, and even punctuation after whitespace-only code. However,
quotedSpan moves leading whitespace outside the marks at a cut: the test for ` Then` expects “Then” rather than “ Then”,
contrary to R2.

The code is easy to read and to change, and its tests are to the point: sameWordAt centralizes selection boundaries, and
the preview and punctuation tests check observable results. The callback scanner, extra scan of the preceding text
during quoting and straight-quote classification make the cut rules harder to follow, and the sample test repeats all
ten sentences in two forms.

The change follows the conventions of the code around it, in its code and in its tests: The implementation uses the
existing placed-text operations and small named predicates, and the tests use the established JUnit, stand-in and
RecordingPage helpers. Some selection tests repeat index arithmetic instead of using the range helper, and the sentence
test still refers to silences that no longer exist.


## Variant neon-agy

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy
* Last commit: 7d74d99ae2a6ab6eb1ea6159a45d7974aecc3da9
* Letter: D
* Total: 7.7
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3011 | 7.6 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 7 | 6.3 |
| checks | true | 10 |
| tokens | 28506162 | 6.7 |
| cost | 10.059953 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The normal reading path quotes code in
place, keeps punctuation with it and excludes the marks from word weights, and the documentation and samples are
present. The caret test drops the leading space of ` Then` that the full-reading test preserves, and endedAsASentence
trims away whitespace-only code before adding a list item's full stop.

The code is easy to read and to change, and its tests are to the point: The single forward pass avoids repeated prefix
copies, but manually keeps text, offsets, ends, numbers and code ranges in sync, and the cutter recognizes an added
quote by character pattern rather than its source range. The segment tests cover many boundaries but duplicate lengthy
sample strings and do not exercise playback or preview highlights end to end.

The change follows the conventions of the code around it, in its code and in its tests: The tests retain the surrounding
JUnit structure and segment helpers. The new builder duplicates the range-shifting work of PlacedWords, the two
word-boundary loops repeat long conditions, and the sentence test still names the removed silences.

