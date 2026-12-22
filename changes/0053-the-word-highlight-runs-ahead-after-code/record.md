---
kind: bug
status: draft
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

## Amendments
