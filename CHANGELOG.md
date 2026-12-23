# Changelog

What is new in each version of the AloudRite plugin, the newest first.

## 1.1.1

### Fixed

- The highlight of the word being read no longer runs ahead of the voice after code, paths, numbers, symbols and
  names that are spelled out, such as `APP`.
- A symbol that stands alone, as in `a + b`, no longer makes the highlight less precise for the whole sentence.
- A very long run of single letters with dots, such as `A.B.C.` and so on for some ninety letters, no longer crashes
  the IDE.

## 1.1.0

### Changed

- Inline code is read within its sentence. The plugin no longer adds a silence before and after it, so that a
  sentence with code in it sounds like one sentence.
- The plugin no longer uses the deprecated API of the IDE that the JetBrains Marketplace reported for 1.0.0.

### Fixed

- Punctuation inside inline code, as in `isReady?`, no longer ends the sentence. The highlight covers the whole
  sentence, and a reading from the caret starts at its beginning.

## 1.0.0

The first version. The plugin reads Markdown files aloud in the IDE, with speech made on your machine.
