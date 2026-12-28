---
kind: bug
status: draft
timestamp: 2026-12-26T07:16:36Z
---

# 0056 Dots that the voice does not say

## Log

- 2026-12-26T07:16:37Z [human] asked for a test of the released version 1.1.1 on paths with several dots, and for a unit
  if it is affected, with a pointer to the variants of unit 0054 that fix it
- 2026-12-26T07:16:37Z [Claude Code, anthropic/claude-opus-5-6] as the specifier, in the main session on the Linux host,
  wrote `spec.md`. Reproduced the fault on the code of version 1.1.1 with the real engine and aligner, by test classes
  in a temporary copy outside the project, and read what the voice says for dots from the phonemes that the plugin hands
  the engine. Ran 18 examples through the 35 variants of the five runs of unit 0054, and 19 more through five of them.
  Did not look at the highlight in
  the IDE. BTR1 and BTR2 are undecided. The status is `draft`
- 2026-12-28T14:36:42Z [human] declined BTR1 and BTR2. Both stay out of the unit
- 2026-12-28T14:49:40Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `33ebe66d3898b70a93fcdd3f3d8d3567c6fb090e`. Findings F1, F2, F3, F4 and F5 are in
  `.reviews/0056-dots-the-voice-does-not-say/spec-review-2026-12-28T144916Z-openai-gpt-6.3-astra.md`. Checked the six
  sentences with the real engine and aligner. Could not verify the exact historical measurements, the ranking across all
  35 variants or the highlight in the IDE.

## Amendments
