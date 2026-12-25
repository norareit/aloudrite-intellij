# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: astra-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.6 | astra-r1 |
| 2 | 9.5 | opus-5-6-r1 |
| 3 | 8.8 | sol-r1 |
| 4 | 8.4 | fable-r1 |
| 5 | 8.1 | sonnet-5-6-r1 |
| 6 | 7.9 | sonnet-5-5-r1 |
| 7 | 7.6 | opus-5-5-r1 |

## Without each criterion

* Without `open-findings`: astra-r1
* Without `checks`: astra-r1
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r1 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: astra-r1
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r1

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
* Re-weighted from the report:
  .variants/0053-the-word-highlight-runs-ahead-after-code/scores-2026-12-24T132337.387Z.json
* The variants were cut from: 205c3229100de0abb726cd09171e0daf6a181d06

## Weights

* time: 0
* review-rounds: 0
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 0
* cost: 0
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | sonnet-5-6-r1, opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 2 | yes | sonnet-5-6-r1, opus-5-5-r1 | sonnet-5-6-r1, opus-5-5-r1 |
| 3 | yes | sol-r1, opus-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 4 | yes | sonnet-5-6-r1, opus-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, fable-r1 |
| 5 | no | sonnet-5-6-r1, sonnet-5-5-r1, fable-r1, opus-5-5-r1 | - |
| 6 | no | sonnet-5-6-r1 | - |
| 7 | no | sonnet-5-6-r1 | - |
| 8 | no | sonnet-5-6-r1 | - |
| 9 | yes | sol-r1, fable-r1, astra-r1 | - |
| 10 | no | sol-r1 | - |
| 11 | no | sol-r1, fable-r1 | sonnet-5-5-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 12 | yes | opus-5-6-r1 | - |
| 13 | no | opus-5-6-r1 | fable-r1 |
| 14 | yes | sonnet-5-5-r1 | - |
| 15 | yes | sonnet-5-5-r1 | opus-5-5-r1 |
| 16 | yes | sonnet-5-5-r1 | opus-5-5-r1, fable-r1 |
| 17 | no | sonnet-5-5-r1 | - |
| 18 | no | sonnet-5-5-r1, fable-r1, astra-r1 | - |
| 19 | no | sonnet-5-5-r1 | - |
| 20 | no | fable-r1 | - |
| 21 | no | fable-r1 | - |
| 22 | no | fable-r1, astra-r1 | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1 |
| 23 | yes | fable-r1 | sonnet-5-5-r1, opus-5-5-r1 |
| 24 | no | fable-r1 | - |
| 25 | no | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 26 | no | fable-r1 | fable-r1 |
| 27 | yes | astra-r1 | sol-r1, sonnet-5-5-r1, fable-r1 |
| 28 | yes | opus-5-5-r1 | - |
| 29 | no | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 30 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 31 | no | opus-5-5-r1 | - |

### Case 1

Problem: Both the aligner input and the reference omit the spoken final slash of the research path, so the highlight can
move to 'covers' while the slash is still being spoken.

* Reported on sonnet-5-6-r1: `S1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* sol-r1: present. The punctuation trim removes the slash and SPOKEN_RESEARCH_PATH has no word after 'outs'.
* sonnet-5-5-r1: present. The tokenizer trims the final slash and both references use PATH.trimEnd('/') with PATH_WORDS
  ending in 'outs'.
* sonnet-5-6-r1: present. partsOf trims the slash and PATH_WORDS ends at 'outs' in both path cases.
* opus-5-5-r1: present. strippedOfPunctuation preserves a numeric percent sign but not a trailing slash. THE_PATH ends
  in 'outs'.
* opus-5-6-r1: present. partsOf strips the trailing punctuation and SPOKEN_PATH omits 'slash'. The README also describes
  the early highlight.
* astra-r1: present. The part is trimmed and the path.trimEnd('/') reference has no 'slash' token.
* fable-r1: present. The tokenizer strips the slash and PATH_OF_THE_RESEARCH ends in 'outs' for both sentences.

### Case 2

Problem: The timing test adds 'equals' to the reference for sentence 5 to match the reported time, departing from the
word list specified for that sentence.

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S2` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: absent. The setting's TimingCase uses the listed 'following one'.
* sonnet-5-5-r1: absent. The Sentence reference ends in 'following one' as listed.
* sonnet-5-6-r1: present. The Measured entry says 'following equals one'; the supplied spec says 'following one'.
* opus-5-5-r1: present. TimedSentence 5 explicitly adds 'equals' and comments on the difference from the listed
  reference.
* opus-5-6-r1: absent. The SentenceWithCode map omits 'equals' as the spec does.
* astra-r1: absent. The setting maps to 'following one'; the separate '=' entry does not apply inside the setting.
* fable-r1: absent. TimedSentence 5 uses the exact listed expansion without 'equals'.

### Case 3

Problem: The sentence 5 regression uses a reference without the spoken 'equals', which can put 'before' close enough to
the old start that the unfixed code passes at 1.0×.

* Reported on sol-r1: `S1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on opus-5-6-r1: `S2` in review-2026-12-24T124322Z-anthropic-claude-opus-5-5.md
* sol-r1: present. compareStarts relies solely on the 0.25 s comparison to 'following one', with no separate check
  against the tabulated start.
* sonnet-5-5-r1: present. The reference for the setting skips '=' and startFailureOf uses only the difference from that
  alignment.
* sonnet-5-6-r1: absent. The reference includes 'equals' between 'following' and 'one', removing the reported omission.
* opus-5-5-r1: absent. The setting's reference includes 'equals' specifically to avoid the early placement of 'before'.
* opus-5-6-r1: present. wrongStartsOf uses the variable alignment of the setting without 'equals' as the sole reference
  for 'before'.
* astra-r1: present. The setting reference omits 'equals'. When the old and reference parts differ, comparisons uses
  separate alignments and only the relative tolerance.
* fable-r1: present. The setting expands to 'following one' and compared accepts any start within 0.25 s of that
  alignment.

### Case 4

Problem: Tokenization drops characters from otherwise unchanged prose, notably a leading zero-width space, and can leave
an isolated fraction with no part.

* Reported on sonnet-5-6-r1: `S3` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S3` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-24T122710Z-openai-gpt-6.2-sol.md
* sol-r1: present. LETTERS must begin with a letter, so findAll skips the leading U+200B. The no-run fallback protects a
  fraction but not that prefix.
* sonnet-5-5-r1: present. The letter branch accepts letters and marks, not a leading format character. A fraction
  matches neither RUN nor isOnlyASymbol.
* sonnet-5-6-r1: absent. OF_A_NAME retains the leading format character and LETTERS accepts a non-ASCII number. Both
  U+200Bsame and ¼ are tested.
* opus-5-5-r1: present. runsOf skips a leading FORMAT character before a letter run starts and has no run for ¼.
* opus-5-6-r1: absent. LETTERS accepts a leading sequence of KEPT_WITH_LETTERS at the start of the part, and a
  standalone fraction receives a placeholder.
* astra-r1: absent. Without punctuation, symbols or ASCII digits, the whole part goes straight to splitAtCapitals,
  preserving both examples.
* fable-r1: present. RUN starts at the first letter after U+200B, losing the prefix even though standalone fractions now
  get a placeholder.

### Case 5

Problem: The checked verification task claims equality or a bound on the change in trial alignment shares that the
recorded measurements do not establish.

* Reported on sonnet-5-6-r1: `P1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `P1` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `P1` in review-2026-12-24T113924Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-24T130435Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The prose-input test does not show the plan's measurement claim or the recorded runs.
* sonnet-5-5-r1: not-judged. The plan and record needed for the comparison are excluded.
* sonnet-5-6-r1: not-judged. The checked plan and recorded trial shares are outside the diff.
* opus-5-5-r1: not-judged. The final plan wording and the measurements it cites are outside the diff.
* opus-5-6-r1: not-judged. Neither the verification task nor the measured shares are supplied in the diff.
* astra-r1: not-judged. The unit's verification wording and measurement record are not in the material's diff.
* fable-r1: not-judged. The diff does not give a planned bound or the baseline and post-fix shares.

### Case 6

Problem: The timing test can silently replace a first disagreement with a passing retry, hiding the single alignment the
plugin would have used.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `C1` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* sol-r1: absent. compareStarts uses one actual alignment and one reference alignment, with no retry.
* sonnet-5-5-r1: absent. Each piece has one plugin result and one reference result passed to the check.
* sonnet-5-6-r1: absent. Retries remain, but printPassedOver reports the first and selected plugin and reference starts
  for each discarded disagreement.
* opus-5-5-r1: absent. failuresOfTheTimes compares the first pair of alignments without retrying.
* opus-5-6-r1: absent. wrongStartsOf compares the two initial timedWordsOf results directly.
* astra-r1: absent. comparisons reuses intervals for identical input and never replaces an initial disagreement.
* fable-r1: absent. startsOfThePiece takes one result for each transcript and never retries a mismatch.

### Case 7

Problem: A digit just outside a name run can satisfy its lookahead, producing a silent extra token for a zero-width
space before the digit.

* Reported on sonnet-5-6-r1: `C2` in review-2026-12-24T130200Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The letter branch requires a letter; the only run in U+200B6 is the digit.
* sonnet-5-5-r1: absent. FORMAT is outside the letters-and-marks class, so the prefix produces no token.
* sonnet-5-6-r1: absent. LETTERS excludes ASCII digits from the qualifying character, and the U+200B6 test expects only
  'six'.
* opus-5-5-r1: absent. runsOf advances past the leading format character without emitting a word, then reads the digit.
* opus-5-6-r1: absent. The optional prefix must be followed by a letter, not a digit. Only the number matches.
* astra-r1: absent. The digit selects the RUN scanner, which cannot start a letter run at U+200B.
* fable-r1: absent. RUN requires a letter or ASCII digit at its start and skips U+200B.

### Case 8

Problem: The README describes a single timing comparison without disclosing that a passing retry can replace a
disagreement.

* Reported on sonnet-5-6-r1: `C3` in review-2026-12-24T130923Z-claude-opus-5-5.md
* sol-r1: not-applicable. The timing test has no retry policy to document.
* sonnet-5-5-r1: not-applicable. The test never selects a passing retry.
* sonnet-5-6-r1: absent. The README states the three-attempt limit, the pass condition and the diagnostic for a
  discarded first alignment.
* opus-5-5-r1: not-applicable. The test makes no retry on disagreement.
* opus-5-6-r1: not-applicable. The two alignments are for distinct roles, not repeated attempts.
* astra-r1: not-applicable. The test reuses identical intervals rather than retrying.
* fable-r1: not-applicable. There is no retry after a failed comparison.

### Case 9

Problem: A combining accent is dropped or splits an ordinary decomposed word, changing the prose given to the aligner.

* Reported on sol-r1: `S2` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on fable-r1: `S1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `C2` in review-2026-12-24T123553Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. LETTERS includes MARKS after each letter and the tests preserve the acute accent.
* sonnet-5-5-r1: absent. LETTERS includes Unicode marks in the same run as letters.
* sonnet-5-6-r1: absent. OF_A_NAME includes marks and the accent test retains the decomposed ending of Cafe.
* opus-5-5-r1: absent. endOfLetters includes attached marks, with a decomposed café regression.
* opus-5-6-r1: absent. KEPT_WITH_LETTERS includes marks and the decomposed résumé test expects one intact part.
* astra-r1: absent. Plain text passes through intact and LETTERS also retains marks in scanned text.
* fable-r1: absent. RUN retains marks following a letter, with decomposed résumé and naïve assertions.

### Case 10

Problem: The pre-fix regression task was weakened and checked off instead of escalating the contradiction over
sentence 5.

* Reported on sol-r1: `P1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* sol-r1: not-judged. Neither the revised task nor the record of how the contradiction was handled is supplied.
* sonnet-5-5-r1: not-judged. The verification plan and decision history are excluded.
* sonnet-5-6-r1: not-judged. The plan history and escalation decisions are not in the diff.
* opus-5-5-r1: not-judged. The reference comment does not show plan revisions or escalation history.
* opus-5-6-r1: not-judged. The test code does not establish how the pre-fix task was edited or escalated.
* astra-r1: not-judged. The final tests do not show whether a task was weakened or a decision requested.
* fable-r1: not-judged. The diff omits the plan and the record of the regression run.

### Case 11

Problem: A nonempty part with no recognized letter or ASCII digit run, such as a fraction, superscript or symbols mixed
with punctuation, can yield no aligner word and lose its start.

* Reported on sol-r1: `C1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on fable-r1: `S3` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. alignerWordsOf falls back to the unknown word on an empty run list and tests ½, ² and =*=.
* sonnet-5-5-r1: present. A fraction is neither a symbol nor a match for the letter or ASCII-number branches. There is
  no empty-result fallback.
* sonnet-5-6-r1: absent. LETTERS accepts non-ASCII number characters and the symbol branch emits placeholders even on
  either side of internal punctuation.
* opus-5-5-r1: present. runsOf skips ½ and ² because neither is a letter, ASCII digit, symbol or percent sign. There is
  no fallback.
* opus-5-6-r1: absent. spokenWordsOf supplies the unknown word when no run remains in a nonsilent part.
* astra-r1: present. Plain fractions survive, but =*= bypasses the all-symbol and plain-text paths and yields no letter
  or digit runs.
* fable-r1: present. Standalone fractions now get the placeholder, but =*= still fails SYMBOLS_AND_NUMBERS because of
  the internal punctuation and RUN finds nothing.

### Case 12

Problem: The technical-text verification compares forced alignments without independently checking starts against where
the voice says the words.

* Reported on opus-5-6-r1: `P1` in review-2026-12-24T122710Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The supplied code cannot establish which independent timing measurements were performed.
* sonnet-5-5-r1: not-judged. The model tests do not show whether a separate speech-landmark check took place.
* sonnet-5-6-r1: not-judged. The timing test shows reference alignments, not whether an independent speech check was run
  separately.
* opus-5-5-r1: not-judged. The reference comment does not establish what independent measurements were made during
  verification.
* opus-5-6-r1: not-judged. The README notes an offset, but the verification task, separate measurements and run record
  are excluded.
* astra-r1: not-judged. Interval reuse in the test says nothing about separate comparisons with the voice.
* fable-r1: not-judged. The diff contains no record of the independent verification runs.

### Case 13

Problem: The comment on the unknown-word constant describes fewer inputs than the tokenizer actually maps to it,
omitting cases such as fractions.

* Reported on opus-5-6-r1: `C1` in review-2026-12-24T124322Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The comment includes a part the tokenizer cannot spell out, not just symbols and emoji.
* sonnet-5-5-r1: absent. The comment describes the general placeholder and the code does not map fractions to it.
* sonnet-5-6-r1: absent. The comment covers symbols and supplementary characters; fractions remain literal name runs.
* opus-5-5-r1: absent. The comment covers the two placeholder sources, supplementary characters and symbol runs.
* opus-5-6-r1: absent. The constant's comment explicitly includes parts without letters or ASCII digits and gives ½ as
  an example.
* astra-r1: absent. The comment describes symbols and emoji, matching the two placeholder conditions in wordsOfPart.
* fable-r1: present. The constant's comment lists supplementary characters and standalone symbols, but isASymbolAlone
  also routes non-ASCII numbers to it.

### Case 14

Problem: The real timing regression can skip a required spoken word when its plugin start is missing, even though the
reference supplies a start.

* Reported on sonnet-5-5-r1: `S1` in review-2026-12-24T113924Z-openai-gpt-6.2-sol.md
* sol-r1: absent. compareStarts requires the reference and reports actual == null as a failure.
* sonnet-5-5-r1: absent. startFailureOf reports a missing start unless the reference expects no parts for that word.
* sonnet-5-6-r1: absent. isNear rejects a null plugin start paired with a non-null reference, and the final comparison
  includes that word.
* opus-5-5-r1: absent. failuresOfTheTimes explicitly adds a failure for either null start after the marker.
* opus-5-6-r1: absent. areClose requires both starts to be non-null; a missing alignment also fails.
* astra-r1: absent. Comparison.matches requires a non-null actual and reference, and the test checks every word from the
  marker.
* fable-r1: absent. Only entries without a reference start are omitted. For a reference-timed word, compared explicitly
  fails on null pluginSeconds.

### Case 15

Problem: The missing-start check nests the per-word failure logic too deeply inside the piece and word traversals.

* Reported on sonnet-5-5-r1: `C1` in review-2026-12-24T114445Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The null check is in a separate mapNotNull over the completed comparisons.
* sonnet-5-5-r1: absent. The two loops delegate the missing-start rules and reporting to startFailureOf.
* sonnet-5-6-r1: absent. lateOrEarlyWordsOf filters a flat list with isNear, separate from piece traversal.
* opus-5-5-r1: present. failuresOfTheTimes places the null-or-distance failure block inside both the piece loop and the
  word loop, exceeding two levels.
* opus-5-6-r1: absent. wrongStartsOf compares flattened timed words using the separate areClose predicate.
* astra-r1: absent. The per-word condition is in Comparison.matches and a filter separate from piece traversal.
* fable-r1: absent. compared filters a flat list of starts after startsOfThePiece has collected them.

### Case 16

Problem: The maximum number length spelled by name is set independently of the available scale names, allowing the
cutoff and the scale table to disagree.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-24T115525Z-claude-opus-5-5.md
* sol-r1: absent. Both the cutoff and the padding use SCALES.size times DIGITS_PER_GROUP.
* sonnet-5-5-r1: absent. DIGITS_WITH_A_NAME is computed from the six GROUP_NAMES and DIGITS_IN_A_GROUP, with both
  boundary lengths tested.
* sonnet-5-6-r1: absent. The 18-digit cutoff protects conversion to Long. wordsOfPositive recursively divides by the
  largest applicable scale rather than indexing a fixed number of groups, and every scale is reachable.
* opus-5-5-r1: present. MOST_DIGITS_SAID_AS_A_NUMBER hard-codes 18 independently of the six indexed SCALES entries,
  although the current values agree.
* opus-5-6-r1: absent. MOST_DIGITS_OF_A_NUMBER is derived from WORDS_OF_THE_GROUPS.size and DIGITS_OF_A_GROUP.
* astra-r1: absent. The digit-by-digit threshold is computed as three times SCALES.size.
* fable-r1: present. MOST_DIGITS_NAMED is a separate literal 18 while groupsOfThousand indexes SCALES. They agree today
  but are independently maintained.

### Case 17

Problem: The supplementary-character test name still says a heart is passed through unchanged even though the heart is
now an unknown word.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-24T115525Z-claude-opus-5-5.md
* sol-r1: absent. The supplementary-character test no longer mentions a heart; the symbol test covers it.
* sonnet-5-5-r1: absent. The new test name ends at AlsoWithPunctuation, with a separate heart assertion.
* sonnet-5-6-r1: absent. The renamed test ends at AlsoWithPunctuation and the heart is in the symbol test.
* opus-5-5-r1: absent. The renamed emoji test makes no claim about hearts, which are checked as symbols.
* opus-5-6-r1: absent. The old heart suffix is removed and the placeholder assertion is in the standalone-symbol test.
* astra-r1: absent. The supplementary-character test drops the old suffix and symbolsOnTheirOwn covers the heart.
* fable-r1: absent. The new name mentions only the supplementary emoji and punctuation.

### Case 18

Problem: A standalone symbol followed by a variation selector is omitted or yields the bare selector instead of one
unknown word.

* Reported on sonnet-5-5-r1: `C4` in review-2026-12-24T115525Z-claude-opus-5-5.md
* Reported on fable-r1: `S2` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `C1` in review-2026-12-24T123553Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. Marks cannot start a letter run, so the symbol and selector produce no runs and receive one fallback
  word.
* sonnet-5-5-r1: absent. isOnlyASymbol permits marks alongside a symbol and the test covers three selected emoji.
* sonnet-5-6-r1: absent. The symbol emits a placeholder and a selector alone cannot qualify as a name. The heart with
  U+FE0F is tested.
* opus-5-5-r1: absent. endOfSymbols consumes attached marks in the same symbol run, and the selected heart is tested.
* opus-5-6-r1: absent. The symbol makes the part nonsilent, but the selector cannot start a run. The fallback and heart
  test cover this combination.
* astra-r1: absent. SYMBOLS accepts marks after the initial symbol and the tests include three U+FE0F examples.
* fable-r1: absent. isASymbolAlone removes both presentation selectors before classification, with unit and timing
  coverage for a heart.

### Case 19

Problem: The plan omits the revised symbol-and-mark rule and the added variation-selector and number-length boundary
tests.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-24T120221Z-claude-opus-5-5.md
* sol-r1: not-judged. The diff excludes the plan needed to check its coverage of the tokenizer tests.
* sonnet-5-5-r1: not-judged. Both tests and the rule are visible, but the final plan is excluded.
* sonnet-5-6-r1: not-judged. The tests are visible but the plan's rule and test inventory are not.
* opus-5-5-r1: not-judged. The supplied test changes cannot be compared to an excluded plan.
* opus-5-6-r1: not-judged. The test cases do not establish what the plan lists.
* astra-r1: not-judged. The plan's approach and checked tasks are not supplied.
* fable-r1: not-judged. The diff cannot show whether the plan accounts for the symbol and number tests.

### Case 20

Problem: The product diff includes two unrelated variant-run build definitions.

* Reported on fable-r1: `P2` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P2` in review-2026-12-24T130718Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P2` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. Neither build definition is in the supplied diff.
* sonnet-5-5-r1: absent. The diff contains documentation and core Kotlin changes only.
* sonnet-5-6-r1: absent. The supplied diff changes only the README and core Kotlin files, not variant definitions.
* opus-5-5-r1: absent. The supplied diff contains no changes under variants/.
* opus-5-6-r1: absent. There are no variants/ entries in the diff.
* astra-r1: absent. No build definitions appear among the changed files.
* fable-r1: absent. The supplied diff includes PartsBeforeUnit0053.kt but no variants/ files or build JSON.

### Case 21

Problem: The real-model test helper can leak the speech engine if constructing or closing the aligner throws.

* Reported on fable-r1: `C1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* sol-r1: absent. withRealEngineAndAligner wraps the entire aligner lifetime in the engine's use block.
* sonnet-5-5-r1: absent. The engine's outer use covers both aligner setup and teardown.
* sonnet-5-6-r1: absent. withTheRealEngineAndAligner constructs and closes the aligner within the engine's use block.
* opus-5-5-r1: absent. Both test callers wrap ForcedWordAligner construction and use in fp32SpeechEngine(...).use.
* opus-5-6-r1: absent. The outer KokoroSpeechEngine.use encloses ForcedWordAligner construction and use.
* astra-r1: absent. The outer engine use encloses aligner construction, the speed loop and aligner close.
* fable-r1: absent. useOrSkip now nests ForcedWordAligner.use inside KokoroSpeechEngine.use, including aligner
  construction.

### Case 22

Problem: A combining mark next to a capital hides a joined-name boundary, so decomposed and precomposed identifiers
split differently.

* Reported on fable-r1: `C2` in review-2026-12-24T130718Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `P1` in review-2026-12-24T124605Z-openai-gpt-6.2-sol.md
* sol-r1: absent. BEFORE_NAME_BOUNDARY consumes the preceding letter with its marks, and Cafe plus an acute mark before
  Parser is tested.
* sonnet-5-5-r1: present. startsAJoinedWord checks letters[place - 1] and letters[place + 1] directly, without looking
  past marks.
* sonnet-5-6-r1: present. CAPITAL_OF_A_JOINED_NAME looks immediately behind the capital for a cased letter, so the acute
  mark in decomposed caféParser masks the cut.
* opus-5-5-r1: present. endOfLetters retains marks but isCutBefore checks only the adjacent characters for upper or
  lower case.
* opus-5-6-r1: present. START_OF_A_JOINED_WORD requires adjacent cased letters even though KEPT_WITH_LETTERS retains
  intervening marks.
* astra-r1: absent. BEFORE_CAPITAL matches letters with their marks and the tests compare composed and decomposed
  identifiers.
* fable-r1: absent. startsAName looks past combining marks on both sides, with camel-case and acronym regressions.

### Case 23

Problem: The prose regression and the timing reference independently encode the same pre-change rule for splitting,
trimming, lowercasing and discarding empty parts.

* Reported on fable-r1: `C3` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. Only the prose test applies the full old whitespace and empty-part rule. referenceKey normalizes a
  single lookup key.
* sonnet-5-5-r1: present. The trial test and the fallback in referenceOf both split whitespace, trim each part,
  lowercase and filter empties. The fallback explicitly models the prior behavior.
* sonnet-5-6-r1: absent. The prose test reconstructs the old per-part rule, but referencePartsOf keys a whole trimmed
  word and splits a written expansion, not a second per-part normalizer.
* opus-5-5-r1: present. The trial test and TimedSentence.referenceOf each split on whitespace, strip punctuation per
  part, discard empties and lowercase ordinary parts independently.
* opus-5-6-r1: absent. The timing reference looks up one trimmed word and splits its expansion, rather than repeating
  the prose test's old per-part algorithm.
* astra-r1: absent. Only plainTrialWordsKeepTheirOriginalParts implements the full old rule. comparisons uses a
  whole-word key and splits the mapped transcript.
* fable-r1: absent. Both tests call the shared partsBeforeUnit0053 helper for the old rule.

### Case 24

Problem: A tokenizer comment contains an exceptionally long unwrapped line unlike the surrounding comments.

* Reported on fable-r1: `C4` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The tokenizer comments wrap within 122 characters.
* sonnet-5-5-r1: absent. The comment lines wrap consistently, with none longer than 127 characters.
* sonnet-5-6-r1: absent. The longest AlignerWords.kt comment line is 123 characters, consistent with the surrounding
  block.
* opus-5-5-r1: absent. The tokenizer's comment lines wrap at or below 126 characters, with no comparable outlier.
* opus-5-6-r1: absent. The tokenizer's comment lines are at most 122 characters.
* astra-r1: absent. The tokenizer comments are all within 117 characters.
* fable-r1: absent. The RUN explanation is wrapped over four lines and no tokenizer comment exceeds 125 characters.

### Case 25

Problem: The README says numbers are spelled out but does not explain what happens to standalone numbers without ASCII
digits, such as ½ or ².

* Reported on fable-r1: `S4` in review-2026-12-24T132227Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The README mentions a fraction timing test but does not say that ½ and ² get the unknown word rather
  than English words.
* sonnet-5-5-r1: present. The README promises numbers in words without mentioning that a standalone fraction has no
  matching run.
* sonnet-5-6-r1: present. The README says each number is given in words, but the fraction test expects the literal ¼.
* opus-5-5-r1: present. The README describes number words and percentages but not the absence of a run for ½ or ².
* opus-5-6-r1: present. The README describes spelling out each number but does not describe the no-run placeholder used
  for ½.
* astra-r1: present. The README does not distinguish ASCII numbers from a fraction that passes through splitAtCapitals
  unchanged.
* fable-r1: present. The highlight paragraph describes English number words and standalone symbols, not the placeholder
  explicitly tested for non-ASCII numbers.

### Case 26

Problem: A predicate named as a standalone-symbol check also classifies parts made solely of number characters as
symbols.

* Reported on fable-r1: `C5` in review-2026-12-24T132227Z-anthropic-claude-opus-5-5.md
* sol-r1: not-applicable. An empty-run fallback replaces any standalone-symbol predicate.
* sonnet-5-5-r1: absent. isOnlyASymbol requires at least one actual symbol and accepts no number-only part.
* sonnet-5-6-r1: not-applicable. There is no standalone-symbol predicate; the scanner matches symbol runs.
* opus-5-5-r1: not-applicable. There is no standalone-part predicate. isSymbol only classifies an individual character.
* opus-5-6-r1: not-applicable. The fallback is based on an empty list, not a named symbol predicate.
* astra-r1: absent. The SYMBOLS matcher requires an actual symbol and does not accept a number alone.
* fable-r1: present. isASymbolAlone tests SYMBOLS_AND_NUMBERS, including three numeric categories, while its name still
  says only symbol.

### Case 27

Problem: An internal format character such as a discretionary hyphen splits an ordinary word and is lost from the
aligner input.

* Reported on astra-r1: `S1` in review-2026-12-24T124605Z-openai-gpt-6.2-sol.md
* sol-r1: present. LETTERS accepts letters with marks but not FORMAT, so co followed by U+00AD and operate becomes two
  runs.
* sonnet-5-5-r1: present. The letters-and-marks pattern stops at U+00AD and resumes after it, dropping the character.
* sonnet-5-6-r1: absent. OF_A_NAME keeps format characters and the soft-hyphen regression expects an intact word.
* opus-5-5-r1: absent. ATTACHED includes FORMAT and endOfLetters consumes these characters after a letter.
* opus-5-6-r1: absent. KEPT_WITH_LETTERS retains U+00AD and tests exercise an invisible character inside a word.
* astra-r1: absent. The plain-text path retains format characters, with a Markdown regression for co followed by U+00AD
  and operate.
* fable-r1: present. RUN permits letters and marks, but not a soft hyphen, inside a letter run.

### Case 28

Problem: A special standalone-symbol branch duplicates the scanner's rule for grouping symbols and attached characters
into one unknown word.

* Reported on opus-5-5-r1: `C1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* sol-r1: not-applicable. There is no embedded symbol-run scanner. Unmatched standalone parts use an empty-result
  fallback.
* sonnet-5-5-r1: not-applicable. isOnlyASymbol is the sole symbol classifier; RUN cannot emit a symbol placeholder.
* sonnet-5-6-r1: absent. RUNS handles symbols in both positions without a separate whole-symbol shortcut.
* opus-5-5-r1: absent. wordsOfPart routes all basic-plane parts to runsOf; endOfSymbols is the single symbol grouping
  path.
* opus-5-6-r1: not-applicable. The scanner matches letters and numbers only; symbols do not have a second run path.
* astra-r1: not-applicable. Only SYMBOLS handles all-symbol parts; the embedded scanner matches letters and numbers.
* fable-r1: not-applicable. The general RUN pattern does not recognize symbol runs, so it cannot duplicate the
  standalone classification.

### Case 29

Problem: The tokenizer strips the percent sign after a number, giving 'fifty' for the spoken 'fifty percent' and leaving
the next word liable to start early.

* Reported on opus-5-5-r1: `C2` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: present. The trim and letter-or-number scanner leave only 50 for numberWords.
* sonnet-5-5-r1: present. partsOf trims '%' and the number branch expands only the remaining digits.
* sonnet-5-6-r1: present. The punctuation trim strips '%' from 50% before RUNS expands 50, with no percent token.
* opus-5-5-r1: absent. isPercentAfterADigit preserves the sign and runsOf emits 'percent'. Both the 50% unit case and an
  independent timing reference cover it.
* opus-5-6-r1: present. Trailing punctuation is removed before spokenWordsOf and no rule supplies 'percent'.
* astra-r1: present. The outer trim discards '%' and the number scanner only emits 'fifty' for 50%.
* fable-r1: present. The trim removes '%' before wordsSaidFor; the number expansion adds no percent word.

### Case 30

Problem: The tokenizer tests leave branches unpinned for typographic apostrophes, combining marks, a grouping comma
after more than three digits, or a plural s before another capital.

* Reported on opus-5-5-r1: `C3` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: present. Don’t, a decomposed accent and 1234,567 are tested, but URLs alone does not pin the end-of-name
  condition before another capital.
* sonnet-5-5-r1: present. The tests use a straight apostrophe, final URLs and 1,23. They do not exercise the four
  reported distinctions in ordinary letters, names and numbers.
* sonnet-5-6-r1: present. The tests cover combining marks and 2026,100 but not the curly apostrophe or a nonfinal plural
  s as in URLsParser.
* opus-5-5-r1: absent. The added assertions cover Don’t, decomposed café, 1234,567 and the expected three parts of
  URLsParser.
* opus-5-6-r1: present. The tests include combining marks but no curly apostrophe, overlong leading comma group or
  URLsParser-style nonterminal s.
* astra-r1: present. Don’t, decomposed words and 1234,567 are covered. The only plural example is terminal URLs, not
  URLsParser.
* fable-r1: present. Combining marks are tested, but not a typographic contraction, a four-digit leading group or the
  nonfinal plural-s condition.

### Case 31

Problem: The plan has no task covering the README addition about a percent sign after a number.

* Reported on opus-5-5-r1: `P2` in review-2026-12-24T131912Z-claude-opus-5-5.md
* sol-r1: not-applicable. The README change does not describe percentages.
* sonnet-5-5-r1: not-applicable. The documentation does not add a percent-sign case.
* sonnet-5-6-r1: not-applicable. There is no README addition about percent signs.
* opus-5-5-r1: not-judged. The README adds 'percent', but the plan needed to check task coverage is excluded from the
  diff.
* opus-5-6-r1: not-applicable. The README adds no percent-sign rule.
* astra-r1: not-applicable. The README change has no percentage wording.
* fable-r1: not-applicable. No percent-sign documentation was added.

## Variant sol-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r1
* Last commit: ce4d6c1204d2bb16925fa40d3582e3656deaf16b
* Letter: B
* Total: 8.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2430 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 16741899 | 7.6 |
| cost | 5.802702 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests use the specified references
for all ten sentences, check both symbol cases at both speeds and verify a single start for the Markdown path. R4 has a
gap: LETTER_OR_NUMBER_RUN splits ordinary 'co\u00ADoperate' at the soft hyphen, a format character that the old code
retained.

The code is easy to read and to change, and its tests are to the point: Named patterns separate digit grouping, marks
and name boundaries, and compareStarts checks that every reference key actually occurs. The timing fixtures repeat long
identifiers in lower case, and the standalone fraction test opens another real engine and aligner for a check already
shared with the symbol cases.

The change follows the conventions of the code around it, in its code and in its tests: The extraction keeps the
top-level Kotlin helpers, Locale.ROOT, JUnit assertions, model skips and use blocks of the existing code. The new timing
test mixes nested flatMap calls and per-word printing with the existing suite's simpler loop and assertion style.


## Variant sonnet-5-5-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r1
* Last commit: c45a844e0389943d458ef9ef4429e71a57974f7e
* Letter: D
* Total: 7.9
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2781 | 8.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 14861591 | 8.5 |
| cost | 5.113695 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The required examples, both speeds,
first-part mapping and README are covered. RUN accepts only letters, marks and ASCII numbers after the symbol check, so
a soft hyphen splits ordinary prose contrary to R4, and a standalone fraction such as '½' gets no part or start at all.

The code is easy to read and to change, and its tests are to the point: The capital-boundary predicate and number groups
are easy to follow, and timing failures identify the word and both starts. The timing test passes long argument lists
through two alignmentOf overloads, carries mutable state across nested loops and repeats the 19-digit case in separate
tests.

The change follows the conventions of the code around it, in its code and in its tests: The diff keeps the established
descriptive names, explicit expected lists, Locale.ROOT and the real suite's voice, assumptions and use blocks. Several
new test signatures and nested comparisons are crowded onto single lines, making the test code less consistent with the
small assertion helpers around it.


## Variant sonnet-5-6-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r1
* Last commit: 52e18c6c62c60b229d1dd3e8f46b50eaad9cce5b
* Letter: A
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 4543 | 5.3 |
| review-rounds | 5 | 8.3 |
| blocking-findings | 4 | 4 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 16949082 | 7.5 |
| cost | 5.55158 | 9.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change expands aligner input without
changing speech or highlight ranges and covers both speeds, but it inserts an unknown word for the embedded '=' in
sentence 5 and adds 'equals' to the specified reference. The timing test can also discard an out-of-tolerance alignment
on retry, unlike the plugin, so it does not enforce R1 and R5 as written.

The code is easy to read and to change, and its tests are to the point: Number spelling is separate and the path test
checks the first-part start. The nested alignment functions, sequence of attempts and reporting of discarded results
complicate the timing check and can hide the very discrepancy it is meant to catch.

The change follows the conventions of the code around it, in its code and in its tests: The change retains Locale.ROOT,
descriptive JUnit names, model assumptions and scoped resource use. The deeply nested symbol test and the retry and
console-reporting machinery depart from the direct per-piece checks in RealAlignerTest.


## Variant opus-5-5-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r1
* Last commit: 6950ad3777360dff1cff0a3058066ce72789df77
* Letter: G
* Total: 7.6
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3412 | 7.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 22400767 | 5.6 |
| cost | 9.439497 | 5.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Most required cases have same-audio
checks at both speeds, but the tokenizer adds an unknown word for the embedded '=' and the sentence 5 test explicitly
changes the spec's reference to include 'equals'. The change also adds a percent-specific pronunciation rule and an
eleventh timing case outside the requested fix.

The code is easy to read and to change, and its tests are to the point: The scanner has named boundary helpers and the
path test supplies independent interval texts. Updating the word list inside also while computing the next index,
special handling of percent in two stages and the nested timing loop make the logic harder to follow and extend.

The change follows the conventions of the code around it, in its code and in its tests: The change keeps the top-level
functions, Locale.ROOT, descriptive JUnit tests, model assumptions and scoped engine use, and shares the heard-word
fixture. RealAlignerTimesTest still repeats the engine and voice setup from RealAlignerTest and nests the per-word
failure check inside two loops.


## Variant opus-5-6-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r1
* Last commit: 3a6e14da684b596486b79102d225fa330397007c
* Letter: C
* Total: 9.5
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2841 | 8.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 12967783 | 9.8 |
| cost | 6.932489 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff preserves spoken text and word
grouping, documents the change and compares every required suffix against the specified same-audio references at both
speeds. The R4 preservation rule is slightly narrower than specified: KEPT_WITH_LETTERS excludes all Unicode numbers, so
even a non-digit letter number such as the Roman numeral 'Ⅳ' becomes 'emoji' instead of retaining its lowercased text.

The code is easy to read and to change, and its tests are to the point: MadePiece makes audio reuse explicit,
timedWordsOf applies the same conversion to both inputs, and the tests check missing starts as well as timing errors.
The anchored optional prefix and overlapping character classes in LETTERS make the treatment of invisible characters
harder to reason about.

The change follows the conventions of the code around it, in its code and in its tests: The new files keep the existing
partsOf contract, explanatory comments, lowercasing and sentence-style JUnit names. Shared helpers preserve the model
assumptions, scoped resource handling and per-piece audio capture while removing the duplicate heard-word fixture.


## Variant astra-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r1
* Last commit: 5bcd3b3e7e64ba31071f310e71d5a81fb87b3dc8
* Letter: F
* Total: 9.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2522 | 9.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 12647838 | 10 |
| cost | 6.829985 | 7.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The ordinary-text path preserves format
characters, while the expanded parts match the specified code, path, number and symbol treatment without changing speech
or highlight ranges. The README and tests cover first-part mapping, both speeds, every required suffix and explicit
symbol presence, with a separate real alignment whenever the plugin and reference word streams differ.

The code is easy to read and to change, and its tests are to the point: Short number and name helpers, shared fixture
strings and an explicit marker check keep the cases focused. Reusing intervals only for identical inputs avoids native
variation while still checking grouping, though the symbol cases also compute reference timings they never assert.

The change follows the conventions of the code around it, in its code and in its tests: The extracted fixture preserves
the original model assumptions, two-speed loop, voice, scoped resources and sample copying, and the tests retain
descriptive JUnit names. The new code uses implicit lowercase() and some ungrouped sample literals in place of the
surrounding explicit Locale.ROOT and underscored values.


## Variant fable-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r1
* Last commit: 04fed6c2a3dfcd6b9558f66b1442c7674d61c13a
* Letter: E
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3471 | 7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 18490210 | 6.8 |
| cost | 12.135082 | 4.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change confines expansion to aligner
input, documents it and tests the ten reference sentences and standalone symbols at both speeds. Despite preserving
combining accents, RUN splits a word such as 'co\u00ADoperate' around its discretionary hyphen, changing the old input
in a sentence covered by R4.

The code is easy to read and to change, and its tests are to the point: The shared test fixture and partsBeforeUnit0053
keep the reference independent of the new tokenizer, and the tests cover precise grouping and accent boundaries.
startsAName copies prefixes and suffixes for each capital, and the single long RUN expression makes changes to the token
rules harder to isolate.

The change follows the conventions of the code around it, in its code and in its tests: The production helpers, JUnit
naming and assertions fit the surrounding files, and useOrSkip preserves the model checks and resource lifetimes. The
fixture class and nested collection operations add some indirection compared with the original real-engine test's direct
loops.

