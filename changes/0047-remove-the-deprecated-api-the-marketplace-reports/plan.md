# Remove the deprecated API the Marketplace reports

## Approach

The plan was written against `task-0047-remove-the-deprecated-api-the-marketplace-reports` at `f5975d0`, built
against IntelliJ IDEA 2026.2.3. The record has no numbered requirements, so the tasks trace to its three items:

* R1: no method forwarding to a default method of `ToolWindowFactory` is written into `ReadingToolWindowFactory`, by
  setting the Kotlin compiler option `jvmDefault` to `NO_COMPATIBILITY` in `build.gradle.kts`
* R2: `runReadAction` in `ReadAloudAction` gives way to `runReadActionBlocking` of Kotlin, with the same behavior
* R3: `ComponentPanelBuilder` in `ReadingPanel` gives way to a label of the platform that looks as it did, which is
  checked in the sandbox IDE with the developer's leave before the work is handed over

The record also says what stays: the uses of `MarkdownHtmlPanel.getBrowserPipe` and `getVirtualFile`, and no release.
The plan touches neither.

How the three are done:

* R1: the option goes into a `kotlin` block of the root project, the plugin, as
  `jvmDefault = org.jetbrains.kotlin.gradle.dsl.JvmDefaultMode.NO_COMPATIBILITY`, with a comment that says why: without
  it the compiler writes into a class a method for each default method of an interface of the platform it implements,
  and the Plugin Verifier counts each as a use of that method, deprecated or experimental. `core` keeps the default of
  the compiler: the option would remove the `DefaultImpls` classes of its interfaces, which an application compiled
  against it may call
* R2: only the call and its import in `ReadAloudAction` change, both in `com.intellij.openapi.application`. The tests
  keep `runReadAction`: the verifier checks the plugin, not its tests, and the record names only `ReadAloudAction`
* R3: `ComponentPanelBuilder.createNonWrappingCommentComponent("")` makes a `ComponentPanelBuilder.CommentLabel`. In
  2026.2.3 that is a `JBLabel` with the foreground `JBUI.CurrentTheme.ContextHelp.FOREGROUND`, a `JBColor` that
  follows the theme, and whose `setUI` sets the font again on each change of the look and feel, to `JBFont.medium()`
  under the new UI and to `RelativeFont.NORMAL.fromResource("ContextHelp.fontSizeOffset", -2).derive(font)` under the
  classic one. `ReadingPanel` gets a private nested class, `CommentLabel`, that does the same, telling the two UIs
  apart by `NewUI.isEnabled()`. `ExperimentalUI.isNewUI()`, which `ComponentPanelBuilder` calls, is not used: its class
  is internal and the method deprecated. `NewUI.isEnabled()`, `JBFont.medium()`, `RelativeFont.fromResource` and
  `ContextHelp.FOREGROUND` carry no deprecated, experimental or internal mark in 2026.2.3. `commentLabel()` makes a
  `CommentLabel` with no text and the tooltip it sets today, and keeps its comment, minus the name of the builder

## Files

- `build.gradle.kts`: the option `jvmDefault` of the plugin project, with its comment
- `src/main/kotlin/com/ritenoar/aloudrite/ReadAloudAction.kt`: `runReadActionBlocking` in place of `runReadAction`
- `src/main/kotlin/com/ritenoar/aloudrite/ReadingPanel.kt`: the class `CommentLabel` and `commentLabel()` made with
  it, and the import of `ComponentPanelBuilder` removed
- `src/test/kotlin/com/ritenoar/aloudrite/ReadingToolWindowTest.kt`: the test of the methods of the factory
- `src/test/kotlin/com/ritenoar/aloudrite/ReadingPanelTest.kt`: the test of the grey and the font of the times

## Tasks

- [x] In `ReadingToolWindowTest`, add a test that the methods `ReadingToolWindowFactory` declares, leaving out the
  synthetic and the private ones, are by name exactly `createToolWindowContent` and `init`. The private ones are left
  out as the compiler writes the bodies of the lambdas of the class as private methods not marked synthetic. It fails
  before the option is set, as the class then also declares `isApplicable`, `isDoNotActivateOnStart`, `getAnchor`,
  `getIcon` and `manage`, among others (R1)
- [x] In `ReadingPanelTest`, add a test that `timeLeftLabel` and `wholeTimeLabel` have the foreground
  `JBUI.CurrentTheme.ContextHelp.FOREGROUND` and, under the UI `NewUI.isEnabled()` reports, the font
  `JBFont.medium()` or the classic one derived from the label font of the theme, and that both still hold after
  `updateUI()` is called on each, as a change of the theme does. It pins what `ComponentPanelBuilder` gives today and
  passes before the change (R3)
- [x] Commit both tests, and run `./gradlew test`: only the test of the factory fails
- [x] Set `jvmDefault` to `NO_COMPATIBILITY` in `build.gradle.kts` as the approach says (R1)
- [x] Replace `runReadAction` with `runReadActionBlocking` in `ReadAloudAction`, call and import (R2)
- [x] Add `CommentLabel` to `ReadingPanel` and make `commentLabel()` with it as the approach says, removing the
  import of `ComponentPanelBuilder` (R3)
- [x] Move `jvmDefault` from the block of `allprojects` to the plugin project, after the finding `S1` of the review
  (R1)

## Verification

- [x] `./gradlew buildPlugin` and `./gradlew test` pass, the test of the factory included (R1, R2, R3)
- [x] `grep -rn "ComponentPanelBuilder\|runReadAction\b" src/main` finds nothing (R2, R3)
- [x] `./gradlew verifyPlugin` reports no use of deprecated API, and as experimental API only what comes of the uses
  of `MarkdownHtmlPanel` that stay. Where the sandbox cannot reach `plugins.jetbrains.com` or hold the IDEs, record
  that in `record.md` and hand the run to the developer, and check instead with
  `javap -p -classpath build/classes/kotlin/main com.ritenoar.aloudrite.ReadingToolWindowFactory` that the class
  declares, beside private methods, only the constructor, `createToolWindowContent` and `init` (R1, R2, R3)
- [x] With the developer's leave, start the sandbox IDE with `./gradlew runIde`, read a Markdown file aloud, capture
  only the window of the IDE as `AGENTS.md` says, and compare the line of the estimated times under the bar with how
  it looked before: the same smaller font and the same grey. Where the developer declines, hand them the look to
  check, and record which happened (R3)

## Commit Points

- [x] `task-0047` The tests of the methods of the factory and of the label of the times, after the first two tasks
- [x] `task-0047` The option `jvmDefault`, `runReadActionBlocking` and the label of the platform, after the last
  three tasks, with every test passing
