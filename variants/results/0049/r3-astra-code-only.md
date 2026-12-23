# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.2 | sol-3 |
| 2 | 9 | sonnet-5-6 |
| 3 | 8.8 | opus-5-6 |
| 4 | 8.7 | neon-junie-3 |
| 5 | 8.5 | sonnet-3, opus-3, neon-agy-3 |

## Without each criterion

* Without `open-findings`: sonnet-3, sol-3, opus-5-6 (differs from the recommended)
* Without `checks`: sol-3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-3
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-3

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-3.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* Re-weighted from the report:
  .variants/0049-punctuation-in-inline-code-cuts-the-sentence/recheck-2026-12-22/scores-2026-12-22T001032.287Z-with-rerun-checks.json
* The variants were cut from: 6d32143ceed4a1ad1865b775553756717efd71f2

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
| 1 | yes | sonnet-5-6, neon-agy-3, neon-junie-3, sol-3, sonnet-3, opus-3 | sol-3, opus-5-6 |
| 2 | no | sonnet-5-6, opus-5-6, sonnet-3 | opus-3, sonnet-5-6, opus-5-6 |
| 3 | yes | sonnet-5-6, neon-agy-3, neon-junie-3 | sonnet-3, opus-3, sol-3 |
| 4 | no | sonnet-5-6, neon-agy-3, neon-junie-3 | - |
| 5 | yes | sonnet-5-6 | sonnet-3, neon-junie-3, neon-agy-3 |
| 6 | yes | sonnet-5-6, opus-5-6, sol-3, sonnet-3, opus-3 | neon-junie-3, neon-agy-3 |
| 7 | yes | neon-agy-3, neon-junie-3, opus-5-6, sonnet-3, opus-3 | sonnet-5-6 |
| 8 | yes | neon-agy-3 | - |
| 9 | yes | neon-agy-3, neon-junie-3 | sonnet-3, opus-3 |
| 10 | no | neon-agy-3 | - |
| 11 | no | neon-junie-3 | - |
| 12 | yes | neon-junie-3 | - |
| 13 | yes | neon-junie-3 | - |
| 14 | yes | neon-junie-3 | - |
| 15 | yes | neon-junie-3 | neon-agy-3 |
| 16 | no | neon-junie-3 | - |
| 17 | no | neon-junie-3 | sol-3, neon-agy-3, sonnet-5-6, opus-5-6 |
| 18 | no | neon-junie-3 | - |
| 19 | no | opus-5-6, sonnet-3 | opus-3, sol-3, neon-junie-3, neon-agy-3, sonnet-5-6 |
| 20 | no | opus-5-6 | - |
| 21 | no | sol-3 | - |
| 22 | yes | sol-3 | sonnet-3, opus-3, neon-junie-3, neon-agy-3, sonnet-5-6, opus-5-6 |
| 23 | no | sonnet-3 | - |
| 24 | no | opus-3 | - |
| 25 | yes | opus-3 | opus-5-6 |
| 26 | no | opus-3 | sonnet-3, sonnet-5-6, opus-5-6 |

### Case 1

Problem: Replacing leading whitespace in inline code with a letter hides a preceding prose full stop from the sentence
and caret scans. The whitespace can be the entire span.

* Reported on sonnet-5-6: `S1` in review-2026-12-21T231852Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-3: `S1` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `S1` in review-2026-12-19T192737Z-openai-gpt-6.2-sol.md
* Reported on sol-3: `S2` in review-2026-12-19T194031Z-openai-gpt-6.2-sol.md
* Reported on sonnet-3: `S1` in review-2026-12-19T192504Z-openai-gpt-6.2-sol.md
* Reported on opus-3: `S1` in review-2026-12-19T192434Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. The scan takes whitespace from the original text, and the mask replaces only non-whitespace. Both
  forms of Done. are tested.
* opus-3: absent. The fill starts at the first non-whitespace character or at mark.end, preserving both leading and
  all-space spans.
* sol-3: present. codeWordsOf fixes the blank-only example by leaving it unmarked, but still marks all of ` Then`. The
  fill hides that leading space in Open `README.md`.` Then` go.
* neon-junie-3: absent. CODE_WHITE_SPACE remains whitespace for the scan, including at the start of the second span
  after README.md.
* neon-agy-3: absent. The nonbreaking-space mask preserves the boundary. Both leading-space and blank spans have range
  and caret assertions.
* sonnet-5-6: absent. standInFor maps spaces to form feeds, which the scan still recognizes as whitespace after the
  period.
* opus-5-6: present. withCodeAsLetters fills the entire mark with x, including its initial or only space. The scan
  checks for whitespace in that copy.

### Case 2

Problem: The masker copies the input even when there are no code marks, adding allocations to both cuts on ordinary
prose.

* Reported on sonnet-5-6: `C1` in review-2026-12-21T231852Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `C2` in review-2026-12-21T232405Z-openai-gpt-6.2-sol.md
* Reported on sonnet-3: `C2` in review-2026-12-19T192504Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. withCodeAsLetters checks code.isEmpty() before copying.
* opus-3: present. withCodeAsAWord creates the array and result string unconditionally.
* sol-3: absent. textWithCodeAsLetters returns text immediately when code.isEmpty().
* neon-junie-3: absent. After the validation loop, an empty list returns text before toCharArray().
* neon-agy-3: absent. maskedForCuts returns text for an empty list before allocating the array.
* sonnet-5-6: present. withoutTheMarksOfCode unconditionally builds StringBuilder(text) and calls toString().
* opus-5-6: present. withCodeAsLetters calls toCharArray() and String(characters) even when forEach has no marks.

### Case 3

Problem: A whitespace-only code span between soft line breaks can make the scanner see a blank line and split one
paragraph's sentence and caret range.

* Reported on sonnet-5-6: `S2` in review-2026-12-21T233150Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-3: `S2` in review-2026-12-19T193208Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `S2` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: present. Whitespace runs and the blank line check use the original text, so an ordinary code space between
  newlines still looks like a blank line.
* opus-3: present. For an all-space mark, wordStart is mark.end and nothing is filled. The two breaks and intervening
  ASCII space reach holdsABlankLine together.
* sol-3: present. isBlank() leaves a single ASCII space unmarked. Between two soft breaks it reaches holdsABlankLine as
  newline, space, newline.
* neon-junie-3: absent. The nonbreaking-space placeholder interrupts the blank line check. Tests cover both ordinary and
  nonbreaking spaces between newlines.
* neon-agy-3: absent. The scanner passes the masked substring to holdsABlankLine. Its nonbreaking spaces reset the blank
  line check.
* sonnet-5-6: absent. The whitespace passed to holdsABlankLine contains a form feed for each code space, breaking the
  blank line pattern.
* opus-5-6: absent. The x in place of a space-only span separates the two whitespace runs before the blank line check.

### Case 4

Problem: The plan still describes an all-letter mask after the whitespace handling changed and does not consistently
reflect the follow-up work and tests.

* Reported on sonnet-5-6: `P1` in review-2026-12-21T233150Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-3: `P1` in review-2026-12-19T193208Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `P1` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: not-judged. The plan and its coverage of follow-up tests are outside the diff.
* opus-3: not-judged. The plan cannot be compared with the mask or tests because it is excluded.
* sol-3: not-judged. The diff does not include the plan's description of whitespace handling.
* neon-junie-3: not-judged. The implementation and tests are visible, but not the plan that describes them.
* neon-agy-3: not-judged. The plan's approach, file list and test introduction are not supplied.
* sonnet-5-6: not-judged. The diff excludes the plan's approach and task descriptions.
* opus-5-6: not-judged. The unit plan is excluded from the diff.

### Case 5

Problem: The masker nests a whitespace conditional inside both the mark loop and the character loop, exceeding two
levels of nesting.

* Reported on sonnet-5-6: `C2` in review-2026-12-21T233150Z-openai-gpt-6.2-sol.md
* sonnet-3: present. withCodeAsLetters nests if (!characters[index].isWhitespace()) inside the index and mark loops.
* opus-3: absent. The mark loop uses a firstOrNull predicate and a bulk fill, with no conditional inside a second loop.
* sol-3: absent. The fill is a single operation per mark. The blank check is in codeWordsOf.
* neon-junie-3: present. The assignment using if (characters[index].isWhitespace()) is inside both for loops in
  maskedForCuts.
* neon-agy-3: present. maskedForCuts makes the if/else whitespace choice inside the index loop inside the mark loop.
* sonnet-5-6: absent. The mark loop delegates the per-character choice to standInFor.
* opus-5-6: absent. Each mark is filled in bulk with no inner whitespace condition.

### Case 6

Problem: The numbered-item tests do not detect removal of the offset applied to the second operand's code marks in
PlacedWords.plus.

* Reported on sonnet-5-6: `C3` in review-2026-12-21T234932Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6: `C3` in review-2026-12-21T234948Z-anthropic-claude-opus-5-5.md
* Reported on sol-3: `C1` in review-2026-12-19T192551Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-3: `C4` in review-2026-12-19T194917Z-anthropic-claude-opus-5-5.md
* Reported on opus-3: `C2` in review-2026-12-19T215035Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. The additional a b? c assertion requires the entire first piece, which an unshifted mark would split
  at the question mark.
* opus-3: absent. The foo? b example puts the question mark beyond an unshifted mark and asserts both pieces and
  sentences.
* sol-3: absent. The a b? c example puts the question mark at joined index 6, outside the unshifted mark, and checks
  both cuts.
* neon-junie-3: present. The numbered-item test uses foo? bar, whose question mark at joined index 6 remains masked
  without the shift. No shorter example checks it.
* neon-agy-3: present. The only numbered example uses foo? bar. The unshifted range [0,8) in 1, foo? bar still covers
  the question mark and space.
* sonnet-5-6: absent. The foo? x test checks the first piece and sentence with the question mark just outside an
  unshifted six-character mark.
* opus-5-6: absent. The a? b test requires the whole numbered piece and sentence. Without the shift, index 4 lies
  outside [0,4).

### Case 7

Problem: PlacedWords.plus and sentenceStartsOf independently translate both endpoints of a code mark into joined-text
coordinates.

* Reported on neon-agy-3: `C1` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `C1` in review-2026-12-19T192737Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `C1` in review-2026-12-21T232405Z-openai-gpt-6.2-sol.md
* Reported on sonnet-3: `C1` in review-2026-12-19T192504Z-openai-gpt-6.2-sol.md
* Reported on opus-3: `C1` in review-2026-12-19T192434Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. Both callers delegate endpoint arithmetic to shiftedBy(characters).
* opus-3: absent. plus and sentenceStartsOf use shiftedBy rather than rebuilding the range separately.
* sol-3: absent. The internal CodeMark.shiftedBy is shared by the two joins.
* neon-junie-3: absent. shiftedBy owns both additions and is invoked with text.length and passed.
* neon-agy-3: absent. Both joins call CodeMark.shiftedBy with the prefix length.
* sonnet-5-6: present. plus adds text.length to both endpoints, and sentenceStartsOf separately adds passed to both in
  another CodeMark constructor.
* opus-5-6: absent. Both joins and the clipped slice use the same shiftedBy operation.

### Case 8

Problem: Inline-code construction repeats the source-offset and block placement already performed by wordsOf for
Markdown literals.

* Reported on neon-agy-3: `C2` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. wordsOfCode invokes wordsOf and copies its result with the code range.
* opus-3: absent. The inline copy uses wordsOf for all source placement.
* sol-3: absent. codeWordsOf gets the placed words from wordsOf before deciding whether to mark them.
* neon-junie-3: absent. The let expression adds a mark to the wordsOf result without recomputing offsets.
* neon-agy-3: absent. codeWordsOf delegates placement to wordsOf(text, node).
* sonnet-5-6: absent. The Code branch copies the result of wordsOf and adds only code marks.
* opus-5-6: absent. The Code branch reuses wordsOf(inline.literal, inline) before adding the mark.

### Case 9

Problem: The cutters silently clip or ignore invalid code ranges instead of rejecting negative, inverted or
out-of-bounds marks.

* Reported on neon-agy-3: `C3` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `C2` in review-2026-12-19T192737Z-openai-gpt-6.2-sol.md
* sonnet-3: present. CodeMark has no invariant and mark.start until mark.end silently produces an empty loop for an
  inverted range.
* opus-3: present. For an inverted mark such as (3,1), firstOrNull finds nothing, wordStart defaults to 1 and fill(1,1)
  silently does nothing.
* sol-3: absent. The mask passes both endpoints directly to CharArray.fill, which rejects reversed or out-of-array
  bounds.
* neon-junie-3: absent. CodeMark requires start in 0..end, and maskedForCuts checks the upper bound before masking.
* neon-agy-3: absent. CodeMark requires nonnegative, strictly increasing endpoints and maskedForCuts rejects ends past
  the text.
* sonnet-5-6: absent. The mask reads text.substring(mark.start, mark.end) before replacement. Invalid or reversed bounds
  throw rather than being clipped or skipped.
* opus-5-6: absent. The raw endpoints go to the bounds-checked CharArray.fill; there is no clipping or empty iteration
  over reversed bounds.

### Case 10

Problem: The plan attributes the revised mask and validation to a trial of the original approach and omits requirement
references on added tasks.

* Reported on neon-agy-3: `P2` in review-2026-12-19T193754Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The plan and trial history are outside the supplied diff.
* opus-3: not-judged. The diff cannot establish the wording of the plan or what was tried.
* sol-3: not-judged. Neither the plan nor the trial is shown.
* neon-junie-3: not-judged. The diff does not include the plan or trial history.
* neon-agy-3: not-judged. The trial paragraph and task references are in the excluded plan.
* sonnet-5-6: not-judged. The plan and trial history are not in the diff.
* opus-5-6: not-judged. The plan and its task references are unavailable.

### Case 11

Problem: The unit record omits the pre-fix regression run or the reason no such run applied for accepted review fixes.

* Reported on neon-junie-3: `P2` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: not-judged. The diff excludes the unit's log entries.
* opus-3: not-judged. The contents of record.md cannot be checked from this diff.
* sol-3: not-judged. The regression log is outside the diff.
* neon-junie-3: not-judged. The diff shows tests, not the pre-fix run entries in record.md.
* neon-agy-3: not-judged. The unit record is not supplied.
* sonnet-5-6: not-judged. The diff excludes record.md and its regression entries.
* opus-5-6: not-judged. The record of the review fixes is excluded.

### Case 12

Problem: The mask uses a one-character variable name for the character index.

* Reported on neon-junie-3: `C3` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. The inner loop names its variable index.
* opus-3: absent. The search uses Kotlin's implicit it and names the resulting index wordStart.
* sol-3: not-applicable. The mask fills entire marks without declaring a character index.
* neon-junie-3: absent. maskedForCuts uses index for the array position.
* neon-agy-3: absent. The character loop variable is named index.
* sonnet-5-6: not-applicable. standInFor maps characters directly without an index variable.
* opus-5-6: not-applicable. A bulk fill replaces each range without a character index variable.

### Case 13

Problem: A repair commit combines the behavior-preserving shift extraction with changes to whitespace handling and range
rejection.

* Reported on neon-junie-3: `C4` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: not-judged. Only the cumulative patch is available, not the repair commits.
* opus-3: not-judged. The diff does not show the grouping of changes into commits.
* sol-3: not-judged. The supplied changes are not separated by commit.
* neon-junie-3: not-judged. The final diff cannot show which edits were in the same commit.
* neon-agy-3: not-judged. The diff has no commit boundaries for the shift and behavior changes.
* sonnet-5-6: not-judged. The cumulative diff does not show individual repair commits.
* opus-5-6: not-judged. Commit contents cannot be recovered from this aggregate diff.

### Case 14

Problem: The documentation commit leaves the README unwrapped but rewraps an unrelated guide entry beyond the plan,
without a recorded exception.

* Reported on neon-junie-3: `P3` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The diff shows wrapping in both documents, including emoji, but not the plan or authorization
  for it.
* opus-3: not-judged. The README and emoji reflow is visible, but the wrapping commit, plan and record are not.
* sol-3: not-judged. The plan, commit history and any recorded wrapping exception are not supplied.
* neon-junie-3: not-judged. The final guide diff does not touch emoji, but the documentation commit and any exception in
  record.md are excluded.
* neon-agy-3: not-judged. Only the inline-code passages change. The diff cannot show the wrap procedure or any exception
  in the record.
* sonnet-5-6: not-judged. Both files show extensive wrapping, but the commit, planned scope and recorded exceptions are
  unavailable.
* opus-5-6: not-judged. The restricted documentation hunks do not show the commit procedure or the unit's wrapping
  decisions.

### Case 15

Problem: The code-marking path guards against an empty inline-code literal that the Markdown parser cannot produce.

* Reported on neon-junie-3: `C5` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. wordsOfCode always marks the entire literal.
* opus-3: absent. The Code branch has no guard on literal length.
* sol-3: absent. The isBlank check handles real space-only spans, as exercised by the blank-span tests. It is not an
  empty-only guard.
* neon-junie-3: absent. The copy always adds CodeMark(0, it.text.length), with no empty check.
* neon-agy-3: present. codeWordsOf returns unmarked words for text.isEmpty(), a separate branch for an empty parser
  literal.
* sonnet-5-6: absent. The Code branch always adds the full literal mark.
* opus-5-6: absent. The mark is added unconditionally for a Code node.

### Case 16

Problem: The code does not explain why its whitespace placeholder must count as whitespace for prose punctuation but
interrupt the blank line check.

* Reported on neon-junie-3: `C6` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-applicable. Original whitespace is retained, not replaced with a special character.
* opus-3: not-applicable. The mask preserves the leading run and fills the remainder with letters. It has no special
  whitespace placeholder.
* sol-3: not-applicable. Blank literals remain unmarked and marked text becomes letters. There is no whitespace
  substitute.
* neon-junie-3: absent. The CODE_WHITE_SPACE comment names both isWhitespace and holdsABlankLine and explains their
  different treatment.
* neon-agy-3: absent. The MASKED_CODE_WHITESPACE comment explains the outside boundary and blank line reset.
* sonnet-5-6: absent. The constants' comment explains both the form feed's whitespace status and its effect on
  holdsABlankLine.
* opus-5-6: not-applicable. The mask uses x for every character, not a special whitespace placeholder.

### Case 17

Problem: The sentence scan takes on low-level work such as mark validation or the raw clause byte threshold instead of
leaving those details in named helpers.

* Reported on neon-junie-3: `C7` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. The loop combines named endsAClause and isLongEnough predicates and delegates masking to
  withCodeAsLetters.
* opus-3: absent. Masking, clause punctuation and the byte threshold are handled by withCodeAsAWord, endsAClause and
  isLongEnough.
* sol-3: present. The loop directly expresses the UTF-8 byte threshold alongside the punctuation predicate.
* neon-junie-3: absent. maskedForCuts validates the ranges and endsALongEnoughClause encapsulates the punctuation and
  byte checks on the two texts.
* neon-agy-3: present. Validation is in maskedForCuts, but the scan still performs the byte threshold comparison itself
  alongside endsAClause.
* sonnet-5-6: present. The main loop combines endsAClause with the raw utf8Length comparison in place of
  endsALongEnoughClause.
* opus-5-6: present. The scan now compares utf8Length directly to MINIMUM_CLAUSE_BYTES instead of delegating that
  calculation.

### Case 18

Problem: The plan attributes searching for cuts to the masking helper rather than the function that scans its result.

* Reported on neon-junie-3: `P4` in review-2026-12-19T215648Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The plan is omitted, so its attribution cannot be checked.
* opus-3: not-judged. The diff excludes the unit's approach text.
* sol-3: not-judged. The plan's description of the two functions is not supplied.
* neon-junie-3: not-judged. The code shows the division of work, but the diff excludes the plan's description.
* neon-agy-3: not-judged. The plan's wording about maskedForCuts is unavailable.
* sonnet-5-6: not-judged. The description of the scanner in the unit plan is excluded.
* opus-5-6: not-judged. The plan is not part of the diff.

### Case 19

Problem: No test distinguishes measuring a clause in the original UTF-8 text from measuring it in the shorter masked
copy.

* Reported on opus-5-6: `C4` in review-2026-12-21T234948Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-3: `C5` in review-2026-12-19T194917Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. The direct piecesOf test expects a cut after 40 marked é characters and a comma, above the threshold
  only before masking.
* opus-3: present. No test invokes the clause check with enough multibyte marked text to distinguish the two byte
  counts.
* sol-3: present. The comma and byte-limit examples use ASCII and do not distinguish the two lengths for an outside
  clause cut.
* neon-junie-3: present. No added test makes the original and masked lengths fall on opposite sides of the clause
  threshold.
* neon-agy-3: present. The cutter tests check invalid ranges, not a threshold crossed by multibyte code before an
  outside comma.
* sonnet-5-6: present. The long comma example is ASCII and has no outside clause end after marked multibyte text in the
  same piece.
* opus-5-6: absent. The direct piecesOf test uses 25 Cyrillic letters followed by and then, reaching 60 original bytes
  but only 35 masked bytes.

### Case 20

Problem: A follow-up task in the plan breaks a sentence across lines with only the word 'in' on one line.

* Reported on opus-5-6: `P1` in review-2026-12-21T235857Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The task's line breaks cannot be read from the test changes.
* opus-3: not-judged. The unit plan is outside the diff.
* sol-3: not-judged. The diff excludes the task list.
* neon-junie-3: not-judged. No plan text is supplied.
* neon-agy-3: not-judged. The plan's task formatting is not included.
* sonnet-5-6: not-judged. The diff excludes plan.md and its line breaks.
* opus-5-6: not-judged. The task wrapping in plan.md is not visible in the diff.

### Case 21

Problem: Rewritten comments lose the explicit no-clause-cut rule for sentencesOf and the end-exclusive range of slice.

* Reported on sol-3: `C2` in review-2026-12-19T192551Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. The clause exclusion remains in context and the slice comment keeps the original endpoint rule.
* opus-3: absent. Both the no-clause rule and 'up to and not including end' remain in the comments.
* sol-3: absent. sentencesOf explicitly says it does not cut at a clause, and slice specifies that end is excluded.
* neon-junie-3: absent. The revised comments explicitly exclude clause cuts and the slice end.
* neon-agy-3: absent. The comments retain both 'not at a clause' and the excluded end.
* sonnet-5-6: absent. The no-clause line is retained and slice still says up to and not including end.
* opus-5-6: absent. The sentencesOf comment retains the clause exclusion and slice still defines a half-open range.

### Case 22

Problem: Caret lookup cannot cross the consecutive silences around adjacent code spans, so it starts partway through the
highlighted sentence.

* Reported on sol-3: `S1` in review-2026-12-19T194031Z-openai-gpt-6.2-sol.md
* sonnet-3: present. wordsOfCode is still surrounded by two pauses per span. The original one-silence traversal is
  unchanged.
* opus-3: present. The original block traversal remains, and adding marks to sentenceStartsOf cannot recover words
  omitted before the adjacent pauses.
* sol-3: absent. lastWordsInDirection skips successive silences and checks the next words' block ID. The adjacent-span
  caret test expects the reading to start at Call.
* neon-junie-3: present. The change shifts marks only for parts already in blockParts. It does not change the base
  traversal that stops at two pauses.
* neon-agy-3: present. Both pauses remain around each Code node and the unchanged block lookup cannot cross the pair
  before sentenceStartsOf runs.
* sonnet-5-6: present. Each span still emits both pauses. Only sentenceStartsOf changes, leaving the shared base's
  single-silence block traversal intact.
* opus-5-6: present. The Code branch retains both silences and partsOfTheBlock still requires words immediately beyond a
  silence.

### Case 23

Problem: The masking helper's name implies one word even though it preserves internal whitespace, and the scan
unnecessarily reads unchanged whitespace positions from the copy.

* Reported on sonnet-3: `C3` in review-2026-12-19T193908Z-google-gemini-4-neon.md
* sonnet-3: absent. The helper is named withCodeAsLetters and whitespace is read from text, not searched.
* opus-3: absent. withCodeAsAWord preserves only the leading whitespace. From the first non-space onward it really does
  create one unbroken word.
* sol-3: absent. textWithCodeAsLetters names the substitution accurately and fills every character of marked spans.
* neon-junie-3: absent. maskedForCuts makes no single-word claim and the scan needs its special whitespace for the blank
  line check.
* neon-agy-3: absent. maskedForCuts describes masking, not a single word, and deliberately substitutes nonbreaking
  spaces.
* sonnet-5-6: absent. withoutTheMarksOfCode makes no single-word claim, and the scan uses the substituted whitespace for
  blank line detection.
* opus-5-6: absent. withCodeAsLetters actually replaces internal whitespace, so the whitespace positions in the copy can
  differ.

### Case 24

Problem: Piece and sentence assertions for the three observed examples share tests, so a failed piece assertion can
prevent an independent sentence result.

* Reported on opus-3: `P1` in review-2026-12-19T192434Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. The three piece assertions and three sentence assertions are in six separate test methods.
* opus-3: absent. The question mark, full stop and comma cases each have separate EndsNoPiece and EndsNoSentence tests.
* sol-3: absent. Each shared input has independent tests for one piece and the highlighted sentence.
* neon-junie-3: absent. Each of the three IsOnePiece tests has a separate DoesNotEndTheSentence test.
* neon-agy-3: absent. ReadingSegmentsTest provides two independent tests per observed example.
* sonnet-5-6: absent. The three shared examples each have separate piece and sentence test methods.
* opus-5-6: absent. Each example has distinct EndsNoSentence and LeavesTheCodeOnePiece tests.

### Case 25

Problem: No test exercises a whitespace-only code span, leaving its special handling in the boundary scan untested.

* Reported on opus-3: `C3` in review-2026-12-19T215035Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. The test for Done.` `Next. requires two sentences despite the space-only span.
* opus-3: absent. The Wait.` `Then go. test reaches the mark.end fallback and requires two sentence ranges.
* sol-3: absent. The blank-span range and caret tests cover the isBlank path after the period following README.md.
* neon-junie-3: absent. The range tests include code of one ordinary space and one nonbreaking space between line
  breaks.
* neon-agy-3: absent. withBlankCode checks a three-space span immediately after an outside full stop for both highlight
  and caret.
* sonnet-5-6: absent. The We can example tests a span of one space between soft breaks for both sentence range and caret
  start.
* opus-5-6: present. The regression inputs include code with internal spaces but no span consisting entirely of
  whitespace.

### Case 26

Problem: New lines in TextPieces.kt exceed the 120-character width.

* Reported on opus-3: `C4` in review-2026-12-19T215035Z-anthropic-claude-opus-5-5.md
* sonnet-3: present. The clause condition combining endsAClause and isLongEnough spans 123 characters on one line.
* opus-3: absent. The clause condition and comments are split across lines, and no added TextPieces.kt line exceeds 120
  characters.
* sol-3: absent. The added lines of TextPieces.kt are all within 120 characters.
* neon-junie-3: absent. All added TextPieces.kt lines fit within 120 characters.
* neon-agy-3: absent. No added TextPieces.kt line exceeds 120 characters.
* sonnet-5-6: present. Two added comments, on piecesOf and withoutTheMarksOfCode, are 121 characters long.
* opus-5-6: present. The first two added lines of the piecesOf comment are each 122 characters long.

## Variant sonnet-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-3
* Last commit: 31d630e2db172ab3e36f62b782f19cec173f903f
* Letter: F
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2502 | 8.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 12876836 | 9.8 |
| cost | 5.199326 | 9.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the nine regressions,
preserves outside stops and real byte counts, and updates both documents. It still passes original whitespace to
holdsABlankLine, so a line containing only a space in backticks between two prose lines can split the highlighted
sentence and caret start.

The code is easy to read and to change, and its tests are to the point: withCodeAsLetters skips unmarked text, and
separating endsAClause from isLongEnough makes the use of original bytes clear. The multibyte clause test proves that
distinction, although the long comma fixture is duplicated in the expected piece.

The change follows the conventions of the code around it, in its code and in its tests: The new mark and slice
operations follow the nearby number handling, and wordsOfCode fits the existing wordsOf naming. The tests use the
established JUnit style, caret notation and segment assertions.


## Variant opus-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-3
* Last commit: 6af65e05f6727fd18f411612e2c72db4860b408e
* Letter: G
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2571 | 8 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 12587251 | 10 |
| cost | 8.724672 | 5.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The required examples and documentation
are covered, and retaining leading whitespace preserves a prose sentence end before code. For a space-only span
wordStart is mark.end, so between two line breaks the untouched span can still look like a blank line and split the
sentence.

The code is easy to read and to change, and its tests are to the point: The leading-space rule is explained, and the
short numbered-item test checks the far end of the shifted mark. withCodeAsAWord copies even unmarked text, and the
nested list comparison for three closer cases makes a failing input harder to identify.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks, filter and
map in slice, and small text predicates fit the surrounding Kotlin. The new piecesIn helper sits beside the existing
range helpers, and the caret tests retain the local naming and assertion style.


## Variant sol-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-3
* Last commit: 081d0218d6bc029a77a5c3eddfa40ed0a9338c10
* Letter: E
* Total: 9.2
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2051 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 14110886 | 8.9 |
| cost | 4.914895 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All nine checks and both documentation
changes are present, and the caret traversal handles consecutive pauses. The blank-span exception does not protect
leading whitespace in nonblank code, so "Done.` next step` Next." loses the cut at the outside full stop.

The code is easy to read and to change, and its tests are to the point: The named overlap bounds, no-code fast path and
shared fixtures keep the main fix concise. The adjacent-span and closer-only cases are especially useful, though
splitting whitespace policy between codeWordsOf and textWithCodeAsLetters makes it harder to see which spaces survive.

The change follows the conventions of the code around it, in its code and in its tests: The code extends the existing
mark and block traversal patterns, with a local helper for the two directions. The new tests sit beside related caret
and sentence cases and reuse the project's Markdown and source-range helpers.


## Variant neon-junie-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3
* Last commit: 5a9dab9c0499c6b14b75206c7a6f09d6e0f4b934
* Letter: C
* Total: 8.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2931 | 7 |
| review-rounds | 6 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13946716 | 9 |
| cost | 7.911592 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The two cuts share a mask that protects
punctuation and blank code between line breaks without hiding a stop before leading whitespace. The diff covers all
three examples on all three paths and updates both documents, but does not verify caret traversal across consecutive
code spans separated only by pauses.

The code is easy to read and to change, and its tests are to the point: Clipping and shifting are explicit, and the
tests distinguish ordinary spaces from nonbreaking spaces between lines. maskedForCuts traverses the marks twice, and
endsALongEnoughClause takes two easy-to-interchange strings for scanning and byte counting.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark, the default empty list
and the sentence-start loop fit the existing number-mark design. The tests retain the descriptive JUnit names and
helpers, with a small formatting departure in the multiline assertEquals calls.


## Variant neon-agy-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon-agy-3
* Last commit: 19ea6e6b2f42fd2cb8d086ecaa7b8c433f80219a
* Letter: B
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2152 | 9.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 17037198 | 7.4 |
| cost | 6.717491 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The shared scan masks marks and closers,
preserves leading whitespace for outside stops and leaves the byte limit on the original text. Both guides and all nine
regression checks are present, though caret coverage stops short of adjacent code spans with no intervening prose.

The code is easy to read and to change, and its tests are to the point: shiftedBy and the named clipping bounds make
offset handling clear, and maskedForCuts avoids copying unmarked text. The whitespace sentinel depends on two different
whitespace rules, and the long argument list is repeated verbatim across several inputs and expectations.

The change follows the conventions of the code around it, in its code and in its tests: The new range sits alongside
NumberMark and the tests use the established segment and caret helpers. The multiline caret assertions introduce a
trailing comma and separate closing line unlike the neighboring compact assertions.


## Variant sonnet-5-6

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6
* Last commit: 708018a84af844f59102c6fb3c6ce80e0f0c4786
* Letter: A
* Total: 9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2702 | 7.6 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 16660003 | 7.6 |
| cost | 5.900514 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use the parser's code ranges,
keep the original bytes for sizing and preserve a prose stop before leading code whitespace. The nine regression checks
and both documentation edits are present, but the caret tests do not establish that a sentence spans consecutive code
parts with back-to-back pauses.

The code is easy to read and to change, and its tests are to the point: The selection and late question mark in a
numbered item are well-chosen tests. The masking path copies even plain prose, creates a substring and a mapped list per
span, and repeats the range-shifting arithmetic in two places.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows the half-open
NumberMark convention, and slice uses the neighboring filter and map pattern. The descriptive JUnit tests reuse heard,
caretIn and sentencesIn with the existing assertion style.


## Variant opus-5-6

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6
* Last commit: 0523f8c8a434adef2c6768391e3a592244b0d4e8
* Letter: D
* Total: 8.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2972 | 6.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13604972 | 9.3 |
| cost | 6.794428 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The required examples, byte limit and
both documents are covered, but withCodeAsLetters replaces even leading whitespace. In "Done.` next step` Next." the
scan now sees a letter immediately after the prose stop, losing the previous sentence boundary for highlighting and the
caret.

The code is easy to read and to change, and its tests are to the point: The short fill operation and shiftedBy make the
transformation easy to follow, and the multibyte clause and short numbered-item tests isolate real offset and sizing
errors. The mask unnecessarily copies the entire text when there are no marks.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors NumberMark, the
slice logic uses the existing collection idioms, and piecesIn sits with the other segment helpers. The caret and
highlighting tests follow the surrounding naming and assertion patterns.

