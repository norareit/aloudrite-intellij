# The word after a spoken symbol comes early

## Context

Unit 0053 gives the aligner the words that the voice says for code, paths and numbers, so that the highlight of the word
heard follows the voice through them. It left out two things the voice also says: the names of symbols, such as "slash",
and the letters of a name that is spelled out, such as "A P P". The words after them can still be highlighted too early.
The developer chose to leave the symbols to a later unit, which is this one.

## Observed behavior

The agent measured this on 2026-12-22 on the code of unit 0053, on Linux x64 with the fp32 model and Heart. The voice's
own time of a word is the one that the durations of the speech model give, as `HighlightFollowingMeasurement` takes it.
The sentences:

1. The research in `research/2026-12-21-declines-and-run-outs/` covers 416 orchestrator runs of 208 units in 16
   projects,
2. The research in research/2026-12-21-declines-and-run-outs/ covers many runs of the units in the projects.
3. Set `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` before you run the measurement in the core module.
4. Neither `agent.sh` nor `agent` exists or is in the index.
5. The fix of the Java binding for characters above U+FFFF, pull request 4062 of sherpa-onnx, was merged after the
   removal of eSpeak NG and is only in sherpa-onnx 2.0.
6. The key `C:\Users\stef\AppData` is only there on Windows machines.
7. It costs $12.50 a month and is paid on the 1st of the month.
8. Write `SpeechService.kt`, an application-level light service, `@Service(Service.Level.APP)`, that is `Disposable`.

Starts in seconds, each in its piece. "Trial" is the same audio aligned with the names of the symbols, and in sentence 8
also with "APP" as three letters:

| Sentence | Speed | Word | Voice | Start the plugin uses | Trial |
|---|---|---|---|---|---|
| 1 | 1.0× | covers | 6.42 | 5.88 | 6.36 |
| 1 | 1.5× | covers | 4.05 | 3.66 | 3.98 |
| 2 | 1.0× | covers | 6.49 | 5.94 | 6.44 |
| 3 | 1.0× | before | 3.03 | 2.35 | 2.94 |
| 4 | 1.0× | nor | 1.66 | 0.82 | 1.57 |
| 5 | 1.0× | pull | 4.21 | 3.32 | 4.16 |
| 6 | 1.0× | is | 3.67 | 2.30 | 3.59 |
| 7 | 1.0× | month | 2.35 | 1.74 | 2.25 |
| 8 | 1.0× | that | 2.77 | 1.94 | 2.74 |
| 8 | 1.5× | that | 1.62 | 1.23 | 1.60 |

Before unit 0053, "that" in sentence 8 came at 2.73, so that unit made this sentence worse. At 1.5× the starts after the
symbols in sentences 2 to 7 are right already. The audio differs a little from run to run, and so do the starts: "that"
at 1.0× came at 1.63 in another run, in which the words after the symbols in sentences 3 and 6 were right.

## Expected behavior

The word after a symbol or a name that the voice says is highlighted when the voice says it, as after any other word.

## Steps to reproduce

1. Have the fp32 speech model and the aligner model in place, and "Highlight the word being read" checked
2. Open a Markdown file that holds a short first paragraph, and sentence 8 as its second, so that the sentence is
   aligned before it plays
3. Press "Read Aloud" at 1.0×: the highlight moves on to "that" and "is" while the voice still spells "A P P"

The agent measured the starts, and did not look at the highlight in the IDE.

## Root cause

The plugin cuts a word at its symbols and drops them, and gives a run of capitals as one word. The voice says more than
that, so the aligner has speech for which it was given no word, and can lay the next words over it.

The phonemes that the plugin hands the engine show what the voice says in American English:

| Symbol | Said as | Where |
|---|---|---|
| `/` `\` `@` `=` `+` `*` `#` `%` `&` `~` | slash, backslash, at, equals, plus, asterisk, hash, percent, and, tilde | everywhere |
| `$` `£` `€` `°` `§` `×` `©` `→` | dollar, pound, euros, degrees, section, times, copyright, right arrow | everywhere |
| `.` | dot | before a letter or a symbol that is said, as in `agent.sh` and `./gradlew`, and with white space on both sides. Not as a full stop, at the end of a word or on its own after inline code, as in sentence 8, nor between two single letters, as in "e.g." |
| `.` | point | between digits, which unit 0053 gives already |
| `-` | dash | between digits only |
| `!` | exclamation | before a letter or a digit, and not at the end of a word |
| `_` `:` `;` `,` `<` `>` `\|` `^`, brackets and quotation marks | nothing | everywhere |

Whether a name is spelled out does not follow from its capitals: "APP", "API", "URL", "HTTP" and "SET" are spelled,
"JSON", "README" and "PATH" are read as words, and "md", "kt" and "npm" are spelled in lower case. It can also depend on
the sentence: "APP" is spelled between words in lower case, and read as "app" where the sentence is short and mostly in
capitals.

## Fix

The aligner is also given the name of each symbol that the voice says, where the voice says it, and a name that the
voice spells as its letters.

## Requirements

1. In each of the sentences 1 to 8, the start that the plugin uses for every word after the first symbol of the table
   above that is said is within 0.25 seconds of the reference for the same audio, at 1.0× and at 1.5×. The reference is
   that audio aligned with the words the voice says, written out by hand with the names of the symbols and the letters
   of "APP".
2. A symbol of the table is given to the aligner under its name where the table says it is said, and not where it is
   not, but for the pairs `>=`, `<=` and `!=`, which are given as they are now.
3. "APP", "API", "URL", "HTTP", "SET", "md", "kt" and "npm" are given as their letters, and "JSON", "README" and "PATH"
   as words. Every other name is given as letters where the voice spells it between words in lower case, and else as a
   word.
4. A symbol that is a word of its own for the plugin is given under its name where the table says it is said. Any other
   is given as it is now:
   one that the plugin counts as punctuation, such as `-` or `_`, as no word, and one that it does not, such as `<`, as
   the word that the dictionary of the aligner lacks.
5. The highlight covers the same characters for every word as before, and what the voice is given is unchanged.
6. The words given for a sentence are the same as before where requirements 2, 3 and 4 change none of them.
7. Regression tests cover requirements 2, 3 and 4 without the aligner, and requirement 1 with the real engine and
   aligner. At 1.0×, the tests of requirement 1 fail before the fix for sentences 1, 2, 4, 7 and 8, which were wrong in
   each run that measured them.
8. The tests of unit 0053 with the real aligner pass, with the references of its sentences brought to the words that the
   voice says, as under "Decisions".
9. The README no longer says that the names of punctuation are not given, and says what is given for symbols and for
   names that are spelled out.
10. The project's sample file of the Markdown features holds the sentences 1 to 8 in a section of their own before the
    two chapters, each as
    a paragraph, so that they can be listened to in the sandbox IDE. (was BTR2)
11. The plugin holds no list of names or words, in its code or in a file, that decides which names are spelled out. The
    tests of requirement 3 also cover names that this spec does not mention, some that the voice spells and some that it
    reads as a word. The table of symbols and the words for numbers are no such list.

## Decisions

- The usage this unit supports is that of unit 0053: a listener reading an English Markdown file in the IDE with the
  aligner model in place, with the paths, names, versions and numbers that technical text holds.
- **The references of unit 0053 change with this unit.** They leave out the slash at the end of the path and the
  "equals" of the setting. Its first requirement therefore holds "covers" at 5.88, half a second before the voice, and a
  right start would fail its test. The spec of unit 0053 stays as it is, and only the references in the tests change.
- **What the voice says decides whether a name is spelled, and not a rule on capitals.** A rule that spells every run of
  capitals gives "JSON" and "PATH" wrongly, and misses "npm". The plugin can ask for the phonemes of a name between
  words in lower case, so it can tell. How it does so is for the plan. A list of names was rejected by the human, as it
  would fix only the names in it.
- **A table of symbols over the times of the speech model itself.** The model knows how long each sound lasts, so its
  own times would need no table, no words for numbers and no aligner. sherpa-onnx does not give them, so the plugin
  would have to run the model through ONNX Runtime in place of sherpa-onnx. The human rejected that as too much for what
  is left to fix. The table can miss a symbol, and the word after it can then come early.
- **Both parts are needed.** With the symbols named but "APP" given as one word, "that" in sentence 8 still came at 2.20
  in place of 2.77.
- The trial covered 67 sentences at both speeds: 12 of unit 0053, 45 taken at random from the documents of this project
  and 10 written for it. In the 12, the words more than 0.25 seconds from the voice went from 13 to 0. In the other 55
  they went from 27 to 14, of which 5 are in sentence 8, before "APP" was given as letters.
- A limitation: the voice says `>=` as "greater or equal" and `!=` as "not equals", in one breath. Given as those words,
  the "10" after `>=` came 0.3 seconds late at 1.5×, where it is right today. Such a pair is given as it is now, and so
  is `<=`, which the voice says in the same way.
- A limitation: "backslash" and "tilde" are not in the dictionary of the aligner, so each is one unknown word. The words
  after the backslashes of sentence 6 are right with it.
- A limitation: a name is judged by how the voice says it between words in lower case, and not in its own sentence. In a
  short sentence mostly in capitals, such as "The APP is SET.", the voice reads both as words, and the plugin gives
  their letters.
- A limitation: the table goes by the characters around a symbol. An abbreviation joined to the next word, as
  `Mr.Smith`, is given a "dot" that the voice does not say. Text that is written with its spaces has no such case.
- The names are those of American English, as unit 0053 has it for numbers.

## Non-goals

- How the voice says symbols and names, and whether it should say them at all.
- The estimate, which is used without the aligner model and for the first piece of a reading until its alignment
  arrives.
- The other words of the trial that are still off, such as "orchestrate" in a command of several words, whose cause was
  not looked for.

## Beyond the request

1. BTR1: The digits after a point one by one, as the voice says `1.13.8` as "one point one three point eight". It costs
   a small rule and its tests. Without it nothing was seen to go wrong: over the 67 sentences it put no further word
   within 0.25 seconds of the voice.
2. BTR2: taken, now R10
