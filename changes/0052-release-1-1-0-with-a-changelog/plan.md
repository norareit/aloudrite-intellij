# Release 1.1.0 with a changelog

## Approach

`CHANGELOG.md` becomes the one source of the change notes, and the Gradle Changelog Plugin renders the section of the
version built into `plugin.xml`. The rest is documentation. What follows was tried on 2026-12-20 in a copy of the tree,
where `./gradlew test` passed with the changes to the build, the changelog and the test of the notes as planned here.

* **The build.** The plugin `org.jetbrains.changelog` 2.5.0 is applied to the root project only, and `allprojects` gets
  the version `1.1.0`. In `pluginConfiguration`:

  ```kotlin
  // Set here although the Changelog Plugin sets the notes by itself, as it falls back to an "Unreleased" section, and
  // a version without a section of its own has to fail the build
  changeNotes = provider {
      changelog.renderItem(changelog.get(project.version.toString()).withHeader(false), Changelog.OutputType.HTML)
  }
  ```

  with the import `org.jetbrains.changelog.Changelog`. Two things are easy to get wrong:
    * It is `project.version`. A bare `version` there is the property of `pluginConfiguration` itself, which has no
      value, and the build fails with "Version is missing"
    * Without the block the notes look the same, so that it seems redundant. With no section for 1.1.0 but an
      `Unreleased` one, the build without it passed and shipped the notes of `Unreleased`, and with it failed with
      "Version is missing: 1.1.0"
* **The changelog.** A title, one sentence on what the file is, then `## 1.1.0` and `## 1.0.0`, with no date, no
  `Unreleased` section and no number of a unit. The kinds of change, "Changed" and "Fixed", are `###` headings, and the
  items are lists with `-`. The heading of a version is the bare number, which the plugin parses and the test reads.
* **The test of the notes.** `ChangeNotesTest` reads the version and the change notes of the plugin as the test IDE
  loaded it, through `PluginManagerCore.getPlugin`, with `ApplicationRule` as `ReadingToolWindowTest` has it.
  `BasePlatformTestCase` does not work here: it failed on an exception of the platform before the test ran. The test
  names no version, so that it holds for the next one.
* **The notes of the release on GitHub.** `./gradlew getChangelog --no-header --output-file=build/release-notes.md`
  writes the section of the version built as Markdown, which `gh release create` takes with `--notes-file`.
* **The guide.** The new part is written for any later version, with `<version>` and `<previous>` in its commands, and
  refers to part 1 for the variables of the signing rather than repeating them. By the page of JetBrains on [plugin
  updates](https://plugins.jetbrains.com/docs/marketplace/plugin-updates.html), read on 2026-12-20, an update is
  uploaded with the button "Upload Update" on the page of the plugin, with the file, a channel, `Stable` by default, and
  a flag to hide it. JetBrains reviews it, and asks to be written to when no notification came within 2 business days.

The unit changes no native code, audio output or model download, so it needs no check on macOS.

## Files

* `src/test/kotlin/com/ritenoar/aloudrite/ChangeNotesTest.kt`: new, the version and the change notes against the
  changelog
* `src/test/kotlin/com/ritenoar/aloudrite/PublishingDocumentsTest.kt`: the README and the new part of the guide
* `CHANGELOG.md`: new
* `build.gradle.kts`: the Changelog Plugin, the version and the change notes
* `README.md`: the link to the changelog and the names of the archives
* `docs/publishing.md`: the introduction and the new part 8
* `AGENTS.md`: how a version is released

## Tasks

### The tests

- [x] Add `ChangeNotesTest` with two tests: the version of the first `## ` section of `CHANGELOG.md` is the version of
  the loaded plugin, and the words of that section, without its heading and the Markdown markers, are the words of the
  plugin's change notes without their HTML tags (R1, R2, R3)
- [x] In `PublishingDocumentsTest`, add `CHANGELOG.md` to the documents that the README links, and add a test that the
  README holds no match of `aloudrite-(intellij|core)-\d` (R6)
- [x] In `PublishingDocumentsTest`, add a test that the text of `docs/publishing.md` from `## 8.` on holds
  `signPlugin verifyPluginSignature`, `verifyPlugin`, `git tag`, `getChangelog`, `--notes-file`, `Upload Update`,
  `` release `v1.0.0` `` and `THIRD-PARTY.md`. Change the comment of the class, which speaks of a first publication
  only, to cover later versions (R4)
- [x] Run the two classes, and see the new and changed tests fail for the missing changelog, link, names and part, and
  the others pass (R2, R3, R4, R6)

### The version and its notes

- [x] Write `CHANGELOG.md`, with the section of 1.1.0 word for word as R2 gives it, and a section of 1.0.0 that says it
  is the first version and in one sentence what the plugin does (R2)
- [x] In `build.gradle.kts`, apply the Changelog Plugin, set the version to `1.1.0` and set `changeNotes` as under
  Approach, with its comment (R1, R3)
- [x] Run `ChangeNotesTest` and see it pass (R1, R3)

### The documents

- [x] Wrap the over-long lines that `README.md` had before, in a commit of their own with no change of words
- [x] In `README.md`, replace `1.0.0` in the five names of archives, under "Building", "The two modules", "Signing the
  archive" and "Installing in an IDE", by `<version>`, and say at the first that it is the version in
  `build.gradle.kts`. Leave `Kokoro v1.0` as it is (R6)
- [x] In `README.md`, under "Building", say that what is new in each version is in `CHANGELOG.md`, with a link, and that
  the build takes the change notes from its section for the version built and fails without one (R3, R6)
- [x] In `docs/publishing.md`, say in the introduction that parts 1 to 7 are for the first publication and part 8 for
  each later version. Change nothing in parts 1 to 7, the names with `1.0.0` included (R4)
- [x] In `docs/publishing.md`, add "## 8. A version after the first", with these steps in this order (R4):
    1. On the host, check out `master` with the unit of the version merged and nothing uncommitted, and see that
       `build.gradle.kts` and the first section of `CHANGELOG.md` name the version
    2. Compare the libraries with those of the version before, with
       `git diff v<previous> -- core/build.gradle.kts THIRD-PARTY.md scripts/third-party-sources.tsv`. While the
       libraries in the archive are those of 1.0.0, their source archives stay in the release `v1.0.0`, which is never
       deleted, and the new release carries none. A version that changes a library needs the sources in a release of its
       own, made as part 2 says, and `THIRD-PARTY.md` has to name that release before the tag is made
    3. Run `npm run check-changes`, `./gradlew test` and `./gradlew verifyPlugin`, with the result that part 3 asks of
       the verifier
    4. Put the encrypted key and the certificate of 1.0.0 back in `.signing/` from the password manager, making no new
       ones, set the variables as step 5 of part 1 says, and run `./gradlew signPlugin verifyPluginSignature` with no
       `--info` or `--debug`. Then unset the variables and remove the folder, with the warning of part 1 on the sandbox
    5. Install the signed archive from disk in a clean IDE, see that it does not warn that the plugin is unsigned, and
       read a Markdown file with it
    6. Make the tag `v<version>` at the commit the archive was built from, and push it
    7. Write the notes with `getChangelog`, and make the release with
       `gh release create v<version> --verify-tag --title "AloudRite <version>" --notes-file build/release-notes.md`
    8. On the page of the plugin on the Marketplace, signed in, choose "Upload Update", and give the signed archive and
       the channel `Stable`, not hidden. The change notes are in the archive. The Marketplace refuses a version that it
       already has
    9. Wait for the review, with the address to write to when no notification came within 2 business days, and what to
       do after a refusal: a fix in a unit of its own and a new version number, as part 7 says. Once published, look at
       the change notes on the page of the plugin, and have the day logged as an amendment in the record of the unit of
       the version
- [x] In `AGENTS.md`, under "Changes in this project", say that a version is released by a unit of its own, whose spec,
  or record for a task, lists the units implemented since the tag of the version before and says of each whether it
  changes the plugin archive, and that the section of the version in `CHANGELOG.md` covers each unit that does. Add that
  the changelog is written in that unit only, for users, without numbers of units and without a date (R5)

### The review findings

- [x] In part 8 of `docs/publishing.md`, add `./gradlew checkModelSources` to the checks (`S1`, R4)
- [x] In part 8, say that the sources of a version that changes a library are assets of its own release
  `v<version>`, how they are prepared, and that the one command that makes that release attaches them (`S2`, R4)

## Verification

- [x] `./gradlew test` passes, with the skipped tests named in the record
- [x] `./gradlew buildPlugin` makes `build/distributions/aloudrite-intellij-1.1.0.zip`, with
  `aloudrite-intellij-1.1.0.jar` and `aloudrite-core-1.1.0.jar` in its `lib/`
- [x] The `<change-notes>` of `META-INF/plugin.xml` in `aloudrite-intellij-1.1.0.jar` of that archive hold the text of
  R2, with `isReady?` as code, and nothing of the section of 1.0.0
- [x] With the heading `## 1.1.0` changed to `## Unreleased` and not committed, `./gradlew patchPluginXml` fails with
  "Version is missing: 1.1.0". The heading is put back afterwards
- [x] `./gradlew getChangelog --no-header --output-file=build/release-notes.md` writes the section of 1.1.0 without its
  heading
- [x] `git diff master -- docs/publishing.md` changes nothing in parts 1 to 7
- [x] `npm run check-changes` passes

## Commit Points

- [x] The tests, of which only the new and changed ones fail
- [x] The changelog, the version and the change notes, after which `ChangeNotesTest` passes
- [x] The README, the guide and `AGENTS.md`, after which every test passes
