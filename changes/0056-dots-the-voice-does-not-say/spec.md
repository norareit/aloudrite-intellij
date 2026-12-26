# Dots that the voice does not say

## Context

Unit 0054 gives the aligner the names of the symbols that the voice says, by a table that it read from the phonemes. The
table has a dot as said before a letter or a symbol that is said, and between white space. That is right for one dot, as
in `agent.sh`, and wrong for several, as in `../../lib`, and for most dots that stand alone, as in
`git add . && git commit`. Reviewers of the variants of unit 0054 found this in several runs. Version 1.1.1 holds that
table.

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
| Copy it with `cp . /tmp` and look there. | c p, slash t m p | c p dot slash t m p | "/tmp" 0.31 s late, 5 of 5 | right |

* Where the alignment fails, the plugin falls back to the estimate for the whole piece, as without the aligner model
* A dot that stands alone and is not said, as in `git add . && git commit`, `cp . /tmp` and `docker build . -t app`, is
  given a start of its own at both speeds, so the highlight can land on it while nothing is said
* With the words that the voice says, no alignment failed
* One pair of dots, as in `../src/main.kt`, is given as two, but no word came more than 0.1 seconds late

## Expected behavior

Dots are given to the aligner as often as the voice says them, so that a piece that holds them is aligned and the words
after them are highlighted when the voice says them.

## Steps to reproduce

1. Have the fp32 speech model and the aligner model in place, and "Highlight the word being read" checked
2. Open a Markdown file that holds a short first paragraph, and the first sentence of the table as its second, so that
   the sentence is aligned before it plays
3. Press "Read Aloud" at 1.5×: the words of the second paragraph are highlighted by the estimate, as its alignment
   failed

The agent measured the alignment, and did not look at the highlight in the IDE.

## Root cause

The rule looks only at what follows a dot. Each dot of a run is followed by a dot that is said, up to the last, so all
are given. A dot that stands alone is given wherever white space lies on both sides, where the voice takes most of them
as a full stop. The aligner then has words for which there is no speech. At 1.5× it fails on some of them, probably
because the audio is too short to hold all those words. The aligner gives no reason.

The phonemes that the plugin hands the engine show what the voice says:

| Dots | Voice says | Examples |
|---|---|---|
| One, or two in a row, before a letter or a symbol that is said | "dot" once | `./gradlew`, `../lib`, `foo..bar`, `0..n` |
| Three or more in a row | nothing | `...args`, `main...dev`, `.../lib` |
| Any that follow a dot already said, with only slashes or backslashes between | nothing | `../../lib` is "dot slash slash lib", and `../.env` is "dot slash env" |
| Any between two single letters | nothing | `e.g.`, `a..z`, `a . b` |
| One alone between white space, before a lowercase letter | "dot" | `red . blue`, `cp -r . dest` |
| One alone between white space, before anything else or at the end of a piece | nothing | `git add . && git commit`, `find . -name`, `red . Blue` |

An ellipsis is not said, so a dot after it is: `.../../lib` is "slash dot slash lib". A letter or a digit between also
starts anew: `.git/../.github` is "dot git slash dot slash github".

## Fix

The plugin gives the aligner a "dot" where the table above says that the voice says one, and only there.

## Requirements

1. A dot, or a run of dots, is given to the aligner as the table above says, for a dot before a letter or a symbol and
   for one that stands alone.
2. At 1.5×, the alignment of the first three sentences of "Observed behavior" does not fail.
3. In the six sentences of "Observed behavior", the start that the plugin uses for every word after the first dot is
   within 0.25 seconds of the reference for the same audio, at 1.0× and at 1.5×. The reference is that audio aligned
   with the words the voice says, written out by hand.
4. A dot that stands alone and is not said has no start of its own.
5. The words given for a text without such dots are the same as before. So are "point" in a number, the names of all
   other symbols, and what is given for a dot before a digit.
6. The highlight covers the same characters for every word as before, and what the voice is given is unchanged.
7. Regression tests cover requirements 1, 4 and 5 without the aligner, with every example of the table under "Root
   cause", and requirements 2 and 3 with the real engine and aligner. The tests of requirement 2 fail before the fix.
8. The tests of units 0053 and 0054 with the real aligner pass.
9. The README says how often a run of dots is given.

## Decisions

- The usage this unit supports is that of units 0053 and 0054: a listener reading an English Markdown file in the IDE
  with the aligner model in place, with the paths, names, commands and numbers that technical text holds.
- **Two variants of unit 0054 hold working rules, to be taken as a starting point and not merged.** Their branches are
  on the developer's machine and not published. The agent ran 18 examples through all 35 variants of the five runs of
  that unit, and 19 more through the five variants that did best. None gets all of them right.
    - Runs of dots: commits `ae05cd7` and `d418198`, with their tests in `fdb6b36` and `a2598e6`, on the variant
      `sonnet-5-6-r5`. It is the only one that is right for all 20 paths and runs that were tried. For dots alone it
      still has the fault.
    - Dots alone: commit `f59482d`, with its test in `e01fde7`, on the variant `opus-5-6-r5`. It is the only one that
      gives a dot alone by the letter after it. It does not leave out a dot between two single letters, and for runs of
      dots it has the fault.
    - Both variants were built from the state before unit 0054, so their code differs from that of the project.
- **The table of unit 0054 is corrected here and not in its spec**, which is frozen. For dots, the table of this unit
  takes its place.
- **A rule on characters and not a question to eSpeak NG for each text**, as unit 0054 has it for symbols. The rule was
  right for all texts that were tried.
- A limitation: a dot is judged by the characters around it. An abbreviation joined to the next word, as `Mr.Smith`, is
  still given a "dot" that the voice does not say, as unit 0054 has it.

## Non-goals

- How the voice says dots, and whether it should say them at all.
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
