---
kind: task
status: implemented
timestamp: 2026-12-23T13:06:16Z
---

# 0055 Release 1.1.1

Two bugs fixed since version 1.1.0 change what a user of the plugin sees, and the developer wants to publish them as a
new version. The version is 1.1.1 and not 1.2.0, since it holds only fixes and nothing new.

The units implemented since the tag of 1.1.0, both of which change the plugin archive and are in the changelog:

| Unit | Changes the archive | In the changelog |
|---|---|---|
| 0053 The word highlight runs ahead after code | Yes | Yes |
| 0054 The word after a spoken symbol comes early | Yes | Yes, with the crash it prevents as an item of its own |

What else was committed since that tag, outside these units, changes nothing in the archive: an instruction for agents,
the memory of the sandbox, the sets and results of the variants with the script that averages their scores, and the
amendment of unit 0052 that logs the publication of 1.1.0. The libraries in the archive are those of 1.1.0, so
the release needs no source archives of its own.

The task sets the version of the plugin and of its module `core` to 1.1.1, in the one place of the build that holds it,
and adds the section of 1.1.1 to the changelog, above that of 1.1.0:

> ## 1.1.1
>
> ### Fixed
>
> - The highlight of the word being read no longer runs ahead of the voice after code, paths, numbers, symbols and
>   names that are spelled out, such as `APP`.
> - A symbol that stands alone, as in `a + b`, no longer makes the highlight less precise for the whole sentence.
> - A very long run of single letters with dots, such as `A.B.C.` and so on for some ninety letters, no longer crashes
>   the IDE.

It changes no other text and no behavior. The tests that compare the version and the change notes of the built plugin
with the newest section of the changelog exist since unit 0052, and cover this version without a change.

The work is done on the host and not in the sandbox. The tests and the build wait until the variants run of unit 0049
in another checkout is finished and scored, and Gradle then runs with `--priority low --max-workers=4`, so that they
take little from what else the machine does.

The signing, the tag, the release on GitHub and the upload are not part of the task. The developer does them by part 8
of the publishing guide once the task is implemented and merged.

## Log

- 2026-12-23T13:06:16Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, wrote the record of the task, as the
  developer asked. Compared the tree with the tag `v1.1.0` to find the units and commits since then and whether each
  changes the archive. The status is `draft`
- 2026-12-23T13:08:40Z [human] approved the record. The status is `approved`
- 2026-12-23T16:03:42Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, began the work, after the variants
  run of unit 0049 was finished and scored. The status is `in-progress`
- 2026-12-23T16:07:05Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, set the version to 1.1.1 in
  `build.gradle.kts` and added the section of 1.1.1 to `CHANGELOG.md`, as the record gives it, and verified the work on
  Linux x64 on the host, with Gradle at low priority and four workers. At `5e0e34c`,
  `./gradlew :test --rerun :core:test --rerun buildPlugin` ran 1235 tests with no failure and 8 skipped:
  `RealModelDownloadTest` and the measurements `ReadingTimeMeasurement`, `EngineSilenceMeasurement`,
  `EngineLengthsMeasurement`, `HighlightFollowingMeasurement`, `FirstAudioMeasurement` (two tests) and
  `EngineThreadsMeasurement`. Both tests of `ChangeNotesTest` ran. A first try stopped before any test, as the IDE of
  the developer synced the project at the same moment and both unpacked the same archive in the cache of Gradle. The
  archive made is `aloudrite-intellij-1.1.1.zip`, with the jars of the plugin and of `core` at 1.1.1, and the change
  notes in it are the section of 1.1.1. The files that name the libraries and their sources are those of `v1.1.0`. Did
  not run `./gradlew verifyPlugin` or `signPlugin`, which part 8 of the publishing guide has
- 2026-12-23T16:10:09Z [Claude Code, anthropic/claude-opus-5-6] as the reviewer, reviewed the unit at `d1b9935` as a
  full review. Returned `S1` and `S2`. Blocking findings: none. The findings are in
  `.reviews/0055-release-1-1-1/review-2026-12-23T161009Z-anthropic-claude-opus-5-6.md`. Ran both test suites and the
  build on that commit, and trials of the three claims of the changelog in a copy of the tree. Did not run
  `verifyPlugin`, `signPlugin` or `checkModelSources`, and did not verify the highlight or the change notes in a running
  IDE, or anything on macOS
- 2026-12-23T16:11:21Z [human] agreed to fix `S1` and `S2` of the review of `d1b9935`: the example in the changelog and
  in the text quoted above becomes `APP`, and the paragraph on the other commits names the two that it left out
- 2026-12-23T16:11:22Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, regression run of `S1` and `S2`:
  none, as both are settled in the text of the changelog and of the record, and no test can tell which example is true.
  The reviewer measured that 1.1.0 already placed the words after "API" right, and not those after "APP"
- 2026-12-23T16:13:58Z [Claude Code, anthropic/claude-opus-5-6] as the implementer, fixed `S1` and `S2` at `c0b7104`, in
  the text of `CHANGELOG.md` and of this record. There, on Linux x64 on the host,
  `./gradlew :test --rerun :core:test --rerun buildPlugin` ran 1235 tests with no failure and the same 8 skipped, and
  the change notes in `aloudrite-intellij-1.1.1.zip` name `APP`
- 2026-12-23T16:16:19Z [Claude Code, anthropic/claude-opus-5-6] as the reviewer, reviewed the unit at `1ca1d8b` as a
  delta review from `d1b9935`. Verified `S1` and `S2` as fixed and returned no findings. Blocking findings: none. The
  findings are in `.reviews/0055-release-1-1-1/review-2026-12-23T161619Z-anthropic-claude-opus-5-6.md`. Ran both test
  suites, the build and the change check on that commit. Did not run `verifyPlugin`, `signPlugin` or
  `checkModelSources`, and did not verify the highlight or the change notes in a running IDE, or anything on macOS
- 2026-12-23T16:34:44Z [human] set the unit to implemented, on the review at `1ca1d8b`. The status is `implemented`


## Amendments

- 2026-12-23T17:57:00Z [Claude Code, anthropic/claude-opus-5-6] recorded that 1.1.1 was published on the JetBrains
  Marketplace on 2026-12-23. The developer signed the archive, pushed the tag `v1.1.1` at `603267e`, made the release on
  GitHub, uploaded the archive, reported that all went well, and showed the approval of JetBrains. Checked that the
  signature is valid with the certificate of 1.0.0, that the Plugin Verifier found 1.1.1 compatible with both IDEs, that
  the Marketplace lists 1.1.1 as approved and not hidden, that its change notes there are the section of the changelog,
  and that the archive it serves holds the same files as the one the developer signed. Found no saved result of
  `checkModelSources`, and did not look at the plugin in an IDE
