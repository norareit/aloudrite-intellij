---
kind: bug
status: implemented
timestamp: 2026-12-22T15:24:53Z
---

# 0054 The word after a spoken symbol comes early

## Log

- 2026-12-22T15:25:06Z [human] asked for a unit on the symbols that the voice says by name, which unit 0053 left out,
  after the measurement of the chosen variant of that unit
- 2026-12-22T15:25:06Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, in the main session on the Linux host,
  wrote `spec.md`. Reproduced the early starts with the real engine and aligner on the code of unit 0053, and tried the
  fix on 67 sentences at 1.0× and 1.5×, by test classes in a temporary clone outside the project. Read what the voice
  says for each symbol and for some names from the phonemes that the plugin hands the engine. Did not look at the
  highlight in the IDE. BTR1 and BTR2 are undecided. The status is `draft`
- 2026-12-22T15:34:55Z [human] chose the table of symbols and the check of how the voice says a name over running the
  speech model in the plugin for its own times
- 2026-12-22T15:34:55Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, recorded that choice and its
  limitation under the decisions of the spec. BTR1 and BTR2 are still undecided. The status stays `draft`
- 2026-12-22T15:41:01Z [human] took BTR2
- 2026-12-22T15:41:02Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, made BTR2 requirement 10 of the spec.
  BTR1 is still undecided. The status stays `draft`
- 2026-12-22T15:41:23Z [human] left BTR1 out, and chose to have the spec reviewed before deciding on its approval
- 2026-12-22T15:47:38Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `ce0b104`. Findings F1, F2, F3, F4 and F5 are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early/spec-review-2026-12-22T154707Z-openai-gpt-6.3-astra.md`.
  Could not verify the original 67-sentence trial, its model-duration measurements or the highlights in the IDE.
- 2026-12-22T15:55:35Z [human] asked the specifier to process the findings of the spec review, and to name any that
  needed a decision
- 2026-12-22T15:55:35Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, processed the spec review, after
  reading from the phonemes how the voice says the cases it names. F1: a name is judged between words in lower case, a
  short sentence mostly in capitals is a limitation, and R6 now gives way to R2, R3 and R4. F2: a symbol alone that is
  not said is given as now, which for punctuation is no word. F3: a dot alone is said, and a dot between two single
  letters, as in "e.g.", is not, which the review did not name. `Mr.Smith` is a limitation. F4: `<=` is given as now,
  like `>=`. F5: R10 names the sample file without its path. None is declined, and the human is asked to confirm this
  with the approval. The status stays `draft`
- 2026-12-22T15:59:57Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `8aeb7e8` as a delta from `ce0b104`. Findings F6 and F7 are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early/spec-review-2026-12-22T155934Z-openai-gpt-6.3-astra.md`.
  Checked the phonemes and alignment starts, not the on-screen highlights.
- 2026-12-22T16:00:54Z [human] asked the specifier to process the findings of the delta spec review
- 2026-12-22T16:00:55Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, fixed both findings of the delta spec
  review. F6: a dot is said alone only with white space on both sides, so that the full stop right after inline code is
  given no word, as now, and R4 is on a symbol that is a word of its own for the plugin. F7: the decision on names now
  says that they are judged between words in lower case. None is declined, and the human is asked to confirm this with
  the approval. The status stays `draft`
- 2026-12-22T16:01:54Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `e57a40d` as a delta from `8aeb7e8`. Finding F8 is in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early/spec-review-2026-12-22T160140Z-openai-gpt-6.3-astra.md`.
- 2026-12-22T16:02:28Z [human] asked the specifier to process the finding of the second delta spec review
- 2026-12-22T16:02:29Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, fixed F8: the table now says that a
  dot after inline code is not said where it is a full stop, and no longer that it is never said there, since the voice
  says it before a letter. The status stays `draft`
- 2026-12-22T16:02:54Z [human] decided that the spec forbids a list of names or words that decides which names are
  spelled out
- 2026-12-22T16:02:55Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, added that as requirement 11, with
  tests on names that the spec does not mention. The status stays `draft`
- 2026-12-22T16:03:32Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `c0175c8` as a delta from `e57a40d` and had no findings. The review is in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early/spec-review-2026-12-22T160319Z-openai-gpt-6.3-astra.md`.
- 2026-12-22T16:04:08Z [human] approved the spec. The status is `approved`
- 2026-12-22T16:13:52Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote `plan.md` against the tree of the
  unit's branch. Tried the check of a spelled name with eSpeak NG on the data of the int8 model, by a temporary test
  that is not committed: comparing a name with its letters joined by full stops, between words in lower case, gives
  every name of R3 as the spec has it and spells no ordinary word of the README, where letters joined by hyphens
  misjudge "RAM". The status stays `approved`
- 2026-12-22T16:15:32Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Began the work. The
  status is `in-progress`
- 2026-12-22T16:21:42Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Updated the synthetic
  path alignment assertion for four more symbol intervals; the first interval of the path is unchanged.
- 2026-12-22T16:21:42Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Ran the committed
  regression tests at `ee9ea4c`: 58 tests, 17 failed, none skipped. At 1.0× the new timing test failed for sentences 1,
  2, 4, 5, 6, 7 and 8. At 1.5× it failed for 1 and 8. Both unit 0053 timing comparisons failed against the revised
  references, and both standalone-symbol coverage tests passed. The other failures were 9 in `AlignerWordsTest`, 2 in
  `SpelledNamesTest` and 1 each in `EspeakSpelledNamesTest` and `ReadingAloudHeardTest`; unchanged behavior tests
  passed.
- 2026-12-22T16:22:47Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Added a temporary
  measurement probe to the plan because the existing report has no word starts and rejects a source word spoken as
  multiple phoneme words. The probe will keep the source word over each of those spans and print the model-duration
  start next to the alignment start.
- 2026-12-22T16:23:50Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, The focused run with
  fp32, int8 and the real aligner passed all 83 tests without skips. Checked the timings and phonemes printed by
  `RealAlignerTimesTest` at both speeds: the Windows path includes a colon before the first backslash, and the currency
  and versions use individual digits after a point. The references reproduce those readings, while the plugin keeps the
  spec symbol table and existing number conversion. The compared starts after both still passed.
- 2026-12-22T16:27:22Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, The temporary
  model-duration probe compared the sample section at `ee9ea4c` and `9d7ffde`. At 1.0× the alignment share went from
  80.8% to 93.7% without delay and from 86.0% to 98.7% with the 70 ms delay; 10 pieces counted before and 9 after, since
  the fixed run left out the piece with “pull” on its audio-level check. At 1.5× all 10 pieces counted both times: 85.2%
  to 90.6% without delay and 88.7% to 95.2% with the delay.
- 2026-12-22T16:27:22Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, The diff against
  `origin/master` leaves `ReadingSegments`, `SpokenMarkdown`, `PhonemeRows`, `EspeakPhonemes`, the estimate and engine
  files unchanged. Inspected the added production code for name lists: symbol names are table data, and spelling uses
  only the comparison of the two eSpeak readings.
- 2026-12-22T16:27:49Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, The dedicated real-model
  run passed: 6 tests in `RealAlignerTimesTest`, 2 in `RealAlignerTest`, 1 in `EspeakSpelledNamesTest` and 6 in
  `EspeakPhonemesTest`, with none skipped. Both timing suites ran at 1.0× and 1.5×.
- 2026-12-22T16:27:49Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Probe starts in seconds
  (alignment / voice, before to after) at 1.0×: sentence 1 “covers” 5.88/6.42 to 6.36/6.42; 2 “covers” 5.94/6.49 to
  6.44/6.49; 3 “before” 2.94/3.02 to 2.94/3.02; 4 “nor” 0.81/1.66 to 1.57/1.66; 5 “pull” 3.32/4.21 to 4.15/4.21; 6 “is”
  2.29/3.67 to 3.59/3.67; 7 “month” 1.74/2.35 to 2.25/2.35; 8 “that” 1.94/2.77 to 2.74/2.77. At 1.5×, 1 “covers”
  3.65/4.04 to 3.98/4.05 and 8 “that” 1.23/1.62 to 1.60/1.62. The fixed 1.0× value for “pull” came from the first of up
  to four supplemental attempts on sentence 5 that passed the probe’s audio checks. Verified each reported start against
  its phoneme group, not against an on-screen highlight.
- 2026-12-22T16:38:31Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, The unmodified
  `HighlightFollowingMeasurement` passed at `ee9ea4c` and `9d7ffde` when run serially after the concurrent attempts hit
  the sandbox memory limit. It omitted all ten pieces of the eight paragraphs at both speeds, because its grouping
  rejects split words or its whitespace runs do not match the source words. The heading alone counted at 100% with 70 ms
  delay at both speeds on both revisions. The section measurements above therefore come from the temporary probe, not
  the unmodified benchmark.
- 2026-12-22T16:38:31Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Ran
  `./gradlew cleanTest test buildPlugin` with the final code, tests, sample and README of `8a99507`. The build passed
  and produced `aloudrite-intellij-1.1.0.zip`; of 1,221 tests, 8 were skipped and none failed. The dedicated real-model
  tests ran without skips. The sandbox has no display, so the on-screen highlights were not checked. The status stays
  `in-progress`.
- 2026-12-22T16:45:05Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `sol`, reviewed the unit
  at `af65c28` as a full review. Returned `C1` and `C2`. Blocking findings: `C1`. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-22T164436Z-anthropic-claude-opus-5-5.md`.
  Ran the full suites and the build on that commit with the three models in place, and the regression tests at
  `ee9ea4c`. Did not verify the highlight in the IDE or the numbers of the temporary probe
- 2026-12-22T16:45:50Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Accepted `C1` and `C2`
  of the review of `af65c28` by the definition of the orchestrator. Added a plan task to remove the final full stops
  from the new comments and put the reason for the unnamed punctuation fallback beside it. Both changes are local to
  comments; playback, alignment and the estimate do not change.
- 2026-12-22T16:46:09Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `C1`
  and `C2`: none, both fixes are comments only. Compared both Kotlin files with `af65c28` after removing comment lines;
  the non-comment text is identical. Removed the final stops from the new comments and documented why silent punctuation
  gets no alignment start.
- 2026-12-22T16:48:59Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, At `faeda7c`, verified
  that neither updated Kotlin file has a comment block ending with a full stop. `./gradlew cleanTest test buildPlugin`
  passed with 1,221 tests, 8 skipped and no failures. The real alignment timing, real aligner and eSpeak spelling tests
  ran without skips. The status stays `in-progress`.
- 2026-12-22T16:51:58Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `sol`, reviewed the unit
  at `7b6dc3a` as a delta review from `af65c28`. Verified `C1` and `C2` as fixed and returned no new findings. Blocking
  findings: none. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-22T165147Z-anthropic-claude-opus-5-5.md`.
  Ran the full suites and the build on that commit with the three models in place. Did not verify the highlight in the
  IDE
- 2026-12-22T16:52:23Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Took up the delta review
  of `7b6dc3a`. It verified `C1` and `C2` as fixed and returned no new findings. Only the unit record changed since the
  reviewed tree, so no additional build or tests were needed. The plan has no open tasks. The status stays
  `in-progress`.
- 2026-12-22T17:00:59Z [Junie, google/gemini-4-neon] as the reviewer, on the variant `sol`, reviewed the unit at
  `0a648a7` as a full review. Returned `C3`. Blocking findings: `C3`. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-22T170016Z-google-gemini-4-neon.md`. Ran
  the full suites and the build on that commit with the three models in place, and the regression tests at `ee9ea4c`.
  Did not verify the highlight in the IDE or the numbers of the temporary probe
- 2026-12-22T17:01:44Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Accepted `C3` of the
  review of `0a648a7` by the definition of the orchestrator. The smallest fix is to remove the final full stop from the
  reference comment in `RealAlignerTimesTest.kt`; the surrounding comments omit it. No test behavior changes and no
  human decision is needed.
- 2026-12-22T17:01:58Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `C3`:
  none, the fix removes one full stop in a comment. Verified that no comment block in the timing test ends with a full
  stop and that its non-comment lines match `0a648a7`.
- 2026-12-22T17:04:12Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, At `5c52f12`,
  `./gradlew cleanTest test buildPlugin` passed with 1,221 tests, 8 skipped and no failures. All six real timing tests
  ran without skips. The status stays `in-progress`.
- 2026-12-22T17:07:35Z [Junie, google/gemini-4-neon] as the reviewer, on the variant `sol`, reviewed the unit at
  `8dc8968` as a delta review from `0a648a7`. Verified `C3` as fixed and returned no new findings. Blocking findings:
  none. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-22T170706Z-google-gemini-4-neon.md`. Ran
  the full suites and the build on that commit with the three models in place. Did not verify the highlight in the IDE
- 2026-12-22T17:08:05Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Took up the delta review
  of `8dc8968`. It verified `C3` as fixed and returned no new findings. Only the unit record changed since the reviewed
  tree, so the full test and build results still apply. The plan has no open tasks. The status stays `in-progress`.
- 2026-12-22T17:14:44Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `sol`, reviewed the unit at
  `6ce31c7` as a full review. Returned `S1`, `S2`, `S3` and `S4`. Blocking findings: `S1`, `S2`, `S3`, `S4`. The
  findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-22T171357Z-openai-gpt-6.2-sol.md`. Ran
  the full suites and the build with all three models in place, and the regression suites at `ee9ea4c`. Did not rerun
  the model-duration probe or verify the highlight in the IDE.
- 2026-12-22T17:15:59Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Accepted `S1`, `S2`,
  `S3` and `S4` of the review of `6ce31c7` by the definition of the orchestrator. Planned a reference check against
  normalized model input, actual blanks for standalone dots, Unicode digit detection for exclamation marks, and a
  contextual check before spelling pieces of joined names. These local checks preserve speech input, number conversion
  and source ranges.
- 2026-12-22T17:23:27Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `S1`,
  `S2`, `S3` and `S4`: at `9165d2f`, 4 of 27 tests failed without the fixes, none skipped. The new timing-reference
  check rejected the extra drive colon, `AlignerWordsTest` found an extra dot and a missing exclamation, and
  `EspeakSpelledNamesTest` found individually spelled letters for `GHz` and `MHz`.
- 2026-12-22T17:23:27Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Corrected the earlier
  reading of the Windows path: only raw eSpeak output gives a colon, not the normalized model input. With the four
  fixes, `./gradlew cleanTest test buildPlugin` passed on the code and tests in this commit: 1,227 tests, 8 skipped,
  none failed. All seven real timing tests, both real aligner tests and both real spelling tests ran without skips.
  Added two pure checks that the original joined-name cut is kept when no spelling applies and the whole-name spelling
  wins when the voice spells it. Neither playback nor the on-screen highlights were checked in the IDE. The status stays
  `in-progress`.
- 2026-12-22T17:27:45Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, on the variant `sol`, reviewed the unit at
  `72f2f7c` as a delta review from `6ce31c7`. Verified `S1`, `S2` and `S4` as fixed and returned `S3` again. Blocking
  findings: `S3`. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-22T172717Z-openai-gpt-6.2-sol.md`. Ran
  the full suites and the build with all three models in place, and the regression suites at `9165d2f`. Did not rerun
  the model-duration probe or verify the highlight in the IDE.
- 2026-12-22T23:44:41Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, proposed to decline
  `S3`: fixing the supplementary-digit case would require the symbol scan to look across a reading-word boundary. The
  uncommon highlight error is acceptable without changing those boundaries.
- 2026-12-22T23:44:41Z [human] on the variant `sol`, decided the proposed decline of `S3`: declined. An exclamation mark
  before a supplementary digit is unlikely in the documents read, and a wrong highlight there is acceptable.
- 2026-12-22T23:44:55Z [human] on the variant `sol`, Decision on R5: speech input may change only to prevent the crash
  on overlong runs of dotted letters. Ordinary text must reach eSpeak NG unchanged. The guard may cut below the observed
  crash threshold to leave room for multibyte letters.
- 2026-12-22T23:44:55Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Added the requested
  crash correction to the plan. Guard the shared eSpeak entry point rather than only the spelling probe, because a
  document can contain the same run. The status stays `in-progress`.
- 2026-12-22T23:46:48Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Crash regression before
  the fix: ran each test in its own `./gradlew :core:test --tests` invocation with the int8 model data and
  piper-phonemize 1.6.1. At `777af22`, the unit 0009 name gave SIGSEGV in `TranslateWord3`, the Markdown run gave SIGBUS
  in `TranslateWord3`, and the É run gave SIGSEGV in `LookupDictList`, as reported by HotSpot. Neither of the first
  spaced fixtures crashed or failed (`777af22` and `d00b03c`); the lowercase spaced run at `241233d` gave SIGBUS in
  `TranslateWord3`. Each fatal error ended its worker with exit 134 before JUnit could report an assertion. The isolated
  invocations let the other cases run.
- 2026-12-22T23:50:02Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, At `1d7840d`, added the
  guard to the only production caller of `PiperPhonemize.text`. It cuts a long run after each 20 dotted Unicode letters,
  including across white space, without dropping any input. The focused real eSpeak, spelling and phoneme-row tests
  passed. The Markdown regression compared the ordered rows with separately phonemized parts and produced finite,
  non-silent audio with the int8 engine. In a separate check, six inputs with no overlong run, including a long joined
  name, a base64-like string, a path and short dotted runs, gave identical phoneme rows to a direct, unsplit native
  call. A split-only check preserved supplementary letters and a nonbreaking space at the cut.
- 2026-12-22T23:50:55Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, The code and tests of
  `1d7840d` passed `./gradlew cleanTest test buildPlugin` on Linux x64 with the int8, fp32 and forced-aligner models in
  place. Both suites totalled 1,231 tests, 8 skipped and none failed. The skips were the opt-in measurements and real
  download. All four crash regressions, all seven real timing tests and both real aligner tests ran without skips. The
  path sentence matched the same-audio reference at 6.36 and 3.98 seconds for “covers”, and the setting sentence at 2.94
  and 1.71 seconds for “before”, at 1.0× and 1.5× respectively. The build produced `aloudrite-intellij-1.1.0.zip`. The
  status stays `in-progress` for review.
- 2026-12-23T00:18:01Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `sol`, reviewed the unit
  at `e1a44e5` as a delta review from `72f2f7c`. `S3` is settled by the decision of the human. Returned `C4`, `C5` and
  `C6`. Blocking findings: `C6`. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-23T001722Z-anthropic-claude-opus-5-5.md`.
  Ran the full suites and the build on that commit with the three models in place, and the trials of the guard each in a
  process of its own, in a worktree apart from the tree under review. Did not verify the highlight in the IDE
- 2026-12-23T00:19:44Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Accepted `C4`, `C5` and
  `C6` of the review of `e1a44e5`. Added a plan task to cover the cut directly and use a conservative reset for both
  missed joins. This keeps the protection at the shared boundary rather than adding special cases for particular names
  and separators.
- 2026-12-23T00:20:32Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `C6`:
  at `fe9ff02`, `EspeakTextTest` could not compile because the pure cut was private. At `22f55a2` only its visibility
  changed; the ordinary-text and exact-cut checks then passed without calling eSpeak NG.
- 2026-12-23T00:20:33Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, regression run of `C4`
  and `C5`: at `22f55a2`, two of four `EspeakTextTest` tests failed. The old rule returned a single part for the dotted
  combining-mark and punctuation-joined cases instead of cutting. The run did not call eSpeak NG.
- 2026-12-23T00:23:39Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Fixed `C4` in `1207d69`:
  count dotted combining marks as well as dotted letters at the shared boundary. The pure test cuts a dotted uppercase
  expansion without dropping any of its characters.
- 2026-12-23T00:23:40Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Fixed `C5` in `1207d69`:
  reset only at an undotted word of two or more letters between blanks, rather than at punctuation. The pure test covers
  all six reviewed separators. A temporary corpus probe found that all 32,364 spoken pieces and 28,256 raw lines of the
  194 tracked Markdown files passed to the cut returned a single part equal to the input. The probe was removed
  afterwards.
- 2026-12-23T00:23:40Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, Fixed `C6`: the cut is
  an internal pure function. At `1207d69` all four direct tests passed with `XDG_DATA_HOME` pointed at an empty
  directory, with no eSpeak NG calls or model data. They cover empty input, repeated prose abbreviations, suffixes of
  ordinary words, the exact limit, repeated cuts, and preservation of punctuation and Unicode at the cuts.
- 2026-12-23T00:26:45Z [OpenCode, openai/gpt-6.2-sol] as the implementer, on the variant `sol`, At `fcc1f3e`, the four
  direct tests passed again with no models, including a dotted run starting at the first character. On Linux x64 with
  the int8, fp32 and forced-aligner models in place, `./gradlew cleanTest test buildPlugin` passed on the same code and
  tests. The suites reported 1,235 tests, 8 skipped and no failures. The skips were the opt-in measurements and real
  download; all real eSpeak, spelling and aligner tests ran, including the seven real timing tests. The plugin build
  produced `aloudrite-intellij-1.1.0.zip` at `1207d69` and it remained up to date at `fcc1f3e`, which changes only a
  test. The status stays `in-progress` for review.
- 2026-12-23T00:32:29Z [Claude Code, anthropic/claude-opus-5-5] as the reviewer, on the variant `sol`, reviewed the unit
  at `04540d8` as a delta review from `e1a44e5`. `C4`, `C5` and `C6` are settled. Returned `C7`. Blocking findings:
  none. The findings are in
  `.reviews/0054-the-word-after-a-spoken-symbol-comes-early--sol/review-2026-12-23T003156Z-anthropic-claude-opus-5-5.md`.
  Ran the full suites and the build on that commit with the three models in place, the inputs of `C4` and `C5` each in a
  process of its own, and the Markdown files of the repository through the cut, in worktrees apart from the tree under
  review. Did not verify the highlight in the IDE
- 2026-12-23T13:00:05Z [human] set the unit to implemented, on the review at `04540d8`. The status is `implemented`

## Amendments
