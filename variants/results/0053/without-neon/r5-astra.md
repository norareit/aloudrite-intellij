# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6-r5, astra-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.1 | opus-5-6-r5, astra-r5 |
| 3 | 9 | sol-r5 |
| 4 | 8.5 | opus-5-5-r5 |
| 5 | 8.2 | sonnet-5-6-r5 |
| 6 | 8 | sonnet-5-5-r5 |
| 7 | 7.9 | fable-r5 |

## Without each criterion

* Without `time`: opus-5-6-r5, astra-r5
* Without `review-rounds`: astra-r5 (differs from the recommended)
* Without `open-findings`: opus-5-6-r5, astra-r5
* Without `checks`: opus-5-6-r5, astra-r5
* Without `tokens`: sol-r5, astra-r5 (differs from the recommended)
* Without `cost`: astra-r5 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: astra-r5 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r5 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r5 (differs
  from the recommended)

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r5.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r5.json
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
| 1 | yes | opus-5-5-r5, sonnet-5-5-r5 | - |
| 2 | yes | opus-5-5-r5 | sonnet-5-5-r5, astra-r5 |
| 3 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, fable-r5 |
| 4 | yes | fable-r5, sol-r5 | sonnet-5-5-r5, fable-r5 |
| 5 | yes | sonnet-5-6-r5, opus-5-6-r5 | sonnet-5-5-r5, opus-5-6-r5, fable-r5 |
| 6 | no | fable-r5, sol-r5, sonnet-5-6-r5 | sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5 |
| 7 | no | opus-5-5-r5, astra-r5 | fable-r5 |
| 8 | no | fable-r5, sol-r5 | sonnet-5-5-r5, opus-5-5-r5, fable-r5 |
| 9 | yes | sonnet-5-5-r5 | - |
| 10 | yes | sonnet-5-5-r5 | - |
| 11 | yes | opus-5-6-r5 | sonnet-5-5-r5, fable-r5 |
| 12 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | - |
| 13 | no | sonnet-5-5-r5 | - |
| 14 | yes | fable-r5, sol-r5, astra-r5, sonnet-5-6-r5, opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 15 | no | fable-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 16 | no | sonnet-5-6-r5 | sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, fable-r5 |
| 17 | yes | sonnet-5-5-r5, fable-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5 |
| 18 | yes | sonnet-5-6-r5 | - |
| 19 | yes | sonnet-5-6-r5 | sonnet-5-6-r5, opus-5-5-r5 |
| 20 | yes | sonnet-5-6-r5 | - |
| 21 | yes | sol-r5, astra-r5 | - |
| 22 | no | astra-r5 | opus-5-6-r5 |
| 23 | no | astra-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 24 | no | sonnet-5-5-r5 | sonnet-5-5-r5, astra-r5 |
| 25 | no | sonnet-5-5-r5 | - |
| 26 | no | sonnet-5-6-r5 | - |
| 27 | no | sol-r5 | - |

### Case 1

Problem: The verification plan requires or claims exact equality of aggregate highlight-following shares across
independent syntheses, which does not establish unchanged aligner input under R4.

* Reported on opus-5-5-r5: `P1` in review-2026-12-25T041145Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The diff shows input comparisons, not what the plan requires of independent measurements.
* sonnet-5-5-r5: not-judged. Neither the checked measurement task nor the recorded shares are in the diff.
* sonnet-5-6-r5: not-judged. The trial word assertions do not show what was required or checked off in the plan.
* opus-5-5-r5: not-judged. The trial input test is visible, but the plan and its open verification items are not.
* opus-5-6-r5: not-judged. Neither the final verification checklist nor the measurement record is supplied.
* astra-r5: not-judged. The measurement task and evidence recorded for it are outside the diff.
* fable-r5: not-judged. The spec defines R4 in terms of words; the plan's measurement criterion is not supplied.

### Case 2

Problem: Tokenizer tests do not exercise new rules that preserve combining marks or keep non-ASCII digits literal in
letter runs.

* Reported on opus-5-5-r5: `C1` in review-2026-12-25T041145Z-openai-gpt-6.2-sol.md
* sol-r5: absent. Tests cover combining marks in prose and names, and explicitly check the unknown-word rule for ٣
  rather than literal preservation.
* sonnet-5-5-r5: present. The letter regex accepts marks but no test supplies a decomposed accent. U+0663 tests only the
  unknown-word fallback.
* sonnet-5-6-r5: absent. Tests cover leading, internal and isolated marks. The matcher does not retain non-ASCII digits
  in letter runs.
* opus-5-5-r5: absent. AlignerWordsTest checks Cafe with U+0301 and Arabic-Indic digits both alone and after port.
* opus-5-6-r5: absent. The decomposed résumé case exercises marks in LETTERS. No rule keeps non-ASCII digits literal in
  those runs.
* astra-r5: present. The plain-word path preserves port followed by Arabic-Indic digits because needsRuns tests only
  ASCII digits, punctuation and symbols. The tests cover the accent but not those digits.
* fable-r5: absent. Tests cover the mark in naïve and at the end of café. There is no literal non-ASCII digit rule.

### Case 3

Problem: The tokenizer changes ordinary non-punctuation, non-symbol number characters such as ½, ² or Ⅻ instead of
retaining the old aligner text, including in words such as x².

* Reported on opus-5-5-r5: `S1` in review-2026-12-25T042233Z-anthropic-claude-opus-5-5.md
* sol-r5: present. The test for ½ explicitly expects the unknown word rather than its old text, and RUNS omits the
  superscript from x².
* sonnet-5-5-r5: present. The matcher takes letters, marks and ASCII numbers. It loses ² from x² and replaces ½ with the
  unknown word.
* sonnet-5-6-r5: present. RUN does not include these number categories. The test maps ½ to the unknown word, and x²
  loses its suffix.
* opus-5-5-r5: absent. isLetterLike excludes only punctuation, symbols and ASCII digits. Tests pin ½, x² and the
  lowercased Roman numeral.
* opus-5-6-r5: present. NUMBER_OR_LETTERS omits ² from x² and the empty-result fallback replaces ½, as the symbol test
  confirms.
* astra-r5: absent. Neither ½ nor x² triggers needsRuns. The plain-name path preserves the characters and lowercases as
  before.
* fable-r5: present. Neither the letter nor the ASCII number alternative matches ½ or ², so ½ has no parts and x²
  becomes x.

### Case 4

Problem: A combining mark or format character within an ordinary prose word is dropped or splits the word, changing the
aligner input under R4.

* Reported on fable-r5: `S1` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* sol-r5: absent. LETTER_TEXT includes MARKS_AND_FORMAT throughout, with regressions for both a diaeresis and a soft
  hyphen.
* sonnet-5-5-r5: present. The letter class includes marks but not format characters, so an internal soft hyphen splits
  co­operate.
* sonnet-5-6-r5: absent. LETTER retains marks and invisible characters after a letter, including the tested U+0301 and
  U+00AD.
* opus-5-5-r5: absent. isLetterLike retains both marks and format characters; tests cover an accent and a soft hyphen.
* opus-5-6-r5: absent. LETTERS allows marks and format characters after the first letter. Both are tested within words.
* astra-r5: absent. Plain words bypass runs; plainWordsKeepCombiningMarksAndSoftHyphens checks both characters.
* fable-r5: present. LETTER keeps decomposed accents but not U+00AD. The matcher still cuts an ordinary word at a soft
  hyphen.

### Case 5

Problem: A leading format or nonspacing mark is lost from an otherwise ordinary word before alignment, contrary to R4.

* Reported on sonnet-5-6-r5: `S1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S1` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* sol-r5: absent. LETTER_TEXT permits both categories from the first position, and namesIn retains original substrings.
* sonnet-5-5-r5: present. A mark can start a run but a format character cannot. U+200E before Hello is skipped.
* sonnet-5-6-r5: absent. The anchored LETTER prefix accepts marks and invisible characters. Tests cover U+200E, U+034F
  and U+0301 before Hello.
* opus-5-5-r5: absent. isLetterLike accepts U+200E and U+034F even at index zero.
* opus-5-6-r5: present. LETTERS must start with a letter. The matcher skips U+200B before editor even though it accepts
  format characters later.
* astra-r5: absent. Leading marks and format characters do not trigger needsRuns, so the complete plain word reaches
  lowercasing.
* fable-r5: present. LETTER requires a base letter first, losing both leading direction marks and leading combining
  marks.

### Case 6

Problem: A preserved combining mark or invisible character can hide the capital boundary in a joined name because the
case check does not look past all such characters.

* Reported on fable-r5: `S4` in review-2026-12-25T043042Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `C4` in review-2026-12-25T041701Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: absent. NAME_CHARACTERS supplies offsets of the relevant letters, skipping marks and format characters without
  removing them from the substrings.
* sonnet-5-5-r5: present. The run keeps the mark, but startsAWordOfAJoinedName tests run[position - 1] rather than the
  preceding base letter.
* sonnet-5-6-r5: present. CARRIED handles ordinary decomposed accents but is limited to eight marks or invisible
  characters. Nine soft hyphens still hide the split.
* opus-5-5-r5: present. isCutBefore reads the adjacent character, so a combining acute before Menu is not seen as a
  lowercase predecessor.
* opus-5-6-r5: present. START_OF_A_JOINED_WORD requires an immediately preceding lowercase or uppercase letter, although
  LETTERS retains intervening marks.
* astra-r5: present. capitalBoundary requires immediately adjacent letter cases; a decomposed accent between e and
  Config defeats the lookbehind.
* fable-r5: absent. LETTER_WITH_ITS_MARKS groups each base with its marks, and startsAName uses the base for case. Tests
  cover both types of boundary.

### Case 7

Problem: A symbol sequence with punctuation between its symbols, such as <-> or =/=, yields no aligner part and
therefore no highlight start.

* Reported on opus-5-5-r5: `C2` in review-2026-12-25T042233Z-anthropic-claude-opus-5-5.md
* Reported on astra-r5: `C2` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. Even when DECORATED_SYMBOLS does not match, an empty RUNS result gets the unknown word.
* sonnet-5-5-r5: absent. partsOfAPart returns the unknown word whenever a nonempty trimmed part yields no runs.
* sonnet-5-6-r5: absent. alignerWordsOf replaces an empty result for a nonempty trimmed part with the unknown word.
* opus-5-5-r5: absent. wordsOfAPart falls back to the unknown word on an empty run list; both examples are tested.
* opus-5-6-r5: absent. wordsSaidFor uses an empty-list fallback, and the standalone-symbol test includes =/=.
* astra-r5: absent. wordsOfPart checks for any symbol when no run remains. The test includes <->, =/= and ^_^.
* fable-r5: present. Internal punctuation fails the symbols-and-marks check, and RUN_OF_LETTERS_OR_NUMBER finds nothing
  in <->. There is no fallback.

### Case 8

Problem: A standalone symbol with a variation selector does not get the unknown-word placeholder, or another standalone
token with no recognized run, such as a fraction or superscript, gets no part at all.

* Reported on fable-r5: `S5` in review-2026-12-25T043642Z-anthropic-claude-opus-5-5.md
* Reported on sol-r5: `C2` in review-2026-12-25T030829Z-claude-opus-5-5.md
* sol-r5: absent. DECORATED_SYMBOLS handles marks on symbols; the empty-result fallback handles standalone numbers.
  Tests cover all five reported standalone examples.
* sonnet-5-5-r5: present. The marks class matches U+FE0F on its own after the symbol, bypassing the empty-runs fallback.
  Standalone numbers without a match do get a placeholder.
* sonnet-5-6-r5: absent. A selector following a symbol cannot match the anchored marks-only branch. The empty-result
  fallback covers decorated symbols and standalone fractions.
* opus-5-5-r5: present. The heart is a cut but U+FE0F is letter-like, so the selector alone survives instead of the
  unknown word. Standalone fractions do retain a part.
* opus-5-6-r5: absent. A selector cannot begin LETTERS, so the empty-result fallback handles both the decorated heart
  and standalone ½, which are tested.
* astra-r5: absent. An unmatched token containing a symbol gets the placeholder. Standalone ½, ² and ٣ bypass needsRuns
  and keep a literal part.
* fable-r5: present. The symbols-and-marks check now handles the decorated heart, but ½, ² and ٣ still match neither
  that check nor any run and yield no parts.

### Case 9

Problem: A grouped decimal such as 1,234.56 is split after the grouped integer without passing the spoken point to the
aligner.

* Reported on sonnet-5-5-r5: `S2` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. RUNS accepts dotted components after INTEGER, including grouped integers, and wordsOfNumber inserts
  point.
* sonnet-5-5-r5: absent. The common decimal suffix follows both integer alternatives. The 1,234.56 test expects point.
* sonnet-5-6-r5: absent. NUMBER puts the dot suffix after the grouped-or-plain choice, and wordsOfANumberRun joins the
  components with point.
* opus-5-5-r5: absent. endOfNumber consumes dot-separated digits after comma groups, then wordsOfANumber inserts point.
* opus-5-6-r5: absent. NUMBER matches 1,234.56 as a unit and wordsOfANumber splits it at the point after removing
  commas.
* astra-r5: absent. The grouped INTEGER can be followed by a dotted INTEGER; wordsWithPoints removes commas and emits
  point.
* fable-r5: absent. The grouped integer can take the same dotted suffix as an ungrouped one, and the reducer inserts
  WORD_FOR_THE_POINT.

### Case 10

Problem: The rule for the dotted numeric suffix is duplicated in the grouped and ungrouped integer alternatives.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-25T031554Z-openai-gpt-6.2-sol.md
* sol-r5: absent. RUNS defines the dotted continuation once using INTEGER.
* sonnet-5-5-r5: absent. RUN_OF_LETTERS_OR_DIGITS has one dotted suffix outside the two integer alternatives.
* sonnet-5-6-r5: absent. NUMBER places the suffix once after the closing parenthesis of the alternatives.
* opus-5-5-r5: absent. A single loop in endOfNumber handles points after optional grouping.
* opus-5-6-r5: absent. NUMBER factors out one common dotted continuation.
* astra-r5: absent. runs uses one repeated dot-and-INTEGER expression after the integer.
* fable-r5: absent. RUN_OF_LETTERS_OR_NUMBER appends one shared suffix to the integer choice.

### Case 11

Problem: The maximum spellable digit count is fixed independently of the number of three-digit groups supported by the
indexed group-name table.

* Reported on opus-5-6-r5: `C1` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The length check uses SCALES.size times DIGITS_PER_GROUP.
* sonnet-5-5-r5: present. MAXIMUM_DIGITS_OF_A_NUMBER is 18 independently of the six SCALES entries indexed by group
  position.
* sonnet-5-6-r5: not-applicable. wordsOfNumber recurses on a quotient and remainder using scale values. There is no
  group count limiting an indexed or zipped table.
* opus-5-5-r5: not-applicable. The Long-based recursion chooses scale values by magnitude, not by indexing or zipping a
  fixed number of groups.
* opus-5-6-r5: absent. LONGEST_NUMBER_SAID_AS_ONE is derived from GROUPS.size and the same DIGITS_IN_A_GROUP used for
  chunking.
* astra-r5: absent. The cutoff is computed as three times scales.size rather than a separate 18.
* fable-r5: present. MAXIMUM_DIGITS_OF_A_COUNTED_NUMBER hardcodes 18 while countedWordsOf independently indexes the six
  NAMES_OF_THE_THOUSANDS.

### Case 12

Problem: The timing regression can silently skip a spoken word with no plugin start in the required comparison range, or
pass without reaching that range.

* Reported on sonnet-5-5-r5: `S1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S3` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The marker is checked in the source and compareStarts reports either null time for every word at or
  beyond that offset.
* sonnet-5-5-r5: absent. wrongStartsOf checks that comparison began. Either side having parts triggers mismatchOfAWord,
  which rejects either null start.
* sonnet-5-6-r5: absent. TimedWord keeps nullable plugin starts, isOff rejects them, and failuresOfAMaking reports an
  empty suffix and rejected pieces.
* opus-5-5-r5: absent. The test checks the first word exists and fails a null plugin start for each independently timed
  reference word. A rejected reference is reported separately.
* opus-5-6-r5: absent. startsOf retains nulls, firstComparedIn checks the marker, and isNear requires both times to be
  non-null.
* astra-r5: absent. checkSentence verifies the marker and retains each null actual as a failure. The reference starts
  are required when comparing.
* fable-r5: absent. The suffix must be nonempty and isNear rejects a null plugin start against a spoken reference start.
  Only matching nulls compare equal.

### Case 13

Problem: Failure of the first standalone-symbol sentence aborts the baseline test before the second sentence can be
checked and reported.

* Reported on sonnet-5-5-r5: `P1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. ErrorCollector records missing starts without aborting the symbol loop.
* sonnet-5-5-r5: absent. The symbol test collects problemsOfASymbolSentence for both inputs before asserting at each
  speed.
* sonnet-5-6-r5: absent. unalignedPiecesOf returns messages for both symbol sentences and the test asserts only after
  collection.
* opus-5-5-r5: absent. Both sentences at both speeds contribute to failures before the assertion.
* opus-5-6-r5: absent. A rejected symbol alignment returns a no-alignment message to flatMap, so the next sentence is
  still evaluated.
* astra-r5: absent. checkSentence returns failure lines for missing actual starts; the assertion follows the entire
  sentence loop.
* fable-r5: absent. The speed and sentence pairs are flattened into failures before the assertion.

### Case 14

Problem: The 1.0× timing test can miss the pre-fix regression in sentence 5 when the reference places 'before' near the
old start rather than near 2.94 seconds.

* Reported on fable-r5: `S2` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `C3` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on astra-r5: `S1` in review-2026-12-25T044721Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S2` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* sol-r5: present. One render is used. Sharing intervals for equal inputs avoids a second alignment after the fix but
  does not select a discriminating pre-fix reference.
* sonnet-5-5-r5: present. wrongStartsOf compares one making per speed. An early reference within 0.25 seconds of the old
  result passes.
* sonnet-5-6-r5: present. Twenty makings greatly reduce the risk, but nothing requires even one reference near 2.94
  seconds. All early references can still pass against the old input.
* opus-5-5-r5: present. Each sentence is synthesized once per speed and compared only to that render's reference, with
  no check for the distinguishing onset.
* opus-5-6-r5: absent. referencedAudioOf requires a normal-speed reference near 2.94 seconds for sentence 5 and fails
  explicitly if none of 40 attempts qualifies.
* astra-r5: present. The assignment is checked once per speed without a reference-onset guard or retry.
* fable-r5: present. The test uses one fresh render, and the README explicitly notes that the assignment case can pass
  or fail on successive runs.

### Case 15

Problem: Production and reference transcripts both omit spoken separators, so agreement with the reference cannot detect
a highlight starting during the final slash of a path or the equals sign of an assignment.

* Reported on fable-r5: `S3` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: present. The run extraction and reference readings both omit slash and equals. Reusing identical flat inputs
  cannot reveal the omission.
* sonnet-5-5-r5: present. The run matcher drops these separators, and PATH_WORDS and the sentence 5 mapping contain no
  corresponding spoken tokens.
* sonnet-5-6-r5: present. PATH_REFERENCE and the assignment mapping omit the same separators as RUN. The test and README
  explicitly distinguish this from voice timing.
* opus-5-5-r5: present. Trimming and runsOf omit the slash and equals sign; RESEARCH_WORDS and the assignment reference
  omit them too.
* opus-5-6-r5: present. Neither PATH_SAID nor the assignment mapping includes the separators removed by tokenization.
  Selecting a reference onset does not measure the acoustic onset.
* astra-r5: present. The manual mappings and wordsOfPart both leave out the separators and the test checks only the
  resulting alignments.
* fable-r5: present. Both transcripts omit these separators. The README acknowledges that the comparison cannot
  establish the spoken onset.

### Case 16

Problem: The README, timing test description or test name presents agreement with a hand-written reference as a check of
what the voice actually says.

* Reported on sonnet-5-6-r5: `C2` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C2` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The README and wordsAfterCodePathsAndNumbersStartNearTheirReference both identify a reference
  comparison, not a measured utterance.
* sonnet-5-5-r5: present. The README test paragraph and RealAlignerTimesTest comment both call the reference the words
  the voice says for the code.
* sonnet-5-6-r5: absent. The test name now says ReferenceAlignment, and both the class comment and README explain
  omitted spoken words.
* opus-5-5-r5: present. The README and test name identify the reference, but the class comment still describes the
  listed reference as the words the voice says.
* opus-5-6-r5: present. The test name ends in StartWhereTheVoiceSaysThem and the class comment makes the same claim
  despite the hand-written mappings.
* astra-r5: absent. The README says manually written words and the test name says follow the reference.
* fable-r5: present. The README qualifies the comparison, but the test class comment still equates the reference with
  what the voice says and infers the highlight does not run ahead.

### Case 17

Problem: The new timing or standalone-symbol checks nest iteration, callbacks and per-word validation more than two
levels deep in one function.

* Reported on sonnet-5-5-r5: `C1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-25T031554Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `C1` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* sol-r5: present. checkSymbolSentence still nests missing.map inside the missing.isNotEmpty branch inside the
  piecesOf(sentence).forEach callback.
* sonnet-5-5-r5: absent. The engine callback iterates sentences only. Separate functions collect piece failures and
  evaluate individual starts.
* sonnet-5-6-r5: present. unalignedPiecesOf puts starts.any inside takeIf inside the piece mapNotNull, three nested
  validation callbacks.
* opus-5-5-r5: present. Both timing tests put the speed and sentence loops inside two nested use callbacks.
* opus-5-6-r5: present. The engine callback contains a speed flatMap and a sentence flatMap, with further filter and map
  callbacks in the symbol test.
* astra-r5: present. In timesOf, the per-word mapIndexed encloses expected.let, which encloses the checkNotNull
  failure-message lambda.
* fable-r5: absent. The outer tests delegate sentence checks, and piece alignment, missing-start detection and per-word
  comparison are separate.

### Case 18

Problem: Repeating the variable timing fixture adds a third nested level inside the engine callback and sentence
iteration.

* Reported on sonnet-5-6-r5: `C3` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: not-applicable. compareSentence does not resynthesize the fixture in a repetition loop.
* sonnet-5-5-r5: not-applicable. Each timing fixture is made once per speed, with no repetition block.
* sonnet-5-6-r5: absent. failuresOfEachMaking iterates the makings in a function separate from the engine callback and
  sentence loop.
* opus-5-5-r5: not-applicable. There is no repetition of a sentence at a given speed.
* opus-5-6-r5: absent. The bounded retry sequence is in referencedAudioOf, outside the test's speed and sentence
  callbacks.
* astra-r5: not-applicable. The combined test has no per-sentence repetition mechanism.
* fable-r5: not-applicable. The timing tests do not repeat the variable fixture.

### Case 19

Problem: The timing test nests speed iteration inside both engine and aligner resource callbacks, creating a third
level.

* Reported on sonnet-5-6-r5: `C5` in review-2026-12-25T035633Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. compareAtBothSpeeds and checkSymbolsAtBothSpeeds iterate speeds separately from resource acquisition.
* sonnet-5-5-r5: absent. Speeds are separate test entry points; the resource helper only invokes the supplied block.
* sonnet-5-6-r5: present. The loop moved to atEachSpeed, but failuresAtEachSpeed still defines the speed callback
  atEachSpeed { failuresOf(...) } inside both use lambdas.
* opus-5-5-r5: present. Both new tests run for (speed in SPEEDS) directly inside the two use blocks.
* opus-5-6-r5: absent. The resource helper only passes a RealEngineAndAligner to its caller; SPEEDS is traversed outside
  that helper.
* astra-r5: absent. The helper calls check directly twice, without a speed loop or third callback body inside the two
  use blocks.
* fable-r5: absent. The resource helper invokes the block once. Speed cases are prepared outside the nested use calls.

### Case 20

Problem: A helper computing timed words also mutates a caller-supplied failures collection instead of returning rejected
alignments or comparison failures as results.

* Reported on sonnet-5-6-r5: `C4` in review-2026-12-25T035633Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. startsAgainstReference returns ComparedStarts. Separate assertions use the test's ErrorCollector, not
  a mutable argument to the computation.
* sonnet-5-5-r5: absent. Piece checks return lists and mismatchOfAWord returns a nullable message rather than appending
  to an argument.
* sonnet-5-6-r5: absent. timedPieceOf returns a TimedPiece containing words and rejections. Its callers combine returned
  values.
* opus-5-5-r5: absent. failuresOfTheTimes accumulates locally and returns its list; no failures argument is passed down.
* opus-5-6-r5: absent. startsOf returns a nullable list, and failuresOf returns messages without a mutable list
  argument.
* astra-r5: absent. timesOf returns Times values and checkSentence returns failure strings; neither takes an
  accumulator.
* fable-r5: absent. comparedWordsOf returns words or null and farFromTheReference returns a list of failures.

### Case 21

Problem: The comment on partsOf loses the reason punctuation-only words have no parts: the estimate gives them zero
weight and alignment must not highlight them either.

* Reported on sol-r5: `C1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on astra-r5: `C1` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. The comment says giving punctuation-only words no part keeps them unhighlighted just as in the
  estimate.
* sonnet-5-5-r5: absent. The moved comment retains the estimate's weight 0 and the alignment consequence.
* sonnet-5-6-r5: absent. The partsOf rationale retains the explicit connection between no parts, weight 0 and never
  showing the word.
* opus-5-5-r5: absent. The partsOf comment explicitly links no parts to weight 0 and never showing the word.
* opus-5-6-r5: absent. The last lines before partsOf preserve the estimate and highlight rationale.
* astra-r5: absent. The comment again names both the zero estimate weight and the lack of an aligned highlight.
* fable-r5: absent. The second paragraph above partsOf explains zero weight and why alignment never shows punctuation
  alone.

### Case 22

Problem: The README describes the cuts as applying to code and paths without making clear that ordinary prose words are
cut too.

* Reported on astra-r5: `C3` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. The description explicitly says each word in the text.
* sonnet-5-5-r5: absent. The README describes the treatment of a word before giving specific technical examples.
* sonnet-5-6-r5: absent. The cutting rule is stated for a word without a code or path restriction.
* opus-5-5-r5: absent. The rule is stated for a word generally, followed by a path example.
* opus-5-6-r5: present. The cutting sentence names only code, a path or a name, although the matcher also splits
  ordinary hyphenated prose.
* astra-r5: absent. The README explicitly includes prose alongside code and paths.
* fable-r5: absent. The rule applies to a word as far as its characters tell, with a path offered as an example.

### Case 23

Problem: The capital heuristic splits an ordinary surname such as McDonald into mc and donald even when the lexicon
knows the whole surname.

* Reported on astra-r5: `C4` in review-2026-12-25T045851Z-openai-gpt-6.2-sol.md
* sol-r5: present. startsJoinedName returns true for D after c without checking the whole surname.
* sonnet-5-5-r5: present. startsAWordOfAJoinedName accepts the c-to-D boundary in any letter run.
* sonnet-5-6-r5: present. CUT_OF_A_JOINED_NAME matches lowercase c followed by uppercase D in an ordinary word.
* opus-5-5-r5: present. isCutBefore splits at the uppercase D after lowercase c regardless of context.
* opus-5-6-r5: present. START_OF_A_JOINED_WORD splits every lowercase-to-uppercase transition, including McDonald.
* astra-r5: present. The README now documents the exact split, and wordsOfName still applies capitalBoundary to prose.
* fable-r5: present. startsAName cuts before an uppercase letter preceded by a lowercase base, including in McDonald.

### Case 24

Problem: The README insertion obscures the subject of the alignment-thread sentence or leaves ragged source breaks in
the changed paragraphs, including isolated words.

* Reported on sonnet-5-5-r5: `C3` in review-2026-12-25T032301Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C3` in review-2026-12-25T032557Z-claude-opus-5-5.md
* sol-r5: absent. The new sentence names the plugin and the test paragraph has no isolated insertion. The existing
  reading line predates the change.
* sonnet-5-5-r5: present. The antecedent is restored, but the source still isolates after and breaks the thread sentence
  across several short lines.
* sonnet-5-6-r5: absent. The thread sentence explicitly names the plugin and adds no isolated line in the test
  description; reading is unchanged context.
* opus-5-5-r5: absent. The plugin is named as the subject of aligns, and the changed text joins reading to the preceding
  line.
* opus-5-6-r5: absent. The plugin is the explicit subject, reading rejoins the preceding line, and the test paragraph
  has no isolated connective.
* astra-r5: present. The subject is explicit, but the new source breaks after the short fragments 'words, reading a
  number' and 'of its own, so that a' before the existing reading line.
* fable-r5: absent. The new wording explicitly names the plugin. The isolated reading is unchanged context, not a new
  break like after.

### Case 25

Problem: The plan's standalone-symbol step describes a narrower unknown-word rule than the implementation uses for parts
without a letter or ASCII digit.

* Reported on sonnet-5-5-r5: `P3` in review-2026-12-25T032301Z-claude-opus-5-5.md
* sol-r5: not-judged. The implementation has a fallback, but no plan step is supplied for comparison.
* sonnet-5-5-r5: not-judged. The fallback and U+0663 assertion are visible; the final wording of step 3 is not.
* sonnet-5-6-r5: not-judged. The diff shows the matcher and fallback, not the plan's unknown-word rule.
* opus-5-5-r5: not-judged. The scanner is visible but the corresponding plan step is excluded.
* opus-5-6-r5: not-judged. The plan is missing, so its coverage of the empty-result fallback cannot be checked.
* astra-r5: not-judged. The plan's description of wordsOfPart is outside the material.
* fable-r5: not-judged. The supplied diff does not show the plan's description of the symbol test.

### Case 26

Problem: The plan gives conflicting accounts of alignment reuse and of whether a marks-only or format-only part survives
the unknown-word step.

* Reported on sonnet-5-6-r5: `P2` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The test shows interval reuse, but the plan's account of it is unavailable.
* sonnet-5-5-r5: not-judged. The implementation cannot establish whether the omitted plan contradicts itself.
* sonnet-5-6-r5: not-judged. The reuse branch and marks-only rule are visible, but the competing plan passages are not.
* opus-5-5-r5: not-judged. The plan's approach and task descriptions are not in the supplied diff.
* opus-5-6-r5: not-judged. The diff does not include the plan's description of either decision.
* astra-r5: not-judged. The material omits the plan's ordered rules and verification tasks.
* fable-r5: not-judged. No plan sections are available to compare with each other.

### Case 27

Problem: The change includes two unrelated variant orchestration definition files alongside the speech fix.

* Reported on sol-r5: `P1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* sol-r5: absent. The supplied diff contains no variants directory entries or JSON additions.
* sonnet-5-5-r5: absent. Neither orchestration JSON file appears in the diff.
* sonnet-5-6-r5: absent. Neither of the reported variant definitions is in the supplied change.
* opus-5-5-r5: absent. The supplied diff changes only the README and core Kotlin files, with no variant definitions.
* opus-5-6-r5: absent. The diff lists no files under variants and no JSON changes.
* astra-r5: absent. Only README and core Kotlin changes are shown.
* fable-r5: absent. All changed paths are the README or core sources and tests, not orchestration files.

## Variant sol-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r5
* Last commit: a95a09094862b4b3816dedd5baf0999ad08a8f9c
* Letter: D
* Total: 9
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3091 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 21430890 | 5.5 |
| cost | 6.383201 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change preserves speech and
highlight grouping, checks that the manual readings actually occur and covers the ten references and both symbol cases
at both speeds. The README explains all the splitting rules but leaves their application to code and paths implicit in
the highlight description.

The code is easy to read and to change, and its tests are to the point: Named regex components separate the token rules,
and the focused fake-aligner test demonstrates why identical input can share intervals while retaining separate word
groupings. The comparison boundary is less direct: it mixes an index in raw Markdown with word.place.start without
asserting that the intended first word was compared.

The change follows the conventions of the code around it, in its code and in its tests: The production helpers use the
existing partsOf contract and Locale.ROOT, and the shared fixture keeps the original assumptions and resource handling.
The ErrorCollector rule and callback-style test entry points are a modest departure from the direct assertions and
block-bodied tests shown in RealAlignerTest.


## Variant sonnet-5-5-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r5
* Last commit: d6ac802eb97bf4fd536ad8b589eed5042c6abdab
* Letter: B
* Total: 8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2751 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 15882385 | 7.4 |
| cost | 5.202706 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The documented expansions and both-speed
tests cover the specified timings and standalone symbols without changing speech or highlight ranges.
RUN_OF_LETTERS_OR_DIGITS splits an ordinary word containing a soft hyphen into two runs, although that format character
is not a cut under requirement 4.

The code is easy to read and to change, and its tests are to the point: The explicit reference maps and per-word failure
messages make timing failures easy to diagnose. The single dense token regex and the mutable compared flag passed on
indirectly through an eight-argument piece helper make the parsing and comparison boundaries harder to follow.

The change follows the conventions of the code around it, in its code and in its tests: The change keeps the existing
Kotlin helper style, model skips, resource lifetimes and descriptive JUnit tests. AlignerWordsTest switches between
partsOf(heardWord(...)) and partsOfText for the same operation, and the aligner model check remains duplicated across
test files.


## Variant sonnet-5-6-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r5
* Last commit: 210a701e6a7aeb02f69f94217697f4b2aaff31f5
* Letter: F
* Total: 8.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 5203 | 4.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 8 | 2.2 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 21019409 | 5.6 |
| cost | 6.726417 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests cover all reference words and
symbols at both speeds, repeat the variable assignment case and reuse a result only when the grouped inputs agree. The
README describes the general cuts and number rules but does not explicitly explain code or paths in the section on
finding the word heard.

The code is easy to read and to change, and its tests are to the point: The scale-based number conversion is compact and
the timing fixtures explain why repeated synthesis matters. The interacting LETTER, RUN and bounded CARRIED patterns are
hard to audit, and the twenty syntheses of sentence 5 at each speed generate repeated output without identifying the
individual attempt.

The change follows the conventions of the code around it, in its code and in its tests: The diff keeps the established
descriptive names, explicit root-locale conversion, JUnit assumptions and scoped native resources. The new timing tests
compare a joined failure string with an empty string rather than asserting directly on the results as the surrounding
tests do.


## Variant opus-5-5-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r5
* Last commit: f8962b184774ee9e506829163872c991372d9a9e
* Letter: A
* Total: 8.5
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2682 | 9.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 18371839 | 6.4 |
| cost | 8.05834 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change expands only aligner input,
documents the mapping and tests all ten references and both symbol sentences at both speeds. A standalone heart with
U+FE0F is an exception: isLetterLike treats the variation selector as a word, so the symbol does not get the unknown
word.

The code is easy to read and to change, and its tests are to the point: The scanner names the grouping and
capitalization rules clearly, and the path test checks exact sample offsets. Building intermediate Run objects with side
effects inside also and repeating the entire nested engine setup in both timing tests make changes more involved than
necessary.

The change follows the conventions of the code around it, in its code and in its tests: The top-level partsOf function,
Locale.ROOT casing, descriptive JUnit names and model assumptions match the surrounding code. The new timing tests
repeat four levels of resource and loop nesting rather than splitting the orchestration as the standards require.


## Variant opus-5-6-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r5
* Last commit: 2d34aa641617bd87f0f953ae786d3dea9873f648
* Letter: G
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2911 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 11794921 | 10 |
| cost | 6.388377 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff documents the mapping, checks
the actual Markdown path text and start, and exercises all required sentences at both speeds. For sentence 5 at normal
speed it only compares audio whose reference is near the historical 2.94 seconds, narrowing the same-audio check beyond
what the spec requires.

The code is easy to read and to change, and its tests are to the point: The shared real-engine fixture keeps the timing
helpers small, and the grouped-number logic derives its limit from the available scales. Selecting a reference recording
adds retry machinery, and joining model-free results with spaces hides the difference between multiple tokens and a
single token containing spaces.

The change follows the conventions of the code around it, in its code and in its tests: The new code keeps the existing
top-level functions, Locale.ROOT casing, descriptive tests and model-gated use blocks. The symbol test nests several
collection transformations inside the engine callback rather than keeping orchestration to two levels.


## Variant astra-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r5
* Last commit: 4b7414ad4785a3d7aa2b60a6a410675698ec124e
* Letter: E
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2451 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 14989776 | 7.9 |
| cost | 8.02894 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The README, model-free tests, Markdown
path test and same-audio checks cover the requested cases at both speeds without changing synthesis or highlighting. The
capitalBoundary lookbehind misses a joined name such as caféConfig when a combining accent separates the lowercase
letter from the capital.

The code is easy to read and to change, and its tests are to the point: Small helpers separate tokenization from number
spelling, and the shared fixture runs both speeds with little setup in each test. The single timing test uses a missing
map entry to select symbol-only checks, so the distinction between the two kinds of assertion is less explicit than the
fixtures themselves.

The change follows the conventions of the code around it, in its code and in its tests: The change preserves the
descriptive JUnit methods, HeardWord fixtures, model assumptions and use blocks. The new path assertion uses ungrouped
sample literals such as 15000L rather than the grouped sample counts used in the surrounding tests.


## Variant fable-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r5
* Last commit: d6c657b8546fa591a6cc6049698211fdc4956c4a
* Letter: C
* Total: 7.9
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3112 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 15836458 | 7.4 |
| cost | 11.099808 | 4.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the reference and symbol
cases at both speeds and preserves the first-part mapping, but the README explicitly reports intermittent failure on
sentence 5. The letter-and-mark pattern also cuts ordinary words at a soft hyphen, changing the input protected by
requirement 4.

The code is easy to read and to change, and its tests are to the point: The independent path intervals and tests for
accented name boundaries are useful, and number spelling is isolated. The timing test makes two native calls even for
identical inputs despite the documented variability, and several number cases are tested twice across the two unit
suites.

The change follows the conventions of the code around it, in its code and in its tests: The extracted top-level helpers
retain the original assumptions, use blocks and per-piece audio handling, and the new tests use the same descriptive
names and JUnit assertions. The trial test still nests two loops inside the engine callback.

