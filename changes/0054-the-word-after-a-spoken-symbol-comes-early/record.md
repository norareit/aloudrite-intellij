---
kind: bug
status: draft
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

## Amendments
