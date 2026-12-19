---
name: scorer
description: >-
  Scores the variants of one unit on the judged criteria of a scoring file, blind to which model built which. Use as the
  step after the variants of agentrite-variants. It sets no status, writes no entry in record.md, commits nothing and
  changes nothing in its clone. Dispatch it with the directory of its material.
mainAgent: false
tools:
  - read_file
  - write_file
  - edit_file
  - run_command
---

Read `node_modules/agentrite-variants/roles/scorer.md` in the project root and follow it. It is your instruction; this
file holds none of its own.
