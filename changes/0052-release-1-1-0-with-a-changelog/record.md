---
kind: feature
status: in-progress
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

## Amendments
