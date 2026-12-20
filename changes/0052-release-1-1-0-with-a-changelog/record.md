---
kind: feature
status: implemented
timestamp: 2026-12-20T12:17:15Z
---

# 0052 Release 1.1.0 with a changelog

## Log

- 2026-12-20T12:17:16Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, wrote the spec of the release of
  1.1.0, as the developer asked, with a changelog file and the list of what is new in the version. Made the unit a
  feature and not the task first proposed, since the changelog takes decisions on what it holds and how the change notes
  come from it. Compared the tree with the tag `v1.0.0` to find which units change the archive, and tried the Gradle
  Changelog Plugin outside the repository. The status is `draft`
- 2026-12-20T12:24:27Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `051675f6e3c6aa79d7e81ddac33a8fdad1101be9`. Findings F1, F2 and F3 are in
  `.reviews/0052-release-1-1-0-with-a-changelog/spec-review-2026-12-20T122405Z-openai-gpt-6.3-astra.md`. I could not
  check the live rejection of a duplicate upload, the date the listing first became public or the layout of the 1.1.0
  notes in the IDE and on the Marketplace.
- 2026-12-20T12:25:04Z [human] left BTR1, the upload with `publishPlugin`, out of the unit, after asking what it would
  save, and asked for the findings of the spec review to be processed
- 2026-12-20T12:25:04Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, checked the three findings of the spec
  review of `051675f`, found each to hold, and fixed them in `spec.md`, for the human to confirm with the approval. F1:
  the changelog says that the plugin no longer adds a silence around inline code, and not that none is heard. F2: R3
  says that the changelog is the only source from which the build takes the change notes, and no longer that they are
  written nowhere else. F3: the decision on the date no longer says that the tag and the release on GitHub show the day
  of the publication. The status stays `draft`
- 2026-12-20T12:25:53Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `959132165f3ce9cedd6a38c7de1d10bc90ba082f` as a delta from `051675f6e3c6aa79d7e81ddac33a8fdad1101be9`. No findings.
  The review is in
  `.reviews/0052-release-1-1-0-with-a-changelog/spec-review-2026-12-20T122540Z-openai-gpt-6.3-astra.md`.
- 2026-12-20T12:26:59Z [human] approved the spec. The status is `approved`
- 2026-12-20T12:32:13Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote the plan against the head of the
  unit's branch, after trying the build, the changelog and the test of the notes in a copy of the tree. Found there that
  the Gradle Changelog Plugin sets the change notes by itself but falls back to an `Unreleased` section, so that the
  plan sets them in the build, where a version without a section fails
- 2026-12-20T12:32:50Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, began the work. The status is
  `in-progress`
- 2026-12-20T12:37:25Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, built the plan. The five new or
  changed tests of `ChangeNotesTest` and `PublishingDocumentsTest` failed at `3d3e8c0`, before the changelog and the
  documents. Added to the plan a commit that only wraps the lines of `README.md`, since `agentrite wrap` wraps the whole
  file, so that the change of content stays readable
- 2026-12-20T12:37:25Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, verified the work. At `6e99388`,
  `./gradlew :test --rerun :core:test --rerun` ran 1190 tests with no failure and 8 skipped: `RealModelDownloadTest` and
  the measurements `ReadingTimeMeasurement`, `EngineSilenceMeasurement`, `EngineLengthsMeasurement`,
  `HighlightFollowingMeasurement`, `FirstAudioMeasurement` (two tests) and `EngineThreadsMeasurement`.
  `npm run check-changes` passed there. With the build files and the changelog as committed there,
  `./gradlew buildPlugin` made `aloudrite-intellij-1.1.0.zip` with both jars at 1.1.0, the `<change-notes>` in it held
  the section of 1.1.0 and nothing of 1.0.0, `getChangelog` wrote that section without its heading, and with
  `## Unreleased` in place of `## 1.1.0` `patchPluginXml` failed with "Version is missing: 1.1.0". Against
  `origin/master`, `docs/publishing.md` changes only its introduction and adds part 8. Did not run
  `./gradlew verifyPlugin` or `signPlugin`, and did not try the steps of part 8
- 2026-12-20T12:41:57Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at `2c8324c` as a full review.
  Returned `S1` and `S2`. Blocking findings: `S1`, `S2`. The findings are in
  `.reviews/0052-release-1-1-0-with-a-changelog/review-2026-12-20T124128Z-openai-gpt-6.2-sol.md`. Both Gradle test
  suites and the change check passed, with 8 tests skipped. Verified the unsigned archive and both forms of the release
  notes. Did not run the Plugin Verifier or verify signing, installation, publication or the display of the notes.
- 2026-12-20T12:42:27Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, took the findings `S1` and `S2` of
  the review of `2c8324c` as accepted by the definition of the orchestrator, not by a decision of the human, and added
  their fixes to the plan
- 2026-12-20T12:44:00Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, fixed `S1` and `S2` in part 8 of
  `docs/publishing.md`, at `8cfb106`: the checks run `checkModelSources`, and a version that changes a library prepares
  its sources before the one command that makes its release with them. Both are settled in the documents alone, so
  neither has a regression test. At `8cfb106`, `./gradlew :test --rerun :core:test --rerun` ran 1190 tests with no
  failure and 8 skipped, `npm run check-changes` passed, `./gradlew checkModelSources` found the commits of 3 models
  served, and parts 1 to 7 of the guide differ from `origin/master` only in the introduction above them. Did not try the
  path for a changed library
- 2026-12-20T12:46:09Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at `269ca8b` as a delta review
  from `2c8324c`. Verified the corrections of `S1` and `S2`; no findings. Blocking findings: none. The review is in
  `.reviews/0052-release-1-1-0-with-a-changelog/review-2026-12-20T124550Z-openai-gpt-6.2-sol.md`. Both Gradle test
  suites passed with 8 tests skipped, and the change check and model source check passed. Did not run the Plugin
  Verifier or verify signing, installation, release asset upload, publication or the display of the notes.
- 2026-12-20T12:48:38Z [human] set the unit to implemented, on the review at `269ca8b`. The status is `implemented`

## Amendments

- 2026-12-20T14:30:00Z [Claude Code, anthropic/claude-opus-5-5] recorded that 1.1.0 was published on the JetBrains
  Marketplace on 2026-12-20. The developer signed the archive with the key of 1.0.0, installed it and listened to it,
  pushed the tag `v1.1.0` at `577cd6f`, made the release on GitHub, uploaded the archive and reported the approval of
  JetBrains. Checked that the Marketplace lists 1.1.0 as approved and not hidden, that its change notes there are the
  section of the changelog, and that the archive it serves holds the same files as the one the developer signed. Did not
  look at how the IDE lays out the notes
