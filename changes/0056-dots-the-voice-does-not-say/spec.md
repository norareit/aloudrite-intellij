# Dots that the voice does not say

## Context

Unit 0054 gives the aligner the names of the symbols that the voice says, by a table that it read from the phonemes. The
table has a dot as said before a letter or a symbol that is said, and between white space. That is right for one dot, as
in `agent.sh`, and wrong for several, as in `../../lib`, and for most dots that stand alone, as in
`git add . && git commit`. This unit is about the first: the single dot that stands alone is left as it is, see BTR3.
Reviewers of the variants of unit 0054 found this in several runs. Version 1.1.1 holds that table.

## Observed behavior

The agent measured this on 2026-12-26 on the code of version 1.1.1, on Linux x64 with the fp32 model and Heart. Each
sentence was spoken five times at each speed, and the audio aligned twice: with the words that the plugin gives, and
with the words that the voice says, as the phonemes have them. "Late" is how much later a word starts with the words of
the plugin.

| Sentence | Voice says | Plugin gives | At 1.0× | At 1.5× |
|---|---|---|---|---|
| The directory `../../../bin` is available. | dot slash slash slash bin | dot dot slash dot dot slash dot dot slash bin | right | alignment fails, 5 of 5 |
| Run `../../../../gradlew test` in the folder of the module. | dot, four times slash, gradlew | four times dot dot slash, gradlew | "test" 0.33 to 0.91 s late, and in 3 of 5 every word after it 0.41 s or more | alignment fails, 5 of 5 |
| Wait...what is this about? | wait what | wait dot dot dot what | right | alignment fails, 5 of 5 |
| Run `../../tools/build` to build the plugin. | dot slash slash tools slash build | dot dot slash dot dot slash tools slash build | the words after it about 0.3 to 0.4 s late, 3 of 5 | right |
| The command `git diff main...dev` shows the changes. | main dev | main dot dot dot dev | right | "shows" 0.26 s late, 5 of 5 |
| Run `cp -r .. dest` in the folder. | c p r dot dest | c p r dest | "dest" 0.44 s and "in" 0.26 s early, 5 of 5 | "dest" 0.24 s early, 5 of 5 |

* Where the alignment fails, the plugin falls back to the estimate for the whole piece, as without the aligner model
* The last sentence was measured by the reviewer of this spec on 2026-12-28, in the same way. There the plugin gives a
  word too few, and not too many
* With the words that the voice says, no alignment failed
* One pair of dots, as in `../src/main.kt`, is given as two, but no word came more than 0.1 seconds late

## Expected behavior

Dots in a row, and the dots of a path, are given to the aligner as often as the voice says them, so that a piece that
holds them is aligned and the words after them are highlighted when the voice says them.

## Steps to reproduce

1. Have the fp32 speech model and the aligner model in place, and "Highlight the word being read" checked
2. Open a Markdown file that holds a short first paragraph, and the first sentence of the table as its second, so that
   the sentence is aligned before it plays
3. Press "Read Aloud" at 1.5×: the words of the second paragraph are highlighted by the estimate, as its alignment
   failed

The agent measured the alignment, and did not look at the highlight in the IDE.

## Root cause

The rule looks only at what follows a dot. Each dot of a run is followed by a dot that is said, up to the last, so all
are given. The aligner then has words for which there is no speech. At 1.5× it fails on some of them, probably because
the audio is too short to hold all those words. The aligner gives no reason. Two dots that end a word are
followed by white space, so neither is given, though the voice says "dot" where they are a word of their own and a
lowercase letter comes next.

The phonemes that the plugin hands the engine show what the voice says:

| Dots | Voice says | Examples |
|---|---|---|
| One, or two in a row, before a letter or a symbol that is said | "dot" once | `./gradlew`, `../lib`, `foo..bar`, `0..n` |
| Three or more in a row | nothing | `...args`, `main...dev`, `.../lib` |
| Any that follow a dot already said, with only slashes, backslashes and one or two dots in a row between | nothing | `../../lib` is "dot slash slash lib", `../../../bin` is "dot slash slash slash bin", `..\..\..\bin` is "dot backslash backslash backslash bin", `../.env` is "dot slash env", and `cp -r ../.. dest` is "c p r dot slash dest" |
| Any between two single letters | nothing | `e.g.`, `a..z`, `a .. b` |
| Two that are a word of their own, before white space and a lowercase letter | "dot" once | `cp -r .. dest`, `cp .. x` |
| Two that are a word of their own, before anything else or at the end of a piece | nothing | `cd .. && ls`, `mv .. Backup`, `cp .. /tmp`, and `cd ..` where the inline code ends |

Where two rows fit, one that says nothing goes before one that says "dot". An ellipsis is not said, so a dot after it
is: `.../../lib` is "slash dot slash lib", and `../.../../lib` is "dot slash slash dot slash lib". A letter or a digit
between also starts anew: `.git/../.github` is "dot git slash dot slash github". The rows on two dots that are a word of
their own were read from the phonemes on 2026-12-28.

## Fix

The plugin gives the aligner a "dot" where the table above says that the voice says one, and only there. One dot that
stands alone between white space is given as before, also between two single letters.

## Requirements

1. A dot, or a run of dots, is given to the aligner as the table above says.
2. At 1.5×, the alignment of the first three sentences of "Observed behavior" does not fail.
3. In the six sentences of "Observed behavior", the start that the plugin uses for every word after the first dot is
   within 0.25 seconds of the reference for the same audio, at 1.0× and at 1.5×. The reference is that audio aligned
   with the words the voice says, written out by hand.
4. The words given for a text without such dots are the same as before. So are "point" in a number, the names of all
   other symbols, what is given for a dot before a digit, and what is given for one dot that stands alone between white
   space.
5. The highlight covers the same characters for every word as before, and what the voice is given is unchanged.
6. Regression tests cover requirements 1 and 4 without the aligner, with every example of the table under "Root
   cause", and requirements 2 and 3 with the real engine and aligner. The tests of requirement 2 fail before the fix.
7. The tests of units 0053 and 0054 with the real aligner pass.
8. The README says how often a run of dots is given.

## Decisions

- The usage this unit supports is that of units 0053 and 0054: a listener reading an English Markdown file in the IDE
  with the aligner model in place, with the paths, names, commands and numbers that technical text holds.
- **A variant of unit 0054 holds a working rule for runs of dots**, in commits `ae05cd7` and `d418198`, with its tests
  in `fdb6b36` and `a2598e6`, on the variant `sonnet-5-6-r5`. Its branch is on the developer's machine and not
  published. The agent ran 18 examples through all 35 variants of the five runs of that unit, and 19 more through the
  five variants that did best. None gets all of them right. This one is the only one that is right for all 20 paths
  and runs that were tried. It was built from the state before unit 0054, so its code differs from that of the project.
- **The table of unit 0054 is corrected here and not in its spec**, which is frozen. For dots, the table of this unit
  takes its place.
- **A rule on characters and not a question to eSpeak NG for each text**, as unit 0054 has it for symbols. The rule was
  right for all texts that were tried but the one of the limitation on `ls ../*.kt` below.
- A limitation: only slashes and backslashes join a chain of dots. With another symbol between, as in `ls ../*.kt`, the
  plugin gives a "dot" before `kt` that the voice does not say there, though it says the one of `*.kt` and of
  `src/*.kt`. One such path was read from the phonemes and no times were measured, so the rule of the voice is not
  known.
- A limitation: two dots that end a longer word are given nothing, as in version 1.1.1. Before white space and a
  lowercase letter the voice says "dot" for some of them, as in `cp -r lib/.. dest`, `cp -r lib\.. dest`,
  `cp foo/bar.. dest` and `cp src/lib.. dest`, and not for others, as in `cp lib.. dest`, `cp v2.. dest` and
  `cp -r .../.. dest`. No rule on the characters was found that tells them apart. Where the "dot" is missing, the
  reviewer of this spec measured `dest` 0.44 seconds early at 1.0× in `cp foo/bar.. dest`, 5 of 5. Nor does the voice
  say a pair that is a word of its own after another such pair, as in `cp -r .. .. dest`, where the plugin gives one
  "dot".
- A limitation: the row on two single letters holds for no punctuation next to those letters in general. Punctuation
  after the second letter is passed over, as in `a .. b, c`, and the word before the pair is taken as it stands. With an
  opening bracket before the first letter or a comma after
  it, as in `(a .. b)`, `[a .. b]` and `a, .. b`, the plugin gives a "dot" that the voice does not say, so that the
  silent pair has a start of its own. The reviewer of the build found this as `S4`, after three rounds in which each fix
  for punctuation near such a pair broke another arrangement of it.
- A limitation: a dot is judged by the characters around it. An abbreviation joined to the next word, as `Mr.Smith`, is
  still given a "dot" that the voice does not say, as unit 0054 has it.

## Non-goals

- How the voice says dots, and whether it should say them at all.
- One dot that stands alone between white space, as in `git add . && git commit`, which is BTR3.
- The estimate, and what the plugin does where an alignment fails for another reason.
- Names that begin with an abbreviation, such as `EGA`, which are given as a word though the voice spells them. In the
  sentence that was measured no word came more than 0.1 seconds early or late.

## Beyond the request

1. BTR1: The "dot" that the voice says before a number, as in `.5` and `v.2`, which the plugin does not give. It costs
   one more case in the rule and its tests. Without it, `.5` itself was highlighted 0.29 seconds late at 1.0×, and the
   words after it were right. For `v.2` nothing was off.
2. BTR2: The "dot" that opens inline code before white space and a lowercase letter, as in `. venv/bin/activate`, which
   the voice says and the plugin does not give. It costs one more case in the rule and its tests. Without it, the words
   after it may come early, which was not measured.
3. BTR3: One dot that stands alone between white space, which the plugin always gives. The voice says it only before a
   lowercase letter, as in `red . blue` and `cp -r . dest`, and not before anything else or at the end of a piece, as
   in `git add . && git commit`, `find . -name` and `red . Blue`, nor between two single letters, as in `a . b`. It
   costs a second rule, about 35 changed lines by commit `f59482d`, with its test in `e01fde7`, on the variant
   `opus-5-6-r5` of unit 0054, which does not leave out a dot between two single letters, and a requirement that such a
   dot has no start of its own. Without it, a dot that is not said, as in `git add . && git commit`, `cp . /tmp` and
   `docker build . -t app`, is given a start of its own at both speeds, so the highlight can land on it while nothing
   is said, and in "Copy it with `cp . /tmp` and look there." the word `/tmp` came 0.31 seconds late at 1.0×, 5 of 5.
