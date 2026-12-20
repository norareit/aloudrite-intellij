# Release 1.1.0 with a changelog

## Context

Version 1.0.0 of the plugin is on the JetBrains Marketplace since 2026-12-08. Units implemented since then change how
inline code is read, and the developer wants to publish them as a new version. The Marketplace refuses a version that it
already has, and the build still makes 1.0.0.

Nothing tells a user what a version changes: the change notes of 1.0.0 are empty, and the repository has no changelog.
The publishing guide covers the first publication only, most of which, such as the account, the agreement and the making
of the key, is not done again.

The developer asked for a changelog file, and for the unit that publishes a version to list what is new in it.

## What is in 1.1.0

The units implemented since the tag of 1.0.0, of which those that change the plugin archive are in the changelog:

| Unit | Changes the archive | In the changelog |
|---|---|---|
| 0046 Getting Started for the Marketplace page | No, a text of the listing | No |
| 0047 Remove the deprecated API the Marketplace reports | Yes | Yes |
| 0048 Capture the sandbox IDE on Wayland | No, an instruction for agents | No |
| 0049 Punctuation in inline code cuts the sentence | Yes | Yes |
| 0050 Read inline code within its sentence | Yes | Yes |
| 0051 Prepare the first variants series | No, tooling of the development | No |

## Requirements

1. The version of the plugin and of its module `core` is 1.1.0, and the build makes its archives under that version.
2. A changelog in the root of the repository holds a section per version, the newest first. The section of 1.1.0 reads:

   > **Changed**
   >
   > - Inline code is read within its sentence. The plugin no longer adds a silence before and after it, so that a
   >   sentence with code in it sounds like one sentence.
   > - The plugin no longer uses the deprecated API of the IDE that the JetBrains Marketplace reported for 1.0.0.
   >
   > **Fixed**
   >
   > - Punctuation inside inline code, as in `isReady?`, no longer ends the sentence. The highlight covers the whole
   >   sentence, and a reading from the caret starts at its beginning.

   The section of 1.0.0 says that it is the first version, and in one sentence what the plugin does.
3. The change notes in the plugin archive, which the IDE and the Marketplace show as what is new, are the section of the
   changelog for the version built. The changelog is the only source from which the build takes them.
4. The publishing guide has a part for a version after the first, which holds every step from the merged unit to the
   upload: the checks, the signing with the key and the certificate of 1.0.0, the tag, the release on GitHub with the
   section of the changelog as its notes, the upload on the page of the plugin, and the wait for the review. It says
   that the source archives of the third-party libraries stay in the release `v1.0.0` as long as the libraries in the
   archive are those of 1.0.0, and that a version that changes one needs the sources in a release of its own and the
   third-party list to name that release. The parts on the first publication keep their content.
5. The project's instructions for agents say that a version is released by a unit of its own, whose spec, or record for
   a task, lists the units implemented since the tag of the version before and says of each whether it changes the
   plugin archive, and that the changelog's section of the version covers each unit that does.
6. The README links to the changelog, and names the archives of the build in a way that stays true when the version
   changes.

## Decisions

- The usage this unit supports is the developer publishing a version by hand from the host, and users of the plugin
  reading the change notes in the IDE, on the Marketplace or on GitHub.
- The version is 1.1.0 and not 1.0.1, since unit 0050 changes what every listener of a file with inline code hears, and
  is more than a fix.
- This unit prepares the version, and the developer publishes it once the unit is implemented and merged. The signing
  needs the developer's key and the upload their account, and the tag has to name a commit that holds the whole unit.
  What was published, and when, can be logged afterwards as an amendment.
- The changelog is written for users of the plugin, in their words and without the numbers of units, since the same text
  is shown in the IDE and on the Marketplace. The way from a version to its units is the table in the unit that releases
  it.
- The changelog is written when a version is released and not by every unit as it is built. A unit then need not know
  which version it lands in, and units run in variants do not conflict in one file. The table of the releasing unit is
  what keeps a change from being forgotten.
- A section holds no date. The day of the publication is not known when the unit is built, as the review of JetBrains
  comes after the upload. The Marketplace gives each version a date of its own, and the day can be logged in the unit
  afterwards.
- The change notes are made by the Gradle Changelog Plugin of JetBrains, `org.jetbrains.changelog`, a new dependency of
  the build and not of the plugin. On 2026-12-20 the agent tried its version 2.5.0 in a project of its own with Gradle
  9.8.1, the version of this project: it gave the section of one version as HTML, with lists and inline code, and failed
  naming the version when the changelog had no section for it. Writing the notes by hand as HTML in the description of
  the plugin was rejected, as it states the same thing twice, and so was a conversion of our own, as it is code to
  maintain for what the plugin does.
- Not verified: how the Marketplace and the IDE lay out the notes, which shows after the upload.

## Non-goals

- The signing, the tag, the release on GitHub and the upload themselves, which the developer does by the guide.
- A change to how the plugin behaves, or to the texts and the screenshots of the Marketplace page.

## Beyond the request

1. Uploading with `./gradlew publishPlugin` in place of the form on the Marketplace. It costs a few lines in the build,
   and a token of the Marketplace to make and to keep secret. Without it, each upload is a few clicks by hand.
2. A check that fails when a unit that changes the archive is missing from the table of the releasing unit. It costs a
   script with tests, and a way to tell which units change the archive. Without it, a forgotten change is missing from
   the notes of one version, and can be named in the next.
