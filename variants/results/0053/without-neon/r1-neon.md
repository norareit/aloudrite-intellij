# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: sonnet-5-5-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | sonnet-5-5-r1 |
| 2 | 8.9 | opus-5-6-r1 |
| 3 | 8.4 | astra-r1 |
| 4 | 8.3 | sol-r1 |
| 5 | 8.1 | fable-r1 |
| 6 | 7.8 | sonnet-5-6-r1 |
| 7 | 7 | opus-5-5-r1 |

## Without each criterion

* Without `time`: sonnet-5-5-r1, opus-5-6-r1 (differs from the recommended)
* Without `review-rounds`: sonnet-5-5-r1, opus-5-6-r1 (differs from the recommended)
* Without `open-findings`: sonnet-5-5-r1
* Without `checks`: sonnet-5-5-r1, opus-5-6-r1 (differs from the recommended)
* Without `tokens`: sonnet-5-5-r1
* Without `cost`: opus-5-6-r1 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r1
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r1 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r1 (differs
  from the recommended)

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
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
| 1 | yes | sonnet-5-6-r1, opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 2 | yes | sonnet-5-6-r1, opus-5-5-r1 | sonnet-5-6-r1, opus-5-5-r1 |
| 3 | yes | sol-r1, opus-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 4 | yes | sonnet-5-5-r1 | - |
| 5 | no | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 6 | yes | sonnet-5-6-r1, opus-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, fable-r1 |
| 7 | yes | sol-r1, astra-r1, fable-r1 | - |
| 8 | no | astra-r1, fable-r1 | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1 |
| 9 | yes | astra-r1 | sol-r1, sonnet-5-5-r1, fable-r1 |
| 10 | no | sonnet-5-5-r1, astra-r1, fable-r1 | - |
| 11 | no | fable-r1 | sonnet-5-5-r1, opus-5-5-r1 |
| 12 | no | sol-r1 | sonnet-5-5-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 13 | no | sonnet-5-6-r1 | - |
| 14 | yes | sonnet-5-5-r1 | opus-5-5-r1 |
| 15 | yes | sonnet-5-5-r1 | sonnet-5-6-r1, opus-5-5-r1, fable-r1 |
| 16 | no | sonnet-5-5-r1 | - |
| 17 | no | sonnet-5-6-r1 | - |
| 18 | no | sonnet-5-6-r1 | - |
| 19 | yes | opus-5-5-r1 | - |
| 20 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 21 | no | opus-5-6-r1 | fable-r1 |
| 22 | no | fable-r1 | - |
| 23 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 24 | no | fable-r1 | - |
| 25 | no | fable-r1 | sol-r1, opus-5-6-r1, fable-r1 |
| 26 | no | fable-r1 | fable-r1 |
| 27 | no | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, fable-r1 | - |
| 28 | no | sonnet-5-5-r1, opus-5-5-r1 | - |
| 29 | no | sol-r1 | - |
| 30 | yes | opus-5-6-r1 | - |
| 31 | no | fable-r1 | - |

### Case 1

Problem: The trailing slash of the path in sentences 1 and 9 is stripped from the aligner input and omitted from the
timing test reference, so the start for "covers" falls on the spoken "slash".

* Reported on sonnet-5-6-r1: `S1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* sol-r1: present. AlignerWords.kt trims trailing '/' as punctuation and RealAlignerTimesTest.kt omits "slash" from
  SPOKEN_RESEARCH_PATH for sentences 1 and 9.
* sonnet-5-5-r1: present. AlignerWords.kt trims trailing punctuation including '/' and RealAlignerTimesTest.kt omits
  "slash" from PATH_WORDS for sentences 1 and 9.
* sonnet-5-6-r1: present. AlignerWords.kt trims trailing '/' as punctuation and RealAlignerTimesTest.kt omits "slash"
  from PATH_WORDS for sentences 1 and 9.
* opus-5-5-r1: present. AlignerWords.kt strips trailing '/' as punctuation and RealAlignerTimesTest.kt omits "slash"
  from THE_PATH for sentences 1 and 9.
* opus-5-6-r1: present. AlignerWords.kt trims trailing '/' as punctuation and RealAlignerTimesTest.kt omits "slash" from
  SPOKEN_PATH for sentences 1 and 9.
* astra-r1: present. AlignerWords.kt trims trailing '/' as punctuation and RealAlignerTimesTest.kt omits "slash" from
  the path reference for sentences 1 and 9.
* fable-r1: present. AlignerWords.kt trims trailing '/' as punctuation and RealAlignerTimesTest.kt omits "slash" from
  PATH_OF_THE_RESEARCH for sentences 1 and 9.

### Case 2

Problem: The timing test reference for sentence 5 includes "equals", contradicting the spec's listed reference words
without correcting the spec.

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S2` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one" for sentence 5, matching the
  spec's reference list.
* sonnet-5-5-r1: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one" for sentence 5,
  matching the spec's reference list.
* sonnet-5-6-r1: present. RealAlignerTimesTest.kt maps ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 to "aloudrite measure
  highlight following equals one", adding "equals" absent from spec.md.
* opus-5-5-r1: present. RealAlignerTimesTest.kt maps ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 to "aloudrite measure
  highlight following equals one", adding "equals" absent from spec.md.
* opus-5-6-r1: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one" for sentence 5, matching
  the spec's reference list.
* astra-r1: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one" for sentence 5, matching
  the spec's reference list.
* fable-r1: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one" for sentence 5, matching
  the spec's reference list.

### Case 3

Problem: Using the spec's listed reference for sentence 5 without "equals" prevents the pre-fix timing regression test
from reliably failing for sentence 5 at 1.0x as R5 requires.

* Reported on sol-r1: `S1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on opus-5-6-r1: `S2` in review-2026-12-24T124322Z-anthropic-claude-opus-5-5.md
* sol-r1: present. RealAlignerTimesTest.kt uses the spec's reference "aloudrite measure highlight following one" without
  "equals" for sentence 5.
* sonnet-5-5-r1: present. RealAlignerTimesTest.kt uses the spec's reference "aloudrite measure highlight following one"
  without "equals" for sentence 5.
* sonnet-5-6-r1: absent. RealAlignerTimesTest.kt includes "equals" in sentence 5's reference ("aloudrite measure
  highlight following equals one").
* opus-5-5-r1: absent. RealAlignerTimesTest.kt includes "equals" in sentence 5's reference ("aloudrite measure highlight
  following equals one").
* opus-5-6-r1: present. RealAlignerTimesTest.kt uses the spec's reference "aloudrite measure highlight following one"
  without "equals" for sentence 5.
* astra-r1: present. RealAlignerTimesTest.kt uses the spec's reference "aloudrite measure highlight following one"
  without "equals" for sentence 5.
* fable-r1: present. RealAlignerTimesTest.kt uses the spec's reference "aloudrite measure highlight following one"
  without "equals" for sentence 5.

### Case 4

Problem: The real timing regression test skips comparison when a word after the code has a null start, allowing a
missing start for a spoken word to pass.

* Reported on sonnet-5-5-r1: `S1` in review-2026-12-24T113924Z-openai-gpt-6.2-sol.md
* sol-r1: absent. compareStarts in RealAlignerTimesTest.kt requires a non-null reference start and records a failure
  whenever actual is null.
* sonnet-5-5-r1: absent. startFailureOf in RealAlignerTimesTest.kt reports a failure whenever either start is null for
  any word whose reference parts are non-empty.
* sonnet-5-6-r1: absent. isNear in RealAlignerTimesTest.kt returns false when the plugin start is null and the reference
  start is non-null, failing the test.
* opus-5-5-r1: absent. failuresOfTheTimes in RealAlignerTimesTest.kt records a failure whenever pluginSeconds or
  referenceSeconds is null.
* opus-5-6-r1: absent. areClose in RealAlignerTimesTest.kt requires both used and reference starts to be non-null,
  failing on any missing start.
* astra-r1: absent. RealAlignerTimesTest.kt fails whenever reference is null or matches() is false, and matches()
  requires both actual and reference to be non-null.
* fable-r1: absent. compared in RealAlignerTimesTest.kt keeps every word with a reference start and records a failure
  whenever pluginSeconds is null.

### Case 5

Problem: A percent sign after a number (such as in "50%") is stripped as punctuation rather than given as a spoken word,
causing the words after a percentage to start early.

* Reported on opus-5-5-r1: `C2` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: present. AlignerWords.kt trims trailing punctuation including '%' and LETTER_OR_NUMBER_RUN omits punctuation,
  giving "50%" as ["fifty"].
* sonnet-5-5-r1: present. AlignerWords.kt trims trailing punctuation including '%' and RUN matches only letters and
  numbers, giving "50%" as ["fifty"].
* sonnet-5-6-r1: present. AlignerWords.kt trims trailing punctuation including '%' and RUNS omits punctuation, giving
  "50%" as ["fifty"].
* opus-5-5-r1: absent. AlignerWords.kt preserves '%' after an ASCII digit via isPercentAfterADigit and emits "percent"
  in runsOf, covered by unit and real-aligner tests.
* opus-5-6-r1: present. AlignerWords.kt trims trailing punctuation including '%' and LETTERS_OR_NUMBER omits
  punctuation, giving "50%" as ["fifty"].
* astra-r1: present. AlignerWords.kt trims trailing punctuation including '%' and RUN omits punctuation, giving "50%" as
  ["fifty"].
* fable-r1: present. AlignerWords.kt trims trailing punctuation including '%' and RUN omits punctuation, giving "50%" as
  ["fifty"].

### Case 6

Problem: An ordinary prose word with a leading format character such as U+200B (zero-width space) loses that character
from its aligner input, violating R4.

* Reported on sonnet-5-6-r1: `S3` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S3` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-24T122710Z-openai-gpt-6.2-sol.md
* sol-r1: present. LETTERS in AlignerWords.kt requires \p{L} followed by \p{M}*, so a leading U+200B format character is
  dropped from the aligner input.
* sonnet-5-5-r1: present. LETTERS in AlignerWords.kt matches only \p{L} and \p{M}, so a leading U+200B (format
  character) is dropped from the aligner input.
* sonnet-5-6-r1: absent. OF_A_NAME excludes only punctuation, symbols, and ASCII digits, so leading U+200B (and
  non-ASCII numbers like U+00BC) are preserved as written.
* opus-5-5-r1: present. runsOf in AlignerWords.kt only starts a letter run at character.isLetter(), so a leading U+200B
  format character falls through else and is dropped.
* opus-5-6-r1: absent. LETTERS in AlignerWords.kt includes (?:^$KEPT_WITH_LETTERS*)? before \p{L}, preserving a leading
  U+200B format character in ordinary prose words.
* astra-r1: absent. wordsOfPart skips RUN tokenization when RUN_SEPARATOR_OR_DIGIT does not match, preserving leading
  U+200B (and U+00BC) in ordinary prose words.
* fable-r1: present. RUN in AlignerWords.kt requires \p{L} at the start of a letter run, so a leading U+200B format
  character is dropped from the aligner input.

### Case 7

Problem: A combining mark such as a decomposed accent is dropped or splits an ordinary prose word instead of staying
attached to its letter (R4).

* Reported on sol-r1: `S2` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on astra-r1: `C2` in review-2026-12-24T123553Z-anthropic-claude-opus-5-5.md
* Reported on fable-r1: `S1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* sol-r1: absent. LETTERS in AlignerWords.kt is (?:\p{L}\p{M}*)+, keeping combining marks attached to their letters.
* sonnet-5-5-r1: absent. LETTERS in AlignerWords.kt uses [\p{L}\p{M}]+, keeping combining marks inside letter runs.
* sonnet-5-6-r1: absent. OF_A_NAME includes combining marks, keeping decomposed accents attached to their letters.
* opus-5-5-r1: absent. endOfLetters in AlignerWords.kt consumes ATTACHED combining marks, keeping decomposed accents
  inside the letter run.
* opus-5-6-r1: absent. KEPT_WITH_LETTERS includes combining marks, keeping decomposed accents with their letters.
* astra-r1: absent. LETTERS in AlignerWords.kt is \p{L}[\p{L}\p{M}]*+ and ordinary text bypasses RUN, keeping combining
  marks with their letters.
* fable-r1: absent. RUN in AlignerWords.kt uses \p{L}[\p{L}\p{M}]*, keeping combining marks attached to their letters.

### Case 8

Problem: A combining mark on a letter hides a camel-case boundary in a joined name (for example, decomposed
"cafe\u0301Config" is not split before the capital).

* Reported on astra-r1: `P1` in review-2026-12-24T124605Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `C2` in review-2026-12-24T130718Z-openai-gpt-6.2-sol.md
* sol-r1: absent. BEFORE_NAME_BOUNDARY matches \p{Ll}\p{M}*(?=\p{Lu}) and \p{Lu}\p{M}*(?=\p{Lu}\p{M}*\p{Ll}), keeping
  marks on the preceding letter while splitting at the capital.
* sonnet-5-5-r1: present. startsAJoinedWord checks letters[place - 1].isLowerCase() directly without skipping combining
  marks, so a mark before a capital prevents splitting.
* sonnet-5-6-r1: present. CAPITAL_OF_A_JOINED_NAME checks (?<=\p{Ll})(?=\p{Lu}) without allowing combining marks before
  the capital, so decomposed accented letters mask the boundary.
* opus-5-5-r1: present. isCutBefore checks letters[place - 1] and letters.getOrNull(place + 1) directly without skipping
  combining marks, so a combining mark hides the boundary.
* opus-5-6-r1: present. START_OF_A_JOINED_WORD checks (?<=\p{Ll})(?=\p{Lu}) without skipping combining marks, so a
  combining mark before a capital prevents splitting.
* astra-r1: absent. BEFORE_CAPITAL matches \p{Ll}\p{M}*+(?=\p{Lu}) and CAPITAL = \p{Lu}\p{M}*+, splitting joined names
  properly even with combining marks beside the capital.
* fable-r1: absent. startsAName skips combining marks when locating the preceding and following letters, splitting
  joined names with combining marks beside capitals.

### Case 9

Problem: A discretionary soft hyphen (U+00AD) inside an ordinary prose word splits the word and drops the soft hyphen,
changing the aligner input (R4).

* Reported on astra-r1: `S1` in review-2026-12-24T124605Z-openai-gpt-6.2-sol.md
* sol-r1: present. LETTERS matches only \p{L} and \p{M}, not format character U+00AD, so "co\u00ADoperate" is split into
  ["co", "operate"].
* sonnet-5-5-r1: present. LETTERS matches only \p{L} and \p{M}, not format character U+00AD, so "co\u00ADoperate" is
  split into ["co", "operate"].
* sonnet-5-6-r1: absent. OF_A_NAME includes format character U+00AD, so a soft hyphen stays inside the word as one part.
* opus-5-5-r1: absent. ATTACHED includes Character.FORMAT, so endOfLetters keeps U+00AD inside the letter run.
* opus-5-6-r1: absent. KEPT_WITH_LETTERS includes format character U+00AD, keeping soft hyphens intact inside words.
* astra-r1: absent. wordsOfPart skips RUN tokenization when RUN_SEPARATOR_OR_DIGIT does not match, keeping
  "co\u00ADoperate" intact as one part.
* fable-r1: present. RUN matches only \p{L} and \p{M} in letter runs, not format character U+00AD, so "co\u00ADoperate"
  is split into ["co", "operate"].

### Case 10

Problem: A standalone symbol written with a variation selector (such as U+FE0F after a heart, warning, check, or arrow
symbol) is not given as the unknown word, yielding either no parts or the bare selector.

* Reported on sonnet-5-5-r1: `C4` in review-2026-12-24T115525Z-claude-opus-5-5.md
* Reported on astra-r1: `C1` in review-2026-12-24T123553Z-anthropic-claude-opus-5-5.md
* Reported on fable-r1: `S2` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* sol-r1: absent. alignerWordsOf falls back to listOf(WORD_THE_LEXICON_LACKS) when LETTER_OR_NUMBER_RUN finds no match,
  covering symbols with U+FE0F.
* sonnet-5-5-r1: absent. isOnlyASymbol allows MARK_TYPES alongside SYMBOL_TYPES, giving symbols with U+FE0F as
  WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r1: absent. RUNS matches the symbol via \p{S}+ as WORD_THE_LEXICON_LACKS and ignores the trailing U+FE0F
  mark.
* opus-5-5-r1: absent. endOfSymbols consumes ATTACHED characters including U+FE0F, giving symbols with variation
  selectors as WORD_THE_LEXICON_LACKS.
* opus-5-6-r1: absent. spokenWordsOf falls back to listOf(WORD_THE_LEXICON_LACKS) for non-silent parts without letters
  or digits, covering symbols with U+FE0F.
* astra-r1: absent. SYMBOLS matches \p{S}[\p{S}\p{M}]*, giving symbols followed by U+FE0F as WORD_THE_LEXICON_LACKS.
* fable-r1: absent. isASymbolAlone filters out VARIATION_SELECTORS (U+FE0E and U+FE0F), giving symbols with U+FE0F as
  WORD_THE_LEXICON_LACKS.

### Case 11

Problem: A standalone word of non-ASCII number characters (such as "½", "²", "①", or "Ⅻ") yields no aligner parts at all
instead of a part that receives a start.

* Reported on fable-r1: `S3` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. alignerWordsOf falls back to listOf(WORD_THE_LEXICON_LACKS) when LETTER_OR_NUMBER_RUN finds no match,
  giving non-ASCII numbers a part.
* sonnet-5-5-r1: present. Non-ASCII number characters are neither in SYMBOL_TYPES nor matched by LETTERS or
  WHOLE_NUMBER, so partsOf returns an empty list.
* sonnet-5-6-r1: absent. LETTERS matches non-ASCII \p{N} characters via OF_A_NAME and [[\p{L}\p{N}]&&[^0-9]], keeping
  them as a part.
* opus-5-5-r1: present. runsOf skips characters that are not letters, ASCII digits, symbols, or '%' after a digit, so
  standalone non-ASCII numbers yield an empty list.
* opus-5-6-r1: absent. spokenWordsOf falls back to listOf(WORD_THE_LEXICON_LACKS) when LETTERS_OR_NUMBER finds no match,
  giving non-ASCII numbers a part.
* astra-r1: absent. Non-ASCII number characters do not match RUN_SEPARATOR_OR_DIGIT, so wordsOfPart keeps them via
  splitAtCapitals.
* fable-r1: absent. isASymbolAlone checks SYMBOLS_AND_NUMBERS (including non-ASCII Nd, Nl, and No), giving standalone
  non-ASCII numbers WORD_THE_LEXICON_LACKS.

### Case 12

Problem: A non-empty part with no letters, ASCII digits, or lone symbols (such as "½", "²", or mixed symbols and
punctuation like "=*=") yields no aligner parts at all.

* Reported on sol-r1: `C1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* sol-r1: absent. alignerWordsOf returns listOf(WORD_THE_LEXICON_LACKS) whenever LETTER_OR_NUMBER_RUN matches nothing in
  a non-empty part.
* sonnet-5-5-r1: present. isOnlyASymbol rejects both non-ASCII numbers and punctuation such as '*' in "=*=", and RUN
  finds no match, returning an empty list.
* sonnet-5-6-r1: absent. RUNS matches non-ASCII numbers as name runs and each symbol run in "=*=" via \p{S}+ as
  WORD_THE_LEXICON_LACKS, producing non-empty parts.
* opus-5-5-r1: present. Although runsOf emits unknown words for "=*=", it returns an empty list for standalone non-ASCII
  numbers like "½" and "²".
* opus-5-6-r1: absent. spokenWordsOf returns listOf(WORD_THE_LEXICON_LACKS) whenever LETTERS_OR_NUMBER matches nothing
  in a non-silent part.
* astra-r1: present. For "=*=", SYMBOLS does not match because '*' is punctuation, RUN_SEPARATOR_OR_DIGIT matches '=',
  and RUN finds nothing, returning an empty list.
* fable-r1: present. Although isASymbolAlone covers non-ASCII numbers, it rejects '*' in "=*=" as punctuation and RUN
  finds nothing, returning an empty list.

### Case 13

Problem: A format character immediately before an ASCII digit (such as "\u200B6") produces a standalone silent token
before the number, which can break alignment.

* Reported on sonnet-5-6-r1: `C2` in review-2026-12-24T130200Z-openai-gpt-6.2-sol.md
* sol-r1: absent. LETTERS requires at least one \p{L}, so "\u200B6" matches only the digit run and yields ["six"].
* sonnet-5-5-r1: absent. RUN matches only letters/marks or ASCII digits, so "\u200B6" yields only ["six"].
* sonnet-5-6-r1: absent. The lookahead in LETTERS now requires a letter or non-ASCII number inside OF_A_NAME, so
  "\u200B6" yields only ["six"].
* opus-5-5-r1: absent. runsOf skips a leading U+200B and reads '6' as a number, yielding only ["six"].
* opus-5-6-r1: absent. LETTERS requires \p{L}, so "\u200B6" matches only WHOLE_NUMBER and yields ["six"].
* astra-r1: absent. RUN_SEPARATOR_OR_DIGIT matches '6' and RUN requires \p{L} for letters, so "\u200B6" yields only
  ["six"].
* fable-r1: absent. RUN requires \p{L} for a letter run, so "\u200B6" matches only the digit run and yields ["six"].

### Case 14

Problem: The per-word start comparison in the real timing test nests deeper than two levels inside traversal loops
instead of being extracted.

* Reported on sonnet-5-5-r1: `C1` in review-2026-12-24T114445Z-openai-gpt-6.2-sol.md
* sol-r1: absent. compareStarts keeps the piece traversal and per-word comparison within two levels of nesting.
* sonnet-5-5-r1: absent. The per-word start check is extracted into startFailureOf (at most two levels), leaving only a
  one-line if (reached) guard inside the traversal loops.
* sonnet-5-6-r1: absent. lateOrEarlyWordsOf and alignedWordsOf keep the per-word comparison flat at one to two levels.
* opus-5-5-r1: present. failuresOfTheTimes places the per-word comparison conditional block directly inside two nested
  for loops, reaching three levels of nesting.
* opus-5-6-r1: absent. wrongStartsOf keeps the per-word comparison at one level of nesting using mapNotNull.
* astra-r1: absent. comparisons and wordsAfterCodePathsAndVersionsStartWithinAQuarterSecondOfTheReference keep the
  per-word check within two levels.
* fable-r1: absent. compared and startsOfThePiece keep the per-word comparison at one level of nesting.

### Case 15

Problem: The maximum number of digits spoken by name and the list of scale/group names in NumberWords.kt encode the same
limit separately instead of deriving one from the other.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-24T115525Z-claude-opus-5-5.md
* sol-r1: absent. numberWords derives the limit directly from SCALES.size * DIGITS_PER_GROUP with six scales.
* sonnet-5-5-r1: absent. DIGITS_WITH_A_NAME is derived as GROUP_NAMES.size * DIGITS_IN_A_GROUP, and GROUP_NAMES holds
  the six groups for 18 digits.
* sonnet-5-6-r1: present. LONGEST_NUMBER_SAID_AS_ONE = 18 is hardcoded separately from SCALES rather than derived from
  it, though the two agree on 18 digits.
* opus-5-5-r1: present. MOST_DIGITS_SAID_AS_A_NUMBER = 18 is hardcoded separately from SCALES rather than derived from
  it, though the two agree on 18 digits.
* opus-5-6-r1: absent. MOST_DIGITS_OF_A_NUMBER is derived as WORDS_OF_THE_GROUPS.size * DIGITS_OF_A_GROUP with six
  groups.
* astra-r1: absent. numberWords derives the limit directly from 3 * SCALES.size with six scales.
* fable-r1: present. MOST_DIGITS_NAMED = 18 is hardcoded separately from SCALES rather than derived from it, though the
  two agree on 18 digits.

### Case 16

Problem: A test method in AlignerWordsTest is still named to claim a heart symbol is passed as it is, even though that
behavior was removed.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-24T115525Z-claude-opus-5-5.md
* sol-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no longer
  mentioning a heart.
* sonnet-5-5-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no
  longer mentioning a heart.
* sonnet-5-6-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no
  longer mentioning a heart.
* opus-5-5-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no
  longer mentioning a heart.
* opus-5-6-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no
  longer mentioning a heart.
* astra-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no longer
  mentioning a heart.
* fable-r1: absent. The test is named aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation, no longer
  mentioning a heart.

### Case 17

Problem: The real timing test retries alignments and accepts a later matching attempt while hiding a discarded
first-attempt disagreement that the production plugin would have used.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `C1` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* sol-r1: absent. RealAlignerTimesTest.kt aligns each piece once and does not retry or discard disagreements.
* sonnet-5-5-r1: absent. RealAlignerTimesTest.kt aligns each piece once and does not retry or discard disagreements.
* sonnet-5-6-r1: absent. Although RealAlignerTimesTest.kt still retries up to three times, printPassedOver now prints
  any discarded first-attempt disagreement along with both starts before and after.
* opus-5-5-r1: absent. RealAlignerTimesTest.kt aligns each piece once and does not retry or discard disagreements.
* opus-5-6-r1: absent. RealAlignerTimesTest.kt aligns each piece once and does not retry or discard disagreements.
* astra-r1: absent. RealAlignerTimesTest.kt does not retry alignments or discard a first disagreement.
* fable-r1: absent. RealAlignerTimesTest.kt aligns each piece once and does not retry or discard disagreements.

### Case 18

Problem: The README describes the real timing test as passing on a single alignment when the test actually retries up to
three times and passes if any attempt agrees.

* Reported on sonnet-5-6-r1: `C3` in review-2026-12-24T130923Z-claude-opus-5-5.md
* sol-r1: not-applicable. RealAlignerTimesTest.kt does not retry alignments.
* sonnet-5-5-r1: not-applicable. RealAlignerTimesTest.kt does not retry alignments.
* sonnet-5-6-r1: absent. README.md now states that a piece with an off word is aligned again up to three times, fails
  only if off every time, and prints a passed-over first alignment.
* opus-5-5-r1: not-applicable. RealAlignerTimesTest.kt does not retry alignments.
* opus-5-6-r1: not-applicable. RealAlignerTimesTest.kt does not retry alignments.
* astra-r1: not-applicable. RealAlignerTimesTest.kt does not retry alignments.
* fable-r1: not-applicable. RealAlignerTimesTest.kt does not retry alignments.

### Case 19

Problem: Two separate code paths in AlignerWords.kt encode the same symbol-run rule, repeating knowledge.

* Reported on opus-5-5-r1: `C1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* sol-r1: absent. AlignerWords.kt has no separate symbol-run branch; non-matching parts fall through to .ifEmpty.
* sonnet-5-5-r1: absent. AlignerWords.kt encodes symbol recognition only in isOnlyASymbol; RUN does not also scan
  symbols.
* sonnet-5-6-r1: absent. AlignerWords.kt handles all symbol runs through a single \p{S}+ branch in RUNS.
* opus-5-5-r1: absent. wordsOfPart sends all BMP parts through runsOf and endOfSymbols, with no duplicate
  standalone-symbol branch.
* opus-5-6-r1: absent. AlignerWords.kt has no separate symbol-run branch; non-matching parts fall through to .ifEmpty.
* astra-r1: absent. AlignerWords.kt checks standalone symbols only in SYMBOLS.matches(part); RUN does not also scan
  symbol runs.
* fable-r1: absent. AlignerWords.kt checks standalone symbols only in isASymbolAlone; RUN does not also scan symbol
  runs.

### Case 20

Problem: Newly added branches in AlignerWords.kt (typographic apostrophe, combining mark attached to letters, more than
three digits before a grouping comma, and a plural "s" after capitals not at the end of a name) lack unit tests.

* Reported on opus-5-5-r1: `C3` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: present. AlignerWords.kt implements the end-of-name guard for plural 's' after capitals, but
  AlignerWordsTest.kt tests only URLs and not a non-final case such as URLsParser.
* sonnet-5-5-r1: present. AlignerWords.kt implements all four branches, but AlignerWordsTest.kt lacks tests for
  typographic apostrophe, combining marks on letters, >3 digits before a grouping comma, and non-final plural 's' after
  capitals.
* sonnet-5-6-r1: present. AlignerWords.kt implements all four branches, but AlignerWordsTest.kt lacks tests for
  typographic apostrophe and non-final plural 's' after capitals (such as URLsParser).
* opus-5-5-r1: absent. AlignerWordsTest.kt tests all four branches with Don\u2019t, cafe\u0301, 1234,567, and
  URLsParser.
* opus-5-6-r1: present. AlignerWords.kt implements all four branches, but AlignerWordsTest.kt lacks tests for
  typographic apostrophe, >3 digits before a grouping comma, and non-final plural 's' after capitals.
* astra-r1: present. AlignerWords.kt implements the end-of-name guard for plural 's' after capitals, but
  AlignerWordsTest.kt tests only URLs and not a non-final case such as URLsParser.
* fable-r1: present. AlignerWords.kt implements all four branches, but AlignerWordsTest.kt lacks tests for typographic
  apostrophe, >3 digits before a grouping comma, and non-final plural 's' after capitals.

### Case 21

Problem: The comment on WORD_THE_LEXICON_LACKS names fewer cases than the code actually gives it for.

* Reported on opus-5-6-r1: `C1` in review-2026-12-24T124322Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The comment names an emoji or a part we cannot spell out, matching all cases that emit
  WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r1: absent. The comment describes WORD_THE_LEXICON_LACKS as used for what the voice says that the lexicon
  has no word for, matching its code paths.
* sonnet-5-6-r1: absent. The comment names a symbol and a character above U+FFFF, which are the exact cases that emit
  WORD_THE_LEXICON_LACKS.
* opus-5-5-r1: absent. The comment names a character above U+FFFF and a symbol, matching the exact cases that emit
  WORD_THE_LEXICON_LACKS.
* opus-5-6-r1: absent. The comment now names characters above U+FFFF and any part with something to say but neither
  letters nor ASCII digits, such as a standalone symbol or "½".
* astra-r1: absent. The comment names a symbol or emoji, matching the exact cases that emit WORD_THE_LEXICON_LACKS.
* fable-r1: present. The comment on WORD_THE_LEXICON_LACKS names only characters above U+FFFF and standalone symbols,
  omitting non-ASCII numbers such as "½" that isASymbolAlone also maps to it.

### Case 22

Problem: The real-model test helper can leak the speech engine if constructing or closing the aligner throws.

* Reported on fable-r1: `C1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* sol-r1: absent. withRealEngineAndAligner nests ForcedWordAligner.use inside KokoroSpeechEngine.use, closing the engine
  on any failure.
* sonnet-5-5-r1: absent. withRealEngineAndAligner nests ForcedWordAligner.use inside KokoroSpeechEngine.use, closing the
  engine on any failure.
* sonnet-5-6-r1: absent. withTheRealEngineAndAligner nests ForcedWordAligner.use inside KokoroSpeechEngine.use, closing
  the engine on any failure.
* opus-5-5-r1: absent. RealAlignerTest and RealAlignerTimesTest nest ForcedWordAligner.use inside fp32SpeechEngine.use,
  closing the engine on any failure.
* opus-5-6-r1: absent. withTheRealEngineAndAligner nests ForcedWordAligner.use inside KokoroSpeechEngine.use, closing
  the engine on any failure.
* astra-r1: absent. withRealEngineAndAligner nests ForcedWordAligner.use inside KokoroSpeechEngine.use, closing the
  engine on any failure.
* fable-r1: absent. RealEngineAndAligner.useOrSkip nests ForcedWordAligner.use inside KokoroSpeechEngine.use, closing
  the engine on any failure.

### Case 23

Problem: The pre-unit-0053 word normalization rule (split at whitespace, strip outer punctuation, lowercase) is
duplicated across AlignerWordsTest and RealAlignerTimesTest.

* Reported on fable-r1: `C3` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: present. AlignerWordsTest.kt and RealAlignerTimesTest.kt each separately encode stripping outer punctuation
  and lowercasing for pre-unit-0053 fallback parts.
* sonnet-5-5-r1: present. Both AlignerWordsTest.kt and RealAlignerTimesTest.kt independently encode splitting at
  whitespace, stripping outer punctuation, lowercasing, and filtering empty parts.
* sonnet-5-6-r1: present. AlignerWordsTest.kt and RealAlignerTimesTest.kt each separately encode stripping outer
  punctuation and lowercasing for pre-unit-0053 fallback parts.
* opus-5-5-r1: present. Both AlignerWordsTest.kt and RealAlignerTimesTest.kt independently encode splitting at
  whitespace, stripping outer punctuation, lowercasing, and filtering empty parts.
* opus-5-6-r1: present. AlignerWordsTest.kt and RealAlignerTimesTest.kt each separately encode stripping outer
  punctuation and lowercasing for pre-unit-0053 fallback parts.
* astra-r1: present. AlignerWordsTest.kt and RealAlignerTimesTest.kt each separately encode stripping outer punctuation
  and lowercasing for pre-unit-0053 fallback parts.
* fable-r1: absent. The rule is extracted into PartsBeforeUnit0053.kt (partsBeforeUnit0053) and shared by both
  AlignerWordsTest.kt and RealAlignerTimesTest.kt.

### Case 24

Problem: A comment line in AlignerWords.kt was not rewrapped and far exceeds the surrounding file's line length.

* Reported on fable-r1: `C4` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. All comment lines in AlignerWords.kt wrap consistently at or below 122 characters.
* sonnet-5-5-r1: absent. All comment lines in AlignerWords.kt wrap consistently at roughly 120 to 127 characters.
* sonnet-5-6-r1: absent. All comment lines in AlignerWords.kt wrap consistently at roughly 120 to 123 characters.
* opus-5-5-r1: absent. All comment lines in AlignerWords.kt wrap consistently at roughly 120 to 127 characters.
* opus-5-6-r1: absent. All comment lines in AlignerWords.kt wrap consistently at or below 122 characters.
* astra-r1: absent. All comment lines in AlignerWords.kt wrap consistently at or below 117 characters.
* fable-r1: absent. The comment above RUN in AlignerWords.kt is now wrapped consistently with the other comments in the
  file at roughly 120 to 125 characters.

### Case 25

Problem: The README does not state that a standalone number without ASCII digits (such as "½" or "²") is given to the
aligner as the unknown word rather than spelled out in English words (R6).

* Reported on fable-r1: `S4` in review-2026-12-24T132227Z-anthropic-claude-opus-5-5.md
* sol-r1: present. AlignerWords.kt gives standalone non-ASCII numbers like "½" and "²" as WORD_THE_LEXICON_LACKS, while
  README.md says numbers are spelled out and only mentions standalone symbols as given an unknown word.
* sonnet-5-5-r1: not-applicable. AlignerWords.kt does not map standalone non-ASCII numbers to the unknown word.
* sonnet-5-6-r1: not-applicable. AlignerWords.kt passes standalone non-ASCII numbers as themselves rather than as the
  unknown word.
* opus-5-5-r1: not-applicable. AlignerWords.kt does not map standalone non-ASCII numbers to the unknown word.
* opus-5-6-r1: present. AlignerWords.kt gives standalone non-ASCII numbers like "½" as WORD_THE_LEXICON_LACKS, while
  README.md says each number is given in words and only mentions standalone symbols as given an unknown word.
* astra-r1: not-applicable. AlignerWords.kt passes standalone non-ASCII numbers as themselves rather than as the unknown
  word.
* fable-r1: present. AlignerWords.kt gives standalone non-ASCII numbers like "½" and "²" as WORD_THE_LEXICON_LACKS,
  while README.md says each number is given in English words and mentions only standalone symbols as given an unknown
  word.

### Case 26

Problem: A standalone-symbol predicate in AlignerWords.kt also returns true for non-ASCII numbers, so its name no longer
matches what it checks.

* Reported on fable-r1: `C5` in review-2026-12-24T132227Z-anthropic-claude-opus-5-5.md
* sol-r1: not-applicable. AlignerWords.kt has no standalone-symbol predicate function.
* sonnet-5-5-r1: absent. isOnlyASymbol checks only symbol and mark categories, matching its name.
* sonnet-5-6-r1: not-applicable. AlignerWords.kt has no standalone-symbol predicate function.
* opus-5-5-r1: not-applicable. AlignerWords.kt has no standalone-symbol predicate function.
* opus-5-6-r1: not-applicable. AlignerWords.kt has no standalone-symbol predicate function.
* astra-r1: not-applicable. AlignerWords.kt has no standalone-symbol predicate function.
* fable-r1: present. isASymbolAlone in AlignerWords.kt checks SYMBOLS_AND_NUMBERS (including non-ASCII numbers) while
  its name still refers only to symbols.

### Case 27

Problem: The checked R4 measurement verification task in plan.md claims exact equality or a tighter bound on
HighlightFollowingMeasurement shares than the recorded runs in record.md support.

* Reported on sonnet-5-5-r1: `P1` in review-2026-12-24T113924Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `P1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `P1` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-24T130435Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* astra-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* fable-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.

### Case 28

Problem: plan.md does not record all rule changes, tests, or documentation edits added while fixing review findings.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-24T120221Z-claude-opus-5-5.md
* Reported on opus-5-5-r1: `P2` in review-2026-12-24T131912Z-claude-opus-5-5.md
* sol-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r1: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r1: not-judged. plan.md under changes/ is not included in the diff.
* astra-r1: not-judged. plan.md under changes/ is not included in the diff.
* fable-r1: not-judged. plan.md under changes/ is not included in the diff.

### Case 29

Problem: The pre-fix regression task in plan.md was weakened and ticked instead of raising the sentence 5 contradiction
with the specifier and the human.

* Reported on sol-r1: `P1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* sol-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* astra-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.
* fable-r1: not-judged. plan.md and record.md under changes/ are not included in the diff.

### Case 30

Problem: The verification recorded in plan.md and record.md checks technical-text timings only against a second forced
alignment and omits a comparison against independent speech landmarks as required by AGENTS.md.

* Reported on opus-5-6-r1: `P1` in review-2026-12-24T122710Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an independent
  speech-landmark check was performed and recorded cannot be judged from the diff.
* sonnet-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an
  independent speech-landmark check was performed and recorded cannot be judged from the diff.
* sonnet-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an
  independent speech-landmark check was performed and recorded cannot be judged from the diff.
* opus-5-5-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an independent
  speech-landmark check was performed and recorded cannot be judged from the diff.
* opus-5-6-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an independent
  speech-landmark check was performed and recorded cannot be judged from the diff.
* astra-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an independent
  speech-landmark check was performed and recorded cannot be judged from the diff.
* fable-r1: not-judged. plan.md and record.md under changes/ are not included in the diff, so whether an independent
  speech-landmark check was performed and recorded cannot be judged from the diff.

### Case 31

Problem: The branch diff from the merge base includes two variant-series build definition files
(variants/build-opus-sol.json and variants/build-sol-opus.json) not covered by any task in plan.md.

* Reported on fable-r1: `P2` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P2` in review-2026-12-24T130718Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P2` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the diff.
* sonnet-5-5-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the
  diff.
* sonnet-5-6-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the
  diff.
* opus-5-5-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the diff.
* opus-5-6-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the diff.
* astra-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the diff.
* fable-r1: not-judged. Neither the branch commit history against the merge base nor plan.md is included in the diff.

## Variant sol-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r1
* Last commit: ce4d6c1204d2bb16925fa40d3582e3656deaf16b
* Letter: C
* Total: 8.3
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2430 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 16741899 | 7.6 |
| cost | 5.802702 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8 faithfully with
exact spec references and a clean .ifEmpty fallback for standalone symbols. It goes slightly beyond the spec by adding a
real-engine test for a standalone fraction and documenting it in the README.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (49 lines), NumberWords.kt (45
lines), and AlignerWordsTest.kt are concise and clear, including combining-mark support in joined names. The
BEFORE_NAME_BOUNDARY lookahead regex is somewhat dense, and RealAlignerTimesTest.kt prints every compared word.

The change follows the conventions of the code around it, in its code and in its tests: Uses Locale.ROOT and private
companion objects consistently, but adds trailing periods to comments against the surrounding style and leaves println
output in RealAlignerTimesTest.kt. Its README prose, data classes, and assertTrue checks also drift slightly from the
surrounding code.


## Variant sonnet-5-5-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r1
* Last commit: c45a844e0389943d458ef9ef4429e71a57974f7e
* Letter: A
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2781 | 8.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 14861591 | 8.5 |
| cost | 5.113695 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8 with exact spec
references at both speeds, updates the README, and builds nothing beyond the spec. Only minor non-requirement edge cases
remain, such as splitting on a soft hyphen or not skipping a combining mark before a capital.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and NumberWords.kt are concise
and clear, using plain Kotlin for capital splitting rather than dense lookbehind regexes. The shared
RealEngineAndAligner helper keeps RealAlignerTest and RealAlignerTimesTest direct, focused, and free of stdout noise.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches the surrounding
no-trailing-period comment style, declarative test names, private companion objects, numeric underscores, Locale.ROOT
usage, and README prose. The only minor slip is a fully qualified java.util.Locale.ROOT in AlignerWordsTest.kt.


## Variant sonnet-5-6-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r1
* Last commit: 52e18c6c62c60b229d1dd3e8f46b50eaad9cce5b
* Letter: B
* Total: 7.8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 4543 | 5.3 |
| review-rounds | 5 | 8.3 |
| blocking-findings | 4 | 4 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 16949082 | 7.5 |
| cost | 5.55158 | 9.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets most requirements, but turns
symbols inside words into WORD_THE_LEXICON_LACKS instead of cutting at them and alters sentence 5's spec reference to
add 'equals'. It also adds an unrequested three-attempt retry loop to RealAlignerTimesTest and the README.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt and AlignerWordsTest.kt are
clean, but the LETTERS regex uses a hard-to-read lookahead with nested character-class intersection.
RealAlignerTimesTest.kt is convoluted by the three-attempt retry sequence (which checks all words in a piece, not only
compared ones) and println logging.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding
no-trailing-period comments, Locale.ROOT usage, declarative test names, private companion objects, and README voice. It
departs slightly by leaving println output and introducing a retry loop in RealAlignerTimesTest.kt.


## Variant opus-5-5-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r1
* Last commit: 6950ad3777360dff1cff0a3058066ce72789df77
* Letter: E
* Total: 7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3412 | 7.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 22400767 | 5.6 |
| cost | 9.439497 | 5.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Builds an unrequested 'percent' feature
across AlignerWords.kt, AlignerWordsTest.kt, an extra sentence 11 in RealAlignerTimesTest.kt, and the README. It also
emits WORD_THE_LEXICON_LACKS for embedded symbols instead of cutting at them and changes sentence 5's spec reference to
add 'equals'.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is verbose (144 lines of manual
index loops with mutating .also side effects inside when branches), and test setup is only partly shared between
RealAlignerTest and RealAlignerTimesTest. RealAlignerTimesTest.kt is 197 lines with per-word println noise, and
HeardWordOfText.kt adds a separate file for a one-line helper.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding
no-trailing-period comment style, declarative test names, private companion objects, and README voice (including
updating the model-setup note). However, it omits Locale.ROOT in RealAlignerTimesTest.kt, leaves println per word, and
moves heardWordOf into its own file.


## Variant opus-5-6-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r1
* Last commit: 3a6e14da684b596486b79102d225fa330397007c
* Letter: F
* Total: 8.9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2841 | 8.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 12967783 | 9.8 |
| cost | 6.932489 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8 faithfully with
exact spec references, preserves invisible and format characters for R4, and builds nothing unrequested. Minor blemishes
are not skipping a combining mark before a capital and a README sentence stating words after a path or setting can be
highlighted half a second early.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (58 lines), NumberWords.kt (42
lines), and RealEngineAndAligner.kt are concise and well-structured, and the tests are focused. The LETTERS and
START_OF_A_JOINED_WORD regexes are somewhat dense, and RealAlignerTimesTest.kt prints every compared word.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches surrounding
no-trailing-period comments, declarative test names, private companion objects, and README voice (including updating the
model-setup note). Minor slips are per-word println in RealAlignerTimesTest.kt, omitting Locale.ROOT in one test line,
and exporting heardWord from AlignerWordsTest.kt.


## Variant astra-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r1
* Last commit: 5bcd3b3e7e64ba31071f310e71d5a81fb87b3dc8
* Letter: D
* Total: 8.4
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2522 | 9.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 12647838 | 10 |
| cost | 6.829985 | 7.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8 with exact spec
references, preserves soft hyphens and combining marks, and builds no unrequested features. However, omitting
Locale.ROOT in .lowercase() creates a locale bug, and RealAlignerTimesTest.kt reuses reference intervals whenever actual
and reference word lists match.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (53 lines) and NumberWords.kt
(28 lines) are compact, though the possessive and lookahead regexes are dense. RealAlignerTimesTest.kt awkwardly routes
symbol sentences through reference comparison with unused reference map entries and prints every word.

The change follows the conventions of the code around it, in its code and in its tests: Omits Locale.ROOT in production
and test .lowercase() calls unlike WordAlignment.kt, adds trailing periods to comments, and puts test constants in
lowercase instance properties rather than a private companion object. It also drops underscores in 1000L in
WordAlignmentTest.kt and leaves println in RealAlignerTimesTest.kt.


## Variant fable-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r1
* Last commit: 04fed6c2a3dfcd6b9558f66b1442c7674d61c13a
* Letter: G
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3471 | 7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 18490210 | 6.8 |
| cost | 12.135082 | 4.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8 faithfully with
exact spec references and handles combining marks cleanly. It adds minor unrequested extras: a third real-engine symbol
sentence in RealAlignerTimesTest (noted in the README) and explicit non-ASCII Unicode number handling in isASymbolAlone.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt uses clear Kotlin logic in
startsAName for capitals and combining marks instead of lookbehind regexes, and NumberWords.kt is clean and
straightforward. RealEngineAndAligner simplifies test call sites nicely, with only a minor per-sentence println in
RealAlignerTimesTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Matches surrounding
no-trailing-period comments, consistent Locale.ROOT usage, declarative test names, private companion objects, and README
voice. Minor departures are println in RealAlignerTimesTest.kt and baking Unit0053 into the helper name
PartsBeforeUnit0053.

