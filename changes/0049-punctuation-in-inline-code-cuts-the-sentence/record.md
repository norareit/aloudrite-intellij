---
kind: bug
status: implemented
timestamp: 2026-12-15T11:54:34Z
---

# 0049 Punctuation in inline code cuts the sentence

## Log

- 2026-12-15T11:55:11Z [human] asked for a bug unit for punctuation inside inline code that ends a sentence or a clause,
  found while discussing how inline code of one word is read, and decided that abbreviations such as "e.g." stay out of
  it
- 2026-12-15T11:55:11Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, in the main session on the Linux host,
  on `master` at `825e6bf`, read `process.md`, the standards and `roles/specifier.md` of the installed kit. Made the
  unit a bug, numbered 0049 after 0048. Reproduced the wrong cuts of pieces and sentences by printing the plugin's own
  cut of three sentences in a test class removed afterwards, and wrote the root cause from that and from the code. The
  steps in the IDE follow from the cut and were not tried. The status is `draft`
- 2026-12-15T12:48:37Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `9a88a8c`. Findings F1, F2, F3, F4, F5 and F6 are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence/spec-review-2026-12-15T124817Z-openai-gpt-6.3-astra.md`.
  Checked the cuts and caret starts in core. Could not check the highlights or button presses in a running IDE.
- 2026-12-15T12:55:51Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, fixed the six findings of the spec
  review, none of which needed a decision of the human. F1: the non-goal now says that a sentence end directly after
  inline code is a piece of its own and a clause end stays with the words after it. F2: the decision on the limit of a
  piece no longer rests on the crash seen with sherpa-onnx 1.13.8, and leaves whether the limit is still needed outside
  the unit. F3: R4 asks a failure before the fix only of the cuts that are wrong today, and names them. F4: the root
  cause says that inline code shares its part with the number of a list item that it starts. F5: the decision on code
  blocks says that their sentence is the whole block. F6: R5 names the two descriptions without their paths. R2 now
  names the limit of a piece, as the decision does. The spec grew from 1,196 to 1,363 words. The status stays `draft`
- 2026-12-15T12:57:01Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `7a8e970` as a delta from `9a88a8c`. Findings F7 and F8 are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence/spec-review-2026-12-15T125644Z-openai-gpt-6.3-astra.md`.
  Could not verify decisions made outside the record.
- 2026-12-15T12:59:56Z [human] decided that the findings F1 to F7 of the spec reviews are fixed as the specifier
  proposed: F1 to F6 as they were applied in `6e98743`, and F7 as proposed
- 2026-12-15T12:59:56Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, fixed F7: the decision on the limit of
  a piece says that the crash of unit 0006 ended the process of a trial under Gradle, and would have ended the IDE, not
  that it ended the IDE. Settled F8 by the decision of the human above: the earlier entry that none of F1 to F6 needed a
  decision of the human was wrong, since the human decides each finding of a spec review. The status stays `draft`
- 2026-12-15T13:00:07Z [human] approved the spec. The status is `approved`
- 2026-12-19T12:42:32Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote `plan.md` against `61f2ca7`, since
  the fix takes regression tests, a change in five files and two descriptions. Tried the approach on that tree and took
  it out again: the three sentences of the spec came out as it asks, and the existing tests of both modules passed
  unchanged with the models in place. The status stays `approved`
- 2026-12-19T19:13:25Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, began the work.
  The status is `in-progress`
- 2026-12-19T19:21:34Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, at `2e2dc1d`,
  before the fix, `./gradlew :core:test` failed in the 13 expected regression tests (11 in `ReadingSegmentsTest` and 2
  in `PartOfTheFileTest`) and passed the 5 tests that guard cuts already right. Updated the selection test expectation
  from "two. three" to "two. three," in `ReadingSegmentsTest.kt` and `plan.md` because `wordEnd` includes the comma
  attached to "three". After applying the fix across `PlacedPart.kt`, `SpokenMarkdown.kt`, `TextPieces.kt`,
  `ReadingSegments.kt` and `Sentences.kt`, `./gradlew :core:test` passed all 627 tests (0 failed, 7 skipped)
- 2026-12-19T19:24:41Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, updated
  `README.md` and `docs/reading-markdown.md` in `6a0f14f`. On `6a0f14f`, `./gradlew test --rerun` passed with the speech
  and aligner models in place: 627 tests in `core` (0 failed, 7 measurement tests skipped) and 539 tests in the plugin
  (0 failed, `RealModelDownloadTest` skipped), and `./gradlew buildPlugin` succeeded. Did not run `./gradlew runIde` in
  the sandbox; the steps to reproduce in the spec are left for the developer to check in the IDE on Linux x64. Status
  stays `in-progress`
- 2026-12-19T19:28:18Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `neon-junie-3`, reviewed the unit
  at `d1d9bfd` as a full review. Returned `S1`, `C1` and `C2`. Blocking findings: `S1`, `C1`, `C2`. The findings are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3/review-2026-12-19T192737Z-openai-gpt-6.2-sol.md`.
  Did not verify the highlights or caret start in a running IDE
- 2026-12-19T19:33:56Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, fixed findings
  `S1`, `C1` and `C2` from the review of `d1d9bfd`, accepted by the definition of the orchestrator. S1: `maskedForCuts`
  in `TextPieces.kt` now replaces whitespace inside inline code with a space instead of a letter so that a sentence end
  directly before inline code starting with whitespace still ends the sentence, with regression tests for the highlight
  range in `ReadingSegmentsTest.kt` and the caret start in `PartOfTheFileTest.kt`. C1: added `CodeMark.shiftedBy` in
  `PlacedPart.kt` and used it in both `PlacedWords.plus` and `Sentences.kt`. C2: `CodeMark` now rejects negative or
  inverted bounds at construction, `piecesAtSentencesAndBlocks` rejects marks extending past the text, and
  `maskedForCuts` no longer clamps ranges, with tests in `TextPiecesTest.kt`. `./gradlew test --rerun` passed with the
  speech and aligner models in place (631 tests in `core`, 0 failed, 7 measurement tests skipped; 539 tests in the
  plugin, 0 failed, `RealModelDownloadTest` skipped) and `./gradlew buildPlugin` succeeded. Status stays `in-progress`
- 2026-12-19T19:36:50Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `neon-junie-3`, reviewed the unit
  at `f6806e8` as a delta review from `d1d9bfd`. Returned `S2`, `P1`, `P2`, `C3` and `C4`. Blocking findings: `S2`,
  `C3`, `C4`. The findings are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3/review-2026-12-19T193615Z-openai-gpt-6.2-sol.md`.
  Did not verify the highlights or caret start in a running IDE
- 2026-12-19T19:43:40Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `S1` and `C2`: at `d1d9bfd`, with the test files from `f6806e8` and without the fix, `ReadingSegmentsTest` failed
  in 1 test (`aSentenceEndBeforeInlineCodeStartingWithASpaceStillEndsTheSentence`), `PartOfTheFileTest` failed in 1 test
  (`aCaretInInlineCodeStartingWithASpaceAfterAFullStopStartsAtThatSentence`) and `TextPiecesTest` failed in 2 tests
  (`anInvalidCodeMarkIsRejected` and `aCodeMarkPastTheEndOfTheTextIsRejected`)
- 2026-12-19T19:43:40Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `C1`: none, extracting `CodeMark.shiftedBy` is a behavior-preserving refactoring
- 2026-12-19T19:43:40Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `S2`: at `258a936`, without the fix, `ReadingSegmentsTest` failed in 2 tests
  (`inlineCodeWithANonbreakingSpaceBetweenLineBreaksDoesNotCutTheSentence` and
  `inlineCodeWithASpaceBetweenLineBreaksDoesNotCutTheSentence`) and `PartOfTheFileTest` failed in 1 test
  (`aCaretAfterInlineCodeWithANonbreakingSpaceBetweenLineBreaksStartsAtTheSentence`)
- 2026-12-19T19:43:40Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `C3`: none, renaming the loop index `i` to `index` in `maskedForCuts` is a behavior-preserving refactoring
- 2026-12-19T19:43:40Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, proposed to
  decline `C4`: `f6806e8` is already committed and named by `record.md` and the review file, so splitting it would
  require rewriting branch history and invalidating those commit references; new commits in this round keep refactoring
  and behavior separate
- 2026-12-19T19:43:41Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, fixed findings
  `S2`, `P1`, `P2` and `C3` from the delta review of `f6806e8`, accepted by the definition of the orchestrator, and
  proposed to decline `C4`. S2: `maskedForCuts` in `TextPieces.kt` now masks white space inside inline code to a
  nonbreaking space (`\u00a0`) in `59978cf` so a sentence end directly before code starting with white space still ends
  the sentence while code white space cannot form a blank line, with regression tests in `258a936`. C3: renamed the mask
  loop index `i` to `index` in `TextPieces.kt` in a separate refactoring commit `ee71957`. P1: updated `plan.md` to
  match the mask, `TextPiecesTest.kt` and the review tasks. P2: added the missing `regression run of` entries above for
  `S1`, `C1` and `C2` as well as `S2` and `C3`. On `ee71957`, `./gradlew test --rerun` passed with the speech and
  aligner models in place (634 tests in `core`, 0 failed, 7 measurement tests skipped; 539 tests in the plugin, 0
  failed, `RealModelDownloadTest` skipped) and `./gradlew buildPlugin` succeeded. Status stays `in-progress`
- 2026-12-19T21:46:31Z [human] on the variant `neon-junie-3`, decided the proposed decline of `C4`: declined
- 2026-12-19T21:51:11Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `neon-junie-3`, reviewed
  the unit at `8fb63b6` as a full review. Returned `P3`, `C5`, `C6` and `C7`. Blocking findings: `P3`, `C5`. The
  findings are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3/review-2026-12-19T215106Z-anthropic-claude-opus-5-5.md`.
  Did not verify the highlights or the start from the caret in a running IDE
- 2026-12-19T21:54:39Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `C5`, `C6` and `C7`: none, removing the unreachable empty-code guard in `SpokenMarkdown.kt`, documenting
  `CODE_WHITE_SPACE` and extracting `endsALongEnoughClause` with validation in `maskedForCuts` in `TextPieces.kt` are
  behavior-preserving refactorings
- 2026-12-19T21:54:39Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `P3`: none, documentation formatting only; pre-existing unwrapped lines outside the unit in `README.md` and
  `docs/reading-markdown.md` stay untouched so the bugfix diff stays scoped to the unit as `plan.md` requires
- 2026-12-19T21:54:40Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, fixed findings
  `P3`, `C5`, `C6` and `C7` from the full review of `8fb63b6`, accepted by the definition of the orchestrator. C5, C6
  and C7 (`5646a61`): removed the unreachable empty-code guard in `SpokenMarkdown.kt`, added a comment on
  `CODE_WHITE_SPACE` in `TextPieces.kt`, moved `CodeMark` bounds validation into `maskedForCuts`, and restored
  `endsALongEnoughClause` taking both texts with all lines within 120 characters. P3 (`7c54314`): restored the two
  unrelated emoji lines in `docs/reading-markdown.md` so the diff against `eadd6bd` touches only "Inline code", and
  recorded above that pre-existing unwrapped lines outside the unit in `README.md` and `docs/reading-markdown.md` stay
  untouched. Updated `plan.md` to match. On `5646a61`, `./gradlew test --rerun` passed with the speech and aligner
  models in place (634 tests in `core`, 0 failed, 7 measurement tests skipped; 539 tests in the plugin, 0 failed,
  `RealModelDownloadTest` skipped) and `./gradlew buildPlugin` succeeded. Status stays `in-progress`
- 2026-12-19T21:56:48Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `neon-junie-3`, reviewed
  the unit at `236d261` as a delta review from `8fb63b6`. Returned `P4`. Blocking findings: none. The findings are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3/review-2026-12-19T215648Z-anthropic-claude-opus-5-5.md`.
  Did not verify the highlights or the start from the caret in a running IDE
- 2026-12-19T21:57:31Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, regression run
  of `P4`: none, plan wording only
- 2026-12-19T21:57:31Z [Junie, google/gemini-4-neon] as the implementer, on the variant `neon-junie-3`, fixed finding
  `P4` from the delta review of `236d261`, accepted by the definition of the orchestrator: named
  `piecesAtSentencesAndBlocks` as what scans the masked copy in `plan.md` and added the review task. No code, tests, or
  product documentation changed since `5646a61` (verified earlier with `./gradlew test --rerun` and
  `./gradlew buildPlugin`). Status stays `in-progress`
- 2026-12-19T22:02:16Z [Antigravity CLI, google/gemini-4-neon] as the reviewer, on the variant `neon-junie-3`, reviewed
  the unit at `6600d5a` as a full review. Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3/review-2026-12-19T220152Z-google-gemini-4-neon.md`.
  Did not verify the highlights or the start from the caret in a running IDE
- 2026-12-19T22:03:30Z [Antigravity CLI, google/gemini-4-neon] as the reviewer, on the variant `neon-junie-3`, reviewed
  the unit at `2c47ad8` as a delta review from `6600d5a`. Returned no findings. Blocking findings: none. The findings
  are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-3/review-2026-12-19T220315Z-google-gemini-4-neon.md`.
  Did not verify the highlights or the start from the caret in a running IDE
- 2026-12-19T23:55:53Z [human] set the unit to implemented, on the review at `2c47ad8`. The status is `implemented`

## Amendments
