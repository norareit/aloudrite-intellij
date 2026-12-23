# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-3, neon-junie-3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | sol-3, neon-junie-3 |
| 3 | 8.8 | sonnet-3 |
| 4 | 8.7 | neon-agy-3 |
| 5 | 8.5 | opus-3 |

## Without each criterion

* Without `time`: neon-junie-3 (differs from the recommended)
* Without `review-rounds`: neon-junie-3 (differs from the recommended)
* Without `open-findings`: sol-3 (differs from the recommended)
* Without `checks`: sol-3, neon-junie-3
* Without `tokens`: sol-3, neon-junie-3
* Without `cost`: neon-junie-3 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-3 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sol-3, neon-junie-3
* Without `The change follows the conventions of the code around it, in its code and in its tests`: neon-junie-3
  (differs from the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-3.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* The variants were cut from: 6d32143ceed4a1ad1865b775553756717efd71f2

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
| 1 | yes | opus-3, neon-agy-3, neon-junie-3, sol-3, sonnet-3 | sol-3 |
| 2 | no | opus-3 | - |
| 3 | yes | opus-3, neon-agy-3, neon-junie-3, sonnet-3 | - |
| 4 | yes | opus-3, sol-3, sonnet-3 | neon-junie-3, neon-agy-3 |
| 5 | yes | opus-3 | - |
| 6 | no | opus-3 | sonnet-3 |
| 7 | yes | neon-agy-3 | - |
| 8 | yes | neon-agy-3, neon-junie-3 | sonnet-3, opus-3, sol-3 |
| 9 | yes | neon-agy-3, neon-junie-3 | sonnet-3, opus-3, sol-3 |
| 10 | no | neon-agy-3, neon-junie-3 | - |
| 11 | no | neon-agy-3 | - |
| 12 | no | neon-junie-3 | - |
| 13 | yes | neon-junie-3 | - |
| 14 | yes | neon-junie-3 | - |
| 15 | yes | neon-junie-3 | - |
| 16 | yes | neon-junie-3 | neon-agy-3 |
| 17 | no | neon-junie-3 | - |
| 18 | no | neon-junie-3 | sonnet-3, opus-3, sol-3, neon-agy-3 |
| 19 | no | neon-junie-3 | - |
| 20 | no | sol-3 | - |
| 21 | yes | sol-3 | sonnet-3, opus-3, neon-junie-3, neon-agy-3 |
| 22 | no | sonnet-3 | opus-3 |
| 23 | no | sonnet-3 | - |
| 24 | no | sonnet-3 | opus-3, sol-3, neon-junie-3, neon-agy-3 |

### Case 1

Problem: Masking the leading whitespace of an inline span, including a span consisting entirely of whitespace, can erase
the sentence break at a preceding prose period.

* Reported on opus-3: `S1` in review-2026-12-19T192434Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-3: `S1` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `S1` in review-2026-12-19T192737Z-openai-gpt-6.2-sol.md
* Reported on sol-3: `S2` in review-2026-12-19T194031Z-openai-gpt-6.2-sol.md
* Reported on sonnet-3: `S1` in review-2026-12-19T192504Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. The loop finds whitespace in the original text, and withCodeAsLetters leaves all whitespace intact.
  Both forms after Done. have regression tests.
* opus-3: absent. withCodeAsAWord starts filling at the first non-whitespace character or at mark.end, preserving both
  kinds of leading space.
* sol-3: present. codeWordsOf exempts blank spans, but textWithCodeAsLetters still overwrites the initial space of a
  nonblank span. In Open `README.md`.` Then` go. the scanner misses the outside period.
* neon-junie-3: absent. CODE_WHITE_SPACE remains visible to isWhitespace even when the entire code span is whitespace.
* neon-agy-3: absent. The scanner recognizes MASKED_CODE_WHITESPACE as whitespace. Both caret and highlight tests cover
  leading and blank spans after the period.

### Case 2

Problem: Piece and highlight assertions for the three observed examples share tests, so a failed piece assertion can
prevent the sentence assertion from running.

* Reported on opus-3: `P1` in review-2026-12-19T192434Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. ReadingSegmentsTest checks pieces and sentences in separate annotated methods for all three
  fixtures.
* opus-3: absent. ReadingSegmentsTest has six separate tests, including independent EndsNoPiece and EndsNoSentence tests
  for the full stop.
* sol-3: absent. The three shared fixtures are each used by two independent tests for pieces and highlighted sentences.
* neon-junie-3: absent. Each example has an IsOnePiece test and a separate DoesNotEndTheSentence test.
* neon-agy-3: absent. The question mark, full stop and commas each have distinct piece and sentence test methods.

### Case 3

Problem: The word join and the block join implement the same translation of both code-mark endpoints independently.

* Reported on opus-3: `C1` in review-2026-12-19T192434Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-3: `C1` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `C1` in review-2026-12-19T192737Z-openai-gpt-6.2-sol.md
* Reported on sonnet-3: `C1` in review-2026-12-19T192504Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. Only shiftedBy computes the two new endpoints for the word and block joins.
* opus-3: absent. CodeMark.shiftedBy adds the character count to both endpoints for both joins.
* sol-3: absent. The internal CodeMark.shiftedBy operation is used for both concatenating words and joining a block.
* neon-junie-3: absent. The two callers supply text.length and passed to the same shiftedBy operation.
* neon-agy-3: absent. PlacedWords.plus and sentenceStartsOf both call CodeMark.shiftedBy with their respective prefix
  lengths.

### Case 4

Problem: The numbered-item tests do not detect a missing code-mark shift when PlacedWords.plus prefixes the code with
the item number.

* Reported on opus-3: `C2` in review-2026-12-19T215035Z-anthropic-claude-opus-5-5.md
* Reported on sol-3: `C1` in review-2026-12-19T192551Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-3: `C4` in review-2026-12-19T194917Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. theMarkOfInlineCodeThatStartsANumberedItemFollowsTheNumber requires 1, a b? c as one piece, exposing
  an unshifted mark.
* opus-3: absent. The added foo? b example puts the question mark beyond an unshifted six-character mark and checks both
  the intact piece and sentence.
* sol-3: absent. The a b? c test requires the whole first piece and sentence. Without the shift, the question mark at
  offset 6 falls outside [0,6).
* neon-junie-3: present. The numbered-item test uses foo? bar, whose question mark at offset 6 remains masked even if
  the eight-character mark starts at zero.
* neon-agy-3: present. The only numbered example uses foo? bar. In 1, foo? bar the unshifted range [0,8) still masks the
  question mark and following space.

### Case 5

Problem: No regression test exercises a code span containing only whitespace, leaving the mask's handling of a span with
no first word untested.

* Reported on opus-3: `C3` in review-2026-12-19T215035Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. aFullStopBeforeInlineCodeOfOneSpaceStillEndsTheSentence checks the two ranges for Done.` `Next.
* opus-3: absent. Wait.` `Then go. exercises the mark.end fallback and must produce two highlighted sentences.
* sol-3: absent. The blank-span highlight and caret tests exercise the isBlank branch of codeWordsOf after a prose
  period.
* neon-junie-3: absent. Separate tests cover a single ordinary space and a single nonbreaking space between line breaks.
  The mask has no first-word fallback.
* neon-agy-3: absent. The withBlankCode fixture checks both the caret start and the highlight after a span of three
  spaces.

### Case 6

Problem: New lines in TextPieces.kt exceed the configured 120-character width.

* Reported on opus-3: `C4` in review-2026-12-19T215035Z-anthropic-claude-opus-5-5.md
* sonnet-3: present. The clause condition combining cutsAtClauses, endsAClause and isLongEnough at E.diff:598 is 123
  characters without the diff prefix.
* opus-3: absent. The new signatures, comments and clause condition in TextPieces.kt are wrapped within 120 characters.
* sol-3: absent. The clause check spans two lines and no TextPieces.kt addition exceeds 120 characters.
* neon-junie-3: absent. The new TextPieces.kt lines fit the width, including the call to endsALongEnoughClause.
* neon-agy-3: absent. No added TextPieces.kt line exceeds 120 characters; the longer additions are in tests.

### Case 7

Problem: Inline code duplicates the construction and source mapping of a placed Markdown literal instead of reusing
wordsOf.

* Reported on neon-agy-3: `C2` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. wordsOfCode calls wordsOf(code.literal, code) rather than rebuilding the source offsets.
* opus-3: absent. The Code branch copies the result of wordsOf and supplies only the code list.
* sol-3: absent. codeWordsOf first calls wordsOf for the literal, including for blank spans.
* neon-junie-3: absent. The Code branch uses wordsOf and adds the mark in a copy of the placed words.
* neon-agy-3: absent. codeWordsOf delegates offsets and block placement to wordsOf before adding a mark.

### Case 8

Problem: Invalid code marks are not validated against their text at the cutting boundary, leaving malformed ranges to be
clipped, ignored or handled by low-level indexing operations.

* Reported on neon-agy-3: `C3` in review-2026-12-19T192500Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `C2` in review-2026-12-19T192737Z-openai-gpt-6.2-sol.md
* sonnet-3: present. The unchecked start until end loop silently skips inverted marks and relies on array indexing for
  out-of-bounds positions.
* opus-3: present. CodeMark has no invariant checks. For an inverted in-bounds range, firstOrNull falls back to mark.end
  and fill silently writes an empty interval.
* sol-3: present. Neither CodeMark nor the cutter checks the range against the input. CharArray.fill can throw on
  invalid bounds, but there is no boundary check identifying the offending code mark and text.
* neon-junie-3: absent. CodeMark requires start in 0..end, and maskedForCuts rejects any end beyond the text before
  masking. Selection clipping is separate.
* neon-agy-3: absent. CodeMark requires a nonnegative start strictly before the end. maskedForCuts rejects ends past
  text.length with the mark and text length in the error.

### Case 9

Problem: A whitespace-only inline span between two soft line breaks can let the scanner count them as a blank line and
split a sentence without a prose terminator.

* Reported on neon-agy-3: `S2` in review-2026-12-19T193208Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `S2` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: present. The scanner takes the whitespace run from text itself. It preserves U+00A0, but the ordinary-space
  version still supplies a blank line to holdsABlankLine.
* opus-3: present. The mask leaves an all-space span untouched and holdsABlankLine receives the original substring.
  U+00A0 survives, but a code span of one ordinary space still leaves newline, space, newline.
* sol-3: present. codeWordsOf leaves blank spans unmarked. Although U+00A0 is not normalized, a span of one ASCII space
  passes straight through to holdsABlankLine between the two newlines.
* neon-junie-3: absent. The blank-line check uses the masked copy with CODE_WHITE_SPACE. The tests require one sentence
  for spans of either U+00A0 or an ordinary space between soft breaks.
* neon-agy-3: absent. All marked whitespace becomes U+00A0 in the substring passed to holdsABlankLine, interrupting the
  blank-line match even for ordinary spaces.

### Case 10

Problem: The plan still describes the initial all-letter mask and omits the later regression coverage and direct cutter
tests from its account of the work.

* Reported on neon-agy-3: `P1` in review-2026-12-19T193208Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-3: `P1` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: not-judged. No plan text is supplied to compare with the whitespace handling and cutter tests.
* opus-3: not-judged. The mask and tests are visible, but the final plan's approach and file list are excluded.
* sol-3: not-judged. The diff does not show how the plan describes the blank-span exception or its tests.
* neon-junie-3: not-judged. The plan is unavailable for comparison with the changed masking logic and tests.
* neon-agy-3: not-judged. The diff shows TextPiecesTest, not whether the plan now lists it or describes the whitespace
  mask.

### Case 11

Problem: The plan attributes the revised masking and validation approach to an earlier experiment on a different
implementation and omits requirement references from added tasks.

* Reported on neon-agy-3: `P2` in review-2026-12-19T193754Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The diff contains neither the plan's historical claims nor its requirement links.
* opus-3: not-judged. The experiment description and task references are not in the diff.
* sol-3: not-judged. The material excludes the plan and the history of the initial experiment.
* neon-junie-3: not-judged. The final mask cannot establish what the plan claims was tried earlier or how its tasks are
  labeled.
* neon-agy-3: not-judged. Neither the plan's account of the trial nor the trial tree is supplied.

### Case 12

Problem: The record omits the required pre-fix regression run or explanation for accepted review repairs.

* Reported on neon-junie-3: `P2` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: not-judged. The supplied tests do not establish which regression runs the implementer logged.
* opus-3: not-judged. The test additions do not show what was recorded about their pre-fix runs.
* sol-3: not-judged. The diff does not include the repair log in record.md.
* neon-junie-3: not-judged. The final record is unavailable, so neither the run entry nor a reason for omitting it can
  be checked.
* neon-agy-3: not-judged. The unit record and its regression entries are excluded.

### Case 13

Problem: The code mask uses a one-character variable name for its character index.

* Reported on neon-junie-3: `C3` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. withCodeAsLetters names the character position index.
* opus-3: absent. The mask uses mark, wordStart and the implicit lambda argument it, not a one-character variable.
* sol-3: absent. The loop uses mark and delegates character replacement to fill without a one-character index.
* neon-junie-3: absent. maskedForCuts iterates with for (index in mark.start until mark.end).
* neon-agy-3: absent. The inner masking loop names the position index.

### Case 14

Problem: A repair commit combines a behavior-preserving offset refactoring with changes to whitespace handling and range
rejection.

* Reported on neon-junie-3: `C4` in review-2026-12-19T193615Z-openai-gpt-6.2-sol.md
* sonnet-3: not-judged. The cumulative patch does not identify which changes were committed together.
* opus-3: not-judged. The aggregate diff cannot show which edits accompanied the extraction of shiftedBy.
* sol-3: not-judged. The final sources do not show whether a refactoring shared a commit with a behavior change.
* neon-junie-3: not-judged. No individual repair commit or recorded exception is included in the diff.
* neon-agy-3: not-judged. The diff contains the final refactoring and behavior, not their commit boundaries.

### Case 15

Problem: The documentation commit leaves the README unwrapped while rewrapping unrelated guide content beyond the plan,
without a recorded exception.

* Reported on neon-junie-3: `P3` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The README and emoji entry both have reflow hunks, but the plan, commit sequence and record
  needed to assess the reported process violation are missing.
* opus-3: not-judged. Both the README and the emoji entry show wrapping changes, but the commit, planned scope and wrap
  decisions are not supplied.
* sol-3: not-judged. The two documentation hunks do not show the pre-commit wrapping procedure, plan or recorded
  decisions.
* neon-junie-3: not-judged. Only the inline-code guide entry changes in the final diff. The documentation commit and
  record of any exception for the README are excluded.
* neon-agy-3: not-judged. The final document edits are local. The diff cannot establish the wrapping step or any
  recorded exception for pre-existing lines.

### Case 16

Problem: The Markdown placement code guards against an empty inline code literal that the parser cannot produce.

* Reported on neon-junie-3: `C5` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. wordsOfCode always adds CodeMark(0, code.literal.length).
* opus-3: absent. The Code branch adds a mark spanning inline.literal.length unconditionally.
* sol-3: absent. isBlank handles real, nonempty whitespace-only spans, as exercised by the blank-span tests. It is not
  an empty-only guard.
* neon-junie-3: absent. The result of wordsOf is marked directly, with no empty-literal condition.
* neon-agy-3: present. codeWordsOf checks text.isEmpty() and returns unmarked words for that unreachable parser case.

### Case 17

Problem: The code does not explain why a nonbreaking space is needed to preserve prose breaks without bridging a blank
line.

* Reported on neon-junie-3: `C6` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-applicable. The mask changes only non-whitespace characters and introduces no whitespace substitute.
* opus-3: not-applicable. The mask retains original leading whitespace rather than substituting a nonbreaking space.
* sol-3: not-applicable. Marked ranges are filled with letters; there is no nonbreaking-space placeholder.
* neon-junie-3: absent. The CODE_WHITE_SPACE comment explains the different treatment of U+00A0 by isWhitespace and
  holdsABlankLine.
* neon-agy-3: absent. The comment on MASKED_CODE_WHITESPACE explains both recognition after outside punctuation and
  resetting holdsABlankLine.

### Case 18

Problem: The sentence scanner takes on mark validation or the combined clause-end and byte-threshold decision instead of
keeping that work in dedicated helpers.

* Reported on neon-junie-3: `C7` in review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md
* sonnet-3: present. The loop combines endsAClause and isLongEnough on different strings in a single long condition
  where the combined clause helper used to be.
* opus-3: present. The loop now combines endsAClause on searched with isLongEnough on text. The individual operations
  are named, but their combined decision moved out of endsALongEnoughClause.
* sol-3: present. The scan loop now tests endsAClause and compares utf8Length with MINIMUM_CLAUSE_BYTES directly instead
  of delegating the combined test.
* neon-junie-3: absent. maskedForCuts validates the ranges, and endsALongEnoughClause takes both texts and encapsulates
  the punctuation and byte checks.
* neon-agy-3: present. Validation is in maskedForCuts, but the scanner itself combines endsAClause with a raw utf8Length
  comparison to MINIMUM_CLAUSE_BYTES.

### Case 19

Problem: The plan wrongly attributes the search for cut positions to the masking helper rather than the sentence and
block scanner.

* Reported on neon-junie-3: `P4` in review-2026-12-19T215648Z-anthropic-claude-opus-5-5.md
* sonnet-3: not-judged. The final plan is unavailable to check which function it says finds the cuts.
* opus-3: not-judged. The implementation shows the two functions but not the plan's description of their roles.
* sol-3: not-judged. The plan's account of textWithCodeAsLetters and its caller is not visible.
* neon-junie-3: not-judged. The diff shows which function scans the copy but excludes the disputed wording in plan.md.
* neon-agy-3: not-judged. The plan passage describing maskedForCuts is not supplied.

### Case 20

Problem: Rewritten comments lose the guarantees that sentences are not cut at clauses and that a word slice excludes its
end offset.

* Reported on sol-3: `C2` in review-2026-12-19T192551Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. The old no-clause wording is intact, and the slice comment preserves both range endpoints' meaning.
* opus-3: absent. The sentencesOf comment retains 'not at a clause' and slice retains 'up to and not including end'.
* sol-3: absent. sentencesOf explicitly says it does not cut at a clause, and slice explicitly excludes end.
* neon-junie-3: absent. The new comments still specify no clause cut and an exclusive slice end.
* neon-agy-3: absent. Both the clause exclusion and the half-open slice description remain in the expanded comments.

### Case 21

Problem: Caret lookup stops at successive pauses between adjacent inline code spans and starts too late, even though the
highlight covers the whole sentence.

* Reported on sol-3: `S1` in review-2026-12-19T194031Z-openai-gpt-6.2-sol.md
* sonnet-3: present. The diff preserves both pauses around each span and changes neither the one-silence block traversal
  nor the caret path before the join.
* opus-3: present. Each Code node still adds two surrounding pauses. Only sentenceStartsOf changes in Sentences.kt,
  leaving the original single-pause limit in partsOfTheBlock.
* sol-3: absent. lastWordsInDirection skips any run of PlacedSilence and checks the next block ID. The adjacent-span
  test requires a caret in wait to start at Call.
* neon-junie-3: present. The only block-related edit adds marks to already collected words. The original walk still
  requires words immediately beyond a single silence.
* neon-agy-3: present. The Code branch keeps both pauses and the block walk is unchanged. Shifting marks in
  sentenceStartsOf cannot recover the words excluded by two consecutive pauses.

### Case 22

Problem: The masking helper allocates a full copy for ordinary prose even when there are no code marks.

* Reported on sonnet-3: `C2` in review-2026-12-19T192504Z-openai-gpt-6.2-sol.md
* sonnet-3: absent. withCodeAsLetters bypasses the character array and string construction for unmarked text.
* opus-3: present. withCodeAsAWord always calls text.toCharArray() and String(characters), even when the mark loop is
  empty.
* sol-3: absent. textWithCodeAsLetters immediately returns the input string when code.isEmpty().
* neon-junie-3: absent. The empty-list return precedes text.toCharArray() in maskedForCuts.
* neon-agy-3: absent. maskedForCuts returns text for an empty list before creating the array.

### Case 23

Problem: A helper name suggests that code becomes one word although internal whitespace survives, and the scan obscures
that whitespace positions have not changed.

* Reported on sonnet-3: `C3` in review-2026-12-19T193908Z-google-gemini-4-neon.md
* sonnet-3: absent. The helper is named withCodeAsLetters and the loop reads whitespace from text, using searched for
  punctuation.
* opus-3: absent. withCodeAsAWord really does replace every character from the first non-space through the end,
  including internal spaces. The scanner needs that copy.
* sol-3: absent. textWithCodeAsLetters fills whole marked ranges with letters, so the whitespace positions in the copy
  can genuinely differ.
* neon-junie-3: absent. maskedForCuts is named for its purpose and the CODE_WHITE_SPACE comment explains why the scanner
  uses the copy.
* neon-agy-3: absent. maskedForCuts makes no one-word claim and documents the whitespace substitution used for
  blank-line detection.

### Case 24

Problem: No test distinguishes measuring clause length in the original UTF-8 text from measuring it in the masked copy.

* Reported on sonnet-3: `C5` in review-2026-12-19T194917Z-anthropic-claude-opus-5-5.md
* sonnet-3: absent. TextPiecesTest marks forty é characters before an outside comma and expects a split. The original
  exceeds 60 bytes while the letter mask does not.
* opus-3: present. The long-code tests use ASCII with commas inside the mark. None tests isLongEnough with multibyte
  marked text before an outside clause end.
* sol-3: present. The comma and byte-limit fixtures use ASCII, and no direct test puts an outside comma after multibyte
  code in the same piece.
* neon-junie-3: present. endsALongEnoughClause receives both strings, but the new cutter tests cover range validation,
  not a byte threshold that distinguishes them.
* neon-agy-3: present. The direct cutter tests reject invalid ranges only. No valid marked clause makes utf8Length
  differ across the threshold depending on the string measured.

## Variant sonnet-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-3
* Last commit: 31d630e2db172ab3e36f62b782f19cec173f903f
* Letter: E
* Total: 8.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2502 | 8.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 12876836 | 9.8 |
| cost | 5.199326 | 9.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The punctuation mask, original-byte
calculation, nine regression checks and documentation address the reported cases. The whitespace scan and
holdsABlankLine still use unmodified text, so a space-only code span between two soft line breaks can still turn Alpha
` `
Beta. into two sentences.

The code is easy to read and to change, and its tests are to the point: The masking helper has a plain-text fast path,
and the test using forty accented letters directly distinguishes UTF-8 bytes from placeholder length. The long comma
argument list is still duplicated across the shared fixture, expected piece and caret test.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks, filter/map
slicing and descriptive tests fit the surrounding Kotlin. The new TextPiecesTest case comes after the private checking
helper rather than keeping the tests together before that helper.


## Variant opus-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-3
* Last commit: 6af65e05f6727fd18f411612e2c72db4860b408e
* Letter: A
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

Every requirement of the spec is met, and nothing it does not ask for is built: The marks reach both cuts, the tests
cover all nine requested outcomes, and both documents state the rule. But withCodeAsAWord leaves a space-only span
untouched, so in Alpha
` `
Beta. the joined text still presents a blank line to holdsABlankLine and can split one sentence.

The code is easy to read and to change, and its tests are to the point: Separating the searched text from the original
makes the byte calculation easy to follow, and the caret tests use an introduction to rule out a whole-file fallback.
The masking helper unnecessarily copies even plain prose, and the two numbered-item tests repeat much of the same setup
and checking.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open offsets and the existing filter/map style in slice. The new tests use the surrounding descriptive JUnit names,
heard and caretIn helpers, and source-range assertions through sentencesIn.


## Variant sol-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-3
* Last commit: 081d0218d6bc029a77a5c3eddfa40ed0a9338c10
* Letter: D
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2051 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 14110886 | 8.9 |
| cost | 4.914895 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change covers the requested cuts,
tests and documentation and handles consecutive pauses for caret lookup. But textWithCodeAsLetters masks the leading
space of nonblank code too, so in Open `README.md`.` Then` go. the outside full stop loses its following whitespace and
no longer ends the sentence.

The code is easy to read and to change, and its tests are to the point: The shared fixtures keep the nine regression
checks concise, and the adjacent-span and closer-only cases test distinct failure modes. The blank-span exception in
codeWordsOf puts part of the whitespace policy in Markdown conversion and the rest in the cutting helper, making their
interaction harder to change.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows the existing
half-open mark model, and lastWordsInDirection retains the use of local helpers for block traversal. The tests sit
beside related cases and use the existing caret, selection and highlight helpers with descriptive names.


## Variant neon-junie-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3
* Last commit: b6625028c04ea4b4b266fbab2e8559fbcebdcde3
* Letter: C
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2931 | 7 |
| review-rounds | 6 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13946716 | 9 |
| cost | 7.911592 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The shared scan protects punctuation and
closers, keeps prose boundaries and measures original bytes, with all requested regressions and documentation present.
Consecutive Code nodes still produce back-to-back silences, and the sentence fix works only within the block parts
already supplied to it, leaving the caret path across those pauses uncovered.

The code is easy to read and to change, and its tests are to the point: The clause helper keeps the distinction between
scanned punctuation and actual byte length explicit, and separate tests isolate leading spaces, blank lines and closing
marks. The long argument list is repeated in several tests, and maskedForCuts walks the marks separately for validation
and replacement.

The change follows the conventions of the code around it, in its code and in its tests: The change extends the existing
mark and block-offset patterns and keeps the descriptive JUnit cases in the corresponding test classes. The boolean
whitespace assertion uses assertEquals(true, ...) instead of the assertTrue style available in the surrounding test
suite.


## Variant neon-agy-3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon-agy-3
* Last commit: 19ea6e6b2f42fd2cb8d086ecaa7b8c433f80219a
* Letter: B
* Total: 8.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2152 | 9.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 17037198 | 7.4 |
| cost | 6.717491 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use the marks, preserve
original bytes and handle leading white space, and the three examples and both documentation changes are covered. Each
Code still contributes a pause on both sides, and the change to sentenceStartsOf only acts on already collected block
parts, leaving caret continuity across adjacent spans with consecutive pauses unaddressed.

The code is easy to read and to change, and its tests are to the point: The mask explains why a non-breaking space
preserves an outside sentence end without creating a blank line, and the tests check both effects. The long comma
example is copied repeatedly in inputs and expectations, and three assertions exercise the same out-of-bounds check
through forwarding functions.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark sits alongside
NumberMark, the offset accumulation uses the existing passed loop, and the tests reuse the established segment and caret
helpers. The whitespace check uses assertEquals(true, ...) rather than the direct JUnit assertTrue idiom visible in the
test suite.

