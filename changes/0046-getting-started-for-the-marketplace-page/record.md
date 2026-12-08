---
kind: task
status: implemented
timestamp: 2026-12-08T00:22:26Z
---

# 0046 Getting Started for the Marketplace page

The plugin's page on the JetBrains Marketplace has a Getting Started section, apart from the description that
`plugin.xml` carries, and the Marketplace team suggested filling it in after the first upload. The page is edited by
hand in the Marketplace, so the text is kept in the repository as a Markdown file, from which the human copies it into
that section.

The task adds `assets/marketplace/getting-started.md`, beside the screenshots of the listing. It holds short usage
instructions for someone who has just installed the plugin, in this order: the platforms speech works on; the first
press of "Read Aloud", which asks to download a speech model, with the choice between int8 and fp32 and their sizes, the
aligner model that comes with it, and that these downloads are the only network requests; reading the whole file, from
the caret or the selection; pausing, resuming and stopping, with the "Stop Reading" button; the highlight of the
sentence and the word in the editor and the preview; the tool window "AloudRite"; the settings under Settings › Tools ›
AloudRite for the speed, the model and the voice; and the shortcuts for Linux and macOS. Each statement agrees with the
plugin as it is at this commit, as `plugin.xml` and `README.md` describe it, and it repeats the facts of the description
of `plugin.xml` rather than adding new ones where they cover the same thing. It uses only Markdown that the Getting
Started section can show: headings, paragraphs, lists, a table and inline code, with no images and no HTML.

Part 6 of `docs/publishing.md` gains a row for the Getting Started section that names the file, so that a later upload
finds it.

The task changes neither the plugin, `plugin.xml` nor the archive, so no new version is built or uploaded. Filling in
the section in the Marketplace, and the links under Contacts and Resources there, are done by the human from the files.

## Log

- 2026-12-08T00:22:26Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, wrote the record of the task. The
  status is `draft`
- 2026-12-08T00:26:41Z [human] approved the record. The status is `approved`
- 2026-12-08T00:30:26Z [human] decided that the task is built and committed directly on `master`, with no branch of its
  own, as it changes only a Markdown file of the listing and one row of `docs/publishing.md`
- 2026-12-08T00:30:26Z [Claude Code, anthropic/claude-opus-5-5] as the implementer, began the work on `master`. The
  status is `in-progress`
- 2026-12-08T00:30:27Z [Claude Code, anthropic/claude-opus-5-5] as the implementer, added
  `assets/marketplace/getting-started.md`, with the platforms, the first reading and its model download, what a press
  reads, pausing, resuming and stopping, the tool window, the settings and the shortcuts, checked against `plugin.xml`
  and `README.md`, and that the reading starts by itself after the first download as the human observed. Part 6 of
  `docs/publishing.md` names the file for the Getting Started section and the PNG files for the screenshots, and
  `npx agentrite wrap` rewrapped two older lines there. No code changed, so no suite was run. The human found the text
  good
- 2026-12-08T00:32:48Z [Claude Code, anthropic/claude-opus-5-5] as the implementer, found that the Getting Started
  section of the Marketplace takes HTML and asks for a few key steps. As the human decided, the Markdown text moved to
  `GETTING-STARTED.md` in the root of the repository, with a title, for readers of the repository, and
  `assets/marketplace/getting-started.html` holds a short form in HTML for the section: the platforms, the Markdown
  plugin of the IDE that the button needs, the first press and its model download, pausing and stopping with the
  shortcut, and the settings. Part 6 of `docs/publishing.md` names the HTML file
- 2026-12-08T00:33:32Z [human] checked the Getting Started text on the Marketplace page and in the repository, and
  decided that the task needs no review
- 2026-12-08T00:33:56Z [human] set the unit to `implemented` without a review, by hand, as `npx agentrite complete`
  refuses a unit without one. The status is `implemented`

## Amendments
