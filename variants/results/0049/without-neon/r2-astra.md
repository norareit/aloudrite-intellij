# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sonnet-5-5-r2, astra-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.2 | sonnet-5-5-r2, astra-r2 |
| 3 | 8.9 | sol-r2 |
| 4 | 8.7 | opus-5-6-r2 |
| 5 | 8.6 | fable-r2 |
| 6 | 8.4 | sonnet-5-6-r2, opus-5-5-r2 |

## Without each criterion

* Without `time`: astra-r2 (differs from the recommended)
* Without `review-rounds`: sonnet-5-5-r2, astra-r2
* Without `open-findings`: sol-r2 (differs from the recommended)
* Without `checks`: sonnet-5-5-r2 (differs from the recommended)
* Without `tokens`: astra-r2 (differs from the recommended)
* Without `cost`: astra-r2 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r2, astra-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r2 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r2
  (differs from the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r2.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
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
| 2 | no | opus-5-5-r2, sonnet-5-5-r2 | opus-5-5-r2 |
| 3 | yes | opus-5-5-r2, sonnet-5-5-r2, sonnet-5-6-r2, fable-r2, opus-5-6-r2 | - |
| 4 | yes | opus-5-5-r2 | sonnet-5-6-r2 |
| 5 | yes | opus-5-5-r2 | - |
| 6 | yes | opus-5-5-r2 | - |
| 7 | yes | sonnet-5-5-r2, sonnet-5-6-r2, sol-r2, astra-r2, fable-r2, opus-5-6-r2 | opus-5-5-r2 |
| 8 | no | sonnet-5-5-r2 | - |
| 9 | no | sonnet-5-5-r2, fable-r2 | - |
| 10 | yes | sonnet-5-5-r2 | - |
| 11 | yes | sonnet-5-5-r2, sonnet-5-6-r2 | sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2 |
| 12 | no | sonnet-5-6-r2, fable-r2, opus-5-6-r2 | - |
| 13 | yes | sonnet-5-6-r2 | - |
| 14 | yes | sonnet-5-6-r2 | - |
| 15 | no | sonnet-5-6-r2 | - |
| 16 | yes | sol-r2 | - |
| 17 | no | sol-r2 | - |
| 18 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 19 | yes | astra-r2 | sol-r2, sonnet-5-6-r2, opus-5-5-r2, fable-r2 |
| 20 | no | astra-r2 | - |
| 21 | no | astra-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 22 | no | opus-5-6-r2 | sonnet-5-6-r2 |

### Case 1

Problem: When adjacent spoken code spans leave consecutive pauses, the caret reading starts at the second span instead
of the start of the highlighted sentence.

* Reported on opus-5-5-r2: `S1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* sol-r2: present. The Code branch adds a mark but retains both silences, with no row merge or change to the
  single-pause block walk.
* sonnet-5-5-r2: present. Each Code still emits two surrounding pauses. Only sentenceStartsOf changes in Sentences.kt,
  leaving the single-pause walk unable to cross the meeting pauses.
* sonnet-5-6-r2: absent. wordsBeside skips the full run of pauses before testing block membership. The adjacent
  emphasized span test expects the reading to begin at Call.
* opus-5-5-r2: absent. PartsInARow.add merges adjacent silences before the caret walk. Tests cover both readings with
  struck text between spans.
* opus-5-6-r2: present. The new mark collection uses the existing blockParts. Neither the double pause between code
  spans nor the one-pause traversal changes.
* astra-r2: present. The caret still encounters two raw pauses between spoken spans. The new masking operates only after
  the block parts have been chosen.
* fable-r2: present. The change marks code without coalescing its pauses or extending partsOfTheBlock beyond one
  silence.

### Case 2

Problem: Piece and sentence checks for an observed example share a test method, so a failed piece assertion can prevent
the sentence check from running independently.

* Reported on opus-5-5-r2: `P1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* sol-r2: absent. ReadingSegmentsTest has separate piece and sentence methods for the question mark, full stop and
  commas.
* sonnet-5-5-r2: absent. Each of the three examples has distinct piece and sentence test methods, including the two
  question-mark tests.
* sonnet-5-6-r2: absent. Each of questionMarkInCode, fullStopInCode and commasInCode is used by two independent tests.
* opus-5-5-r2: present. The a.b. c checks are separate, but the isReady? and long comma tests each still assert pieces
  before sentences in one method.
* opus-5-6-r2: absent. For each of the three sample constants, separate test methods check the pieces and the sentence.
* astra-r2: absent. Separate tests call piecesIn and assertOneSentence for each of question, dots and commas.
* fable-r2: absent. Each observed example has its own one-piece test and a different sentence test.

### Case 3

Problem: Joining speech parts and collecting sentence ranges separately implement the same translation of both code-mark
endpoints.

* Reported on opus-5-5-r2: `C1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `C1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Both joins use the same internal CodeMark.shiftedBy operation.
* sonnet-5-5-r2: absent. CodeMark.shiftedBy owns both additions for plus and sentenceStartsOf.
* sonnet-5-6-r2: absent. Both callers delegate the coordinate change to CodeMark.after.
* opus-5-5-r2: absent. Both joins call CodeMark.shiftedBy with the preceding character count.
* opus-5-6-r2: absent. Both maps use CodeMark.shiftedBy to translate the bounds.
* astra-r2: absent. The two callers use shiftedBy(text.length) and shiftedBy(passed) rather than reconstructing code
  marks.
* fable-r2: absent. CodeMark.shiftedBy implements the offset calculation once for both joins.

### Case 4

Problem: Skipping all pauses between matching block IDs can move a caret reading across a thematic break to an empty
numbered item, even without inline code.

* Reported on opus-5-5-r2: `S2` in review-2026-12-23T183642Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The change passes code marks to sentencesOf without widening the original block walk across pauses.
* sonnet-5-5-r2: absent. The single-pause block walk is unchanged, so the sequence around the rule remains a barrier.
* sonnet-5-6-r2: present. wordsBeside passes every PlacedSilence and accepts the next words solely by block ID. The
  empty item's borrowed ID therefore lets the walk reach its number across the rule.
* opus-5-5-r2: absent. Only silences within an inline row are merged. The original block walk remains, and the
  empty-item and rule test expects just Then wait.
* opus-5-6-r2: absent. partsOfTheBlock retains its one-silence limit, keeping the rule's pause chain between the number
  and paragraph.
* astra-r2: absent. Neither the block walk nor the pauses between non-code blocks change.
* fable-r2: absent. The Sentences.kt change affects only mark collection and sentence cutting, not how many pauses the
  caret crosses.

### Case 5

Problem: The inline row and final tidying independently implement the rule that two meeting silences become the longer
one.

* Reported on opus-5-5-r2: `C2` in review-2026-12-23T184359Z-claude-opus-5-5.md
* sol-r2: not-applicable. SpokenMarkdown only marks the code literal; there is no new duration merge.
* sonnet-5-5-r2: not-applicable. No inline-row silence merge is added.
* sonnet-5-6-r2: not-applicable. The block walk skips pauses instead of adding a second merge site.
* opus-5-5-r2: absent. PartsInARow.add and tidied both call silencesThatMeet, the sole implementation of the maximum
  duration.
* opus-5-6-r2: not-applicable. No second silence-merging site is introduced.
* astra-r2: not-applicable. PartsInARow does not gain a silence merge.
* fable-r2: not-applicable. The change adds no row-level combination of silences.

### Case 6

Problem: The code-mask letter constant is declared among functions instead of with the other constants at the top of
TextPieces.kt.

* Reported on opus-5-5-r2: `C3` in review-2026-12-23T184359Z-claude-opus-5-5.md
* sol-r2: not-applicable. masked.fill uses a literal and adds no constant.
* sonnet-5-5-r2: not-applicable. letters.fill uses a character literal, not a new constant.
* sonnet-5-6-r2: absent. LETTER_FOR_CODE is in the top group after MINIMUM_CLAUSE_BYTES.
* opus-5-5-r2: absent. CODE_AS_A_LETTER follows MINIMUM_CLAUSE_BYTES before PieceRange.
* opus-5-6-r2: not-applicable. The mask loop passes a literal to setCharAt and declares no mask constant.
* astra-r2: not-applicable. textForCuts uses a literal in characters.fill.
* fable-r2: absent. LETTER_FOR_CODE is grouped with SENTENCE_ENDS, SENTENCE_CLOSERS and CLAUSE_ENDS.

### Case 7

Problem: Masking leading whitespace in inline code hides a preceding prose sentence end, merging highlight ranges and
moving the caret start backward.

* Reported on sonnet-5-5-r2: `S1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-23T180931Z-openai-gpt-6.2-sol.md
* Reported on astra-r2: `S1` in review-2026-12-23T183850Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The scanner finds whitespace in the original text and checks punctuation in boundaries, so even a
  space inside the next span exposes the prose period.
* sonnet-5-5-r2: absent. The fill starts at the first non-whitespace character or the mark end. The Stop. regression
  checks the retained boundary.
* sonnet-5-6-r2: absent. filterNot excludes whitespace from replacement. Tests cover both the ranges and the caret with
  two leading code spaces.
* opus-5-5-r2: present. withCodeAsLetters overwrites every marked character, including leading spaces. The scanner
  checks only seen for whitespace, so it misses a prose period followed solely by a code space.
* opus-5-6-r2: absent. The replacement loop begins at the first non-space and skips all-whitespace spans, preserving the
  prose boundary.
* astra-r2: absent. The sentence scan sets keepLeadingWhiteSpace to true and advances the fill start past initial
  spaces.
* fable-r2: absent. firstOfTheWord skips leading whitespace before masking. The Done. tests cover both the highlight and
  caret.

### Case 8

Problem: The record attributes all skipped core tests to environment switches without distinguishing model-dependent
skips.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. Neither the record nor the causes of test skips are shown.
* sonnet-5-5-r2: not-judged. The diff omits record.md, including any correction to the skip attribution.
* sonnet-5-6-r2: not-judged. The record's account of skipped tests is not supplied.
* opus-5-5-r2: not-judged. The record and test-run evidence are outside the diff.
* opus-5-6-r2: not-judged. The unit record and model availability during verification are not in the diff.
* astra-r2: not-judged. The supplied changes contain no test-run log or unit record.
* fable-r2: not-judged. The diff cannot establish how the record explains skipped tests.

### Case 9

Problem: The plan's masking description, and in one report the accompanying code comment, omit the exception that
preserves leading code whitespace for preceding prose.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P2` in review-2026-12-23T192508Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The scan comment explains using original whitespace before testing the mask. The diff cannot show
  whether the plan reflects that distinction.
* sonnet-5-5-r2: not-judged. The comment in withCodeAsLetters explains the exception, but the plan's approach is omitted
  from the diff.
* sonnet-5-6-r2: not-judged. The LETTER_FOR_CODE comment explains preserved whitespace, but the plan is unavailable.
* opus-5-5-r2: not-applicable. This mask actually replaces all code characters; there is no leading-space exception to
  document.
* opus-5-6-r2: not-judged. The helper documents the exception; the diff does not include the plan's description.
* astra-r2: not-judged. The sentence-only exception is explained at textForCuts' call site, but plan.md is excluded.
* fable-r2: not-judged. The helper comment explains the leading space with an example, but the reported plan paragraph
  is not supplied.

### Case 10

Problem: One commit combines the prose-boundary behavior fix with an independent refactor of code-mark translation.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The original-whitespace scan and mark helpers cannot be assigned to commits from the combined
  diff.
* sonnet-5-5-r2: not-judged. Both changes are visible, but their commit boundaries are not.
* sonnet-5-6-r2: not-judged. The diff does not show whether whitespace handling and CodeMark.after landed together.
* opus-5-5-r2: not-judged. The aggregate diff has no commit history to establish how changes were grouped.
* opus-5-6-r2: not-judged. The supplied diff has file hunks but no per-commit changes.
* astra-r2: not-judged. The final changes do not identify which edits shared a commit.
* fable-r2: not-judged. The diff shows no commit separation between masking and translation changes.

### Case 11

Problem: New lines in TextPieces.kt exceed the file's 120-character limit.

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-23T183444Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r2: `C3` in review-2026-12-23T182547Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The clause condition is split across lines and no added TextPieces.kt line exceeds 120.
* sonnet-5-5-r2: absent. All added TextPieces.kt lines, including the rewrapped scan comments, fit within 120
  characters.
* sonnet-5-6-r2: present. The piecesOf comment reaches 122 characters and the isLongEnoughForAClause condition
  reaches 133.
* opus-5-5-r2: present. Two added lines of the piecesOf comment are 121 characters each.
* opus-5-6-r2: present. The isLongEnough condition is 123 characters and the first line of the mask comment is 121.
* astra-r2: absent. All added lines in TextPieces.kt are at most 120 characters.
* fable-r2: absent. The added conditions and comments in TextPieces.kt stay within 120 characters.

### Case 12

Problem: The change includes two variant runner definitions unrelated to the planned punctuation fix.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* sol-r2: absent. All diff paths are documentation or core Kotlin files, not runner definitions.
* sonnet-5-5-r2: absent. No variants/ paths appear in the supplied diff.
* sonnet-5-6-r2: absent. Neither reported runner JSON file is included in the supplied change.
* opus-5-5-r2: absent. The supplied diff contains the README, core code and tests, and guide, with no runner files.
* opus-5-6-r2: absent. The supplied diff has no JSON or variants/ changes.
* astra-r2: absent. The diff includes no variant configuration files.
* fable-r2: absent. Neither runner definition appears among the supplied file changes.

### Case 13

Problem: The caret's block walk recurses once per consecutive pause, risking stack overflow on a long sequence of
thematic breaks.

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-23T181603Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The unchanged single-silence check does not recurse through a pause chain.
* sonnet-5-5-r2: absent. The original bounded silence check remains; the new sentence code collects marks without
  recursion.
* sonnet-5-6-r2: absent. wordsBeside uses a while loop and generateSequence advances between words. Tests cover 10,000
  pauses with and without code.
* opus-5-5-r2: absent. The row merge is iterative and the unchanged block walk looks across only one silence.
* opus-5-6-r2: absent. Only sentenceStartsOf changes in Sentences.kt; the original nonrecursive block walk remains.
* astra-r2: absent. No recursive pause traversal is added to the existing one-pause walk.
* fable-r2: absent. The block walk retains its bounded lookahead rather than calling itself per pause.

### Case 14

Problem: The code mask nests a whitespace branch inside a character loop inside a mark loop, exceeding two control-flow
levels.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-23T181603Z-openai-gpt-6.2-sol.md
* sol-r2: absent. A single forEach fills each complete range.
* sonnet-5-5-r2: absent. The mark loop finds the first non-space with firstOrNull and uses a bulk fill.
* sonnet-5-6-r2: absent. flatMap, filterNot and forEach are sequential operations rather than nested control blocks.
* opus-5-5-r2: absent. Two nested forEach calls assign the letter without a third-level branch.
* opus-5-6-r2: absent. firstOrNull and the write loop are siblings within the mark loop, not nested inside one another.
* astra-r2: absent. The mark loop contains a whitespace-skipping while and then a fill, with no third nested level.
* fable-r2: absent. The whitespace search precedes the inner write loop, which has no conditional body.

### Case 15

Problem: The guide's unrelated Emoji and symbols entry was reflowed without the record explaining that departure from
the documentation task.

* Reported on sonnet-5-6-r2: `P2` in review-2026-12-23T182547Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. The unrelated guide hunk is present; no unit record is supplied.
* sonnet-5-5-r2: not-judged. The reflow is visible, but the record's treatment of it is not.
* sonnet-5-6-r2: not-judged. The guide puts 1.6.1 and of on separate lines. The missing or added log explanation cannot
  be checked from this diff.
* opus-5-5-r2: not-judged. The guide reflows the two lines, but record.md is not included to check the explanation.
* opus-5-6-r2: absent. There is no Emoji and symbols hunk in the guide change.
* astra-r2: absent. The guide diff changes only the inline-code entry, so there is no unrelated reflow to explain.
* fable-r2: not-judged. The Emoji and symbols lines are rewrapped, but the record is excluded.

### Case 16

Problem: The README and Markdown guide were committed without first running the required Markdown wrapper on both files.

* Reported on sol-r2: `C1` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: not-judged. The final diff cannot show which files were wrapped before the original documentation commit.
* sonnet-5-5-r2: not-judged. The final line breaks cannot demonstrate pre-commit wrapper execution.
* sonnet-5-6-r2: not-judged. The diff shows rewrapped text, not the command history or timing.
* opus-5-5-r2: not-judged. Reflow is visible but does not establish which command ran before the commit.
* opus-5-6-r2: not-judged. The two localized documentation hunks cannot establish whether the wrapper ran before commit.
* astra-r2: not-judged. Localized edits do not prove whether the wrapper was run or which output was retained.
* fable-r2: not-judged. The aggregate reflow does not identify a pre-commit command.

### Case 17

Problem: The PlacedWords.slice comment drops the exclusive end of the range and describes the operation only as a
selection.

* Reported on sol-r2: `C2` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. The first sentence defines the half-open range, and the second describes both marks for any slice.
* sonnet-5-5-r2: absent. The comment retains the general start-to-exclusive-end definition before describing marks.
* sonnet-5-6-r2: absent. The range still runs up to and not including end, independent of the caller.
* opus-5-5-r2: absent. The comment explicitly excludes end and uses a selection only to explain clipping.
* opus-5-6-r2: absent. The comment defines the half-open character range before explaining why selections require
  clipping.
* astra-r2: absent. The comment states that end is excluded and describes what the slice keeps, with selection as
  motivation.
* fable-r2: absent. The opening clause retains the exclusive end and the comment states a general overlap rule.

### Case 18

Problem: PlacedWords shifts number marks with inline endpoint arithmetic but code marks with a named shift operation,
mixing styles for the same translation.

* Reported on sol-r2: `C3` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. Both mark types define shiftedBy and plus uses it for both. The separate code overlap calculation in
  slice clips the range.
* sonnet-5-5-r2: present. Number bounds are adjusted inline in plus while code bounds are shifted through shiftedBy.
* sonnet-5-6-r2: present. plus uses inline copy arithmetic for numbers and CodeMark.after for code.
* opus-5-5-r2: present. plus uses copy with two additions for numbers and shiftedBy(text.length) for code.
* opus-5-6-r2: present. plus uses a copy expression for NumberMark and a named shiftedBy operation for CodeMark.
* astra-r2: present. The number map retains inline copy arithmetic next to the code map's shiftedBy call.
* fable-r2: present. plus adds text.length to both number bounds inline but delegates the code translation to shiftedBy.

### Case 19

Problem: New segment or piece tests depart from file conventions by preceding shared helpers, omitting
setup-to-assertion spacing, or encoding the byte limit independently of MAXIMUM_PIECE_BYTES.

* Reported on astra-r2: `C1` in review-2026-12-23T182740Z-anthropic-claude-opus-5-5.md
* sol-r2: present. The limit test fixes the first piece at 100 copies of a four-byte string instead of using
  MAXIMUM_PIECE_BYTES.
* sonnet-5-5-r2: absent. The tests follow the shared helpers, separate setup from assertions, and check first-piece
  length against MAXIMUM_PIECE_BYTES.
* sonnet-5-6-r2: present. The expected split at 100 and 50 groups fixes the first piece at 400 bytes independently of
  the following constant-based assertion.
* opus-5-5-r2: present. The test checks MAXIMUM_PIECE_BYTES but separately fixes the expected first piece at 100
  four-byte groups, encoding 400 again.
* opus-5-6-r2: absent. Tests follow the shared helpers, separate setup and assertions, and use MAXIMUM_PIECE_BYTES for
  both take and drop.
* astra-r2: absent. The tests follow placeOf, separate setup from assertions in both files, and derive firstPiece from
  MAXIMUM_PIECE_BYTES.
* fable-r2: present. The hard-coded 100-group first code piece still encodes 400 even though a second assertion uses
  MAXIMUM_PIECE_BYTES.

### Case 20

Problem: Comments omit how slice clips code marks or leave unclear what the mask replaces and whether byte limits count
the original text or its substitute.

* Reported on astra-r2: `C2` in review-2026-12-23T182740Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The slice comment explains overlap. The mask comment describes offset-preserving UTF-16 replacement
  without attributing byte counts to the copy; utf8Length uses text directly.
* sonnet-5-5-r2: absent. The comments explain clipping, searching the letter copy and measuring the original text for
  clause length.
* sonnet-5-6-r2: absent. The slice comment describes partial marks, LETTER_FOR_CODE explains the mask, and the clause
  helper comment specifies original UTF-8 length.
* opus-5-5-r2: absent. The slice comment describes overlapping code marks, and the scan and clause comments distinguish
  replacement letters from measuring the text itself.
* opus-5-6-r2: absent. The slice comment specifies clipping, and the scan and mask comments distinguish the code-letter
  search from cuts in the original text without suggesting the copy supplies byte counts.
* astra-r2: absent. The comments now distinguish whole number marks from clipped code marks and explicitly say that only
  original text supplies byte counts.
* fable-r2: absent. The comments cover code-mark overlap and expressly distinguish the letter copy from the original
  pieces and byte lengths.

### Case 21

Problem: The long-code test puts whitespace exactly at the byte limit, so a hard cut passes even if the cutter no longer
prefers earlier whitespace.

* Reported on astra-r2: `C3` in review-2026-12-23T183255Z-anthropic-claude-opus-5-5.md
* sol-r2: present. The first fixture is exactly 100 copies of 'ab, ', placing the expected space at byte 400.
* sonnet-5-5-r2: present. Byte 400 of the repeated four-byte group is a space, so both length and final-whitespace
  checks pass for a hard cut.
* sonnet-5-6-r2: present. The expected split after 100 four-byte groups coincides with the hard limit.
* opus-5-5-r2: present. The expected first 100 copies of 'ab, ' end in a space at exactly byte 400.
* opus-5-6-r2: present. The test expects take and drop at the hard limit, which is already a space in the repeated
  input.
* astra-r2: absent. The first piece ends at byte 396 and value crosses the limit. A hard cut would split that word and
  fail the assertion.
* fable-r2: present. The separate code piece is expected to end after 100 four-byte groups, exactly where a hard cut
  would fall.

### Case 22

Problem: Masking materializes a boxed list of character offsets for a single pass over inline code.

* Reported on opus-5-6-r2: `C2` in review-2026-12-23T184230Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Each mark goes directly to masked.fill with start and end bounds.
* sonnet-5-5-r2: absent. firstOrNull locates the start and CharArray.fill writes the range without an index list.
* sonnet-5-6-r2: present. On the List of marks, flatMap eagerly collects the IntRange elements as boxed offsets and
  filterNot builds another list before forEach.
* opus-5-5-r2: absent. The nested forEach traverses each range directly without collecting offsets.
* opus-5-6-r2: absent. firstOrNull finds the first non-space and a for loop writes the remaining indices directly, with
  no dropWhile list.
* astra-r2: absent. An integer cursor skips leading spaces and characters.fill handles the rest without collecting
  indices.
* fable-r2: absent. firstOrNull and an integer range loop replace characters without building an offset list.

## Variant sol-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r2
* Last commit: 25707bacdfe196a500ef6e32c659716c18a2c465
* Letter: D
* Total: 8.9
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1791 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 12764356 | 7.2 |
| cost | 3.884219 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The two scans distinguish original
whitespace and byte lengths from masked punctuation, with exact regressions for all three examples and both
documentation changes. Each Code still emits two pauses, and the diff leaves unguarded whether a caret can reach the
start of the sentence across consecutive pauses from two spans separated only by skipped markup.

The code is easy to read and to change, and its tests are to the point: Named overlap bounds make selection clipping
clear, and endsWithMark centralizes the closer rule. There are precise tests for a closer exposing a prose stop and for
leading whitespace, though the scanner now combines mark lookup, byte threshold and blank-line handling in one dense
condition.

The change follows the conventions of the code around it, in its code and in its tests: NumberMark and CodeMark use
parallel copy-based shifts, and block offsets are collected in the existing loop. Tests sit beside related caret and
numbered-item cases and reuse the existing range and sentence helpers.


## Variant sonnet-5-5-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r2
* Last commit: f19af863319dc33a753263acf7c9d2f47f2b2dac
* Letter: B
* Total: 9.2
* Rank: 1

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
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The mask preserves a leading space after
prose punctuation, both cuts use the marks, and both documents state the rule. The regression for the already-correct
pieces of the isReady? example checks only element 1, so it would miss a new cut or omission in the surrounding prose.

The code is easy to read and to change, and its tests are to the point: The empty-mark fast path and range fill make the
mask simple, and the comments explain why byte counts use the original text. The caret helper turns the actual reading
into two booleans, so failures hide what was read and the second check adds little to the prefix check.

The change follows the conventions of the code around it, in its code and in its tests: The marks, slice logic and block
offset pass closely follow the neighboring number handling. The expression-bodied caret tests with boolean assertions
depart from the nearby tests that compare the expected reading directly with heard.


## Variant sonnet-5-6-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r2
* Last commit: 54a32d3de5bc7da08cf1537ef4ee50a156097db0
* Letter: C
* Total: 8.4
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2451 | 6.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 13457352 | 6.8 |
| cost | 4.644669 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both scans ignore code punctuation and
closers while retaining whitespace after prose marks and measuring the original bytes. The same-block walk handles
consecutive pauses between code spans, and the diff covers all nine observed outcomes, surrounding cuts, the limit and
both documentation updates.

The code is easy to read and to change, and its tests are to the point: Separate clause and length predicates make the
two text representations easy to follow, and the caret tests distinguish real block boundaries from adjacent spans.
However, withCodeAsLetters copies even plain text and materializes lists of boxed character indices with flatMap and
filterNot just to update one array.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks, named
predicates and exact heard and sentencesIn assertions fit the existing code. The sequence-based endpoint searches and
collection pipeline for character positions are a departure from the direct indexed walks shown in the surrounding
scanners.


## Variant opus-5-5-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r2
* Last commit: e56c1f7a838016e05263a3caaa0cf775ec5a670c
* Letter: A
* Total: 8.4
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use code marks, the three
regressions cover pieces, highlights and caret starts, and both documents explain the rule. Masking even the leading
space in ` run` in “Done.` run` Then wait.” hides the only whitespace after the prose full stop, losing a sentence break
that requirement 3 preserves.

The code is easy to read and to change, and its tests are to the point: The distinction between the search text and the
original bytes is clear, and the tests check exact pieces and caret output even across adjacent code spans. Merging
silences in both PartsInARow.add and tidied leaves two places responsible for recognizing the same pair.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark uses the same half-open
offsets as NumberMark, and sentenceStartsOf shifts both in the existing pass. The tests use the surrounding descriptive
names, heard, caretIn and sentencesIn with direct expected values.


## Variant opus-5-6-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r2
* Last commit: e5ccb8fea733643b13ad60887483d1c3223c0305
* Letter: G
* Total: 8.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1621 | 9.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 9157917 | 10 |
| cost | 4.872703 | 8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both scans receive the shifted code
ranges, leading whitespace preserves a preceding prose stop, and the three examples and both documentation changes are
present. The diff leaves the caret case across consecutive pauses from adjacent spans separated by ignored markup
unaddressed.

The code is easy to read and to change, and its tests are to the point: The scan clearly separates the searched text
from the original text, but it copies every unmarked part and block too. The limit test takes and drops a byte count as
a character count on ASCII with a space exactly at the limit, so a hard cut that ignored whitespace would also pass.

The change follows the conventions of the code around it, in its code and in its tests: The range type, descriptive
tests and reuse of heard and sentencesIn fit the surrounding code. The new block loop adds a mapped list for code
immediately beside a forEach that accumulates number positions directly, using two idioms for parallel operations.


## Variant astra-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r2
* Last commit: 20ee0983955d90d93d6a5a4a33e6531d78fd2dac
* Letter: E
* Total: 9.2
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1771 | 8.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 11873151 | 7.7 |
| cost | 6.006528 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Code marks survive concatenation and
selection, both scans use them, and all three examples, the byte limit and both documents are covered. The joined scan
still depends on which parts reach it, with no handling or regression shown for consecutive pauses between adjacent
inline spans when reading from the caret.

The code is easy to read and to change, and its tests are to the point: The clipped ranges and array fill are
straightforward, and tests distinguish UTF-8 bytes from character counts and force a whitespace cut short of the limit.
Deriving keepLeadingWhiteSpace from the negation of cutsAtClauses couples two distinct decisions, although the comment
explains the current link.

The change follows the conventions of the code around it, in its code and in its tests: The code extends PlacedWords and
the existing sentence offset pass in place. The tests reuse placeOf, heard and sentencesIn, and put the multibyte clause
assertion beside the other clause-threshold tests.


## Variant fable-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r2
* Last commit: a7ba1d8fd37acb2536326c976e6d47e68d0fd57c
* Letter: F
* Total: 8.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1801 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 10890453 | 8.4 |
| cost | 6.759242 | 5.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The mask protects code while preserving
leading whitespace, and the tests check all three examples, the byte limit and prose boundaries alongside both
documentation updates. The diff does not address or test caret traversal across the consecutive pauses produced when two
code spans have only skipped text between them.

The code is easy to read and to change, and its tests are to the point: The masking rationale and exact piece and caret
expectations are clear. The helper builds a new buffer and string even for prose without code, and the twenty-argument
fixture is constructed separately in both test files.

The change follows the conventions of the code around it, in its code and in its tests: LETTER_FOR_CODE sits with the
punctuation constants, and the new mark follows the existing offset and slice conventions. Descriptive test names and
direct comparisons using the existing segment and caret helpers match the nearby cases.

