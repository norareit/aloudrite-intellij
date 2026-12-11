---
kind: task
status: implemented
timestamp: 2026-12-11T10:53:47Z
---

# 0048 Capture the sandbox IDE on Wayland

`AGENTS.md` has an agent look at a change to the user interface in the sandbox IDE by finding its window with
`xwininfo -root -tree` and capturing it with `xwd -id`. Both see only X11 windows. On the developer's desktop, which
runs a Wayland session, the IDE of `./gradlew runIde` opens as a native Wayland window, so neither tool finds it: in
task 0047 the agent waited for a window that never appeared to it, and the developer made the screenshot instead.

The task corrects the paragraph of `AGENTS.md` on the look in the sandbox IDE. It says that the capture with
`xwininfo` and `xwd` works only where the IDE runs as an X11 window, and that in a Wayland session, which an agent tells
by `XDG_SESSION_TYPE`, the agent asks the developer, once they have said the IDE may come to the front, for a
screenshot of only the part of the IDE that changed, and looks at that. What the paragraph already requires stays as it
is: the look before the change is handed over, never capturing the whole screen, and asking the developer before
starting the IDE on their display, raising its window, sending it keys or capturing it. The paragraph keeps to the
fewest words that hold this, as the standards ask of an instruction file.

The task changes no code, so no suite is run.

## Beyond the request

1. Start the sandbox IDE as an X11 window in a Wayland session, through the JVM option `-Dawt.toolkit.name=XToolkit`,
   so that the agent captures it itself as before. It costs a change to how `runIde` is started, and a trial on the
   developer's display to confirm that `xwd` captures the window under XWayland, and the look is then of the X11
   rendering, not the Wayland one the developer uses. Without it, the developer makes one screenshot for each unit that
   changes the user interface

## Log

- 2026-12-11T10:53:57Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, wrote the record of the task. The
  status is `draft`
- 2026-12-11T10:59:16Z [human] approved the record. The status is `approved`
- 2026-12-11T11:00:12Z [Claude Code, anthropic/claude-opus-5-5] as the planner, found that the task needs no plan: its
  work is one correction of the paragraph of `AGENTS.md` on the look in the sandbox IDE, which the record states in
  full, and the record fits the tree, where the paragraph stands as it describes
- 2026-12-11T11:00:33Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, began the work. The status is
  `in-progress`
- 2026-12-11T11:00:33Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, added to `AGENTS.md` a bullet
  after the one on the look in the sandbox IDE: the capture with `xwininfo` and `xwd` works only where the IDE is an X11
  window, and in a Wayland session, told by `XDG_SESSION_TYPE`, the agent asks the developer for a screenshot of the
  changed part once they have said the IDE may come to the front. The task changes no code, so no suite was run
- 2026-12-11T11:01:38Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at `06a8a75` as a full review.
  Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0048-capture-the-sandbox-ide-on-wayland/review-2026-12-11T110124Z-openai-gpt-6.2-sol.md`. Did not repeat the
  live Wayland check in the sandbox without a display
- 2026-12-11T11:45:56Z [human] set the unit to implemented, on the review at `06a8a75`. The status is `implemented`

## Amendments
