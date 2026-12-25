# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: sol-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | sol-r2 |
| 2 | 8.7 | sonnet-5-6-r2 |
| 3 | 8.5 | fable-r2 |
| 4 | 8.4 | opus-5-6-r2 |
| 5 | 8.2 | opus-5-5-r2, astra-r2 |
| 7 | 7.7 | sonnet-5-5-r2 |

## Without each criterion

* Without `time`: sonnet-5-6-r2 (differs from the recommended)
* Without `review-rounds`: sol-r2
* Without `open-findings`: sol-r2
* Without `checks`: sol-r2
* Without `tokens`: sonnet-5-6-r2 (differs from the recommended)
* Without `cost`: sonnet-5-6-r2, fable-r2 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r2 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r2

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r2.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
* The variants were cut from: 205c3229100de0abb726cd09171e0daf6a181d06

## Weights

* time: 1
* review-rounds: 1
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 1
* cost: 1
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | opus-5-5-r2, fable-r2, sonnet-5-5-r2 | sonnet-5-5-r2 |
| 2 | yes | opus-5-5-r2, sonnet-5-6-r2, sol-r2, fable-r2, sonnet-5-5-r2 | astra-r2 |
| 3 | yes | sol-r2, astra-r2, sonnet-5-5-r2 | - |
| 4 | no | opus-5-5-r2, opus-5-6-r2, fable-r2, sonnet-5-5-r2 | - |
| 5 | yes | opus-5-5-r2, sonnet-5-6-r2, sonnet-5-5-r2 | sol-r2, sonnet-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 6 | yes | opus-5-5-r2, sonnet-5-6-r2, sol-r2, opus-5-6-r2, fable-r2, sonnet-5-5-r2 | - |
| 7 | no | sonnet-5-6-r2 | sonnet-5-6-r2, opus-5-6-r2, fable-r2 |
| 8 | yes | opus-5-5-r2 | sol-r2, astra-r2 |
| 9 | no | opus-5-5-r2 | - |
| 10 | yes | sonnet-5-6-r2 | opus-5-6-r2, fable-r2 |
| 11 | yes | astra-r2 | astra-r2 |
| 12 | no | sonnet-5-6-r2 | sonnet-5-5-r2, fable-r2 |
| 13 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 14 | no | sonnet-5-6-r2 | - |
| 15 | no | sol-r2, astra-r2 | - |
| 16 | no | sol-r2 | opus-5-6-r2, astra-r2 |
| 17 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 18 | no | astra-r2 | sol-r2, opus-5-6-r2 |
| 19 | yes | opus-5-6-r2, sonnet-5-5-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, astra-r2 |
| 20 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, astra-r2 |
| 21 | no | opus-5-6-r2 | - |
| 22 | no | fable-r2 | sol-r2 |
| 23 | no | fable-r2 | - |
| 24 | no | sonnet-5-5-r2 | - |
| 25 | no | sonnet-5-5-r2 | - |
| 26 | no | sonnet-5-5-r2 | - |
| 27 | no | sonnet-5-5-r2 | - |
| 28 | no | sonnet-5-5-r2 | sonnet-5-5-r2 |

### Case 1

Problem: The 1.0× timing regression for sentence 5 does not reliably expose the pre-fix failure required by R5.

* Reported on opus-5-5-r2: `S1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S2` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S2` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The normal-speed test includes the setting. The two alignments on pre-fix syntheses are not in the
  diff.
* sonnet-5-5-r2: present. The real timing list explicitly skips from sentence 4 to 6. No timing assertion can fail for
  sentence 5 on the old code; the tokenizer assertion does not exercise R5's times.
* sonnet-5-6-r2: not-judged. The comparison starts at before against the listed expansion, but the diff cannot establish
  the distribution of pre-fix starts.
* opus-5-5-r2: not-judged. TIMED_SENTENCES includes the setting once per speed without equals in the reference. Whether
  pre-fix audio reliably exceeds the tolerance requires runs.
* opus-5-6-r2: not-judged. The setting has makings = 10. Repetition is visible, but whether any of ten renderings
  reliably detects the old failure is not.
* astra-r2: not-judged. The test measures before, but whether it fails consistently on the old tokenizer across engine
  runs is not statically observable.
* fable-r2: not-judged. Case 5 compares the same audio twice at 1.0×. The code does not establish how often the old
  starts fall within 0.25 seconds.

### Case 2

Problem: An invisible format control between letters, such as a soft hyphen, word joiner or zero-width space, splits an
ordinary word or disappears from its aligner input.

* Reported on opus-5-5-r2: `S2` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S2` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S3` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. LETTER_RUN includes Cf after the first letter. Tests preserve soft hyphens, zero-width spaces and word
  joiners.
* sonnet-5-5-r2: absent. LETTERS consumes Cf after each letter and the regression checks both co­operate and foreground
  with an internal zero-width space.
* sonnet-5-6-r2: absent. WITH_A_LETTER admits format characters and the soft-hyphen test expects the unchanged word.
* opus-5-5-r2: absent. lettersAt advances past formattingBeforeALetterEnd when another letter follows, retaining the
  joiner in the original substring.
* opus-5-6-r2: absent. WRITTEN_AFTER_A_LETTER includes Cf, so an internal format control stays in the same letter run.
* astra-r2: present. LETTER_RUN allows letters and marks but not Cf. RUN.findAll therefore returns co and operate
  separately for a soft hyphen between them.
* fable-r2: absent. OF_A_WORD excludes punctuation, symbols and ASCII digits, not format characters. The dis­play test
  keeps the soft hyphen.

### Case 3

Problem: Ordinary prose loses combining accents or is cut at them instead of preserving the original word, as in
decomposed café and naïve.

* Reported on sol-r2: `C1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* Reported on astra-r2: `S2` in review-2026-12-24T162832Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: absent. LETTER_RUN retains marks and format controls, covering both the decomposed accents and the soft hyphen
  in the original report.
* sonnet-5-5-r2: absent. LETTERS keeps marks with a letter and the plain-word regression includes decomposed naïve and
  café.
* sonnet-5-6-r2: absent. LETTER attaches any marks to the base and the decomposed étude test checks the result.
* opus-5-5-r2: absent. isOfALetter includes all three mark categories; the test retains the final accent of Cafe.
* opus-5-6-r2: absent. LETTER permits marks after the base and the test keeps the accent in decomposed Cafés.
* astra-r2: absent. LETTER_RUN now accepts marks after the initial letter and the prose test checks both decomposed
  words intact.
* fable-r2: absent. A combining mark is part of OF_A_WORD, so neither a medial nor a final accent ends the run.

### Case 4

Problem: The trial highlight-share verification relies on a comparison across different syntheses that the recorded
measurements do not establish.

* Reported on opus-5-5-r2: `P1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `P1` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The diff checks trial words, not which audio was used for the plan's share comparison.
* sonnet-5-5-r2: not-judged. The trial-word test does not show what share comparison was marked complete in the plan.
* sonnet-5-6-r2: not-judged. Neither the plan's comparison nor the measured trial shares are supplied in the diff.
* opus-5-5-r2: not-judged. The trial-input test is visible, but the final plan's percentage criterion and its
  verification are not.
* opus-5-6-r2: not-judged. The plan checkbox and the before and after percentages in the record are excluded.
* astra-r2: not-judged. The trial-input assertions cannot show the verification criterion or its recorded measurements.
* fable-r2: not-judged. The comparison rule and the within-tree spreads needed to evaluate it are in omitted unit
  documents.

### Case 5

Problem: Real timing tests nest resource callbacks, case traversal or per-piece checks more than two levels deep.

* Reported on opus-5-5-r2: `C1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T160204Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: present. assertSymbolStarts nests sentences.flatMap, pieces.flatMap and mapIndexedNotNull inside
  withRealEngineAndAligner. The timing callback also nests case and piece mappings.
* sonnet-5-5-r2: present. The missing-marker check is now explicit, but both entry points still nest two flatMap
  callbacks inside the model callback, even on one line.
* sonnet-5-6-r2: absent. forEachSpeed contains one sentence loop per test. The symbol helper calls hasAStartForEveryWord
  rather than nesting a third predicate.
* opus-5-5-r2: absent. atEachSpeed builds cases outside withRealTools. Each test nests only one flatMap in the callback
  and delegates the sentence and piece checks.
* opus-5-6-r2: present. The symbol test nests speed, sentence and piece loops inside withRealEngineAndAligner, then
  filters and maps the words.
* astra-r2: present. everyWordIncludingTheSymbolHasAStart puts piece filters and mappings inside the examples loop
  inside the model callback. The shared helper also loops over speeds inside two use scopes.
* fable-r2: present. Both tests put a sentence flatMap inside a speed flatMap inside withTheRealEngineAndAligner.

### Case 6

Problem: A decomposed accent next to a capital hides a joined-name boundary that is found with the precomposed spelling,
including at the end of an acronym.

* Reported on opus-5-5-r2: `C2` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T160204Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `C2` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `C1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C3` in review-2026-12-24T153717Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf checks the case of base letters and slices the original run. Tests cover caféParser and an
  accented capital after XML.
* sonnet-5-5-r2: absent. textsCutAtCapitals uses base indexes and retains the original marks when slicing. Both
  spellings of CaféConfig.kt are tested.
* sonnet-5-6-r2: absent. The lookbehind allows the preceding accent and WITH_A_LETTER skips the accent on the upcoming
  capital. Cafe and XML examples are tested.
* opus-5-5-r2: absent. letterBefore and letterAfter skip marks on both sides. Tests cover both spellings of caféConfig
  and APIÉtat.
* opus-5-6-r2: absent. BETWEEN_LETTERS spans the combining accent on either side. Tests cover both caféClient spellings
  and the accented acronym boundary.
* astra-r2: absent. BEFORE_CAPITAL consumes marks after the previous letter and allows them on the next capital before a
  lowercase letter. The accent-before-Logs test covers the former.
* fable-r2: absent. The boundary expression looks back across the accent and ahead across marks on a capital. New tests
  include both spellings of caféConfig and a marked acronym.

### Case 7

Problem: The capital detector imposes an arbitrary finite lookbehind limit on marks attached to the preceding letter,
losing the split on longer runs.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The base-index filter ignores marks across the entire run, regardless of count.
* sonnet-5-5-r2: absent. Base indexes are selected over all characters without limiting the number of skipped marks.
* sonnet-5-6-r2: present. Both lookbehinds use {0,8} for marks and controls. A ninth mark prevents the preceding base
  from matching.
* opus-5-5-r2: absent. letterBefore walks backward until a base character or the start, with no mark-count limit.
* opus-5-6-r2: present. BETWEEN_LETTERS is bounded at nine even though LETTER accepts arbitrarily many marks. Ten hide
  the boundary.
* astra-r2: absent. BEFORE_CAPITAL consumes an unbounded possessive repetition of marks rather than bounding a
  lookbehind.
* fable-r2: present. MARKS_OF_THE_LETTER_BEFORE permits at most four marks, so five can hide the preceding letter.

### Case 8

Problem: A standalone non-digit number such as ½ or Ⅻ yields no aligner part and therefore loses its start.

* Reported on opus-5-5-r2: `S3` in review-2026-12-24T160937Z-claude-opus-5-5.md
* sol-r2: present. Neither number matches a letter, ASCII digit, keycap or standalone symbol. WORD_RUN finds nothing and
  there is no empty-result fallback.
* sonnet-5-5-r2: absent. wordsOfPart supplies the unknown word when RUNS finds no letters or ASCII digits.
* sonnet-5-6-r2: absent. words.ifEmpty supplies the unknown word, including for the tested fraction.
* opus-5-5-r2: absent. wordsOfAPart falls back to the unknown word for an empty run list. A test covers both ½ and Ⅻ.
* opus-5-6-r2: absent. alignerWordsOf substitutes the unknown word when no run matches a nonempty part.
* astra-r2: present. RUN cannot match these number categories and the fallback requires a Unicode symbol, which neither
  is.
* fable-r2: absent. OF_A_WORD admits these number characters directly, so each remains one lowercased part.

### Case 9

Problem: The plan's rule for letter runs and capital boundaries omits the implemented handling of formatting characters
and marks.

* Reported on opus-5-5-r2: `P2` in review-2026-12-24T160937Z-claude-opus-5-5.md
* sol-r2: not-judged. The plan is unavailable for comparison with LETTER_RUN and namesOf.
* sonnet-5-5-r2: not-judged. The diff shows base-letter filtering but not the final plan's description of it.
* sonnet-5-6-r2: not-judged. The diff gives the regular expressions but not the plan's account of them.
* opus-5-5-r2: not-judged. The scanner is visible, but steps 4 and 5 of the final plan are excluded.
* opus-5-6-r2: not-judged. The final plan cannot be compared with the shared character class.
* astra-r2: not-judged. The plan's description of mark handling is not in the diff.
* fable-r2: not-judged. The unit's plan is omitted, so its description of the matching rules cannot be checked.

### Case 10

Problem: A trailing format control defeats the plural exception and causes an initialism such as URLs followed by a
zero-width space to split before its last capital.

* Reported on sonnet-5-6-r2: `S2` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The control stays in the run but not in bases, so the plural s is the last base.
* sonnet-5-5-r2: absent. The base-index filter skips FORMAT and isCutBefore sees the plural s as terminal.
* sonnet-5-6-r2: absent. The plural lookahead permits WITH_A_LETTER before and after s. The test checks URLs with a
  trailing zero-width space.
* opus-5-5-r2: absent. A trailing control is dropped rather than included by formattingBeforeALetterEnd, so URLs remains
  a single part, not ur and ls.
* opus-5-6-r2: present. LETTER retains the trailing control, but (?!s$) only exempts an s at the literal end. The
  boundary before L is accepted.
* astra-r2: absent. The trailing control is outside LETTER_RUN. The plural check sees URLs ending in s and does not
  split it.
* fable-r2: present. OF_A_WORD retains the control, while the plural exclusion requires s immediately at the end of the
  run. URLs then splits before L.

### Case 11

Problem: A combining accent on the last capital of an all-capitals plural defeats the final-s exception and splits the
decomposed spelling of RÉSUMÉs.

* Reported on astra-r2: `S2` in review-2026-12-24T163420Z-openai-gpt-6.2-sol.md
* sol-r2: absent. endsWithPlural uses bases without combining marks, so the last capital and s are adjacent for the
  check.
* sonnet-5-5-r2: absent. isPluralOfAcronym runs on the base string with the combining accents removed, not on the
  original code units.
* sonnet-5-6-r2: absent. The plural exclusion allows WITH_A_LETTER between the upcoming capital and s.
* opus-5-5-r2: absent. letterAfter skips the accent on the last capital before checking whether the next base is a
  terminal s.
* opus-5-6-r2: absent. The lookahead skips BETWEEN_LETTERS on the final capital before applying the terminal-s
  exclusion.
* astra-r2: present. BEFORE_CAPITAL allows marks on the upcoming capital in its positive lookahead, but the plural
  exclusion requires an unmarked capital immediately followed by s.
* fable-r2: absent. The plural exclusion explicitly allows marks between the final uppercase letter and s.

### Case 12

Problem: The README overstates the real timing test by presenting the reference as the words actually spoken or implying
that the standalone-symbol sentences also receive two alignments.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The README calls the reference explicitly expanded words and separately describes the symbol-start
  check.
* sonnet-5-5-r2: present. The README calls the second input the words the voice says. It is a hand-written expansion,
  for example omitting the path's final slash, not a check of the speech itself.
* sonnet-5-6-r2: absent. The README explicitly says the spec reference is not a transcription and that the symbol
  sentences are aligned once.
* opus-5-5-r2: absent. The README describes a written-out reference for ten sentences and separately requires starts for
  two symbol sentences.
* opus-5-6-r2: absent. The README identifies words written out by hand in the test and distinguishes the symbol check
  from the two-alignment comparison.
* astra-r2: absent. The README describes a reference alignment of the same audio and a separate check for a start on
  every word, not measured speech onsets.
* fable-r2: present. The README calls the reference the words the voice says, although the setting expansion goes
  straight from following to one, with no word for the equals sign.

### Case 13

Problem: The capital rule splits whole names known to the lexicon, such as McDonald and LaTeX, into unknown or
differently pronounced fragments.

* Reported on sonnet-5-6-r2: `C3` in review-2026-12-24T155427Z-claude-opus-5-5.md
* sol-r2: present. isNameBoundary returns true whenever the preceding base is lowercase and the current base uppercase,
  including in these names.
* sonnet-5-5-r2: present. isCutBefore immediately accepts a capital after a lowercase letter. The plural exception does
  not protect McDonald or LaTeX.
* sonnet-5-6-r2: present. CAPITAL_OF_A_JOINED_NAME splits McDonald into mc and donald and LaTeX into la, te and x
  without a whole-name exception.
* opus-5-5-r2: present. isCutBeforeACapital always cuts after a lowercase letter, including before D in McDonald and T
  and X in LaTeX.
* opus-5-6-r2: present. wordsOfJoinedName splits on each lowercase-to-uppercase transition, including both transitions
  in LaTeX.
* astra-r2: present. The first alternative of BEFORE_CAPITAL cuts both example names without checking whether the
  complete word is known.
* fable-r2: present. The first capital lookbehind splits after Mc and after La and Te with no exception for the whole
  names.

### Case 14

Problem: The post-fix sentence 5 assertion can fail intermittently when two alignments of identical words on the same
audio disagree about the start of before.

* Reported on sonnet-5-6-r2: `C4` in review-2026-12-24T155427Z-claude-opus-5-5.md
* sol-r2: not-judged. compareStarts makes two calls for sentence 5, but whether they diverge on the same input requires
  real-model observations.
* sonnet-5-5-r2: not-applicable. Sentence 5 is explicitly excluded from the timing cases, so there is no such post-fix
  assertion.
* sonnet-5-6-r2: not-judged. startsOf calls the aligner separately for the setting and its reference. The diff cannot
  establish intermittent differences in the returned starts.
* opus-5-5-r2: not-judged. The two alignments and tolerance are visible, but variation between calls on identical inputs
  is a runtime property.
* opus-5-6-r2: not-judged. Ten syntheses are requested, but that does not establish whether the two alignments of any
  one rendering can disagree.
* astra-r2: not-judged. The code compares reference and actual starts on the same samples. It does not show whether the
  aligner is deterministic.
* fable-r2: not-judged. The two startsOf calls share the audio. The code alone cannot establish the reported
  intermittent mismatch.

### Case 15

Problem: A standalone BMP symbol followed by an emoji variation selector, such as a warning sign or heart, yields no
part and loses its highlight.

* Reported on sol-r2: `S1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* Reported on astra-r2: `S1` in review-2026-12-24T161756Z-claude-opus-5-5.md
* sol-r2: absent. STANDALONE_SYMBOL accepts the presentation selectors after a symbol and the presentation-controls test
  covers both forms.
* sonnet-5-5-r2: absent. A symbol plus selector matches no letter or number run, which triggers the unknown-word
  fallback.
* sonnet-5-6-r2: absent. The no-run fallback gives the unknown word. The heart with a selector is tested.
* opus-5-5-r2: absent. The selector counts as a mark in isOfALetter and produces a nonempty part even though the symbol
  itself is skipped.
* opus-5-6-r2: absent. The selector cannot start LETTER, but ifEmpty supplies the unknown word, as tested for a heart.
* astra-r2: absent. When no run matches, the presence of a symbol suffices. Both the heart and warning sign with
  selectors are tested.
* fable-r2: absent. OF_A_WORD admits the selector as a mark, so the output has a part rather than an empty list.

### Case 16

Problem: The comment on partsOf does not explain the new conversion from a highlighted word to the words given to the
aligner.

* Reported on sol-r2: `P1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The comment now describes separators, capitals, digits, points, grouping, standalone symbols and
  punctuation.
* sonnet-5-5-r2: absent. The comment gives the split rules, lowercasing and number expansion, including points and
  grouping.
* sonnet-5-6-r2: absent. The comment states the splitting and number rules and why whole unknown words cause early
  starts.
* opus-5-5-r2: absent. The comment explains internal cuts, capitals, letter-digit changes, number expansion and unknown
  words.
* opus-5-6-r2: present. The comment describes whitespace and trimming and the motivation, but omits the internal cuts,
  capital boundaries and conversion of digits to words.
* astra-r2: present. The comment says to give a path or name its words and spell out numbers, but does not explain where
  names and paths are cut or how numeric separators are handled.
* fable-r2: absent. The comment describes splitting at internal punctuation, symbols, letter-digit transitions and
  capitals, and putting numbers in words.

### Case 17

Problem: Standalone keycap emoji with punctuation or digit bases bypass the single unknown-word treatment, losing a part
or being read as a plain number.

* Reported on sol-r2: `S3` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* sol-r2: absent. isStandaloneKeycap checks the untrimmed part before digit expansion or punctuation removal. Tests
  cover #, * and a parenthesized digit.
* sonnet-5-5-r2: present. RUNS recognizes the digit in a keycap and spells it out, preventing the empty-run fallback.
* sonnet-5-6-r2: present. A digit keycap matches the numeric branch of RUN, yielding one for the digit 1 instead of the
  unknown word.
* opus-5-5-r2: present. numberAt expands the digit in a digit keycap and the selector and enclosing mark form a separate
  letter run, not one unknown part.
* opus-5-6-r2: present. The no-run fallback covers the trimmed punctuation case, but a digit keycap still has a number
  run and is expanded.
* astra-r2: present. Trimming removes # and the remaining marks contain no symbol for the fallback. A digit base instead
  reaches numberWords.
* fable-r2: present. A digit keycap produces a number run followed by an OF_A_WORD run for the marks, not one unknown
  word.

### Case 18

Problem: The README describes splitting as specific to code, paths or technical names even though the tokenizer applies
it to ordinary prose too.

* Reported on astra-r2: `C1` in review-2026-12-24T161756Z-claude-opus-5-5.md
* sol-r2: present. The README introduces the cuts with 'For code, paths and other technical text', while wordsOfPart
  applies them to prose too.
* sonnet-5-5-r2: absent. The paragraph applies the cuts to a word in general before illustrating them with technical
  examples.
* sonnet-5-6-r2: absent. The rule applies to a word of the piece, with no restriction to code or paths.
* opus-5-5-r2: absent. The README states the rule for a word generally and then gives paths and code names as examples.
* opus-5-6-r2: present. The README names code, a path or a joined name as what is cut, but RUN also cuts ordinary
  hyphenated prose.
* astra-r2: absent. The README explicitly says the split applies in prose, code and paths alike.
* fable-r2: absent. The text gives the general rule first and includes both inline and plain-text examples.

### Case 19

Problem: A format character before the first letter of a plain word is dropped from the aligner input.

* Reported on opus-5-6-r2: `S1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S3` in review-2026-12-24T154810Z-anthropic-claude-opus-5-5.md
* sol-r2: present. LETTER_RUN must begin with a letter; Cf is accepted only in the tail.
* sonnet-5-5-r2: present. LETTERS requires an initial letter before its mark and format class, so a leading zero-width
  space or direction mark is discarded.
* sonnet-5-6-r2: absent. RUN allows any number of Cf characters before the first LETTER, and a test checks a leading
  zero-width space.
* opus-5-5-r2: present. runsOf starts lettersAt only on a letter or mark. A leading format character is skipped before
  the run starts.
* opus-5-6-r2: present. WRITTEN_AFTER_A_LETTER is allowed only after a base letter. RUN skips the initial control.
* astra-r2: present. LETTER_RUN excludes format characters altogether, so the match starts after a leading control.
* fable-r2: absent. OF_A_WORD admits format characters at every position, including the first character of a run.

### Case 20

Problem: The tokenizer and capital detector independently encode which marks or format characters belong to a letter, so
changing one definition can leave the other inconsistent.

* Reported on opus-5-6-r2: `C2` in review-2026-12-24T161638Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Only LETTER_RUN lists the attached character categories. namesOf selects the actual bases by letter or
  apostrophe instead of restating that class.
* sonnet-5-5-r2: present. LETTERS encodes marks and Cf in a regex, while COMBINING_MARKS separately enumerates the three
  mark types and FORMAT for the same skipping rule.
* sonnet-5-6-r2: present. WITH_A_LETTER defines the mark and format class, but the bounded lookbehinds in
  CAPITAL_OF_A_JOINED_NAME repeat the class literally.
* opus-5-5-r2: absent. The scanner and boundary helpers use the same MARK_TYPES and isFormatting definitions.
* opus-5-6-r2: absent. LETTER and BETWEEN_LETTERS both use WRITTEN_AFTER_A_LETTER with their own quantifiers.
* astra-r2: present. LETTER_RUN permits marks after letters and BEFORE_CAPITAL independently repeats the mark category
  for the same attachment rule.
* fable-r2: absent. OF_A_WORD is a broader exclusion rule for word characters. It does not duplicate the boundary
  detector's mark class.

### Case 21

Problem: Several plan task descriptions contain isolated one- or two-word lines left by editing already wrapped text.

* Reported on opus-5-6-r2: `P2` in review-2026-12-24T162850Z-claude-opus-5-5.md
* sol-r2: not-judged. The unit's plan is outside the supplied diff.
* sonnet-5-5-r2: not-judged. README wrapping is visible, but the finding concerns the omitted plan.
* sonnet-5-6-r2: not-judged. The plan task text is not supplied.
* opus-5-5-r2: not-judged. The diff excludes plan.md and its line breaks.
* opus-5-6-r2: not-judged. Neither the test code nor the README shows the final line breaks in the three plan items.
* astra-r2: not-judged. The plan's source wrapping is not shown.
* fable-r2: not-judged. No plan task formatting is included.

### Case 22

Problem: An operator made of symbols and internal punctuation, such as =/=, yields no aligner part instead of one
unknown word.

* Reported on fable-r2: `S3` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* sol-r2: present. The slash is not allowed by STANDALONE_SYMBOL, and WORD_RUN finds no letters or digits. The result is
  empty.
* sonnet-5-5-r2: absent. wordsOfPart uses the unknown word for a nonempty part with no runs, including mixed operators.
* sonnet-5-6-r2: absent. No run matches =/=, so words.ifEmpty supplies one unknown part.
* opus-5-5-r2: absent. Although the slash defeats the all-symbol check, the empty run list falls back to the unknown
  word.
* opus-5-6-r2: absent. An operator with no letter or number match triggers ifEmpty, as in the tested </> example.
* astra-r2: absent. The no-run branch checks for any symbol rather than all symbols, and the test includes =/=.
* fable-r2: absent. wordsSaidFor substitutes the unknown word when RUN finds nothing, and tests cover both bare and
  quoted =/=.

### Case 23

Problem: The plan describes an apostrophe exception only between letters, while the matcher also keeps apostrophes
between broader word characters.

* Reported on fable-r2: `P2` in review-2026-12-24T162720Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. WORD_RUN is visible but the corresponding plan rule is omitted.
* sonnet-5-5-r2: not-judged. The omitted plan is needed to judge the claimed documentation mismatch.
* sonnet-5-6-r2: not-judged. The plan's description of apostrophes cannot be compared with RUN from the diff alone.
* opus-5-5-r2: not-judged. isApostropheBetweenLetters is visible, but the plan's definition of a letter is not supplied.
* opus-5-6-r2: not-judged. The diff contains the apostrophe matcher but no plan to compare against it.
* astra-r2: not-judged. The final wording of the plan's exception is unavailable.
* fable-r2: not-judged. OF_A_WORD admits the superscript in x²'s, but the diff cannot show whether the final plan still
  promises letters only.

### Case 24

Problem: A grouped decimal such as 1,234.56 loses the word point between its integer and fractional parts.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: absent. WORD_RUN accepts dotted NUMBER_GROUPs and wordsOfRun prefixes each later group with point.
* sonnet-5-5-r2: absent. The grouped branch now includes dotted digits, and the regression for 1,234.56 explicitly
  expects point.
* sonnet-5-6-r2: absent. The grouped alternative includes a decimal suffix and wordsOfANumber inserts point. The test
  covers 1,234.5.
* opus-5-5-r2: absent. numberAt joins comma groups before scanning dotted runs, and wordsOfARun inserts point between
  them.
* opus-5-6-r2: absent. The dotted rule wraps WHOLE_NUMBER, including grouped integers. The test expects point in
  1,234.5.
* astra-r2: absent. POINT independently matches a dot between digits, including immediately after GROUPED, and produces
  point.
* fable-r2: absent. DIGITS includes grouped numbers and the enclosing dotted sequence is split and rejoined with point.

### Case 25

Problem: The plan still counts sentence 5 in completed timing and pre-fix checks after its removal from the real timing
suite.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-24T153717Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The fifth ReferenceCase is still exercised at both speeds.
* sonnet-5-5-r2: not-judged. The test and README show nine cases, but the final plan and its pre-fix checklist are
  excluded.
* sonnet-5-6-r2: not-applicable. The setting remains in MEASURED_SENTENCES.
* opus-5-5-r2: not-applicable. TIMED_SENTENCES still includes the setting and checks before.
* opus-5-6-r2: not-applicable. The timing suite retains sentence 5 with ten renderings per speed.
* astra-r2: not-applicable. The setting remains in the real timing list with its reference expansion.
* fable-r2: not-applicable. TimedSentence 5 is still present in the real suite.

### Case 26

Problem: The plan and unknown-word documentation describe only standalone symbols even though the no-run fallback also
replaces non-symbols such as fractions or private-use characters.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. There is no general no-run substitution. The code recognizes specific symbols, keycaps and
  supplementary characters.
* sonnet-5-5-r2: not-judged. The unrestricted ifEmpty and the comment's symbol examples are visible, but whether the
  plan now describes that wider rule cannot be checked.
* sonnet-5-6-r2: not-judged. wordsOfAPart describes any part with no run and the test includes a fraction. The plan's
  scope is not available for comparison.
* opus-5-5-r2: absent. The constant's comment explicitly includes other characters yielding no run, with ½ as an
  example, and the fallback comment also names Ⅻ.
* opus-5-6-r2: not-judged. The fallback is broader than the emoji and symbol examples in the comment, but the omitted
  plan may specify the wider rule.
* astra-r2: not-applicable. The no-run branch requires SYMBOL.containsMatchIn, so it is not the unrestricted fallback in
  question.
* fable-r2: not-applicable. OF_A_WORD already matches fractions, controls and private-use characters. They are not swept
  into the operator fallback.

### Case 27

Problem: The README's thread sentence has an ambiguous pronoun that appears to refer to the highlight or voice rather
than alignment.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The sentence explicitly names alignment as running on its own thread.
* sonnet-5-5-r2: absent. The revised sentence explicitly says the aligning runs on a thread of its own.
* sonnet-5-6-r2: absent. It does so still directly follows the sentence about the plugin aligning the piece.
* opus-5-5-r2: absent. The thread sentence immediately follows the description of aligning audio, before the new
  conversion details.
* opus-5-6-r2: absent. The thread sentence names the aligning, not a pronoun referring back to the highlight.
* astra-r2: absent. The sentence explicitly says the plugin aligns the audio on its own thread.
* fable-r2: absent. The sentence names the aligner as the subject rather than relying on It after the highlight
  description.

### Case 28

Problem: The name COMBINING_MARKS conceals that the set used to skip characters at capital boundaries also contains
format controls.

* Reported on sonnet-5-5-r2: `C5` in review-2026-12-24T154810Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. namesOf selects base indexes directly, without a named set of ignored categories.
* sonnet-5-5-r2: present. COMBINING_MARKS explicitly includes Character.FORMAT alongside the three mark categories, and
  textsCutAtCapitals uses that set to filter bases.
* sonnet-5-6-r2: not-applicable. There is no such category set. WITH_A_LETTER describes what stays attached to a letter.
* opus-5-5-r2: absent. MARK_TYPES contains only marks and isMarkOrFormatting explicitly names the combined check.
* opus-5-6-r2: absent. The shared class is named WRITTEN_AFTER_A_LETTER and its comment names both marks and format
  characters.
* astra-r2: not-applicable. The regex uses the mark category directly and has no set combining it with format controls.
* fable-r2: not-applicable. There is no combined mark and format set. MARKS_OF_THE_LETTER_BEFORE matches only marks.

## Variant sol-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r2
* Last commit: 4d2dbcb2986a7c65c7ed1d404d78aa59d4eba1b6
* Letter: C
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2261 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 15824348 | 8 |
| cost | 4.929184 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests check the presence of the
reference keys and symbols, compare all required words at both speeds, and verify a path stays one highlighted word.
LETTER_RUN must begin with a letter, so a leading invisible format character on a plain word is discarded rather than
preserved under R4.

The code is easy to read and to change, and its tests are to the point: Named token patterns, a separate case-boundary
predicate and a digit limit derived from the scales make the rules locally understandable. The explicit fixture checks
guard against vacuous passes, though selecting sentences 1 and 10 for console output by position couples diagnostics to
list order.

The change follows the conventions of the code around it, in its code and in its tests: The code retains top-level
Kotlin helpers, locale-independent lowercasing, JUnit assertions and the existing model assumptions and use blocks. The
speed-specific test methods and deeply nested symbol checks differ a little from the existing speed loop and separate
per-piece assertions.


## Variant sonnet-5-5-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r2
* Last commit: 7bf407901bbbee5750de7296ab8c63f827c85658
* Letter: G
* Total: 7.7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3011 | 7.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 17682932 | 7.2 |
| cost | 5.543875 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff implements the requested
expansions and checks both symbol sentences, but explicitly omits sentence 5 from the real timing tests at both speeds.
The reported 2.35 versus 2.94 seconds for 'before' exceeds R1's tolerance, and the model-free setting test cannot
replace R5's missing timing coverage.

The code is easy to read and to change, and its tests are to the point: The name-boundary predicate and grouped-number
helpers are well isolated, and failures identify the sentence and speed. The timing test searches twice for the first
compared word and force-unwraps both starts, so a missing start aborts the collected diagnostics.

The change follows the conventions of the code around it, in its code and in its tests: The code keeps the original
partsOf structure, Locale.ROOT and descriptive JUnit tests, and extracts model setup without changing its assumptions or
resource handling. The generic return type of withRealEngineAndAligner adds flexibility that none of the shown tests
uses.


## Variant sonnet-5-6-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r2
* Last commit: 5117503d5bca90a5c2a42c24fac7ed025b61e2e5
* Letter: B
* Total: 8.7
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3722 | 6.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 21697815 | 5.9 |
| cost | 6.526202 | 7.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The implementation keeps the original
highlight and speech inputs, covers the requested expansions and compares every required suffix against hand-written
references at both speeds. The README explains the general splitting rule but leaves its application to code and paths
implicit in the highlight description.

The code is easy to read and to change, and its tests are to the point: The scale table and small number functions are
straightforward, and assertParts makes the grouping and format-character cases easy to check. The capital regex combines
two bounded lookbehinds with an interpolated plural exception in one line, and the timing suite introduces several
wrappers to track a piece and its starts.

The change follows the conventions of the code around it, in its code and in its tests: The diff preserves the partsOf
pipeline, explicit locale, descriptive test names and real-model skip and resource handling. The timing tests depart
slightly from the direct JUnit checks by printing every comparison and asserting against a joined empty string.


## Variant opus-5-5-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r2
* Last commit: 44a16bb5f3c7ec3f691d78ee10eb6ec8e6c6c76d
* Letter: A
* Total: 8.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3301 | 6.8 |
| review-rounds | 5 | 8.3 |
| blocking-findings | 7 | 2.5 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 25287549 | 5 |
| cost | 9.924018 | 5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff confines expansion to the
aligner, documents it and tests all ten reference sentences and both symbol sentences at both speeds. The scanner
preserves format characters only between letters, so a plain word prefixed by U+200B loses that character unlike the
previous input under R4.

The code is easy to read and to change, and its tests are to the point: The number tests cover both sides of the digit
limit and the timing fixtures give explicit reference words. Following one token through Run, FoundRun, several cursor
helpers and a second pass for capitals takes considerable effort, and the symbol-only check duplicates the empty-run
fallback for ordinary symbols.

The change follows the conventions of the code around it, in its code and in its tests: The top-level partsOf function,
Locale.ROOT conversion, descriptive JUnit names and model assumptions follow the surrounding code. The new timing suite
adds a separate RealTools setup and per-word console output alongside the existing assertion-based tests.


## Variant opus-5-6-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r2
* Last commit: 52524d3155d832b090bbb40c72505c97c8277a10
* Letter: E
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3082 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 13220121 | 9.6 |
| cost | 6.800373 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff documents the aligner-only
change, checks the actual Markdown path as a single word, and includes every timing and symbol case at both speeds. The
LETTER pattern keeps format characters only after a letter, so a leading U+200B in plain text is lost relative to R4's
original words.

The code is easy to read and to change, and its tests are to the point: The named number capture, scale-derived limit
and shared audio fixture separate the main decisions well. The timing checks compress multiple loops onto one line, and
expanding a list of repeated sentences inside the speed loop obscures which cases run more than once.

The change follows the conventions of the code around it, in its code and in its tests: The new functions retain the
original whitespace and punctuation pipeline, Locale.ROOT and explanatory comments, and the tests share the HeardWord
factory and model checks. The chained unbraced loops in RealAlignerTimesTest contrast with the surrounding
block-structured loops.


## Variant astra-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r2
* Last commit: 34668cbc9a9c5e5f7c6e7a6406a5d08b014e6e27
* Letter: D
* Total: 8.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2262 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 6 | 2.9 |
| checks | true | 10 |
| tokens | 12699097 | 10 |
| cost | 6.736224 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the ten timing cases and
both symbols, explains the change and leaves speech and highlight ranges alone. LETTER_RUN admits letters and marks but
not format characters, so an ordinary word such as co\u00ADoperate becomes two aligner words despite containing none of
the R4 exceptions.

The code is easy to read and to change, and its tests are to the point: POINT isolates the decimal rule, numberWords
derives its limit from the scales, and the compact reference table makes the expected expansions easy to audit. The
symbol tests explicitly guard against a missing symbol, though the timing test would be easier to diagnose without
printing every successful comparison.

The change follows the conventions of the code around it, in its code and in its tests: The shared fixture preserves the
original real-model assumptions, two-speed loop and resource lifetime, and the tests use the same named JUnit methods
and interval helpers. The new production code uses lowercase() instead of the explicit Locale.ROOT used in the original
partsOf.


## Variant fable-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r2
* Last commit: e80316e2ddcf22fda82fe7062d1ecdd44c1c83c4
* Letter: F
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2611 | 8.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 15465046 | 8.2 |
| cost | 10.577928 | 4.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The aligner-only rules preserve plain
text, the README gives concrete examples, and the tests include all required cases at both speeds. For a standalone
heart followed by U+FE0F, OF_A_WORD matches the selector alone, so the symbol does not get the documented unknown word.

The code is easy to read and to change, and its tests are to the point: The grouped-number and name patterns are
explained separately, and the timing test reuses one audio buffer per piece with an independent reference. The tolerance
helper treats two missing starts as a match, weakening the check that every required word has a measured time.

The change follows the conventions of the code around it, in its code and in its tests: The top-level functions,
explanatory comments, explicit Locale.ROOT and list-based JUnit expectations closely follow the code being moved. The
extracted real-engine fixture preserves the existing assumptions, Heart voice, resource scoping and sample copying.

