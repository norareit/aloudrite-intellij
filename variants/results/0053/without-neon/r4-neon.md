# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: sonnet-5-5-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | sonnet-5-5-r4 |
| 2 | 8.7 | opus-5-5-r4 |
| 3 | 8.5 | sonnet-5-6-r4 |
| 4 | 8.4 | sol-r4 |
| 5 | 7.9 | opus-5-6-r4, astra-r4 |
| 7 | 7.6 | fable-r4 |

## Without each criterion

* Without `time`: sonnet-5-5-r4
* Without `review-rounds`: sonnet-5-5-r4
* Without `open-findings`: sonnet-5-5-r4
* Without `checks`: sonnet-5-5-r4
* Without `tokens`: sonnet-5-5-r4
* Without `cost`: sonnet-5-5-r4, opus-5-5-r4 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r4
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r4

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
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
| 1 | yes | opus-5-6-r4, fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4 |
| 2 | yes | opus-5-6-r4 | opus-5-6-r4 |
| 3 | no | sonnet-5-5-r4, astra-r4, opus-5-5-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 4 | no | sol-r4, fable-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 5 | yes | opus-5-5-r4, sol-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 6 | yes | sonnet-5-5-r4, opus-5-5-r4, sonnet-5-6-r4 | - |
| 7 | yes | sonnet-5-5-r4, astra-r4, sol-r4 | sol-r4 |
| 8 | yes | sol-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 9 | no | sol-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, fable-r4 |
| 10 | yes | sol-r4 | - |
| 11 | no | astra-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 12 | no | astra-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 13 | no | astra-r4, opus-5-5-r4, sol-r4 | - |
| 14 | yes | sonnet-5-6-r4 | sol-r4, opus-5-6-r4, astra-r4 |
| 15 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 16 | no | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 17 | yes | astra-r4 | sol-r4 |
| 18 | yes | sol-r4 | astra-r4 |
| 19 | no | sol-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, astra-r4 |
| 20 | no | sonnet-5-5-r4 | - |
| 21 | no | opus-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 22 | no | sonnet-5-5-r4 | - |
| 23 | no | astra-r4 | - |
| 24 | yes | sonnet-5-5-r4 | sonnet-5-6-r4 |
| 25 | no | sonnet-5-5-r4 | - |
| 26 | no | sonnet-5-5-r4 | - |
| 27 | yes | astra-r4 | sol-r4, astra-r4 |
| 28 | no | opus-5-5-r4 | sol-r4, sonnet-5-6-r4, opus-5-6-r4 |
| 29 | no | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4 |
| 30 | no | sonnet-5-6-r4 | - |
| 31 | no | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 32 | no | opus-5-6-r4, sonnet-5-5-r4, opus-5-5-r4, sonnet-5-6-r4 | - |
| 33 | no | opus-5-6-r4 | - |
| 34 | no | opus-5-6-r4 | - |
| 35 | no | sonnet-5-5-r4 | - |
| 36 | no | sonnet-5-6-r4 | - |
| 37 | no | astra-r4 | - |
| 38 | no | fable-r4 | - |
| 39 | no | opus-5-5-r4, fable-r4 | - |

### Case 1

Problem: The real-engine timing test aligns the same audio twice even when the plugin words and reference words are
identical, allowing intermittent failures across the 0.25-second tolerance when two aligner runs place borderline audio
differently.

* Reported on opus-5-6-r4: `S1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `C2` in review-2026-12-25T013044Z-claude-opus-5-5.md
* sol-r4: present. RealAlignerTimesTest aligns the same audio twice via align with default aligner settings even when
  plugin parts and reference parts are identical.
* sonnet-5-5-r4: present. RealAlignerTimesTest calls startsOf twice on the same audio with default aligner settings even
  when plugin parts and reference parts are identical.
* sonnet-5-6-r4: present. RealAlignerTimesTest calls startsBy twice on the same audio with default aligner settings even
  when plugin parts and reference parts are identical.
* opus-5-5-r4: present. RealAlignerTimesTest calls startsInSeconds twice on the same audio with default aligner settings
  even when plugin parts and reference parts are identical.
* opus-5-6-r4: not-judged. RealAlignerTimesTest still runs two separate alignments on the same audio for identical
  words, while ForcedWordAligner widens beam to 100 and retryBeam to 400; whether the wider beam eliminates intermittent
  run-to-run discrepancies across all sentences (including sentence 5) can only be shown by a run.
* astra-r4: present. RealAlignerTimesTest calls startsInSeconds twice on the same audio with default aligner settings
  even when plugin parts and reference parts are identical.
* fable-r4: absent. RealAlignerTimesTest reuses the reference starts when pluginParts == referenceParts, so identical
  inputs are aligned only once.

### Case 2

Problem: Widening the aligner search beam in ForcedWordAligner shifts word starts after a trailing-slash path by about
0.48 to 0.49 seconds from the spec's original default-search reference, while the timing test applies the widened search
to both plugin and reference alignments.

* Reported on opus-5-6-r4: `S1` in review-2026-12-25T005633Z-openai-gpt-6.2-sol.md
* sol-r4: absent. ForcedWordAligner is untouched and keeps the default search beam.
* sonnet-5-5-r4: absent. ForcedWordAligner is untouched and keeps the default search beam.
* sonnet-5-6-r4: absent. ForcedWordAligner is untouched and keeps the default search beam.
* opus-5-5-r4: absent. ForcedWordAligner is untouched and keeps the default search beam.
* opus-5-6-r4: present. ForcedWordAligner sets config.options.beam = 100f and config.options.retryBeam = 400f, and
  RealAlignerTimesTest uses that same ForcedWordAligner instance for both plugin and reference calls.
* astra-r4: absent. ForcedWordAligner is untouched and keeps the default search beam.
* fable-r4: absent. ForcedWordAligner is untouched and keeps the default search beam.

### Case 3

Problem: The aligner input for a path ending in a slash omits the spoken trailing slash, so the alignment can still
place the following word ('covers') about half a second before the voice says it even when it matches the spec's
reference.

* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-25T000134Z-anthropic-claude-opus-5-5.md
* Reported on astra-r4: `C6` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* sol-r4: present. AlignerWords strips the trailing slash and emits no 'slash' token, and ForcedWordAligner uses the
  default search beam, which places 'covers' over the spoken slash.
* sonnet-5-5-r4: present. AlignerWords strips the trailing slash and emits no 'slash' token, and ForcedWordAligner uses
  the default search beam, which places 'covers' over the spoken slash.
* sonnet-5-6-r4: present. AlignerWords strips the trailing slash and emits no 'slash' token, and ForcedWordAligner uses
  the default search beam, which places 'covers' over the spoken slash.
* opus-5-5-r4: present. AlignerWords strips the trailing slash and emits no 'slash' token, and ForcedWordAligner uses
  the default search beam, which places 'covers' over the spoken slash.
* opus-5-6-r4: not-judged. AlignerWords still trims the trailing slash without emitting 'slash', while ForcedWordAligner
  widens beam and retryBeam and RealAlignerTimesTest checks 'covers' against voice-onset times; whether the wider beam
  eliminates the lead can only be confirmed by a run.
* astra-r4: present. AlignerWords strips the trailing slash and emits no 'slash' token, and ForcedWordAligner uses the
  default search beam, which places 'covers' over the spoken slash.
* fable-r4: present. AlignerWords strips the trailing slash and emits no 'slash' token, and ForcedWordAligner uses the
  default search beam, which places 'covers' over the spoken slash.

### Case 4

Problem: A symbol inside a word (such as '=' in sentence 5's ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1) is dropped as a
cut even though the voice says it ('equals'), causing the aligner to place 'before' and following words about 0.6
seconds early in many renders.

* Reported on sol-r4: `S2` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* Reported on fable-r4: `S3` in review-2026-12-25T013044Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `S4` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: present. AlignerWords cuts and drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 and leaves
  ForcedWordAligner at its default search parameters.
* sonnet-5-5-r4: present. AlignerWords cuts and drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 and leaves
  ForcedWordAligner at its default search parameters.
* sonnet-5-6-r4: present. AlignerWords cuts and drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 and leaves
  ForcedWordAligner at its default search parameters.
* opus-5-5-r4: present. AlignerWords cuts and drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 and leaves
  ForcedWordAligner at its default search parameters.
* opus-5-6-r4: not-judged. AlignerWords drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1, while
  ForcedWordAligner widens beam and retryBeam; whether the wider beam avoids the 0.6-second early start on sentence 5
  can only be shown by a run.
* astra-r4: present. AlignerWords cuts and drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 and leaves
  ForcedWordAligner at its default search parameters.
* fable-r4: present. AlignerWords cuts and drops '=' inside ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 and leaves
  ForcedWordAligner at its default search parameters.

### Case 5

Problem: The timing regression test for sentence 5 at 1.0x does not reliably fail before the fix because a single
synthesis aligned against the spec's reference without 'equals' often places 'before' near the pre-fix early start.

* Reported on opus-5-5-r4: `S1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S3` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: present. RealAlignerTimesTest synthesizes and compares sentence 5 only once at 1.0x against the reference
  without 'equals'.
* sonnet-5-5-r4: present. RealAlignerTimesTest synthesizes and compares sentence 5 only once at 1.0x against the
  reference without 'equals'.
* sonnet-5-6-r4: absent. RealAlignerTimesTest sets timesMade = 12 for sentence 5 so pre-fix runs reliably hit renders
  where the reference places 'before' at 2.94 s.
* opus-5-5-r4: present. RealAlignerTimesTest synthesizes and compares sentence 5 only once at 1.0x against the reference
  without 'equals'.
* opus-5-6-r4: present. RealAlignerTimesTest synthesizes and compares sentence 5 only once at 1.0x against the reference
  without 'equals'.
* astra-r4: present. RealAlignerTimesTest synthesizes and compares sentence 5 only once at 1.0x against the reference
  without 'equals'.
* fable-r4: present. RealAlignerTimesTest synthesizes and compares sentence 5 only once at 1.0x against the reference
  without 'equals'.

### Case 6

Problem: The real-engine timing test can silently skip a required word that has no plugin or reference start, exclude
words using the normalization under test, or fail to verify that the anchor word was found.

* Reported on sonnet-5-5-r4: `S2` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `C1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* sol-r4: absent. RealAlignerTimesTest asserts that firstCompared >= 0, selects words by wordKey rather than partsOf,
  and asserts both actual and reference starts are non-null.
* sonnet-5-5-r4: absent. RealAlignerTimesTest fails if the anchor word is missing, selects required words independently
  by HeardWord.weight > 0, and reports any null plugin or reference start as a failure.
* sonnet-5-6-r4: absent. RealAlignerTimesTest checks that first >= 0, requires non-null piece alignments, and
  offTheReference in ComparedStarts flags any word with a reference start and a null plugin start.
* opus-5-5-r4: absent. RealAlignerTimesTest checks that first >= 0 and explicitly reports a failure for every word in
  the measured range that lacks a plugin or reference start.
* opus-5-6-r4: absent. RealAlignerTimesTest checks that firstCompared is present, requires non-null reference starts via
  checkNotNull, and treats a null plugin start as a failure in ComparedWord.isNear without filtering by partsOf.
* astra-r4: absent. RealAlignerTimesTest checks that first is in words.indices and flags any word from first onward
  whose actual or expected start is null.
* fable-r4: absent. RealAlignerTimesTest checks that first >= 0, iterates over all words from first onward, and treats
  any null pluginSeconds or referenceSeconds as a failure in startsAgree.

### Case 7

Problem: Unicode format control characters inside ordinary prose words (such as soft hyphen U+00AD or zero-width space
U+200B) split the word into multiple aligner parts, violating R4.

* Reported on sonnet-5-5-r4: `S1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `S1` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S4` in review-2026-12-25T001014Z-openai-gpt-6.2-sol.md
* sol-r4: present. LETTER_MODIFIERS only adds U+00AD (SOFT_HYPHEN) and not \p{Cf}, so other format controls such as
  zero-width space U+200B still split words like 're\u200Bstart' into 're' and 'start'.
* sonnet-5-5-r4: absent. LETTER uses [^\s\p{P}\p{S}0-9]+, which keeps Unicode format controls such as U+00AD and U+200B
  inside the word.
* sonnet-5-6-r4: absent. NUMBER_OR_RUN_OF_OTHERS uses [^\p{P}\p{S}0-9]+, which keeps Unicode format controls such as
  U+00AD and U+200B inside the word.
* opus-5-5-r4: absent. isCut only cuts at punctuation and symbols, so Unicode format controls such as U+00AD and U+200B
  stay inside a TextRun.
* opus-5-6-r4: absent. NUMBER_OR_LETTERS uses [^\p{P}\p{S}0-9], which keeps all Unicode format controls such as U+00AD
  and U+200B inside the letter run.
* astra-r4: absent. MODIFIERS includes \p{Cf}, so both U+00AD and U+200B stay inside letter runs in prose.
* fable-r4: absent. RUN uses [^\p{P}\p{S}0-9]+, which keeps Unicode format controls such as U+00AD and U+200B inside the
  word.

### Case 8

Problem: A trailing format control or combining mark after an acronym plural's 's' (such as 'URLs\u00AD') defeats the
acronym-plural exception and splits the acronym into 'ur' and 'ls\u00AD', violating R4.

* Reported on sol-r4: `S5` in review-2026-12-25T001633Z-openai-gpt-6.2-sol.md
* sol-r4: present. isNameBoundary checks nextIndex + 1 == run.length, so a trailing U+00AD after 's' defeats the
  exception and splits 'URLs\u00AD' into 'ur' and 'ls\u00ad'.
* sonnet-5-5-r4: present. isLowercaseThatContinues checks place == letters.length - 1, so a trailing U+00AD after 's'
  defeats the exception and splits 'URLs\u00AD' into 'ur' and 'ls\u00ad'.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME uses (?!\p{Lu}s$), which requires 's' to be at the end of the string,
  so 'URLs\u00AD' splits into 'ur' and 'ls\u00ad'.
* opus-5-5-r4: present. isStartOfANamePart checks at + 2 == codePoints.size, so a trailing U+00AD after 's' defeats the
  exception and splits 'URLs\u00AD' into 'ur' and 'ls\u00ad'.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD uses (?!\p{Lu}s$), which requires 's' to be at the end of the string, so
  'URLs\u00AD' splits into 'ur' and 'ls\u00ad'.
* astra-r4: absent. NAME_BOUNDARY uses (?!s$MODIFIERS(?:$|\p{Lu})), so modifiers such as U+00AD after 's' still keep 'URLs\u00AD' whole.
* fable-r4: present. START_OF_A_NAME uses (?!\p{Lu}s$), which requires 's' to be at the end of the string, so
  'URLs\u00AD' splits into 'ur' and 'ls\u00ad'.

### Case 9

Problem: A token containing a soft hyphen without any letter or digit (such as '+\u00AD' or a lone soft hyphen) bypasses
the unknown-word fallback and submits the soft hyphen alone to the aligner.

* Reported on sol-r4: `P1` in review-2026-12-25T001633Z-openai-gpt-6.2-sol.md
* sol-r4: present. LETTER_RUN starts with [\p{L}$SOFT_HYPHEN], so '+\u00AD' or '\u00AD' matches LETTER_RUN and submits
  '\u00AD' instead of WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r4: present. LETTER matches [^\s\p{P}\p{S}0-9]+ without requiring a letter, so '+\u00AD' or '\u00AD'
  matches as a run and submits '\u00AD' instead of WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r4: absent. isSaidWithoutLettersTheAlignerKnows returns WORD_THE_LEXICON_LACKS for '+\u00AD', and
  partsOfARun returns emptyList() when !LETTER_OR_NUMBER.containsMatchIn(run), never submitting a lone soft hyphen.
* opus-5-5-r4: present. runsOf treats U+00AD as neither an ASCII digit nor a cut, so '+\u00AD' produces
  TextRun('\u00AD') and submits '\u00AD' instead of WORD_THE_LEXICON_LACKS.
* opus-5-6-r4: absent. wordsOfRun requires run.any { it.isLetter() } for non-digit runs, so a lone soft hyphen or
  '+\u00AD' yields no run words and falls back to WORD_THE_LEXICON_LACKS.
* astra-r4: absent. LETTERS requires at least one \p{L}, so '+\u00AD' and '\u00AD' produce no runs and fall back to
  WORD_THE_LEXICON_LACKS.
* fable-r4: present. RUN matches [^\p{P}\p{S}0-9]+ without requiring a letter, so '+\u00AD' or '\u00AD' matches and
  submits '\u00AD' instead of WORD_THE_LEXICON_LACKS.

### Case 10

Problem: A word containing a combining mark (such as decomposed 'nai\u0308ve' or 're\u0301sume\u0301') is cut at the
combining mark and the mark is dropped, changing aligner input for plain prose in violation of R4.

* Reported on sol-r4: `S1` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. LETTER_MODIFIERS includes \p{M} inside LETTER_RUN, and AlignerWordsTest covers 'Nai\u0308ve' and
  're\u0301sume\u0301'.
* sonnet-5-5-r4: absent. LETTER uses [^\s\p{P}\p{S}0-9]+, which keeps combining marks inside letter runs.
* sonnet-5-6-r4: absent. NUMBER_OR_RUN_OF_OTHERS uses [^\p{P}\p{S}0-9]+, keeping combining marks with their letters, and
  AlignerWordsTest covers 'nai\u0308ve'.
* opus-5-5-r4: absent. isCut only cuts at punctuation and symbols, so combining marks remain in TextRun.
* opus-5-6-r4: absent. NUMBER_OR_LETTERS uses [^\p{P}\p{S}0-9], which keeps combining marks with their letters, and
  AlignerWordsTest covers 'Cafe\u0301s'.
* astra-r4: absent. MODIFIERS includes \p{M} inside LETTERS, keeping combining marks with their letters, and
  AlignerWordsTest covers 'Cafe\u0301'.
* fable-r4: absent. RUN uses [^\p{P}\p{S}0-9]+, keeping combining marks with their letters, and AlignerWordsTest covers
  'Cafe\u0301'.

### Case 11

Problem: A combining mark before a capital letter in a joined name (such as decomposed 'cafe\u0301Reader') hides the
lowercase-to-uppercase boundary so the joined name is not split.

* Reported on astra-r4: `C5` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* sol-r4: absent. isNameBoundary skips LETTER_MODIFIER characters when finding previousIndex and nextIndex, and
  AlignerWordsTest verifies 'Cafe\u0301Parser' and 'XMLA\u0301pi'.
* sonnet-5-5-r4: present. cutAtCapitals checks letters[place - 1].isLowerCase(), which is false for combining mark
  U+0301, so 'cafe\u0301Reader' is not split.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME uses (?<=\p{Ll})(?=\p{Lu}), which checks only the immediately
  preceding character and fails to split 'cafe\u0301Reader'.
* opus-5-5-r4: present. isStartOfANamePart checks Character.isLowerCase(codePoints[at - 1]), which is false for
  combining mark U+0301, so 'cafe\u0301Reader' is not split.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD uses (?<=\p{Ll})(?=\p{Lu}), which checks only the immediately preceding
  character and fails to split 'cafe\u0301Reader'.
* astra-r4: absent. NAME_BOUNDARY skips $MODIFIERS after lowercase and uppercase letters, and AlignerWordsTest verifies
  'cafe\u0301Reader', 'XMLE\u0301ditor', and 'CAFE\u0301Reader'.
* fable-r4: present. START_OF_A_NAME uses (?<=\p{L}\p{Ll}), which checks only the immediately preceding characters and
  fails to split 'cafe\u0301Reader'.

### Case 12

Problem: A plural acronym followed by another capitalized word inside a joined name (such as 'URLsList', 'getURLsFor',
or 'IDsFor') is split into fragments like 'ur', 'ls', and 'list' because the plural-'s' exception applies only at the
end of the run.

* Reported on astra-r4: `C2` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: present. isNameBoundary checks nextIndex + 1 == run.length, so 'URLsList' splits into 'ur', 'ls', 'list'.
* sonnet-5-5-r4: present. isLowercaseThatContinues checks place == letters.length - 1, so 'URLsList' splits into 'ur',
  'ls', 'list'.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME uses (?!\p{Lu}s$), which only matches at the end of the run, so
  'URLsList' splits into 'ur', 'ls', 'list'.
* opus-5-5-r4: present. isStartOfANamePart checks at + 2 == codePoints.size, so 'URLsList' splits into 'ur', 'ls',
  'list'.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD uses (?!\p{Lu}s$), which only matches at the end of the run, so
  'URLsList' splits into 'ur', 'ls', 'list'.
* astra-r4: absent. NAME_BOUNDARY checks (?!s$MODIFIERS(?:$|\p{Lu})), keeping plural acronyms intact before another capital, and AlignerWordsTest verifies 'URLsList', 'getURLsFor', and 'IDsFor'.
* fable-r4: present. START_OF_A_NAME uses (?!\p{Lu}s$), which only matches at the end of the run, so 'URLsList' splits
  into 'ur', 'ls', 'list'.

### Case 13

Problem: Standalone operators mixing symbols and punctuation (such as '<->', '^_^', or '=/=') or non-ASCII number
characters ('\u00BD', '\u00B2') receive no aligner parts at all, leaving them without a start so they are never
highlighted despite having nonzero weight.

* Reported on astra-r4: `C1` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `C2` in review-2026-12-25T010609Z-claude-opus-5-5.md
* Reported on sol-r4: `C2` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. wordsOfPart falls back to WORD_THE_LEXICON_LACKS for any non-empty part with no RUNS, and
  AlignerWordsTest covers '<->', '^_^', and '\u00B2'.
* sonnet-5-5-r4: absent. partsOfAPart falls back to WORD_THE_LEXICON_LACKS when RUN finds no match (giving '<->', '^_^',
  '=/=' a part) and keeps '\u00BD' and '\u00B2' as LETTER runs.
* sonnet-5-6-r4: absent. isSaidWithoutLettersTheAlignerKnows returns WORD_THE_LEXICON_LACKS for symbol+punctuation
  tokens like '<->' and '^_^', and LETTER_OR_NUMBER preserves '\u00BD' and '\u00B2'.
* opus-5-5-r4: absent. wordsOfAPart returns WORD_THE_LEXICON_LACKS when runs is empty and the part contains any symbol
  (covering '<->', '^_^', '=/='), and TextRun keeps '\u00BD' and '\u00B2'.
* opus-5-6-r4: absent. saidWordsOf falls back to WORD_THE_LEXICON_LACKS whenever a non-empty part yields no run words,
  so '<->', '^_^', '=/=', '\u00BD', and '\u00B2' each get a part.
* astra-r4: absent. wordsOfPart falls back to WORD_THE_LEXICON_LACKS for any non-empty part with no RUNS, and
  AlignerWordsTest covers '<->', '<-->', '=/=', '\u00BD', and '\u00B2'.
* fable-r4: absent. spokenWordsOf falls back to WORD_THE_LEXICON_LACKS when RUN finds no match (covering '<->', '^_^',
  '=/='), and RUN keeps '\u00BD' and '\u00B2'.

### Case 14

Problem: A non-ASCII Unicode number character such as '\u00BD' (Unicode category OTHER_NUMBER) in plain prose does not
keep its prior aligner token (it is discarded or replaced with the unknown word instead of kept as '\u00BD'), changing
aligner input in violation of R4.

* Reported on sonnet-5-6-r4: `S1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* sol-r4: present. RUNS matches only LETTER_RUN or ASCII digits, so wordsOfPart replaces '\u00BD' with
  WORD_THE_LEXICON_LACKS ('emoji') instead of keeping '\u00BD'.
* sonnet-5-5-r4: absent. LETTER matches [^\s\p{P}\p{S}0-9]+, so '\u00BD' is kept intact as ['\u00BD'].
* sonnet-5-6-r4: absent. LETTER_OR_NUMBER matches [\p{L}\p{N}], keeping '\u00BD' and '\u2173' intact, and
  AlignerWordsTest pins both.
* opus-5-5-r4: absent. isCut cuts only at punctuation and symbols, so '\u00BD' stays in TextRun as ['\u00BD'].
* opus-5-6-r4: present. wordsOfRun returns emptyList() for '\u00BD' because '\u00BD'.isLetter() is false, so saidWordsOf
  replaces it with WORD_THE_LEXICON_LACKS ('emoji') instead of keeping '\u00BD'.
* astra-r4: present. RUNS matches only \p{L} or ASCII digits, so wordsOfPart replaces '\u00BD' with
  WORD_THE_LEXICON_LACKS ('emoji') instead of keeping '\u00BD'.
* fable-r4: absent. RUN matches [^\p{P}\p{S}0-9]+, so '\u00BD' is kept intact as ['\u00BD'].

### Case 15

Problem: Ordinary mixed-case prose words such as abbreviations, brand names, and surnames (for example 'PhD', 'pH',
'iPhone', 'McDonald', 'DiCaprio', or 'WiFi') are split at internal lowercase-to-uppercase boundaries as if they were
joined code names, violating R4.

* Reported on fable-r4: `S1` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S1` in review-2026-12-25T011638Z-openai-gpt-6.2-sol.md
* sol-r4: present. isNameBoundary splits at every lowercase-to-uppercase boundary, splitting 'PhD', 'pH', 'iPhone',
  'McDonald', 'DiCaprio', and 'WiFi'.
* sonnet-5-5-r4: present. cutAtCapitals splits at every lowercase-to-uppercase boundary, splitting 'PhD', 'pH',
  'iPhone', 'McDonald', 'DiCaprio', and 'WiFi'.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME splits at every (?<=\p{Ll})(?=\p{Lu}) boundary, splitting 'PhD',
  'pH', 'iPhone', 'McDonald', 'DiCaprio', and 'WiFi'.
* opus-5-5-r4: present. isStartOfANamePart splits at every lowercase-to-uppercase boundary, splitting 'PhD', 'pH',
  'iPhone', 'McDonald', 'DiCaprio', and 'WiFi'.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD splits at every (?<=\p{Ll})(?=\p{Lu}) boundary, splitting 'PhD', 'pH',
  'iPhone', 'McDonald', 'DiCaprio', and 'WiFi'.
* astra-r4: present. NAME_BOUNDARY splits at every \p{Ll}$MODIFIERS(?=\p{Lu}) boundary, splitting 'PhD', 'pH', 'iPhone',
  'McDonald', 'DiCaprio', and 'WiFi'.
* fable-r4: present. START_OF_A_NAME preserves 'PhD', 'pH', 'iPhone', and 'McDonald', but still splits ordinary
  mixed-case words with two letters on each side such as 'DiCaprio' and 'WiFi'.

### Case 16

Problem: Decimal fractions are expanded as whole integers rather than digit by digit (for example '0.1234567' as 'one
million two hundred...'), which mismatches how the voice reads decimals and can cause alignment failure on long decimal
fractions.

* Reported on fable-r4: `C1` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfNumber expands every dot-separated component with numberWords, so '0.25' becomes 'zero point
  twenty five' and '0.1234567' is expanded as one million...
* sonnet-5-5-r4: present. wordsOfNumber expands every dot-separated component with wordsOfDigits, so '0.25' becomes
  'zero point twenty five' and '0.1234567' is expanded as one million...
* sonnet-5-6-r4: present. partsOfANumber expands every dot-separated component with wordsOfDigits, so '0.25' becomes
  'zero point twenty five' and '0.1234567' is expanded as one million...
* opus-5-5-r4: present. wordsOfARun expands every part of NumberRun with numberWords, so '0.25' becomes 'zero point
  twenty five' and '0.1234567' is expanded as one million...
* opus-5-6-r4: present. wordsOfNumber expands every dot-separated component with numberWordsOf, so '0.25' becomes 'zero
  point twenty five' and '0.1234567' is expanded as one million...
* astra-r4: present. wordsOfRun expands every digit run with numberWords, so '0.25' becomes 'zero point twenty five' and
  '0.1234567' is expanded as one million...
* fable-r4: absent. wordsOfTheNumber detects two-part decimals and expands the fractional digits one by one via
  wordsOfEachDigit, covered by unit tests and a real-aligner test for '0.1234567'.

### Case 17

Problem: The new code does not follow the codebase's naming and comment conventions: top-level or companion constants
are not in UPPER_SNAKE_CASE, or comments in core/src/main end with full stops.

* Reported on astra-r4: `C3` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: present. Constants are in UPPER_SNAKE_CASE, but every comment block in
  core/src/main/kotlin/com/ritenoar/aloudrite/core/AlignerWords.kt ends with a full stop, unlike the surrounding
  core/src/main files.
* sonnet-5-5-r4: absent. All top-level and companion constants are in UPPER_SNAKE_CASE and no comment in core/src/main
  ends with a full stop.
* sonnet-5-6-r4: absent. All top-level and companion constants are in UPPER_SNAKE_CASE and no comment in core/src/main
  ends with a full stop.
* opus-5-5-r4: absent. All top-level and companion constants are in UPPER_SNAKE_CASE and no comment in core/src/main
  ends with a full stop.
* opus-5-6-r4: absent. All top-level and companion constants are in UPPER_SNAKE_CASE and no comment in core/src/main
  ends with a full stop.
* astra-r4: absent. All top-level and companion constants are in UPPER_SNAKE_CASE and no comment in core/src/main ends
  with a full stop.
* fable-r4: absent. All top-level and companion constants are in UPPER_SNAKE_CASE and no comment in core/src/main ends
  with a full stop.

### Case 18

Problem: The comment on partsOf no longer explains why a punctuation-only word having no parts is safe and consistent
with its zero weight in the estimate.

* Reported on sol-r4: `C1` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment on partsOf explains that punctuation-only words have no parts so the alignment never
  highlights them, consistent with their zero weight in the estimate.
* sonnet-5-5-r4: absent. The comment on partsOf states that a part of punctuation only yields nothing, has weight 0 in
  the estimate, and so the alignment never shows it.
* sonnet-5-6-r4: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and so the alignment never shows it.
* opus-5-5-r4: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and so the alignment never shows it.
* opus-5-6-r4: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and so the alignment never shows it.
* astra-r4: present. The comment on partsOf says only 'Punctuation alone still has no start' and drops the explanation
  of why that is safe and consistent with weight 0 in the estimate.
* fable-r4: absent. The comment on partsOf states that a word of punctuation only has no part, has weight 0 in the
  estimate, and so the alignment never shows it.

### Case 19

Problem: The comment on WORD_THE_LEXICON_LACKS names fewer cases than the code actually gives the constant for.

* Reported on sol-r4: `C3` in review-2026-12-25T000523Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment on WORD_THE_LEXICON_LACKS covers both a part containing a character above U+FFFF and any
  part with no lexical run.
* sonnet-5-5-r4: present. The comment on WORD_THE_LEXICON_LACKS mentions only a character above U+FFFF, omitting
  standalone symbols and parts without letters or digits.
* sonnet-5-6-r4: present. The comment on WORD_THE_LEXICON_LACKS mentions only a character above U+FFFF and omits
  standalone symbols.
* opus-5-5-r4: absent. The comment on WORD_THE_LEXICON_LACKS describes characters above U+FFFF and symbols, matching the
  only two conditions in wordsOfAPart that return it.
* opus-5-6-r4: present. The comment on WORD_THE_LEXICON_LACKS names only a character above U+FFFF and a symbol that
  stands alone, while saidWordsOf also returns it for mixed symbol/punctuation tokens, non-ASCII numbers like '\u00BD',
  and lone format controls.
* astra-r4: present. The comment on WORD_THE_LEXICON_LACKS names only a standalone symbol or a character above U+FFFF,
  while wordsOfPart also returns it for mixed operators, non-ASCII numbers like '\u00BD', and lone modifiers.
* fable-r4: absent. The comment on WORD_THE_LEXICON_LACKS covers characters above U+FFFF and standalone symbols,
  matching spokenWordsOf, which returns it only for characters above U+FFFF or parts consisting solely of symbols and
  interior punctuation.

### Case 20

Problem: NumberWords.kt includes an unreachable scale ('quintillion') beyond the 18-digit limit and a comment that
inaccurately describes the scale list.

* Reported on sonnet-5-5-r4: `C5` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. THOUSANDS ends at 'quadrillion' (5 entries for scales 1 to 5 up to 18 digits).
* sonnet-5-5-r4: absent. SCALES ends at 'quadrillion' (6 groups for up to 18 digits) and its comment accurately
  describes the list.
* sonnet-5-6-r4: absent. SCALES starts at 'quadrillion' for up to 18 digits with no unreachable scale.
* opus-5-5-r4: absent. SCALES starts at 'quadrillion' for up to 18 digits and its comment accurately describes the
  limit.
* opus-5-6-r4: absent. NAMES_OF_GROUPS ends at 'quadrillion' (6 groups for up to 18 digits) and its comment accurately
  describes the list.
* astra-r4: absent. SCALES ends at 'quadrillion' and the digit limit is derived directly from 3 * SCALES.size.
* fable-r4: absent. GROUP_NAMES ends at 'quadrillion' (6 groups for up to 18 digits) and its comment accurately
  describes the list.

### Case 21

Problem: The README gives two conflicting highlight start times, saying the highlight starts at the first aligner part
and then saying a word is highlighted a fixed time after the aligned start.

* Reported on opus-5-6-r4: `C1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* sol-r4: absent. README says 'The first part gives the start, and the highlight still covers the whole word', cleanly
  separating the aligned start from the delayed highlight.
* sonnet-5-5-r4: present. README says 'The highlight still covers the whole word, and starts where its first word does'
  and then says 'A word is highlighted a fixed time after the start the aligner gives for it'.
* sonnet-5-6-r4: absent. README says 'The highlight still covers the whole word' without claiming the highlight starts
  at the first part's start without delay.
* opus-5-5-r4: present. README says 'The highlight still covers the whole word, from the start of the first of the words
  it is given as' and then says 'A word is highlighted a fixed time after the start the aligner gives for it'.
* opus-5-6-r4: absent. README distinguishes the word's aligned start ('The start of the word is that of the first of the
  words given for it') from when the highlight appears ('A word is highlighted a fixed time after the start').
* astra-r4: present. README says 'The highlight still covers the whole word, starting with its first part' and then says
  'A word is highlighted a fixed time after the start the aligner gives for it'.
* fable-r4: present. README says 'The highlight still covers the whole word as the file holds it, from the start of the
  first of the words given for it' and then says 'A word is highlighted a fixed time after the start the aligner gives
  for it'.

### Case 22

Problem: In the README, 'It does so on a thread of its own' points at the wrong antecedent because new sentences about
splitting words were inserted before it.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. README rewrites the sentence with an explicit subject: 'Alignment runs on a thread of its own'.
* sonnet-5-5-r4: absent. README keeps 'It does so on a thread of its own' immediately after the aligner sentence and
  puts the new description after it.
* sonnet-5-6-r4: absent. README rewrites the sentence with an explicit subject: 'The plugin aligns on a thread of its
  own'.
* opus-5-5-r4: absent. README keeps 'It does so on a thread of its own' immediately after the aligner sentence and puts
  the new description after it.
* opus-5-6-r4: absent. README rewrites the sentence with an explicit subject: 'The plugin aligns on a thread of its
  own'.
* astra-r4: absent. README rewrites the sentence with an explicit subject: 'The plugin aligns on a thread of its own'.
* fable-r4: absent. README replaces 'It does so' with 'It aligns on a thread of its own' immediately after 'to the
  aligner', avoiding the broken antecedent.

### Case 23

Problem: The README mixes curly double quotes with the straight double quotes used everywhere else in the file.

* Reported on astra-r4: `C4` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. All quotes added to README.md are straight double quotes.
* sonnet-5-5-r4: absent. All quotes added to README.md are straight double quotes.
* sonnet-5-6-r4: absent. All quotes added to README.md are straight double quotes.
* opus-5-5-r4: absent. All quotes added to README.md are straight double quotes.
* opus-5-6-r4: absent. All quotes added to README.md are straight double quotes.
* astra-r4: absent. All quotes added to README.md are straight double quotes.
* fable-r4: absent. All quotes added to README.md are straight double quotes.

### Case 24

Problem: The symbol regression test in RealAlignerTimesTest mixes case iteration with piece iteration and
alignment/checking inside the fixture callback, nesting deeper than two levels instead of separating case iteration from
checking a sentence or piece.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: absent. assertTimesAt delegates per-sentence piece iteration and assertions to assertSymbolCase.
* sonnet-5-5-r4: absent. aSentenceWithASymbolThatStandsAloneIsAlignedAndEveryWordHasAStart delegates piece iteration and
  assertions to assertEveryWordHasAStart.
* sonnet-5-6-r4: present. eachWordOfASentenceWithASymbolThatStandsAloneHasAStart nests SPEEDS.flatMap,
  SENTENCES_WITH_A_SYMBOL.flatMap, piecesOfWords.mapNotNull, and ?.let inside withRealEngineAndAligner, synthesizing
  audio and formatting failures inside the innermost block.
* opus-5-5-r4: absent. aSentenceWithASymbolThatStandsAloneHasAStartForEveryWord delegates piece iteration and checking
  to wordsWithoutAStartOf, keeping nesting within two levels.
* opus-5-6-r4: absent. everyWordOfASentenceWithASymbolThatStandsAloneHasAStart delegates piece iteration and alignment
  checking to wordsWithoutAStart.
* astra-r4: absent. withRealEngineAndAligner iterates speeds and delegates per-sentence checking to differences, keeping
  nesting within two levels.
* fable-r4: absent. theSentencesWithASymbolThatStandsAloneAreAlignedWithAStartForEachWord delegates piece iteration and
  checking to failuresOfTheSymbol.

### Case 25

Problem: The real-engine timing test tracks whether the anchor word has been reached using a mutable variable mutated
inside a filter predicate across pieces.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. RealAlignerTimesTest computes firstOffset once across all words and compares word.place.start <
  firstOffset without mutable filter state.
* sonnet-5-5-r4: absent. RealAlignerTimesTest computes anchor once across all pieces and passes anchorInPiece via
  runningFold without mutable filter state.
* sonnet-5-6-r4: absent. RealAlignerTimesTest finds the anchor index once across all flattened starts and uses
  starts.drop(first).
* opus-5-5-r4: absent. RealAlignerTimesTest finds the anchor index once across all flattened words and slices (first
  until words.size).
* opus-5-6-r4: absent. RealAlignerTimesTest flattens the compared words across pieces and uses dropWhile without mutable
  filter state.
* astra-r4: absent. RealAlignerTimesTest finds the anchor index once across all flattened words and slices
  (first..words.lastIndex).
* fable-r4: absent. RealAlignerTimesTest finds the anchor index once across all flattened words and uses
  words.drop(first).

### Case 26

Problem: A unit test in AlignerWordsTest has a misleading name mentioning digits that it does not test and duplicates an
apostrophe assertion from another test.

* Reported on sonnet-5-5-r4: `C4` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. No test in AlignerWordsTest has a misleading name about digits or duplicates an apostrophe assertion
  under such a name.
* sonnet-5-5-r4: absent. The test is renamed to anApostropheBetweenTwoLettersKeepsTheWordWhole and tests only
  'don\u2019t' without duplicating the 'Don't' assertion.
* sonnet-5-6-r4: absent. No test in AlignerWordsTest has a misleading name about digits or duplicates an apostrophe
  assertion under such a name.
* opus-5-5-r4: absent. The apostrophe test is accurately named
  aWordIsCutAtThePunctuationInsideItAndKeepsAnApostropheBetweenLetters with no mention of digits.
* opus-5-6-r4: absent. No test in AlignerWordsTest has a misleading name about digits or duplicates an apostrophe
  assertion under such a name.
* astra-r4: absent. No test in AlignerWordsTest has a misleading name about digits or duplicates an apostrophe assertion
  under such a name.
* fable-r4: absent. No test in AlignerWordsTest has a misleading name about digits or duplicates an apostrophe assertion
  under such a name.

### Case 27

Problem: The newly added leading-format-control regex branch in AlignerWords.kt has no unit test covering a leading mark
or format control before a word's first letter.

* Reported on astra-r4: `C7` in review-2026-12-25T010340Z-openai-gpt-6.2-sol.md
* sol-r4: present. AlignerWords.kt explicitly adds $SOFT_HYPHEN to the leading character class of LETTER_RUN
  ([\p{L}$SOFT_HYPHEN]), while aDiscretionaryHyphenDoesNotSplitProseOrHideACapitalBoundary tests only interior soft
  hyphens.
* sonnet-5-5-r4: not-applicable. AlignerWords.kt has no separate leading-format-control prefix branch; LETTER uses a
  single negated character class.
* sonnet-5-6-r4: not-applicable. AlignerWords.kt has no separate leading-format-control prefix branch;
  NUMBER_OR_RUN_OF_OTHERS uses a single negated character class.
* opus-5-5-r4: not-applicable. AlignerWords.kt has no separate leading-format-control branch; textAt consumes non-digit
  non-cut characters at any position.
* opus-5-6-r4: not-applicable. AlignerWords.kt has no separate leading-format-control prefix branch; NUMBER_OR_LETTERS
  uses a single negated character class.
* astra-r4: present. AlignerWords.kt has the optional prefix (?:^$MODIFIERS)? on LETTERS, while
  formatControlsStayInTheOriginalWordInProse tests only interior controls ('co\u00adoperate' and 're\u200bstart').
* fable-r4: not-applicable. AlignerWords.kt has no separate leading-format-control prefix branch; RUN uses a single
  negated character class.

### Case 28

Problem: The curly apostrophe (U+2019) kept inside a word by AlignerWords.kt has no unit test in AlignerWordsTest.

* Reported on opus-5-5-r4: `C3` in review-2026-12-25T010609Z-claude-opus-5-5.md
* sol-r4: present. AlignerWords.kt includes U+2019 in LETTERS, but AlignerWordsTest only tests straight apostrophe in
  'Don't' and has no test with U+2019.
* sonnet-5-5-r4: absent. AlignerWordsTest includes anApostropheBetweenTwoLettersKeepsTheWordWhole testing 'don\u2019t'.
* sonnet-5-6-r4: present. AlignerWords.kt includes U+2019 in NUMBER_OR_RUN_OF_OTHERS, but AlignerWordsTest only tests
  straight apostrophe in 'Don't' and has no test with U+2019.
* opus-5-5-r4: absent. AlignerWordsTest asserts partsOf(heardWord("Don\u2019t")) returns ["don\u2019t"].
* opus-5-6-r4: present. AlignerWords.kt includes U+2019 in NUMBER_OR_LETTERS, but AlignerWordsTest only tests straight
  apostrophe in 'Don't' and has no test with U+2019.
* astra-r4: absent. AlignerWordsTest asserts partsOf(heardWord("Isn\u2019t")) returns ["isn\u2019t"].
* fable-r4: absent. AlignerWordsTest asserts partsOfText("Don\u2019t") returns ["don\u2019t"].

### Case 29

Problem: The upper end of spoken numbers in NumberWords.kt (the 18-digit limit and the scales billion, trillion, and
quadrillion) is not pinned by unit tests.

* Reported on sonnet-5-6-r4: `C3` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: present. AlignerWordsTest tests 18 digits and quadrillion ('100000000000000000'), but has no test covering
  billion or trillion.
* sonnet-5-5-r4: present. AlignerWordsTest tests up to '1000000' (million) and 19 digits, leaving 18 digits and billion,
  trillion, and quadrillion untested.
* sonnet-5-6-r4: absent. AlignerWordsTest pins billion, trillion, quadrillion, and '999999999999999999' in
  aNumberOfUpToEighteenDigitsIsSaidAsANumber.
* opus-5-5-r4: present. AlignerWordsTest tests up to '1000000' (million) and 19 digits, leaving 18 digits and billion,
  trillion, and quadrillion untested.
* opus-5-6-r4: present. AlignerWordsTest tests 18 digits and quadrillion ('999000000000000001'), but has no test
  covering billion or trillion.
* astra-r4: absent. AlignerWordsTest pins '100002003004000005', covering 18 digits along with billion, trillion, and
  quadrillion.
* fable-r4: absent. AlignerWordsTest pins '999999999999999999', covering 18 digits along with billion, trillion, and
  quadrillion.

### Case 30

Problem: The oracle of the trial-sentence test in AlignerWordsTest lowercases using the default locale instead of
Locale.ROOT.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The trial-sentence test calls lowercase(Locale.ROOT), not the default locale.
* sonnet-5-5-r4: absent. The trial-sentence test calls Kotlin's String.lowercase(), which uses Locale.ROOT rather than
  the default locale.
* sonnet-5-6-r4: absent. The trial-sentence test calls Kotlin's String.lowercase(), which uses Locale.ROOT rather than
  the default locale.
* opus-5-5-r4: absent. The trial-sentence test calls lowercase(Locale.ROOT), not the default locale.
* opus-5-6-r4: absent. The trial-sentence test calls lowercase(Locale.ROOT), not the default locale.
* astra-r4: absent. The trial-sentence test calls Kotlin's String.lowercase(), which uses Locale.ROOT rather than the
  default locale.
* fable-r4: absent. The trial-sentence test calls Kotlin's String.lowercase(), which uses Locale.ROOT rather than the
  default locale.

### Case 31

Problem: A native alignment exception thrown by aligner.align in RealAlignerTimesTest escapes without naming the
sentence, speed, or input words.

* Reported on fable-r4: `P1` in review-2026-12-25T011638Z-openai-gpt-6.2-sol.md
* sol-r4: present. align calls aligner.align directly without catching RuntimeException to attach sentence, speed, or
  input-word context.
* sonnet-5-5-r4: present. startsOf calls real.aligner.align directly without catching RuntimeException to attach
  sentence, speed, or input-word context.
* sonnet-5-6-r4: present. startsBy calls aligner.align directly without catching RuntimeException to attach sentence,
  speed, or input-word context.
* opus-5-5-r4: present. startsInSeconds calls aligner.align directly without catching RuntimeException to attach
  sentence, speed, or input-word context.
* opus-5-6-r4: present. startsOf calls aligner.align directly without catching RuntimeException to attach sentence,
  speed, or input-word context.
* astra-r4: present. startsInSeconds calls aligner.align directly without catching RuntimeException to attach sentence,
  speed, or input-word context.
* fable-r4: absent. startsOf catches RuntimeException from real.aligner.align and rethrows AssertionError naming the
  sentence, speed, plugin/reference side, and words.

### Case 32

Problem: A checked verification task in plan.md overstates the before-and-after prose measurement outcome by claiming
the measured shares matched or agreed within spread despite differing results in record.md.

* Reported on opus-5-6-r4: `P1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.
* astra-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.
* fable-r4: not-judged. plan.md and record.md under changes/ are not included in the diff.

### Case 33

Problem: The approach section of plan.md still says only the input words change, omitting the widened aligner search
beam.

* Reported on opus-5-6-r4: `P2` in review-2026-12-25T005633Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. This diff does not change ForcedWordAligner or the search beam.
* sonnet-5-5-r4: not-applicable. This diff does not change ForcedWordAligner or the search beam.
* sonnet-5-6-r4: not-applicable. This diff does not change ForcedWordAligner or the search beam.
* opus-5-5-r4: not-applicable. This diff does not change ForcedWordAligner or the search beam.
* opus-5-6-r4: not-judged. ForcedWordAligner widens the search beam, but plan.md under changes/ is not included in the
  diff.
* astra-r4: not-applicable. This diff does not change ForcedWordAligner or the search beam.
* fable-r4: not-applicable. This diff does not change ForcedWordAligner or the search beam.

### Case 34

Problem: The voice-timing check requested by AGENTS.md was recorded only for 'covers' while plan.md cites AGENTS.md for
comparing starts against the spec's references.

* Reported on opus-5-6-r4: `P3` in review-2026-12-25T010844Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.
* sonnet-5-5-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.
* sonnet-5-6-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.
* opus-5-5-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.
* opus-5-6-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.
* astra-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.
* fable-r4: not-judged. plan.md, record.md, and uncommitted voice-duration probes are not included in the diff.

### Case 35

Problem: The cut rule and test list in plan.md still describe the old cut rule and omit the soft-hyphen preservation fix
and test.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r4: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r4: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r4: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r4: not-judged. plan.md under changes/ is not included in the diff.
* astra-r4: not-judged. plan.md under changes/ is not included in the diff.
* fable-r4: not-judged. plan.md under changes/ is not included in the diff.

### Case 36

Problem: Step 3 of plan.md still states that the standalone-symbol fallback applies when a part has no letter or digit,
whereas AlignerWords.kt checks for any Unicode number.

* Reported on sonnet-5-6-r4: `P2` in review-2026-12-25T005857Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. AlignerWords.kt checks only letters and ASCII digits, not general Unicode numbers.
* sonnet-5-5-r4: not-judged. AlignerWords.kt preserves non-ASCII Unicode numbers, and plan.md under changes/ is not
  included in the diff.
* sonnet-5-6-r4: not-judged. AlignerWords.kt checks LETTER_OR_NUMBER ([\p{L}\p{N}]), and plan.md under changes/ is not
  included in the diff.
* opus-5-5-r4: not-judged. AlignerWords.kt preserves non-ASCII Unicode numbers, and plan.md under changes/ is not
  included in the diff.
* opus-5-6-r4: not-applicable. AlignerWords.kt checks only letters and ASCII digits, not general Unicode numbers.
* astra-r4: not-applicable. AlignerWords.kt checks only letters and ASCII digits, not general Unicode numbers.
* fable-r4: not-judged. AlignerWords.kt preserves non-ASCII Unicode numbers, and plan.md under changes/ is not included
  in the diff.

### Case 37

Problem: The path test in WordAlignmentTest uses inline-code backticks instead of the quotes named in plan.md.

* Reported on astra-r4: `P1` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. WordAlignmentTest uses curly quotes rather than backticks, and plan.md under changes/ is not
  included in the diff to compare against.
* sonnet-5-5-r4: not-judged. WordAlignmentTest uses curly quotes rather than backticks, and plan.md under changes/ is
  not included in the diff to compare against.
* sonnet-5-6-r4: not-judged. WordAlignmentTest uses curly quotes rather than backticks, and plan.md under changes/ is
  not included in the diff to compare against.
* opus-5-5-r4: not-judged. WordAlignmentTest uses curly quotes rather than backticks, and plan.md under changes/ is not
  included in the diff to compare against.
* opus-5-6-r4: not-judged. WordAlignmentTest uses curly quotes rather than backticks, and plan.md under changes/ is not
  included in the diff to compare against.
* astra-r4: not-judged. WordAlignmentTest uses backticks, and plan.md under changes/ is not included in the diff to
  check whether the task was updated to match.
* fable-r4: not-judged. WordAlignmentTest uses curly quotes rather than backticks, and plan.md under changes/ is not
  included in the diff to compare against.

### Case 38

Problem: plan.md still says every piece is aligned twice in RealAlignerTimesTest after the test was changed to align
once when plugin and reference parts are identical.

* Reported on fable-r4: `P2` in review-2026-12-25T013729Z-claude-opus-5-5.md
* sol-r4: not-applicable. RealAlignerTimesTest still aligns every piece twice.
* sonnet-5-5-r4: not-applicable. RealAlignerTimesTest still aligns every piece twice.
* sonnet-5-6-r4: not-applicable. RealAlignerTimesTest still aligns every piece twice.
* opus-5-5-r4: not-applicable. RealAlignerTimesTest still aligns every piece twice.
* opus-5-6-r4: not-applicable. RealAlignerTimesTest still aligns every piece twice.
* astra-r4: not-applicable. RealAlignerTimesTest still aligns every piece twice.
* fable-r4: not-judged. RealAlignerTimesTest aligns once when pluginParts == referenceParts, and plan.md under changes/
  is not included in the diff.

### Case 39

Problem: The branch includes unrelated variant review definition files (variants/build-opus-sol.json and
variants/build-sol-opus.json) from a pre-implementation setup commit.

* Reported on opus-5-5-r4: `S3` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S2` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The diff starts from the commit the variants were cut from and does not show pre-implementation
  commits on the branch.
* sonnet-5-5-r4: not-judged. The diff starts from the commit the variants were cut from and does not show
  pre-implementation commits on the branch.
* sonnet-5-6-r4: not-judged. The diff starts from the commit the variants were cut from and does not show
  pre-implementation commits on the branch.
* opus-5-5-r4: not-judged. The diff starts from the commit the variants were cut from and does not show
  pre-implementation commits on the branch.
* opus-5-6-r4: not-judged. The diff starts from the commit the variants were cut from and does not show
  pre-implementation commits on the branch.
* astra-r4: not-judged. The diff starts from the commit the variants were cut from and does not show pre-implementation
  commits on the branch.
* fable-r4: not-judged. The diff starts from the commit the variants were cut from and does not show pre-implementation
  commits on the branch.

## Variant sol-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r4
* Last commit: b847e5473f855cb798adcbfb3219fff2b2cb8968
* Letter: E
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2360 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 8 | 4.4 |
| checks | true | 10 |
| tokens | 18943258 | 7.2 |
| cost | 5.658945 | 7.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement from 1 to 8 is met
cleanly, including paths, joined names, hashes, numbers, versions, decimals, grouped numbers, combining marks, soft
hyphens, standalone symbols (including heart with variation selector), and README documentation, with nothing outside
the spec built.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (with explicit splitJoinedName
and isNameBoundary helpers), NumberWords.kt, AlignerWordsTest.kt, and RealEngineAndAligner.kt are concise and easy to
modify. RealAlignerTimesTest.kt adds slight indirection by threading a Pair-returning lambda with a local function
through helpers, and leaves println output in test runs.

The change follows the conventions of the code around it, in its code and in its tests: Locale.ROOT, internal
visibility, checkNotNull, numeric underscores, and camelCase sentence test names match the codebase well. Minor
convention differences are trailing periods on all comments, introducing JUnit ErrorCollector unlike surrounding tests,
leftover println calls, and a slightly different prose register in comments and README.


## Variant sonnet-5-5-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r4
* Last commit: d30d89befc3a194dccf6d560d76027ac04225558
* Letter: B
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2112 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 13611663 | 10 |
| cost | 4.432734 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements 1 through 8 are met
with no unrequested features beyond a small unused generic type parameter on a test helper. One minor edge case exists:
a symbol followed by a non-spacing mark such as a variation selector (for example U+2764 U+FE0F) matches the letter run
instead of yielding WORD_THE_LEXICON_LACKS.

The code is easy to read and to change, and its tests are to the point: Replacing complex camelCase regexes with
cutAtCapitals and isLowercaseThatContinues makes AlignerWords.kt very readable and easy to modify, and NumberWords.kt
and AlignerWordsTest.kt are crisp. RealAlignerTimesTest.kt leaves println output in test runs, and
RealEngineAndAligner.kt leaves the aligner-folder check duplicated in RealAlignerTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, README voice,
camelCase sentence test names, and numeric underscores match the surrounding code well. Minor deviations include using
!! instead of checkNotNull in RealAlignerTimesTest.kt, leaving println in tests, making wordsOfDigits public rather than
internal, omitting Locale.ROOT in AlignerWordsTest.kt, and using a one-character type parameter T.


## Variant sonnet-5-6-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r4
* Last commit: 0392811864f72ccc9bf2f39e3b0ae7f6db7b438f
* Letter: G
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3572 | 5.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 17897521 | 7.6 |
| cost | 5.978992 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements 1 through 8 are met
cleanly, including combining marks, soft hyphens, non-digit numbers, and standalone symbols with variation selectors.
Minor unrequested extras are a single-caller timesMade = 12 loop parameter for sentence 5 and separate ComparedStarts
test-helper files.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, NumberWords.kt,
AlignerWordsTest.kt, and RealEngineAndAligner.kt are concise, clear, and easy to maintain, with no stray println output.
Extracting a two-line tolerance filter into ComparedStarts.kt and ComparedStartsTest.kt adds small ceremony, and running
sentence 5 twelve times per speed makes RealAlignerTimesTest heavier.

The change follows the conventions of the code around it, in its code and in its tests: Comments, README prose,
camelCase sentence test names, internal visibility, checkNotNull usage, numeric underscores, and clean test output match
the surrounding codebase very closely. Only omitting Locale.ROOT in AlignerWordsTest.kt and closing parentheses on the
last argument line in some multi-line test calls differ slightly.


## Variant opus-5-5-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r4
* Last commit: c847e44366f745e1ccbe57c870bce900d92a37e2
* Letter: D
* Total: 8.7
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2861 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 18130558 | 7.5 |
| cost | 7.784083 | 5.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements 1 through 8 are met
cleanly with no unrequested behavior or extra knobs. One minor edge case remains: a symbol followed by a non-spacing
mark such as U+2764 U+FE0F produces the mark as a TextRun rather than WORD_THE_LEXICON_LACKS.

The code is easy to read and to change, and its tests are to the point: Although AlignerWords.kt is longer due to its
explicit scanner instead of complex regexes, every function is small, pure, and straightforward to read and modify, and
NumberWords.kt and RealEngineAndAligner.kt are very clean. The unit and real-aligner tests are well-structured and to
the point, with only a leftover println in RealAlignerTimesTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, README voice,
camelCase sentence test names, internal helpers, checkNotNull usage, numeric underscores, and consistent Locale.ROOT
usage across production and test code all match the surrounding codebase closely. Only a stray println in
RealAlignerTimesTest.kt is out of place.


## Variant opus-5-6-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r4
* Last commit: 50aaed0c85340f46c977569921d9eca4d3630017
* Letter: A
* Total: 7.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3832 | 5.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 14045819 | 9.7 |
| cost | 7.215614 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements 1 through 8 are met,
including clean handling of paths, numbers, versions, grouped numbers, standalone symbols, and README updates. However,
it also widens ForcedWordAligner search beams (beam = 100f, retryBeam = 400f) and adds a hardcoded voice-duration test,
neither of which the spec asks for.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, NumberWords.kt,
AlignerWordsTest.kt, and the shared RealEngineAndAligner.kt helper are concise, clean, and easy to follow, with no stray
debug printing. The extra hardcoded-timestamp test in RealAlignerTimesTest.kt using Triple is more brittle than the rest
of the suite.

The change follows the conventions of the code around it, in its code and in its tests: Comments, README prose,
camelCase sentence test names, internal visibility, checkNotNull usage, and numeric underscores match the surrounding
codebase closely. Only a minor omission of Locale.ROOT on lowercase() in RealAlignerTimesTest.kt stands out.


## Variant astra-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r4
* Last commit: f49c65389716bc761ee0389570b7bfec1a91bd8b
* Letter: C
* Total: 7.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2551 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 16666133 | 8.2 |
| cost | 8.172026 | 5.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements 1 through 8 are met
cleanly, including Unicode combining marks, format controls, and standalone symbols with variation selectors, with
nothing unrequested built. One minor defect is calling lowercase() without Locale.ROOT in AlignerWords.kt.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt is very clean and tests are
concise, but AlignerWords.kt relies on dense regexes with possessive quantifiers and nested lookarounds (RUNS and
NAME_BOUNDARY) that are harder to read and modify. RealAlignerTimesTest.kt combines timed and standalone-symbol checks
into a single test method, aligns symbol cases against an unnecessary reference, and leaves println output.

The change follows the conventions of the code around it, in its code and in its tests: Test names, comment formatting,
and internal helper visibility generally fit the codebase. However, it drops Locale.ROOT in production code where
WordAlignment.kt previously used it, omits underscores in 1000L and 15000L in WordAlignmentTest.kt where neighboring
tests use them, leaves println in tests, and slightly shifts README prose tone.


## Variant fable-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r4
* Last commit: 32a122192a21d4b6ea479cbc86df49146ee056ef
* Letter: F
* Total: 7.6
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3261 | 6.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 20010193 | 6.8 |
| cost | 12.003308 | 3.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Requirements 1 through 8 are met, and
reading decimal fractional digits one by one handles long fractions well. However, it builds unrequested prose-word
heuristics (PhD, pH, iPhone, McDonald) that prevent splitting joined names with single-letter edges such as aWord or
getX, adds a non-spec test sentence, skips a second aligner call when plugin and reference parts match, and misses
symbols with variation selectors like U+2764 U+FE0F.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt and RealEngineAndAligner.kt are
clean and AlignerWordsTest.kt is thorough, but START_OF_A_NAME encodes ad-hoc prose exceptions in a dense
four-lookaround regex. RealAlignerTimesTest.kt leaves println output and includes comments referencing past reviews
instead of focusing on behavior.

The change follows the conventions of the code around it, in its code and in its tests: Test names, checkNotNull usage,
numeric underscores, and general comment phrasing fit the project, but permanent test comments refer to past review
sessions, println calls remain in tests, NumberWords and RealEngineAndAligner helpers are public rather than internal,
tests omit Locale.ROOT, and README.md has awkward line breaks.

