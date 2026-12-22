# The word highlight runs ahead after code

## Context

The strong highlight shows the word that is heard. Its time comes from the forced aligner, which is given the audio of a
piece and the words of that piece, and gives the start of each word. While listening to a spec with version 1.1.0, the
developer saw the highlight run far ahead of the voice in a sentence that holds a path in inline code and several
numbers, and suspected units 0049 and 0050.

## Observed behavior

The developer heard this sentence of a Markdown file:

> The research in `research/2026-12-21-declines-and-run-outs/` covers 416 orchestrator runs of 208 units in 16 projects,

When the voice began the path, the highlight jumped to "covers" and stayed mostly ahead. It stood still for a while at
208, and later at 16 until the voice had caught up.

The agent reproduced the cause on 2026-12-22, on `master` at `0ec8e2f`, on Linux x64 with the fp32 model, Heart and
1.0×, by making the sentence with the engine and aligning it as the plugin does. The reference is the same audio,
aligned with the path cut into its words and every number written in words. Starts in seconds, in a piece of 11.70
seconds:

| Word | Start the plugin uses | Reference |
|---|---|---|
| the path | 0.75 | 0.71 |
| covers | 1.27 | 5.88 |
| 416 | 1.75 | 6.83 |
| orchestrator | 2.25 | 7.94 |
| 208 | 3.78 | 9.25 |
| 16 | 4.57 | 10.50 |
| projects | 5.33 | 10.96 |

Other sentences, made the same way, show how far it reaches. Each is a paragraph of its own, and its reference is the
same audio aligned with the words of the sentence, those of the code, path or number written as the second list gives
them:

1. The sentence above
2. Open `src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt` in the editor and look at the first function.
3. The test `theSentencesOfTheTrialAreAlignedOneIntervalToAWordInOrderWithinTheAudio` runs the real engine and then the
   aligner.
4. The commit `269ca8b` records the fixes of the review findings.
5. Set `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` before you run the measurement in the core module.
6. The function `parseConfig` returns null when the file is missing.
7. The settings are in `agentrite.json` at the root of the project and hold the default branch.
8. The class `HighlightFollowingMeasurement` runs only where the model is in its folder.
9. The research in research/2026-12-21-declines-and-run-outs/ covers many runs of the units in the projects.
10. It moved from version 1.13.8 to version 2.0.2 and takes 21,944,710 bytes on the disk of the user.

The words of the reference:

- 1 and 9: "research two thousand twenty six twelve twenty one declines and run outs", and in 1 "four hundred sixteen",
  "two hundred eight" and "sixteen"
- 2: "src main kotlin com ritenoar aloudrite core word alignment kt"
- 3: "the sentences of the trial are aligned one interval to a word in order within the audio"
- 4: "two hundred sixty nine ca eight b"
- 5: "aloudrite measure highlight following one"
- 6, 7 and 8: "parse config", "agentrite json" and "highlight following measurement"
- 10: "one point thirteen point eight", "two point zero point two" and "twenty one million nine hundred forty four
  thousand seven hundred ten"

| Sentence | Word | Start the plugin uses | Reference |
|---|---|---|---|
| 2 | in | 1.52 | 8.05 |
| 3 | runs | 2.06 | 5.43 |
| 4 | records | 1.59 | 2.60 |
| 5 | before | 2.29 | 2.94 |
| 6, 7 and 8 | the first after the code | right | within 0.01 |
| 9, a path in plain text | covers | 1.90 | 5.94 |
| 10 | to | 1.64 | 2.82 |
| 10 | and | 2.32 | 4.88 |
| 10 | bytes | 4.01 | 8.98 |

At 1.5× the same fault shows, though not in every one of these sentences: "covers" in sentence 1 comes at 1.06 in place
of 3.66, while the words after the path in sentence 2 are right.

A symbol that stands alone, in code or in plain text, costs the whole sentence its alignment. For "Set `max_threads = 6`
in the file and start it again." and "The sum a + b is given to the function as its first value." the plugin gets no
times from the aligner, and every word of the sentence is highlighted by the estimate.

## Expected behavior

The strong highlight follows the voice through code, paths and numbers and in the words after them, as it does in a
sentence without them.

## Steps to reproduce

1. Have the fp32 speech model and the aligner model in place, and "Highlight the word being read" checked
2. Open a Markdown file that holds a short first paragraph, and the sentence under "Observed behavior" as its second, so
   that the sentence is aligned before it plays
3. Press "Read Aloud": while the voice reads the path, the highlight moves on to "covers" and the words after it

The agent reproduced the times that the highlight uses, and did not look at the highlight in the IDE.

## Root cause

The aligner knows words by the dictionary of its model. A word that the dictionary lacks is given to it as one unknown
word, for which it finds only a short stretch of speech. The plugin splits the words it gives only at white space, so a
path that is spoken for five seconds is one unknown word, and so is each number, as the dictionary holds no digits. The
aligner then lays the words after it over the speech of the path. It still gives each word one interval, with its text.
The plugin checks that, that the starts are in order and within the audio, and that each end is finite and not before
its start. The wrong times pass all of it, so they are used in place of the estimate.

A symbol such as "=" or "+" is not punctuation to the plugin, so one that stands alone is given to the aligner as a
word. The aligner gives no start for it, the starts are then one fewer than the words, and the plugin drops them all.

Unit 0050 brought this to inline code. Before it, inline code was a piece of its own. In all five pieces of inline code
alone that the agent tried, the aligner failed, the one word of the piece was highlighted by the estimate, which is
right for a single word, and the words after it were aligned in a piece of their own. On the versions before unit 0050
and before unit 0049, "covers" starts 0.09 seconds into its own piece, as it should. Unit 0049 has no part in it: both
versions gave the same times.

The weakness itself dates from unit 0028, which brought the aligner. A path in plain text, without backticks, as in
sentence 9, goes wrong in the same way on all three versions.

## Fix

The aligner is given a word of the plugin as the words the voice says for it, as far as they can be told from its
characters: cut at the punctuation and symbols inside it, at the capitals of a joined name and between letters and
digits, with each number in words, the point between the parts of a version or a decimal said as "point" and a grouped
number read as one. The start of the word is that of the first of them. A symbol that stands alone is given as a word
that the dictionary lacks, as an emoji already is.

## Requirements

1. In each of the sentences 1 to 8 under "Observed behavior", the start that the plugin uses for every word after the
   code is within 0.25 seconds of the reference for the same audio, at 1.0× and at 1.5×.
2. The same holds for every word after the path in sentence 9, whose path is in plain text.
3. A path, a joined name and a number each stay one word for the highlight, which covers the same characters as before.
   What the voice is given, and so what is heard, is unchanged.
4. The aligned times of a sentence with neither digits, nor punctuation inside a word, nor a symbol, nor a joined name,
   are found from the same words as before.
5. Regression tests cover the words given to the aligner without a model, for a path, a joined name, a hash, a number, a
   version, a grouped number and a symbol that stands alone, and the times of requirements 1, 2, 7 and 8 with the real
   engine and aligner. At 1.0×, the tests of the times fail before the fix for the sentences that "Observed behavior"
   shows to be wrong.
6. The description in the README of how the word heard is found says what the aligner is given for code, paths, numbers
   and symbols.
7. The two sentences with a symbol that stands alone, under "Observed behavior", are aligned: each of their words, the
   symbol among them, has a start, at 1.0× and at 1.5×.
8. In sentence 10, the start of every word after the first version is within 0.25 seconds of the reference for the same
   audio, at 1.0× and at 1.5×. (was BTR1)

## Decisions

- The usage this unit supports is a listener reading an English Markdown file in the IDE with the aligner model in
  place, with the paths, names, hashes, versions and numbers that technical text holds.
- **Cutting alone is not enough.** With the path cut but the numbers left as digits, "covers" was right, and
  "orchestrator" came at 6.84 in place of 7.94. With the numbers in words but the path whole, "covers" came at 3.33 in
  place of 5.88. Both are needed for the sentence the developer heard.
- **Unit 0050 is not undone.** Making inline code a piece of its own again would hide the fault for inline code only,
  and bring back the broken sentences that the developer chose to be rid of.
- **Falling back to the estimate was rejected as the fix.** In this sentence the estimate is much nearer than the
  aligner, but still showed "orchestrator" about a second early, and it follows the voice clearly less well in general:
  75% against 97% on the sentences of unit 0028.
- A number need not be put in the very words the voice uses, as a year may be read in two ways. Requirement 1 judges the
  times.
- The voice says "point" between the parts of a version and of a decimal, as the phonemes that eSpeak NG gives for
  `1.13.8`, `2.0.2` and `0.25` show. Without that word, the word after a version came more than a second early.
- A limitation: a part that the dictionary lacks, such as "aloudrite", is still one unknown word. The measured sentences
  hold several, and the words after them are right.
- **A symbol that stands alone is given as an unknown word, not left out.** Both gave the sentences their alignment.
  Left out, the symbol would have no start and never be highlighted, though the estimate highlights it today, and the
  word after it can come early: at 1.0× the "6" came at 0.94, against 1.30 with the unknown word and 1.32 with "equals",
  which the voice says.

## Non-goals

- The estimate is unchanged. A machine without the aligner model uses it, and so does the first piece of a reading until
  its alignment arrives, which can be while it plays.
- The light highlight of the sentence, which does not use the aligner.
- How the voice pronounces code, paths and numbers.

## Beyond the request

1. BTR1: taken, now R8
2. A check that drops an alignment that cannot be right, such as one whose last word ends seconds before the audio does,
   and uses the estimate for that piece. It costs a limit to choose and its tests. Without it, text that this unit did
   not foresee can still send the highlight far ahead, which the listener sees and can report.
