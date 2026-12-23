---
kind: task
status: in-progress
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
the memory of the sandbox, and the sets and results of the variants. The libraries in the archive are those of 1.1.0, so
the release needs no source archives of its own.

The task sets the version of the plugin and of its module `core` to 1.1.1, in the one place of the build that holds it,
and adds the section of 1.1.1 to the changelog, above that of 1.1.0:

> ## 1.1.1
>
> ### Fixed
>
> - The highlight of the word being read no longer runs ahead of the voice after code, paths, numbers, symbols and
>   names that are spelled out, such as `API`.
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

