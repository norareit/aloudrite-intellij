---
kind: bug
status: draft
timestamp: 2026-12-15T11:54:34Z
---

# 0049 Punctuation in inline code cuts the sentence

## Log

- 2026-12-15T11:55:11Z [human] asked for a bug unit for punctuation inside inline code that ends a sentence or a clause,
  found while discussing how inline code of one word is read, and decided that abbreviations such as "e.g." stay out of
  it
- 2026-12-15T11:55:11Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, in the main session on the Linux host,
  on `master` at `825e6bf`, read `process.md`, the standards and `roles/specifier.md` of the installed kit. Made the
  unit a bug, numbered 0049 after 0048. Reproduced the wrong cuts of pieces and sentences by printing the plugin's own
  cut of three sentences in a test class removed afterwards, and wrote the root cause from that and from the code. The
  steps in the IDE follow from the cut and were not tried. The status is `draft`
- 2026-12-15T12:48:37Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `9a88a8c`. Findings F1, F2, F3, F4, F5 and F6 are in
  `.reviews/0049-punctuation-in-inline-code-cuts-the-sentence/spec-review-2026-12-15T124817Z-openai-gpt-6.3-astra.md`.
  Checked the cuts and caret starts in core. Could not check the highlights or button presses in a running IDE.

## Amendments
