---
kind: bug
status: in-progress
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

## Amendments
