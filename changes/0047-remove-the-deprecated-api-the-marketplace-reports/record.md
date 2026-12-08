---
kind: task
status: approved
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
* The deprecated `runReadAction` of Kotlin in `ReadAloudAction` gives way to `ReadAction.compute`, with the same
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

## Amendments
