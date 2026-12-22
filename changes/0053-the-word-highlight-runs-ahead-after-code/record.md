---
kind: bug
status: implemented
timestamp: 2026-12-22T00:21:34Z
---

# 0053 The word highlight runs ahead after code

## Log

- 2026-12-22T00:21:34Z [human] reported that the word highlight ran ahead of the voice after a path in inline code,
  suspected units 0049 and 0050, and asked the specifier to look into it
- 2026-12-22T00:21:34Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, in the main session on the Linux host,
  wrote `spec.md`. Reproduced the wrong times with the real engine and aligner on `master` at `0ec8e2f`, and compared
  them with the versions before unit 0050, `c035438`, and before unit 0049, `825e6bf`, by a test class in temporary
  worktrees that are removed. Did not look at the highlight in the IDE. The status is `draft`
- 2026-12-22T00:41:58Z [human] decided that the unit also covers a symbol that stands alone, and to have the spec
  reviewed before deciding on its approval
- 2026-12-22T00:41:58Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, added the symbol that stands alone to
  the spec, as R7 and in R4, R5 and R6, after reproducing it on `master` at `a4f07e2` with the real engine and aligner.
  A review of the variant `neon-agy` of unit 0050 had found it. BTR1 and BTR2 are still undecided. The status stays
  `draft`
- 2026-12-22T00:56:13Z [human] took BTR1, provided that a trial showed it to work, and left BTR2 out
- 2026-12-22T00:56:13Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, tried BTR1 with the real engine and
  aligner at 1.0× and 1.5×, where it gave the right times, and made it R8. The same run covered the sentences of R1 and
  R2 at 1.5×. It showed some of them right at 1.5× before the fix, so R5 now asks a failure before the fix at 1.0× only.
  R7 was not tried at 1.5×. The status stays `draft`
- 2026-12-22T01:03:38Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `d93be03`. Findings F1, F2, F3 and F4 are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code/spec-review-2026-12-22T010309Z-openai-gpt-6.3-astra.md`. Could
  not verify the original second-table and plain-text trials, the timing runs in the removed worktrees or the visual
  observation in the IDE.
- 2026-12-22T01:04:58Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, fixed the four findings of the spec
  review, none of which needed a decision of the human. F1: "Observed behavior" now gives every sentence in full with
  the words of its reference, and R1, R2 and R8 name the sentences by number. The plain-text trial was another sentence
  than the reported one, now sentence 9. F2: the decision on a symbol that stands alone is corrected, after a trial at
  1.0× and 1.5× in which the unknown word gave the start that "equals" gives and leaving the symbol out did not. That
  trial also showed R7 to hold at 1.5×. F3 and F4: the non-goal on the estimate and the root cause are corrected. The
  status stays `draft`
- 2026-12-22T01:08:49Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `bc83ff9` as a delta from `d93be03`. Findings F4, F5 and F6 are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code/spec-review-2026-12-22T010824Z-openai-gpt-6.3-astra.md`.
- 2026-12-22T01:09:24Z [human] asked the specifier to process the findings of both spec reviews, and of the first to
  name any that needed a decision
- 2026-12-22T01:09:25Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, processed the delta spec review. F4:
  the root cause now says which checks are on the starts and which on the ends. F5 corrects the entry on the first
  review: leaving the symbol out moved the start of "6" at 1.0× only, to 0.94 against 1.32 with "equals". At 1.5× it
  came at 0.76 with either, and at 0.74 with the unknown word. The spec already names 1.0× only. F6 corrects the same
  entry: a decision on each finding is the human's, so it was wrong to say that none was needed. The specifier fixed F1
  to F6 at the human's request, declined none, and asks the human to confirm this with the approval. The status stays
  `draft`
- 2026-12-22T01:09:57Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `045bb2e` as a delta from `bc83ff9` and had no findings. The review is in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code/spec-review-2026-12-22T010942Z-openai-gpt-6.3-astra.md`.
- 2026-12-22T01:10:20Z [human] approved the spec. The status is `approved`
- 2026-12-22T01:31:35Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote `plan.md` against the tree at
  `51e189b`. Only the words given to the aligner change, in a new module that `partsOf` moves to, and a new test class
  compares the times with the real engine and aligner against the references of the spec. Checked in the lexicon of the
  aligner model that it holds "don't", which the plan keeps whole, and lacks "emoji", which stays the unknown word and
  is now given for a symbol too. The status stays `approved`
- 2026-12-22T01:32:23Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, began the
  work. The status is `in-progress`
- 2026-12-22T01:36:11Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, put the
  fp32 model and the aligner model in place in the sandbox as the README says, and ran `AlignerWordsTest`,
  `WordAlignmentTest`, `RealAlignerTest` and `RealAlignerTimesTest` on the tree of `8f32b99`, before the fix, on Linux
  x64. None was skipped and 15 of 37 failed: all 4 of `RealAlignerTimesTest`, 10 of `AlignerWordsTest` and the new one
  of `WordAlignmentTest`. At 1.0× the times were wrong in sentences 1, 2, 3, 4, 5, 9 and 10 and right in 6, 7 and 8, and
  at 1.5× wrong in 1, 9 and 10. Both sentences with a symbol had no start at either speed. The tests that pin existing
  behavior passed, among them the one on the sentences of the trial and `RealAlignerTest`. The starts before the fix are
  those of the spec, but for two rows of its first table: "16" came at 5.33 where the spec has 4.57, and "projects" at
  8.65 where it has 5.33. The references agree
- 2026-12-22T01:36:12Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, added
  cases to `AlignerWordsTest` that the plan did not name, listed in `plan.md`. Those on a combining mark and a soft
  hyphen keep such a word to the parts it had before, as R4 asks, where the plan would have cut at every
  character that is no letter
- 2026-12-22T01:54:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, wrote the
  fix in `7e6c87f`. With both models in place on Linux x64, `RealAlignerTimesTest` passed in each of the 7 runs of the
  new code before that commit, and `RealAlignerTest`, `AlignerWordsTest` and `WordAlignmentTest` in the one run that
  held them, none skipped. In the first of these runs every start after the code in sentences 1 and 10, at both speeds,
  was that of the reference to two decimals. The engine does not make the same samples twice, and "covers" of sentence 1
  at 1.5× came at 3.66 in some runs and at 3.99 in others, in both alignments alike. In 4 pieces of audio made again,
  aligning each 15 times gave it one start per piece
- 2026-12-22T01:54:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, departed
  from the rule in `plan.md` in one point: a combining mark and a character that is not seen, as a soft hyphen, stay in
  the run of letters, so that R4 holds for words with them. Its step 3 is met by giving `WORD_THE_LEXICON_LACKS` for any
  part in which nothing is left to cut, which also covers symbols with punctuation between them, as `=-=`
- 2026-12-22T01:54:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, ran
  `HighlightFollowingMeasurement` before and after the fix. For the 11 sentences of the trial, the share by the
  alignment with the delay was 96.6% before and 96.7% after at 1.0×, and 90.8% before and 91.6% after at 1.5×. The
  shares are not the same to the decimal, as the plan expected: the audio of the engine differs from run to run, and at
  1.5× the measurement left out another piece in each run. A test shows that the words given for these sentences are the
  same as before
- 2026-12-22T01:54:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, compared
  the starts of the 12 sentences of the spec with where the voice says the words, by the durations of the speech model,
  in a temporary worktree that is removed. Every word after the code, path, first version or symbol starts at most 0.15
  seconds before the voice, at both speeds, but for "covers" after the path that ends in a slash: at 1.0× it comes 0.54
  seconds early in sentence 1 and 0.55 in sentence 9, and at 1.5× 0.39 and 0.06. The voice says "slash" for the last
  character of the path, and the aligner lays "covers" over it. The reference of the spec leaves the slash out too, so
  R1 and R2 hold. Giving "slash" as a word would move "covers" more than 0.25 seconds from the reference, so it needs a
  change of the spec, and the README names the limitation
- 2026-12-22T01:54:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, ran
  `./gradlew cleanTest test buildPlugin` on `54b0f04`: it passed, with 1206 tests, 0 failures and 22 skipped, which are
  the measurements, the real download and the tests that need the int8 model, which is not in this sandbox.
  `RealAlignerTest` and `RealAlignerTimesTest` ran. `npm run check-changes` passed. The diff from `origin/master`
  touches neither `ReadingSegments`, `SpokenMarkdown`, the estimate nor the engine. Did not look at the highlight in the
  IDE, which does not run in the sandbox. The status stays `in-progress`
- 2026-12-22T02:00:07Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `opus-5-6`, reviewed the unit at
  `9958ee4` as a full review. Returned `S1`, `P1` and `C1`. Blocking findings: `S1`. The findings are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code--opus-5-6/review-2026-12-22T015914Z-openai-gpt-6.2-sol.md`.
  Ran the full suites and the pre-fix regression tests, and compared sampled starts with the voice. Did not check the
  on-screen highlights or rerun the 11-sentence aggregate measurement.
- 2026-12-22T02:02:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`,
  regression run of `S1`: at `e7ae06a`, without the fix, `AlignerWordsTest` failed in 1 of 15 tests,
  `aCharacterThatIsNotSeenAndACombiningMarkStayBeforeTheFirstLetter`, which passes at `71693ca` with the fix
- 2026-12-22T02:02:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, fixed
  `S1`, `P1` and `C1` of the review of `9958ee4`, accepted by the definition of the orchestrator. `S1`, in `71693ca`: a
  character that is not seen, or a combining mark, before the first letter of a word stays in the word given to the
  aligner. In a trial on one audio the real aligner gave the same start for the word with a zero-width space before it
  as for the word with one after it. `P1`: the plan now says that the shares of the measurement are an observation and
  which test shows the words to be the same. `C1`: the README now gives the early start after a slash by speed, as
  measured in two sentences. No finding is proposed for declining
- 2026-12-22T02:02:25Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, ran
  `./gradlew cleanTest test buildPlugin` on `299f0e8`: it passed, with 1207 tests, 0 failures and the same count of 22
  skipped as before, `RealAlignerTest` and `RealAlignerTimesTest` run and not skipped. `npm run check-changes` passed.
  The status stays `in-progress`
- 2026-12-22T02:04:47Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `opus-5-6`, reviewed the unit at
  `0bdfdb5` as a delta review from `9958ee4`. Returned no findings. Blocking findings: none. The review is in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code--opus-5-6/review-2026-12-22T020428Z-openai-gpt-6.2-sol.md`.
  Ran the full suites and verified the new regression fails before the fix. Did not check the on-screen highlights or
  rerun the 11-sentence aggregate measurement.
- 2026-12-22T02:05:01Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, took up
  the review of `0bdfdb5`, which has no findings, so nothing was changed outside the record. Its text corrects the entry
  on `S1`: the starts named there are those of the raw intervals. The review found that the aligner leaves the
  zero-width space out of the text it returns, so `wordStartsOf` rejects the alignment and the sentence is highlighted
  by the estimate. It names this the fallback from before the fix, kept as R4 asks. The status stays `in-progress`
- 2026-12-22T02:11:17Z [Antigravity CLI, google/gemini-4-neon] as the reviewer, on the variant `opus-5-6`, reviewed the
  unit at `31ad1d3` as a full review. Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code--opus-5-6/review-2026-12-22T021049Z-google-gemini-4-neon.md`.
  Ran the full suites and verified the pre-fix regression tests at `8f32b99` and `e7ae06a`. Did not verify the
  highlights in a running IDE or rerun the 11-sentence aggregate measurement
- 2026-12-22T02:11:42Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, took up
  the review of `31ad1d3`, which has no findings, so nothing was changed outside the record. It reports that in its run
  at `8f32b99`, before the fix, sentence 5 was right at 1.0×, where it was wrong in the run logged for that commit, and
  that the other six sentences were wrong again. The reviewer puts it down to the audio, which differs from run to run,
  so the failure of sentence 5 before the fix does not show in every run. The status stays `in-progress`
- 2026-12-22T02:12:19Z [Antigravity CLI, google/gemini-4-neon] as the reviewer, on the variant `opus-5-6`, reviewed the
  unit at `3a54951` as a delta review from `31ad1d3`. Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code--opus-5-6/review-2026-12-22T021206Z-google-gemini-4-neon.md`.
  Only `record.md` changed since `31ad1d3`, so the Gradle suites were not rerun; `npm run check-changes` passed. Did not
  verify the highlights in a running IDE or rerun the 11-sentence aggregate measurement
- 2026-12-22T02:17:04Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `opus-5-6`, reviewed the
  unit at `aee21c3` as a full review. Returned `P2` and `C2`. Blocking findings: none. The findings are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code--opus-5-6/review-2026-12-22T021633Z-anthropic-claude-opus-5-5.md`.
  Ran the full suites on `aee21c3` and the tests of the times at `8f32b99`, before the fix, where they failed as R5
  asks. Did not verify the highlight in a running IDE, where the voice says the words other than by the reference
  alignment, or the 11-sentence aggregate measurement
- 2026-12-22T02:18:48Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`,
  regression run of `C2`: none, since only a comment changed and the code does what it did before
- 2026-12-22T02:18:49Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, fixed
  `P2` and `C2` of the review of `aee21c3`, accepted by the definition of the orchestrator. `P2`: steps 3 and 4 of the
  rule in `plan.md` now say what the code does with combining marks, characters that are not seen and a part in which
  nothing is found. `C2`, in `2293fc8`: the comment above `spokenWordsOf` now names every part that is given as the word
  the lexicon lacks, and not symbols only. No finding is proposed for declining
- 2026-12-22T02:18:49Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, on the variant `opus-5-6`, ran
  `./gradlew cleanTest test buildPlugin` on `410b2e8`: it passed, with 1207 tests, 0 failures and 22 skipped,
  `RealAlignerTest` and `RealAlignerTimesTest` run and not skipped. The status stays `in-progress`
- 2026-12-22T02:21:09Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `opus-5-6`, reviewed the
  unit at `3f32d8c` as a delta review from `aee21c3`. Returned no findings, and saw `P2` and `C2` corrected. Blocking
  findings: none. The findings are in
  `.reviews/0053-the-word-highlight-runs-ahead-after-code--opus-5-6/review-2026-12-22T022056Z-anthropic-claude-opus-5-5.md`.
  Ran the full suites on `3f32d8c`. The counts of tests in the full review of `aee21c3` counted the core module twice:
  that run had 1207 tests, 22 skipped and 0 failures. Did not verify the highlight in a running IDE or the 11-sentence
  aggregate measurement
- 2026-12-22T15:18:46Z [human] set the unit to implemented, on the review at `3f32d8c`. The status is `implemented`

## Amendments
