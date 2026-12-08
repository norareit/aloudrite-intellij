---
kind: task
status: implemented
timestamp: 2026-12-08T12:11:15Z
---

# 0047 Remove the deprecated API the Marketplace reports

The compatibility check of the JetBrains Marketplace on AloudRite 1.0.0, against IntelliJ IDEA 2026.2.6 and 2026.3.1,
found it compatible, with 6 uses of deprecated API and 8 of experimental API. The task removes the deprecated uses,
and the experimental ones that come from the same cause, so that a later release of the IDE is less likely to break
the plugin.

* `ToolWindowFactory.isApplicable` and `isDoNotActivateOnStart`, reported as deprecated, and `getAnchor`, `getIcon` and
  `manage`, reported as experimental, are not called by the plugin. The Kotlin compiler writes into
  `ReadingToolWindowFactory` a method that forwards to each default method of the interface, and the verifier counts
  those. The Kotlin compiler option `jvmDefault` is set to `NO_COMPATIBILITY` in `build.gradle.kts`, so that no such
  method is written. A trial build confirmed that the class then holds only the methods the plugin defines
* The deprecated `runReadAction` of Kotlin in `ReadAloudAction` gives way to `runReadActionBlocking` of Kotlin, which is
  neither deprecated nor experimental in IntelliJ IDEA 2026.2.3 and keeps the read action blocking, with the same
  behavior
* The deprecated `ComponentPanelBuilder`, which makes the grey label of the estimated times in the tool window, gives
  way to a label of the platform with the same smaller font and the grey of a comment, both following the theme. The
  label looks as it did, which is checked in the sandbox IDE, with the developer's leave, before the work is handed
  over

The uses of `MarkdownHtmlPanel.getBrowserPipe` and `getVirtualFile`, which the highlight in the Markdown preview needs,
stay: the Markdown plugin offers no stable API in their place. No new version is built or uploaded by the task.

## Log

- 2026-12-08T12:11:24Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, wrote the record of the task. The
  status is `draft`
- 2026-12-08T12:14:31Z [human] approved the record. The status is `approved`
- 2026-12-08T12:16:37Z [Claude Code, anthropic/claude-opus-5-5] as the planner, stopped before writing the plan, as the
  record no longer fits the tree. It has `runReadAction` give way to `ReadAction.compute`, but in IntelliJ IDEA
  2026.2.3, against which the plugin is built, `ReadAction.compute` is deprecated as well, with `readActionBlocking`
  named in its place, and `runReadAction` names `ReadAction.nonBlocking` or `runReadActionBlocking`. Following the
  record would trade one deprecated use for another. `runReadActionBlocking` of Kotlin and `ReadAction.computeBlocking`
  are neither deprecated nor experimental there, and both keep the read action blocking, as `runReadAction` is. The
  record goes back to the specifier and the human to name the replacement. The rest of the record fits the tree: the
  forwarding methods in `ReadingToolWindowFactory` and the label of `ComponentPanelBuilder` in `ReadingPanel`, which
  takes the font `JBFont.medium()` under the new UI and the grey `JBUI.CurrentTheme.ContextHelp.FOREGROUND`, neither of
  them deprecated
- 2026-12-08T12:21:39Z [human] decided that `runReadAction` gives way to `runReadActionBlocking` of Kotlin, as the
  planner found `ReadAction.compute`, which the record named, deprecated too
- 2026-12-08T12:21:39Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, corrected the record to name
  `runReadActionBlocking` in place of `ReadAction.compute`, as the human decided
- 2026-12-08T12:24:42Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote the plan against the head of the
  unit's branch, with tests that pin the forwarding methods away from `ReadingToolWindowFactory` and the grey and font
  of the label of the times, a label of the platform that tells the new and classic UI apart by `NewUI.isEnabled()`, as
  `ExperimentalUI` is internal, and a run of `./gradlew verifyPlugin` and a look in the sandbox IDE as the checks
- 2026-12-08T12:25:06Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, began the work. The status is
  `in-progress`
- 2026-12-08T12:27:24Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, changed the test of the factory
  and the `javap` check of the plan to leave out private methods too: the compiler writes the bodies of the lambdas of
  `ReadingToolWindowFactory` as private methods not marked synthetic, so the test as planned could not pass. The
  corrected test, run on `7f9384e` with its file as committed with this entry, failed on `getAnchor`, `getIcon`,
  `isApplicable`, `isApplicableAsync`, `isDoNotActivateOnStart`, `manage` and `shouldBeAvailable`. On `7f9384e`,
  `./gradlew test` reported 539 tests with 1 failed, the test of the factory, and 1 skipped
- 2026-12-08T13:42:40Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, built the three changes in
  `0531af7`. On that tree `./gradlew buildPlugin` and `./gradlew test`, with both test tasks rerun, passed: 539 tests of
  the plugin with 1 skipped, `RealModelDownloadTest`, and 609 of `core` with 7 skipped, among them measurements that run
  only when asked for. `grep` for `ComponentPanelBuilder` and `runReadAction` in `src/main` found nothing.
  `./gradlew verifyPlugin` reported the plugin compatible with IU-262.13037.15 and IU-263.8311.190, with no use of
  deprecated API and 2 of experimental API, `MarkdownHtmlPanel.getVirtualFile` and `getBrowserPipe`. The test of the
  label of the times checks the font of only the UI that the test environment reports, new or classic
- 2026-12-08T13:42:40Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, did not look at the line of the
  estimated times in the sandbox IDE, as the sandbox of the run has no display. The look is handed to the developer, who
  has neither given nor declined leave for it, and its box in the plan stays open until it is made
- 2026-12-08T13:48:00Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at `b0f7e11` as a full review.
  Returned `S1`. Blocking findings: `S1`. The findings are in
  `.reviews/0047-remove-the-deprecated-api-the-marketplace-reports/review-2026-12-08T134733Z-openai-gpt-6.2-sol.md`. Did
  not verify the appearance of the times in the sandbox IDE, as this run has no display.
- 2026-12-08T13:51:08Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, fixed `S1`, accepted by the
  definition of the orchestrator, in `928a3e7`: `jvmDefault` is set for the plugin project only. The `javap -p` listing
  of the classes in the jar of `core` is the same as that of the jar built at `4ef8367`, before the task, and holds
  `DefaultImpls` again. On the tree of `928a3e7`, `./gradlew buildPlugin` and the rerun tests passed, 539 of the plugin
  with 1 skipped and 609 of `core` with 7 skipped, `./gradlew verifyPlugin --rerun` reported IU-262.13037.15 and
  IU-263.8311.190 compatible, with no deprecated API and the 2 experimental uses of `MarkdownHtmlPanel`, and `javap`
  showed no forwarding method in `ReadingToolWindowFactory`. The look in the sandbox IDE is still open
- 2026-12-08T13:54:29Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at `b9a0262` as a delta review
  from `b0f7e11`. Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0047-remove-the-deprecated-api-the-marketplace-reports/review-2026-12-08T135409Z-openai-gpt-6.2-sol.md`. Did
  not verify the appearance of the times in the sandbox IDE, as this run has no display.
- 2026-12-08T14:15:32Z [Claude Code, anthropic/claude-opus-5-5] as the implementer, looked at the line of the estimated
  times in the sandbox IDE, started on the developer's display with their leave, through a screenshot of the tool window
  that the developer made while a Markdown file was read, as the IDE runs as a Wayland window that `xwd` cannot capture.
  The times are in the smaller font and the grey of a comment, as before. The last task of the plan is ticked
- 2026-12-08T14:15:59Z [human] set the unit to implemented, on the review at `b9a0262`. The status is `implemented`

## Amendments
