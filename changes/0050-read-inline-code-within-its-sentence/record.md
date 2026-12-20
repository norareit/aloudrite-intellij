---
kind: feature
status: implemented
timestamp: 2026-12-15T12:12:15Z
---

# 0050 Read inline code within its sentence

## Log

- 2026-12-15T12:12:52Z [human] asked for inline code to be read less awkwardly, first as code of one word with a short
  pause like a word in quotes, and after listening to samples chose curly quotation marks around all inline code, read
  within its sentence
- 2026-12-15T12:12:52Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, in the main session on the Linux host,
  on `master` at `69a057b`, read `process.md`, the standards and `roles/specifier.md` of the installed kit. Made the
  unit a feature, numbered 0050 after 0049, to be built after it. Rendered the listening samples the spec describes with
  the real engine, in test classes removed afterwards, and wrote the decisions from what the developer heard. The status
  is `draft`
- 2026-12-15T12:48:54Z [human] took BTR2, the sentences of the samples added to `samples/markdown-features.md`, and left
  BTR1, the silences kept for long inline code, out
- 2026-12-15T12:48:54Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, moved BTR2 into the requirements as
  R7, with the ten sentences listed so that it can be checked, and left BTR1 as it was written. The spec grew from 1,248
  to 1,375 words. The status stays `draft`
- 2026-12-15T12:55:52Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, removed the file paths from R6 and R7,
  which name the README, the guide to how each kind of Markdown is read and its sample file instead, after the spec
  review of unit 0049 found the same break of the rule in `process.md` there. The status stays `draft`
- 2026-12-15T13:03:48Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `a1da9f9`. Findings F1, F2, F3, F4 and F5 are in
  `.reviews/0050-read-inline-code-within-its-sentence/spec-review-2026-12-15T130321Z-openai-gpt-6.3-astra.md`. Checked
  the cuts, word ranges and selections in core and rendered the ten sentences. Could not verify the original listening
  session, its per-sentence timings or what the developer heard.
- 2026-12-15T13:08:56Z [human] decided on the findings of the spec review: F1 is recorded as a limitation with R3
  qualified, F2 is settled by quotation marks around the part of the code that a selection reads, F3 by reading inline
  code of white space only as one space, and F4 and F5 are fixed as the specifier proposed
- 2026-12-15T13:08:56Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, applied the decisions of the human on
  F1 to F5. F1: R3 holds except where the limit of a piece falls directly after the code, and a decision records the
  limitation. F2: a decision says that a selection that starts or ends inside inline code reads that part between the
  quotation marks, and one that covers none of the code reads none. F3: R5 reads inline code of white space only as one
  space, without quotation marks. F4: the decision on the pause says that the quotes added no pause the developer heard,
  and that a short pause within the sentence was not measured. F5: R1 names the limit of a piece. The spec grew from
  1,375 to 1,608 words. The status stays `draft`
- 2026-12-15T13:10:11Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `68c6605` as a delta from `a1da9f9`. Findings F6 and F7 are in
  `.reviews/0050-read-inline-code-within-its-sentence/spec-review-2026-12-15T130952Z-openai-gpt-6.3-astra.md`. Could not
  verify the listening impressions of the developer or the lengths of code spans in listeners’ own files.
- 2026-12-15T13:14:15Z [human] approved the spec. The status is `approved`
- 2026-12-20T00:21:08Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote `plan.md` against `bb35189`, after
  trying its approach on that tree and taking it out again. Found that `theSegmentsAreTheOnesTheServiceCutBefore`
  already fails at `bb35189`, which added a sentence to the sample file, and planned its repair as the first task. Left
  out of the unit a bug that was there before it: an item of a numbered list without words shares its block number with
  the next item, so a reading from the caret in "2. x z." after an empty "1." starts at the number 1. The status stays
  `approved`
- 2026-12-20T00:22:11Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Began the work. The
  status is `in-progress`
- 2026-12-20T00:26:20Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Regression run without
  the feature: at `e668c60`, `./gradlew :core:test` ran 643 tests and reported the 26 expected failures in the
  inline-code assertions, with only the seven measurements skipped. The two fixture repairs passed in the preceding core
  run, and the two selection and word mapping tests that pin existing behavior passed in the regression run.
- 2026-12-20T00:28:43Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Joined inline code with
  its surrounding prose before selecting a part to read. After selection, added quotes with empty source ranges, or one
  space for code of white space only. The core suite passed on the resulting code, including all 26 assertions that
  failed without the change.
- 2026-12-20T00:29:48Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Updated the README,
  Markdown guide and listening samples. Ran `npx agentrite wrap` on those files and restored the pre-existing line
  breaks it changed outside the inline-code edits in the README and guide, as the plan requires.
- 2026-12-20T00:32:44Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Verified `31bbaed` with
  `./gradlew test --parallel --continue buildPlugin`, then forced `./gradlew :core:test --rerun` because the combined
  run reused the core result and the sample file had changed. Core reported 643 tests with no failures and only seven
  measurements skipped; the real engine and aligner tests ran with their models in place. The plugin suite reported 539
  tests with no failures and only `RealModelDownloadTest` skipped. The plugin archive built. Compared the ten sample
  sentences with R7 after normalizing line breaks and checked that every code span stayed on one line. The Linux x64
  listening and highlight check is handed to the developer; the sandbox IDE was not opened. The status stays
  `in-progress`.
- 2026-12-20T00:35:55Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `sol`, reviewed the unit
  at `cfa313a` as a full review. Returned `C1`, `C2`, `C3` and `C4`. Blocking findings: `C1`. The findings are in
  `.reviews/0050-read-inline-code-within-its-sentence--sol/review-2026-12-20T003555Z-claude-opus-5-5.md`. Did not verify
  how the sentences sound, nor how the highlights look in a running IDE
- 2026-12-20T00:36:28Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Accepted `C1`, `C2`,
  `C3` and `C4` from the review of `cfa313a` by the definition of the orchestrator. The plan now records the follow-up:
  match the local comment style, document the block indices, remove the guard for empty code outside the parsed Markdown
  path, and align the table row. None changes the reading of supported Markdown.
- 2026-12-20T00:36:48Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `C3`:
  none, the removed branch handled only empty code marks. CommonMark does not emit empty code spans, and slicing drops
  marks that do not overlap its result, so no reading of supported Markdown can distinguish the two versions.
- 2026-12-20T00:38:40Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Fixed `C1`, `C2`, `C3`
  and `C4` in `1fed8b1`. Checked that the four comments match the surrounding punctuation style and that the pause table
  pipe columns align; left the unrelated guide line breaks unchanged after wrapping. On `1fed8b1`,
  `./gradlew test --parallel --continue buildPlugin` passed: 643 core tests with seven measurements skipped, 539 plugin
  tests with only `RealModelDownloadTest` skipped, no failures, and the plugin archive built. The real speech and
  aligner tests ran with their models. The Linux x64 listening and highlight check is still outstanding. The status
  stays `in-progress`.
- 2026-12-20T00:40:19Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `sol`, reviewed the unit
  at `a06beb9` as a delta review from `cfa313a`. Returned no findings, and saw `C1`, `C2`, `C3` and `C4` corrected in
  the diff. Blocking findings: none. The findings are in
  `.reviews/0050-read-inline-code-within-its-sentence--sol/review-2026-12-20T004019Z-claude-opus-5-5.md`. Did not verify
  how the sentences sound, nor how the highlights look in a running IDE
- 2026-12-20T00:45:26Z [Antigravity CLI, google/gemini-4-neon] as the reviewer, on the variant `sol`, reviewed the unit
  at `b2b7ee0` as a full review. Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0050-read-inline-code-within-its-sentence--sol/review-2026-12-20T004507Z-google-gemini-4-neon.md`. Did not
  verify how the sentences sound or how the highlights look in a running IDE
- 2026-12-20T00:46:43Z [Antigravity CLI, google/gemini-4-neon] as the reviewer, on the variant `sol`, reviewed the unit
  at `33b3267` as a delta review from `b2b7ee0`. Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0050-read-inline-code-within-its-sentence--sol/review-2026-12-20T004619Z-google-gemini-4-neon.md`. Did not
  verify how the sentences sound or how the highlights look in a running IDE
- 2026-12-20T00:50:59Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `sol`, reviewed the unit at
  `a4d9b69` as a full review. Returned `S1`, `S2` and `C5`. Blocking findings: `S1`, `S2`, `C5`. The findings are in
  `.reviews/0050-read-inline-code-within-its-sentence--sol/review-2026-12-20T005023Z-openai-gpt-6.2-sol.md`. Did not
  verify how the sentences sound or how the highlights look in a running IDE
- 2026-12-20T00:52:11Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Accepted `S1`, `S2` and
  `C5` from the review of `a4d9b69` by the definition of the orchestrator. Planned to preserve marked white space when
  ending list items, keep code-leading white space inside the quote without hiding ordinary boundaries, and add an IDE
  action test at the engine call boundary.
- 2026-12-20T00:53:53Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `S1`
  and `S2`: at `ee3aeea`, without the fixes, the focused `ReadingSegmentsTest` and `PartOfTheFileTest` run failed in the
  two list whitespace cases and the three sentence, clause and caret whitespace cases, with 91 other tests passing.
- 2026-12-20T00:53:53Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `C5`:
  at `bb35189` with `ReadFromTheCaretTest.kt` from `ee3aeea`, the focused IDE action test failed because the stand-in
  engine received separate unquoted calls instead of the quoted sentence in one call.
- 2026-12-20T00:57:30Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Fixed `S1` and `S2` in
  `2439dcc`: list endings keep marked white space, and the opening quote stays with the literal leading space on the
  code side of a sentence or clause cut. The opening quote flag follows the mark when offsets shift. The IDE action test
  for `C5` in `ee3aeea` passes with the feature. After the fixes, the focused core tests and
  `./gradlew test --parallel --continue buildPlugin` passed. Core reported 646 tests with seven measurements skipped,
  plugin reported 540 with only `RealModelDownloadTest` skipped, and neither suite had failures. The real speech and
  aligner tests ran with their models, and the plugin archive built. The Linux x64 listening and highlight check is
  still outstanding. The status stays `in-progress`.
- 2026-12-20T00:59:51Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `sol`, reviewed the unit at
  `198d195` as a delta review from `a4d9b69`. Returned no findings and verified the corrections for `S1`, `S2` and `C5`.
  Blocking findings: none. The findings are in
  `.reviews/0050-read-inline-code-within-its-sentence--sol/review-2026-12-20T005930Z-openai-gpt-6.2-sol.md`. Did not
  verify how the sentences sound or how the highlights look in a running IDE
- 2026-12-20T01:51:03Z [human] set the unit to implemented, on the review at `198d195`. The status is `implemented`

## Amendments
