---
kind: feature
status: draft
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

## Amendments
