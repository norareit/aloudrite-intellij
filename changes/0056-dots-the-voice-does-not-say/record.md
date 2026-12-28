---
kind: bug
status: implemented
timestamp: 2026-12-26T07:16:36Z
---

# 0056 Dots that the voice does not say

## Log

- 2026-12-26T07:16:37Z [human] asked for a test of the released version 1.1.1 on paths with several dots, and for a unit
  if it is affected, with a pointer to the variants of unit 0054 that fix it
- 2026-12-26T07:16:37Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, in the main session on the Linux host,
  wrote `spec.md`. Reproduced the fault on the code of version 1.1.1 with the real engine and aligner, by test classes
  in a temporary copy outside the project, and read what the voice says for dots from the phonemes that the plugin hands
  the engine. Ran 18 examples through the 35 variants of the five runs of unit 0054, and 19 more through five of them.
  Did not look at the highlight in
  the IDE. BTR1 and BTR2 are undecided. The status is `draft`
- 2026-12-28T14:36:42Z [human] declined BTR1 and BTR2. Both stay out of the unit
- 2026-12-28T14:49:40Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `33ebe66d3898b70a93fcdd3f3d8d3567c6fb090e`. Findings F1, F2, F3, F4 and F5 are in
  `.reviews/0056-dots-the-voice-does-not-say/spec-review-2026-12-28T144916Z-openai-gpt-6.3-astra.md`. Checked the six
  sentences with the real engine and aligner. Could not verify the exact historical measurements, the ranking across all
  35 variants or the highlight in the IDE.
- 2026-12-28T15:03:34Z [human] decided the findings of the spec review: to fix F1, F2 and F5, to record F3 as a
  limitation, and to move the dot that stands alone to "Beyond the request" as BTR3 for F4 and decline it
- 2026-12-28T15:03:35Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, in the main session on the Linux
  host, revised `spec.md`. F1: the row on dots after a dot already said also passes over one or two dots in a row, with
  `../../../bin` and a path with backslashes among its examples. F2: two rows on two dots that end a word, read from the
  phonemes that the plugin hands the engine for 39 sentences, by a test class in a temporary copy outside the project,
  and the sentence of the reviewer in place of the sixth of "Observed behavior". F3: a limitation among the decisions.
  F4: BTR3, declined, which took requirement 4 with it, so that requirements 5 to 9 are now 4 to 8. F5: the decision on
  the variants only says where a working rule is. Measured no times. The spec has 1,974 words, against 1,672 before. The
  status is `draft`
- 2026-12-28T15:11:38Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `1ee44e2b5d6cf7c7fcb46d0fb1204d6086a62f10` as a delta from `33ebe66d3898b70a93fcdd3f3d8d3567c6fb090e`. Findings F6,
  F7, F8 and F9 are in
  `.reviews/0056-dots-the-voice-does-not-say/spec-review-2026-12-28T151114Z-openai-gpt-6.3-astra.md`. Checked the
  changed examples with the real engine and compared starts with the real aligner. Could not verify the full set of
  inputs of the temporary 39-sentence probe.
- 2026-12-28T15:18:32Z [human] approved fixing F6, F7, F8 and F9 of the delta spec review
- 2026-12-28T15:18:33Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, in the main session on the Linux
  host, revised `spec.md`. F6: the row on two dots that end a word holds only those that stand alone or directly follow
  a slash or a backslash, with `cp lib.. dest` and `cp v2.. dest` among the silent examples, read from the phonemes of 9
  more sentences in the same way as before. F7: the time of the reviewer at 1.5× for the sixth sentence. F8: the
  decision for a rule on characters names the limitation as its exception. F9: the example of the non-goal is
  `git add . && git commit`. Measured no times. The spec has 2,030 words. The status is `draft`
- 2026-12-28T15:20:59Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `8dbf0826883fb05da060352fb711e4fdb757cabc` as a delta from `1ee44e2b5d6cf7c7fcb46d0fb1204d6086a62f10`. Finding F10 is
  in `.reviews/0056-dots-the-voice-does-not-say/spec-review-2026-12-28T152038Z-openai-gpt-6.3-astra.md`. Checked
  phonemes and compared starts with the real engine and aligner. Could not verify the full input list of the temporary
  nine-sentence probe.
- 2026-12-28T15:23:14Z [human] decided F10 of the second delta spec review: to record it as a limitation and keep only
  the pair of dots that is a word of its own
- 2026-12-28T15:23:15Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, in the main session on the Linux
  host, revised `spec.md`. F10: the rows on two dots hold only a pair that is a word of its own, and a limitation among
  the decisions says that a pair that ends a longer word is given nothing as in version 1.1.1, with the paths where the
  voice says it and where not. Read no phonemes and measured no times for it. The spec has 2,133 words. The status is
  `draft`
- 2026-12-28T15:23:40Z [human] approved the spec. The status is `approved`
- 2026-12-28T15:27:33Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote `plan.md` against the tree at
  `f3159c2`. The dot rule moves to a new module that judges a run of dots as one and follows a chain of dots over
  slashes and backslashes, and the words on either side of a word are given to it for the pair that is a word of its
  own. The speech model is not in its folder in this sandbox, so the implementer puts it in place before the real tests.
  The status is `approved`
- 2026-12-28T15:28:01Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, began the work. The status is
  `in-progress`
- 2026-12-28T15:38:00Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, built the fix in commits 13b0ce0
  (tests without the aligner), f7542c0 (real engine and aligner tests) and the two after them. At f7542c0, without the
  fix, the tests of unit 0056 failed: 2 in `AlignerWordsTest` and 3 in `RealAlignerTimesTest` (R2 at 1.5×, R3 at both
  speeds), with the fp32 model in place and none skipped. The model was already in its folder. Added to the plan, as a
  deviation, that `saidDotRuns` takes tokens and not their texts. On the final tree `./gradlew test` passed, including
  both real test classes with none skipped (the measurement classes skip by design). Checked no file of `HeardWord`,
  `ReadingSegments`, `SpokenMarkdown` or the estimate changed. Did not look at the highlight in the IDE. The status is
  `in-progress`
- 2026-12-28T15:42:08Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at
  `e252fa5ff12a287e6d75ec97b8b456db66f3a5ff` as a full review. Returned `S1`, `S2` and `C1`. Blocking findings: `S1`,
  `S2`, `C1`. The findings are in
  `.reviews/0056-dots-the-voice-does-not-say/review-2026-12-28T154125Z-openai-gpt-6.2-sol.md`. Both Gradle suites passed
  with both real aligner test classes running unskipped. Confirmed the five expected failures before the fix at
  `f7542c0`. Did not verify the highlight in the running IDE or the historical ranking of the unpublished variants.
- 2026-12-28T15:45:31Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, accepted `S1`, `S2` and `C1` of
  the last review, as the definition of the orchestrator accepts findings the implementer agrees with, and not as a
  decision of the human. `S1`: a pair of dots that opens inline code is judged by the word after it alone. `S2`:
  punctuation at the edge of a neighbouring word no longer hides that it is one letter. `C1`: the white-space test of
  each gap between words is made once. Fixed in 8ee271a
- 2026-12-28T15:45:31Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, regression run of `S1` and `S2`:
  at bd9b71f, without the fix, `AlignerWordsTest` failed in 2 tests
- 2026-12-28T15:45:32Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, regression run of `C1`: none, as
  the change to one computation of the gap leaves every output as it was, so no test can fail without it. On the final
  tree `./gradlew test` passed, with the real aligner tests not skipped. The status is `in-progress`
- 2026-12-28T15:48:38Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at
  `1d300e442d26b9894367f8187b71190c4f0781b8` as a delta review from `e252fa5ff12a287e6d75ec97b8b456db66f3a5ff`. Returned
  `S3` and `P1`. Blocking findings: `S3`. The findings are in
  `.reviews/0056-dots-the-voice-does-not-say/review-2026-12-28T154753Z-openai-gpt-6.2-sol.md`. Both Gradle suites passed
  with both real aligner test classes running unskipped. Confirmed the two expected failures before the fixes at
  `bd9b71f`. Did not verify the highlight in the running IDE.
- 2026-12-28T15:52:00Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, accepted `S3` and `P1` of the last
  review, as the definition of the orchestrator accepts findings the implementer agrees with, and not as a decision of
  the human. `S3`: only punctuation after the second single letter is ignored, so `a/ .. b` and `(a) .. b` keep their
  "dot". `P1`: the plan describes the rule that needs white space only after the pair. Fixed in 4619ede
- 2026-12-28T15:52:00Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, regression run of `S3`: at
  bb367c2, without the fix, `AlignerWordsTest` failed in 1 test. `P1` is settled in the plan only. On the final tree
  `./gradlew test` passed, with the real aligner tests not skipped. The status is `in-progress`
- 2026-12-28T15:54:45Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at
  `cb12bf2c2c304561f43b313e515a0e3b732e27f5` as a delta review from `1d300e442d26b9894367f8187b71190c4f0781b8`. Returned
  `S4`. Blocking findings: `S4`. The findings are in
  `.reviews/0056-dots-the-voice-does-not-say/review-2026-12-28T155317Z-openai-gpt-6.2-sol.md`. Both Gradle suites
  reported no failures with both real aligner test classes running unskipped. Confirmed the expected failure before the
  fix at `bb367c2`. Did not verify the highlight in the running IDE.
- 2026-12-28T15:59:27Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, proposed to decline `S4`: the spec
  says nothing of punctuation next to the two single letters around a pair of dots, three rounds of fixes for it each
  broke another arrangement, and `(a .. b)` and `a, .. b` are far from the paths and commands the unit supports
- 2026-12-28T15:59:28Z [human] decided the proposed decline of `S4`: declined
- 2026-12-28T15:59:28Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, in a session on the Linux host,
  corrected `spec.md` on the decision on `S4`: a limitation among the decisions says that punctuation next to the single
  letters around a pair of dots is not judged, with the examples of the review. Changed no code and ran no test. The
  spec has 2,241 words. The status is `in-progress`
- 2026-12-28T16:11:13Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at
  `9f7f14412c8d727a1af2dda5bd7735724cf969b8` as a delta review from `cb12bf2c2c304561f43b313e515a0e3b732e27f5`. Returned
  `S5`. Blocking findings: none. The findings are in
  `.reviews/0056-dots-the-voice-does-not-say/review-2026-12-28T160850Z-openai-gpt-6.2-sol.md`. Both Gradle suites passed
  with both real aligner test classes running unskipped. Did not verify the highlight in the running IDE.
- 2026-12-28T16:15:34Z [human] decided that the wording of `S5` is corrected in the spec before the unit is set to
  `implemented`
- 2026-12-28T16:15:34Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, in a session on the Linux host,
  corrected `spec.md` for `S5`: the limitation on punctuation next to the two single letters says that punctuation after
  the second letter is passed over and that the word before the pair is taken as it stands, as `isSaidBetweenWords` in
  `SpokenDots.kt` has it, and claims no rule in general. Changed no code. The status is `in-progress`
- 2026-12-28T16:17:59Z [human] set the unit to implemented, on the review at `9f7f14412c8d727a1af2dda5bd7735724cf969b8`.
  The status is `implemented`

## Amendments
