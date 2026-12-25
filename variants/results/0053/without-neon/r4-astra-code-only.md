# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: sonnet-5-5-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | sonnet-5-5-r4 |
| 2 | 8.8 | fable-r4 |
| 3 | 8.7 | sonnet-5-6-r4, opus-5-5-r4 |
| 5 | 8.5 | astra-r4 |
| 6 | 8 | sol-r4 |
| 7 | 7.6 | opus-5-6-r4 |

## Without each criterion

* Without `open-findings`: sonnet-5-6-r4, astra-r4 (differs from the recommended)
* Without `checks`: sonnet-5-5-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: fable-r4 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r4, opus-5-5-r4 (differs
  from the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r4

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
* Re-weighted from the report:
  .variants/0053-the-word-highlight-runs-ahead-after-code/scores-2026-12-25T013842.977Z.json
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
| 1 | no | astra-r4 | - |
| 2 | no | astra-r4, opus-5-5-r4, sol-r4 | - |
| 3 | yes | sonnet-5-6-r4 | sol-r4, opus-5-6-r4, astra-r4 |
| 4 | no | astra-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 5 | yes | astra-r4 | sol-r4 |
| 6 | no | astra-r4 | - |
| 7 | yes | astra-r4, sol-r4, sonnet-5-5-r4 | sol-r4 |
| 8 | no | astra-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 9 | no | astra-r4, opus-5-5-r4, sonnet-5-6-r4, sonnet-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 10 | yes | astra-r4 | sol-r4, astra-r4 |
| 11 | yes | opus-5-5-r4, sonnet-5-6-r4, sol-r4 | - |
| 12 | no | opus-5-5-r4, fable-r4 | - |
| 13 | no | opus-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, sonnet-5-5-r4 | - |
| 14 | yes | opus-5-5-r4, sonnet-5-6-r4, sonnet-5-5-r4 | - |
| 15 | no | opus-5-5-r4 | sol-r4, sonnet-5-6-r4, opus-5-6-r4 |
| 16 | no | sonnet-5-6-r4 | - |
| 17 | no | sonnet-5-6-r4, sol-r4, fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 18 | no | sonnet-5-6-r4 | - |
| 19 | no | sonnet-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4 |
| 20 | yes | opus-5-6-r4 | opus-5-6-r4 |
| 21 | no | opus-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 22 | no | opus-5-6-r4 | - |
| 23 | no | opus-5-6-r4 | - |
| 24 | yes | sol-r4 | - |
| 25 | yes | sol-r4 | astra-r4 |
| 26 | no | sol-r4 | opus-5-6-r4, astra-r4 |
| 27 | yes | sol-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 28 | no | sol-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, fable-r4 |
| 29 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 30 | no | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 31 | no | fable-r4 | - |
| 32 | no | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 33 | no | fable-r4 | - |
| 34 | yes | sonnet-5-5-r4 | sonnet-5-6-r4 |
| 35 | no | sonnet-5-5-r4 | - |
| 36 | no | sonnet-5-5-r4 | - |
| 37 | no | sonnet-5-5-r4 | - |
| 38 | no | sonnet-5-5-r4 | - |
| 39 | no | sonnet-5-5-r4 | - |

### Case 1

Problem: The path-start fixture uses Markdown inline code instead of the quoted path specified in the plan.

* Reported on astra-r4: `P1` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The path variable in the start test includes the two quotation marks.
* sonnet-5-5-r4: absent. The start test constructs a HeardWord with a quoted path, not inline Markdown.
* sonnet-5-6-r4: absent. The path-start fixture uses escaped opening and closing double quotation marks.
* opus-5-5-r4: absent. The path in the word list is enclosed in U+201C and U+201D, not backticks.
* opus-5-6-r4: absent. The test passes a quoted path directly to heardWord.
* astra-r4: not-judged. WordAlignmentTest uses backticks, but the final plan specifying the fixture is excluded.
* fable-r4: absent. The path among the five test words is surrounded by escaped curly quotes.

### Case 2

Problem: Standalone operators with internal punctuation or isolated number characters can yield no parts at all, leaving
a word of positive weight without a highlight start.

* Reported on astra-r4: `C1` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `C2` in review-2026-12-25T010609Z-claude-opus-5-5.md
* Reported on sol-r4: `C2` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. wordsOfPart falls back on an empty expansion. Tests include <->, ^_^ and ².
* sonnet-5-5-r4: absent. partsOfAPart uses words.ifEmpty for operators; LETTER also accepts non-ASCII number characters.
* sonnet-5-6-r4: absent. A symbol without a letter or number gets the placeholder even with punctuation; Unicode numbers
  survive as runs.
* opus-5-5-r4: absent. An empty run list with any symbol gets the placeholder. Non-ASCII numbers outside the cuts form
  text runs.
* opus-5-6-r4: absent. saidWordsOf applies ifEmpty after expanding the runs, so even a discarded number-only run gets a
  placeholder.
* astra-r4: absent. wordsOfPart substitutes the unknown word for empty results; the test includes <->, =/=, ½ and ².
* fable-r4: absent. spokenWordsOf replaces an empty result, and the negated run class retains ½ and ².

### Case 3

Problem: An isolated fraction such as ½ no longer reaches the aligner as its original token, contrary to the unchanged
prose input required by R4.

* Reported on sonnet-5-6-r4: `S1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* sol-r4: present. Neither NUMBER nor LETTERS matches ½, so the fallback sends emoji instead of ½.
* sonnet-5-5-r4: absent. LETTER excludes ASCII digits, punctuation, symbols and whitespace, not the Unicode number ½.
* sonnet-5-6-r4: absent. LETTER_OR_NUMBER includes all Unicode numbers, and aNumberThatIsNoDigitIsGivenAsItIs asserts
  the original ½.
* opus-5-5-r4: absent. ½ is neither an ASCII digit nor a punctuation or symbol cut, so textAt retains it.
* opus-5-6-r4: present. The run for ½ has no letter and does not start with an ASCII digit. wordsOfRun discards it and
  saidWordsOf substitutes the unknown word.
* astra-r4: present. The operator test explicitly expects the unknown word for ½. That gives it a part but does not
  preserve the old token.
* fable-r4: absent. The nonnumeric alternative of RUN admits ½ unchanged and namesIn keeps it whole.

### Case 4

Problem: The acronym-plural exception fails before another capital, splitting URLsList or getURLsFor inside the plural
acronym.

* Reported on astra-r4: `C2` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: present. isNameBoundary requires nextIndex + 1 == run.length after the s, excluding a following capital.
* sonnet-5-5-r4: present. isLowercaseThatContinues exempts s only at letters.length - 1, not before List.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME exempts only a capital followed by s at the end of the run.
* opus-5-5-r4: present. endingS requires at + 2 to equal the code-point count, which fails in URLsList.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD anchors the plural exception to the end, so URLsList splits before L in
  URLs.
* astra-r4: absent. NAME_BOUNDARY permits a capital after the plural s, with tests for URLsList, getURLsFor and IDsFor.
* fable-r4: present. The uppercase-run branch of START_OF_A_NAME protects only final s, even though the other branch has
  extra length checks.

### Case 5

Problem: New constants or production comments depart from the surrounding conventions of upper snake case and no
terminal full stop.

* Reported on astra-r4: `C3` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: present. Constants are uppercase, but the comments on SOFT_HYPHEN, partsOf, the plural exception and
  WORD_THE_LEXICON_LACKS all end with full stops.
* sonnet-5-5-r4: absent. The new constants use upper snake case and the production comment blocks end without full
  stops.
* sonnet-5-6-r4: absent. The tokenizer, number tables and test fixtures use uppercase constants; production comments
  follow the existing endings.
* opus-5-5-r4: absent. WHITE_SPACE, SCALES and the timing fixtures use capitals. The new production comment blocks end
  without stops.
* opus-5-6-r4: absent. The number, tokenizer, beam and test constants are uppercase and their production comment blocks
  omit terminal stops.
* astra-r4: absent. The new constants including NAME_BOUNDARY, SMALL_NUMBERS and PATH use upper snake case, and the
  production comment blocks omit final stops.
* fable-r4: absent. RUN, GROUP_NAMES and the test constants follow upper snake case, and the new production comments
  omit final stops.

### Case 6

Problem: The README mixes curly double quotation marks for the new examples with the existing straight quotation style.

* Reported on astra-r4: `C4` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The README adds straight quotation marks around point only.
* sonnet-5-5-r4: absent. The point and parseConfig examples use straight quotation marks.
* sonnet-5-6-r4: absent. The new reference to point uses straight quotes.
* opus-5-5-r4: absent. The README uses straight quotes around point and adds no curly quotes.
* opus-5-6-r4: absent. The new point and equals examples use straight double quotes.
* astra-r4: absent. Both the expanded path and point use straight double quotes.
* fable-r4: absent. The expanded path, name and version examples all use straight double quotes.

### Case 7

Problem: Invisible format controls such as a discretionary hyphen or zero-width break split an ordinary prose word or
disappear from its aligner input.

* Reported on astra-r4: `S1` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S4` in review-2026-12-25T001014Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: present. LETTER_RUN now preserves U+00AD but still excludes U+200B. A zero-width break between re and start
  splits the word.
* sonnet-5-5-r4: absent. LETTER retains non-whitespace format characters, and the test explicitly preserves co plus a
  soft hyphen plus operate.
* sonnet-5-6-r4: absent. The nonnumeric run excludes punctuation, symbols and ASCII digits, leaving both controls intact
  in a word with letters.
* opus-5-5-r4: absent. textAt continues through format controls because they are neither ASCII digits nor cuts in isCut.
* opus-5-6-r4: absent. NUMBER_OR_LETTERS keeps format controls in the same run as adjacent letters and the run passes
  the letter check.
* astra-r4: absent. MODIFIERS includes Unicode format controls. The Markdown test retains both U+00AD and U+200B between
  letters.
* fable-r4: absent. The negated class in RUN retains both format controls inside ordinary words.

### Case 8

Problem: A combining accent between a lowercase letter and a capital hides a joined-name boundary that is recognized in
the composed spelling.

* Reported on astra-r4: `C5` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* sol-r4: absent. isNameBoundary looks past LETTER_MODIFIER in both directions. Decomposed Cafe plus Parser and XML plus
  accented Api are tested.
* sonnet-5-5-r4: present. cutAtCapitals inspects letters[place - 1] directly; a combining accent is neither lowercase
  nor uppercase.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME looks directly behind the capital for a cased letter and does not
  skip marks.
* opus-5-5-r4: present. isStartOfANamePart tests the immediately preceding code point, which is a mark rather than the e
  before Reader.
* opus-5-6-r4: present. The run retains the accent but START_OF_A_JOINED_WORD requires an adjacent lowercase or
  uppercase letter.
* astra-r4: absent. NAME_BOUNDARY consumes intervening modifiers and the tests split both spellings of caféReader.
* fable-r4: present. The lowercase lookbehind in START_OF_A_NAME requires two adjacent letters, so the mark before
  Reader blocks the cut.

### Case 9

Problem: The path transcript and its reference both omit the spoken trailing slash, so agreement alone can mask an early
move to covers.

* Reported on astra-r4: `C6` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-25T000134Z-anthropic-claude-opus-5-5.md
* sol-r4: present. PATH_WORDS ends in outs, the trailing slash is trimmed, and assertStart checks only against that
  transcription.
* sonnet-5-5-r4: present. Both path fixtures end the spoken list at outs, as does partsOf. The comparison cannot verify
  when covers is heard in playback.
* sonnet-5-6-r4: present. The path test and SAID_FOR_THE_PATH end in outs, and the timing comparison has no separate
  voice boundary.
* opus-5-5-r4: present. The trimmed path and the PATH reference both stop at outs; failedStartsOf compares only the two
  alignments.
* opus-5-6-r4: absent. Although the transcript still omits slash, the search is widened and a separate test checks
  covers against four voice onsets. Matching the transcript alone no longer suffices.
* astra-r4: present. partsOf trims the slash and REFERENCE uses PATH.dropLast(1) with a transcript ending in outs. There
  is no independent onset check.
* fable-r4: present. WORDS_OF_THE_PATH_OF_THE_RESEARCH and the plugin both omit slash. Equal parts reuse the reference
  starts without a voice-onset check.

### Case 10

Problem: The special logic for a format control before a word's first letter has no regression test for that position.

* Reported on astra-r4: `C7` in review-2026-12-25T010340Z-openai-gpt-6.2-sol.md
* sol-r4: present. LETTER_RUN separately allows SOFT_HYPHEN in its first character class, but the soft-hyphen tests put
  it only between letters.
* sonnet-5-5-r4: not-applicable. LETTER has no separate path for a control before the first letter.
* sonnet-5-6-r4: not-applicable. The negated run class has no separate leading modifier rule.
* opus-5-5-r4: not-applicable. textAt uses the same ordinary non-cut rule throughout; there is no special
  leading-control branch.
* opus-5-6-r4: not-applicable. NUMBER_OR_LETTERS does not distinguish an initial format control from an internal one.
* astra-r4: present. RUNS has an optional anchored MODIFIERS prefix. Both controls in
  formatControlsStayInTheOriginalWordInProse are internal.
* fable-r4: not-applicable. RUN uses a general negated character class with no prefix-specific format-control logic.

### Case 11

Problem: At normal speed the sentence 5 timing regression does not reliably fail with the pre-fix implementation as R5
requires.

* Reported on opus-5-5-r4: `S1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* Reported on sol-r4: `S3` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The normal-speed test includes sentence 5, but the old and reference start differences across
  renders are not supplied by the diff.
* sonnet-5-5-r4: not-judged. The before anchor is tested once per speed; the spec's single observation does not
  establish repeatability on old inputs.
* sonnet-5-6-r4: not-judged. timesMade = 12 explicitly reduces the chance of a miss. Whether the old implementation
  reliably fails across these renders requires runs.
* opus-5-5-r4: not-judged. The fixture and 0.25-second threshold are visible, but whether an old-input run can pass
  depends on the real reference alignment.
* opus-5-6-r4: not-judged. The test uses the configured aligner, whose search also changed. The pre-fix results cannot
  be derived from the beam values or transcript.
* astra-r4: not-judged. The test makes one comparison per speed. The diff cannot show the distribution of pre-fix starts
  on synthesized audio.
* fable-r4: not-judged. Different pre-fix parts would trigger two alignments. Their separation across syntheses is a
  runtime result.

### Case 12

Problem: Merging the branch would also bring in an unrelated setup commit adding two variant review definitions.

* Reported on opus-5-5-r4: `S3` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S2` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. No files under variants change after the cut point, which does not establish whether the setup is
  already on the branch.
* sonnet-5-5-r4: not-judged. The post-cut changes are confined to core and the README. The branch's earlier setup
  history is not shown.
* sonnet-5-6-r4: not-judged. The diff shows no new variants files but does not cover the history leading to the cut
  point.
* opus-5-5-r4: not-judged. Neither definition appears in the supplied diff, which starts after the branch setup rather
  than at the merge base.
* opus-5-6-r4: not-judged. No review configuration is in the diff. The earlier commit range relevant to merging the
  branch is unavailable.
* astra-r4: not-judged. No definitions change after the cut point. The diff cannot show which earlier setup commits a
  merge would include.
* fable-r4: not-judged. The two JSON files are not in the supplied change. The starting commit itself and its difference
  from the merge base are outside this diff.

### Case 13

Problem: The checked trial measurement claims equal shares or agreement within the measured spread that the recorded
results do not establish.

* Reported on opus-5-5-r4: `P1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `P1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The test of unchanged parts does not establish the measurement checkbox or logged shares.
* sonnet-5-5-r4: not-judged. The comparison of the checkbox to the recorded results needs the omitted unit documents.
* sonnet-5-6-r4: not-judged. The final plan and record needed to compare claimed and measured shares are excluded.
* opus-5-5-r4: not-judged. The trial test compares words, not the plan's claim against the recorded percentages.
* opus-5-6-r4: not-judged. The claimed spread and before-and-after measurement log are outside the supplied change.
* astra-r4: not-judged. Neither the checked task nor the measured trial shares are in the diff.
* fable-r4: not-judged. The diff supplies no trial-share verification task or corresponding measurement record.

### Case 14

Problem: The real timing test can skip a required word if its start is missing, its normalization yields no parts, or
the comparison anchor is not found.

* Reported on opus-5-5-r4: `C1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* sol-r4: absent. assertCase validates the anchor and selects by source position and nonempty wordKey, then assertStart
  requires both starts.
* sonnet-5-5-r4: absent. differencesOf fails on a missing anchor. Selection uses weight rather than partsOf, and
  differenceOf fails if either start is null.
* sonnet-5-6-r4: absent. wordsOff checks the anchor. offTheReference flags a null plugin start for every independently
  transcribed word with a reference start, skipping unspoken punctuation.
* opus-5-5-r4: absent. failedStartsOf checks the anchor and returns explicit failure strings for either missing start,
  independently of partsOf.
* opus-5-6-r4: absent. The suffix must be nonempty, reference starts are required, and ComparedWord.isNear rejects null
  plugin starts.
* astra-r4: absent. differences checks the first index and records a failure for either null start across the entire
  remaining word range.
* fable-r4: absent. failuresOfTheTimes requires an anchor, retains all subsequent words and rejects either null in
  startsAgree.

### Case 15

Problem: The exception preserving a curly apostrophe between letters is not covered by a model-free test.

* Reported on opus-5-5-r4: `C3` in review-2026-12-25T010609Z-claude-opus-5-5.md
* sol-r4: present. LETTERS allows the curly form, but no assertion supplies a curly apostrophe between letters.
* sonnet-5-5-r4: absent. anApostropheBetweenTwoLettersKeepsTheWordWhole asserts the U+2019 spelling of don’t.
* sonnet-5-6-r4: present. The run pattern permits U+2019 but the contraction assertion uses only the straight
  apostrophe.
* opus-5-5-r4: absent. The punctuation test exercises Don’t with U+2019 as well as a straight apostrophe.
* opus-5-6-r4: present. NUMBER_OR_LETTERS includes both apostrophes, but the tests use only straight Don't.
* astra-r4: absent. AlignerWordsTest expects Isn’t to stay one lowercase part.
* fable-r4: absent. The punctuation test checks Don’t with the escaped U+2019 character.

### Case 16

Problem: The plan describes the standalone-symbol fallback in terms of digits while the implementation checks the
broader Unicode number category.

* Reported on sonnet-5-6-r4: `P2` in review-2026-12-25T005857Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. Only the implementation of the empty-run fallback is supplied, not its plan description.
* sonnet-5-5-r4: not-judged. The run pattern and its comments cannot establish what the excluded plan says.
* sonnet-5-6-r4: not-judged. LETTER_OR_NUMBER includes Unicode numbers. The final wording of step 3 is outside the diff.
* opus-5-5-r4: not-judged. The scanner distinguishes ASCII digits from text, but no final plan is available for
  comparison.
* opus-5-6-r4: not-judged. The code retains letters and ASCII digit runs, but the corresponding plan rule is omitted.
* astra-r4: not-judged. The ASCII run pattern is visible but the plan's fallback wording is not.
* fable-r4: not-judged. The code preserves ½ in a text run, but the plan's definition of a number is not supplied.

### Case 17

Problem: The embedded equals sign in sentence 5 is spoken but omitted from both transcripts, so their agreement can
conceal an early start for before and the following words.

* Reported on sonnet-5-6-r4: `S4` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* Reported on sol-r4: `S2` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* Reported on fable-r4: `S3` in review-2026-12-25T013044Z-claude-opus-5-5.md
* sol-r4: present. RUNS skips the sign between the name and 1, and the timing fixture lists following one with no
  intervening word.
* sonnet-5-5-r4: present. The symbol is outside the runs and does not trigger the empty-list fallback. Sentence 5's
  reference omits it too.
* sonnet-5-6-r4: present. The run pattern drops the internal equals sign. All twelve comparisons use the same reference
  without equals.
* opus-5-5-r4: present. isCut drops the embedded symbol; the setting assertion and timing map both expect following one.
* opus-5-6-r4: present. The setting and its reference both omit equals. The wider search changes alignment, not this
  omission; the independent voice check covers paths only.
* astra-r4: present. The setting test and SETTING reference go directly from following to one. The separate equals
  mapping is only for a standalone word.
* fable-r4: present. The setting test confirms five words without equals. The timing test reuses the same five-word
  reference alignment.

### Case 18

Problem: The trial-sentence oracle uses the machine's default locale rather than invariant lowercasing.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. oldParts uses lowercase(Locale.ROOT) rather than the system locale.
* sonnet-5-5-r4: absent. The no-argument Kotlin lowercase() in the expected parts is locale invariant.
* sonnet-5-6-r4: absent. Kotlin's no-argument lowercase() is invariant, not default-locale dependent. It agrees with the
  production Locale.ROOT call.
* opus-5-5-r4: absent. The trial oracle explicitly calls lowercase(Locale.ROOT).
* opus-5-6-r4: absent. The oracle explicitly lowercases with Locale.ROOT.
* astra-r4: absent. Kotlin lowercase() uses the invariant locale, as in the production name splitter.
* fable-r4: absent. The trial expectation uses invariant Kotlin lowercase() and production uses Locale.ROOT.

### Case 19

Problem: Number tests jump from small scales to digit-by-digit overflow without exercising an 18-digit cardinal or the
highest supported scale.

* Reported on sonnet-5-6-r4: `C3` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The table expects one hundred quadrillion for 100000000000000000 and checks a 19-digit run separately.
* sonnet-5-5-r4: present. The table stops at one million and the other large cardinal is in millions. The boundary test
  covers 19, not 18, digits.
* sonnet-5-6-r4: absent. aNumberOfUpToEighteenDigitsIsSaidAsANumber checks billions, trillions, quadrillions and
  eighteen nines.
* opus-5-5-r4: present. The cardinal examples reach millions and the long-run case has 19 digits. None exercises an
  18-digit cardinal or quadrillion.
* opus-5-6-r4: absent. 999000000000000001 must expand to nine hundred ninety nine quadrillion one, alongside the
  19-digit fallback.
* astra-r4: absent. 100002003004000005 exercises quadrillion, trillion and billion in one 18-digit assertion.
* fable-r4: absent. The eighteen-nines example asserts every group name through quadrillion.

### Case 20

Problem: The start of covers can fall outside the approved 0.25-second path-reference tolerance. Changing the search on
both sides of the comparison can hide a difference from the original reference.

* Reported on opus-5-6-r4: `S1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-25T005633Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The same search is used in separate calls, with no beam change. Whether the calls differ beyond
  the tolerance is a runtime question.
* sonnet-5-5-r4: not-judged. differencesOfPiece aligns the same samples twice without a search change. Only runs can
  show the size of any timing discrepancy.
* sonnet-5-6-r4: not-judged. The test compares two calls with the original settings. The diff cannot establish the
  intermittent 1.5× result.
* opus-5-5-r4: not-judged. The production and reference starts are computed separately with unchanged search settings.
  The possible measured deviation needs real alignments.
* opus-5-6-r4: present. ForcedWordAligner sets beam 100 and retryBeam 400 for both calls. No comparison retains the
  original search. The added 6.42 s voice target for sentence 1 also differs from the spec's 5.88 s reference by more
  than twice the tolerance.
* astra-r4: not-judged. The search is unchanged, but two separate calls for the path do not establish whether the
  same-audio timing difference ever exceeds 0.25 seconds.
* fable-r4: absent. The path parts match the reference, so comparedWordsOf uses one alignment rather than two possibly
  different placements. The search settings are unchanged.

### Case 21

Problem: The README describes the highlight as starting at the first part's onset and also after a fixed delay,
confusing the aligned start with the display time.

* Reported on opus-5-6-r4: `C1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The README says the first part gives the start, describes the highlight's extent separately and
  retains the delay.
* sonnet-5-5-r4: present. The paragraph says the highlight starts where its first word does and later says the word is
  highlighted after a fixed delay.
* sonnet-5-6-r4: absent. The new sentence describes only the span covered. The fixed-delay sentence determines display
  timing.
* opus-5-5-r4: present. The paragraph says the highlight runs from the start of the first word given to the aligner,
  then says highlighting is delayed.
* opus-5-6-r4: absent. The first part determines the start of the word, not the appearance of the highlight. The next
  timing statement gives the display delay.
* astra-r4: present. The highlight is described as starting with its first part before the text says it appears a fixed
  time after the aligned start.
* fable-r4: present. The highlight is said to cover the word from the start of the first part, then to appear a fixed
  time after the aligned start.

### Case 22

Problem: The plan's approach says only the aligner words change although the search width also changes for all pieces.

* Reported on opus-5-6-r4: `P2` in review-2026-12-25T005633Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. The tokenizer changes, not the aligner search options.
* sonnet-5-5-r4: not-applicable. There is no production beam adjustment to document.
* sonnet-5-6-r4: not-applicable. The diff does not modify ForcedWordAligner or its beam settings.
* opus-5-5-r4: not-applicable. The production changes do not configure a different search.
* opus-5-6-r4: not-judged. Both search beams change, but the plan's opening description is not in the supplied diff.
* astra-r4: not-applicable. No change to the aligner's search width is present.
* fable-r4: not-applicable. The change to repeated alignments is test-only and does not alter search width.

### Case 23

Problem: The verification record does not establish a sufficiently broad comparison with actual voice onsets,
particularly after versions and grouped numbers.

* Reported on opus-5-6-r4: `P3` in review-2026-12-25T010844Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The supplied assertions do not show what was independently measured against voice durations
  outside the tests.
* sonnet-5-5-r4: not-judged. The omitted verification log is needed to determine which independent onset comparisons
  were made.
* sonnet-5-6-r4: not-judged. Repeated reference comparisons do not reveal the scope of any uncommitted voice-onset
  check.
* opus-5-5-r4: not-judged. The diff cannot show which additional model-duration probes were performed or logged.
* opus-5-6-r4: not-judged. The committed voice targets check the word 'covers'. The separate verification task and
  record needed to assess other words are omitted.
* astra-r4: not-judged. The test compares alignments, but the omitted record could contain separate voice measurements.
* fable-r4: not-judged. The reference fixtures cannot establish which words were checked separately against the voice
  and recorded.

### Case 24

Problem: Combining marks in decomposed ordinary prose are discarded or split their word, changing the aligner input.

* Reported on sol-r4: `S1` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. LETTER_MODIFIERS includes combining marks, with explicit tests for decomposed naïve and résumé.
* sonnet-5-5-r4: absent. The negated LETTER class does not exclude marks. A decomposed plain word stays one run.
* sonnet-5-6-r4: absent. The nonnumeric run retains marks and a test checks decomposed naïve.
* opus-5-5-r4: absent. A combining mark is neither a symbol nor punctuation nor an ASCII digit, so textAt retains it.
* opus-5-6-r4: absent. NUMBER_OR_LETTERS keeps marks with the letters; the decomposed Cafés test expects one part.
* astra-r4: absent. LETTERS allows combining marks following each letter, and a decomposed Cafe is asserted unchanged.
* fable-r4: absent. RUN retains combining marks and the accent test checks the final mark in decomposed café.

### Case 25

Problem: The partsOf comment drops the explanation that punctuation-only words have zero estimate weight and therefore
can safely be left without an aligned highlight.

* Reported on sol-r4: `C1` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment explains that the alignment never highlights punctuation-only words, consistent with zero
  estimate weight.
* sonnet-5-5-r4: absent. The first item above partsOf explains why words of punctuation only are never shown.
* sonnet-5-6-r4: absent. The moved comment retains the weight-0 explanation for punctuation-only words.
* opus-5-5-r4: absent. The partsOf comment links no parts, weight 0 in the estimate and never showing the word.
* opus-5-6-r4: absent. The comment above partsOf explicitly connects punctuation-only words to weight 0 and no display.
* astra-r4: present. The comment says punctuation alone has no start but no longer connects that to zero estimate weight
  and never displaying it.
* fable-r4: absent. The partsOf documentation retains both the zero-weight rule and its display consequence.

### Case 26

Problem: The unknown-word constant's comment describes only emoji or standalone symbols even though the fallback is also
used for other parts with no lexical runs.

* Reported on sol-r4: `C3` in review-2026-12-25T000523Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment explicitly covers a part containing a character above U+FFFF or a part with no lexical
  run.
* sonnet-5-5-r4: absent. The constant is described generally with an example, and the partsOf comment and empty-result
  site explain its use for standalone symbols.
* sonnet-5-6-r4: absent. The constant has a general explanation and isSaidWithoutLettersTheAlignerKnows identifies the
  symbol and above-BMP cases. Unicode numbers are retained.
* opus-5-5-r4: absent. The fallback is limited to above-BMP characters or an empty run list containing a symbol. The
  comment describes these as examples.
* opus-5-6-r4: present. The constant's comment lists only above-BMP characters and standalone symbols. The
  post-expansion fallback also handles letterless runs such as ½.
* astra-r4: present. The constant's comment names standalone symbols and characters above U+FFFF, but the test also
  expects the constant for ½ and ².
* fable-r4: absent. The fallback covers above-BMP characters and symbol tokens left after trimming. Other number and
  format characters form runs rather than additional fallback cases.

### Case 27

Problem: A trailing soft hyphen defeats the final plural-s exception, splitting an ordinary acronym such as URLs
followed by U+00AD.

* Reported on sol-r4: `S5` in review-2026-12-25T001633Z-openai-gpt-6.2-sol.md
* sol-r4: present. isNameBoundary skips modifiers to locate s, then checks nextIndex + 1 == run.length without skipping
  the trailing soft hyphen.
* sonnet-5-5-r4: present. LETTER includes U+00AD and isLowercaseThatContinues checks the raw last index, so URLs splits
  before its L.
* sonnet-5-6-r4: present. The letter run retains U+00AD but the plural lookahead requires s immediately at the end.
* opus-5-5-r4: present. The control remains in the text run and endingS counts raw code points, so the s is not
  considered final.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD requires final s with no intervening modifier before the end of the
  retained run.
* astra-r4: absent. The plural lookahead allows MODIFIERS after s before the end, preserving the acronym and trailing
  format character.
* fable-r4: present. RUN retains the trailing format control and the uppercase branch of START_OF_A_NAME exempts only a
  literal final s.

### Case 28

Problem: A symbol followed only by a soft hyphen can send the bare format character to the aligner instead of the
unknown-word placeholder.

* Reported on sol-r4: `P1` in review-2026-12-25T001633Z-openai-gpt-6.2-sol.md
* sol-r4: present. LETTER_RUN permits SOFT_HYPHEN as its first and only character, so the empty-list fallback is
  bypassed.
* sonnet-5-5-r4: present. LETTER matches the soft hyphen alone after the symbol, so words.ifEmpty is not reached for
  this token.
* sonnet-5-6-r4: absent. A symbol with neither a letter nor a number is replaced before run matching, even with U+00AD
  attached.
* opus-5-5-r4: present. After the plus cut, textAt makes a TextRun from U+00AD, preventing the runs.isEmpty symbol
  fallback.
* opus-5-6-r4: absent. wordsOfRun rejects the modifier-only run for lack of letters and the final ifEmpty supplies the
  placeholder.
* astra-r4: absent. A modifier cannot match LETTERS without a letter. Plus followed by U+00AD yields no run and takes
  the fallback.
* fable-r4: present. The nonnumeric RUN alternative accepts U+00AD alone after plus and namesIn returns it rather than
  an empty list.

### Case 29

Problem: The capital-boundary heuristic treats ordinary mixed-case abbreviations or surnames as joined code names and
changes their prose transcripts.

* Reported on fable-r4: `S1` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S1` in review-2026-12-25T011638Z-openai-gpt-6.2-sol.md
* sol-r4: present. isNameBoundary returns true whenever the preceding nonmodifier letter is lowercase, including in PhD.
* sonnet-5-5-r4: present. cutAtCapitals accepts a preceding lowercase letter unconditionally, so WiFi and McDonald are
  split.
* sonnet-5-6-r4: present. The lowercase-to-uppercase alternative in CAPITAL_OF_A_JOINED_NAME splits PhD and DiCaprio
  without a prose exception.
* opus-5-5-r4: present. isStartOfANamePart accepts any uppercase letter after a lowercase letter, including the D in
  McDonald.
* opus-5-6-r4: present. START_OF_A_JOINED_WORD splits pH and WiFi at their internal capitals.
* astra-r4: present. NAME_BOUNDARY cuts after a lowercase letter before any uppercase letter, including the h in PhD and
  i in WiFi.
* fable-r4: present. The length and Mc exceptions preserve PhD and McDonald, but WiFi and DiCaprio still meet the
  two-letter boundary rule.

### Case 30

Problem: Long decimal fractions are expanded as whole integers like version components instead of as individual digits,
risking rejection of the alignment.

* Reported on fable-r4: `C1` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfNumber calls numberWords for every component. A seven-digit fraction without leading zeroes is
  a cardinal.
* sonnet-5-5-r4: present. wordsOfNumber passes all components to wordsOfDigits, whose individual-digit exceptions do not
  cover 1234567.
* sonnet-5-6-r4: present. partsOfANumber maps all dot-separated components through wordsOfDigits, which reads 1234567 as
  a whole number.
* opus-5-5-r4: present. Every NumberRun component goes through numberWords, including a seven-digit fractional part.
* opus-5-6-r4: present. wordsOfNumber maps each component to numberWordsOf without distinguishing a decimal from a
  version.
* astra-r4: present. The point is its own run and numberWords treats the following 1234567 in 0.1234567 as a cardinal.
* fable-r4: absent. Exactly two components select wordsOfEachDigit for the fractional part. Both test suites include
  0.1234567.

### Case 31

Problem: A native alignment exception in the long-decimal regression loses the failing sentence, speed and input
context.

* Reported on fable-r4: `P1` in review-2026-12-25T011638Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. The decimal assertion is model-free; no long-decimal case calls the native aligner.
* sonnet-5-5-r4: not-applicable. The real timing fixtures do not include the additional decimal sentence.
* sonnet-5-6-r4: not-applicable. There is no real-engine 0.1234567 timing case in SENTENCES.
* opus-5-5-r4: not-applicable. MeasuredSentence fixtures cover the ten spec examples, not the extra decimal failure
  path.
* opus-5-6-r4: not-applicable. The extra onset test concerns the path, not a long decimal.
* astra-r4: not-applicable. The real timing suite does not include a long-decimal regression.
* fable-r4: absent. startsOf catches RuntimeException and raises AssertionError with the sentence number, speed,
  reference or plugin side and flattened words.

### Case 32

Problem: The timing test can report a spurious sentence 5 failure by comparing two independent alignments even when the
words and samples are identical.

* Reported on fable-r4: `C2` in review-2026-12-25T013044Z-claude-opus-5-5.md
* sol-r4: present. The align lambda invokes starts separately for plugin and reference lists even when equal, then
  assertStart compares the results.
* sonnet-5-5-r4: present. differencesOfPiece makes two startsOf calls with no equal-input shortcut before comparing
  sentence 5.
* sonnet-5-6-r4: present. Each of the twelve sentence 5 renders calls startsBy separately for the same two transcripts;
  any outlying comparison counts.
* opus-5-5-r4: present. failedStartsOf computes plugin and reference in separate passes over the same AlignedPiece
  samples without checking equality of parts.
* opus-5-6-r4: present. wordsAwayFromTheReference calls startsOf twice even for identical groups. The wider search does
  not remove this self-comparison.
* astra-r4: present. differences calls startsInSeconds twice unconditionally on the same samples and applies the
  tolerance even for identical parts.
* fable-r4: absent. comparedWordsOf reuses reference when pluginParts == referenceParts. Only distinct transcripts
  require a second alignment.

### Case 33

Problem: The plan still describes two alignments for every piece after the test was changed to align equal transcripts
only once.

* Reported on fable-r4: `P2` in review-2026-12-25T013729Z-claude-opus-5-5.md
* sol-r4: not-applicable. The comparison still aligns both lists whenever a reference is supplied.
* sonnet-5-5-r4: not-applicable. The test still invokes the aligner separately for each side.
* sonnet-5-6-r4: not-applicable. Each comparison still makes one call per side regardless of transcript equality.
* opus-5-5-r4: not-applicable. Both passes still run for all measured pieces.
* opus-5-6-r4: not-applicable. The reference comparison does not reuse an alignment for identical inputs.
* astra-r4: not-applicable. The timing comparison has no single-alignment shortcut for identical parts.
* fable-r4: not-judged. The code and README describe reuse for identical parts, but the final plan is excluded.

### Case 34

Problem: The standalone-symbol regression nests speed, sentence and piece iteration inside the fixture callback rather
than separating case iteration from checking a piece.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Separate test methods choose the speed and assertSymbolCase handles the pieces and individual starts.
* sonnet-5-5-r4: absent. The callback now iterates only speeds and sentences. assertEveryWordHasAStart performs the
  piece loop and assertions.
* sonnet-5-6-r4: present. eachWordOfASentenceWithASymbolThatStandsAloneHasAStart nests SPEEDS.flatMap,
  SENTENCES_WITH_A_SYMBOL.flatMap and piecesOfWords.mapNotNull in the callback, including audio generation.
* opus-5-5-r4: absent. The fixture supplies each speed and wordsWithoutAStartOf handles the pieces of one sentence.
* opus-5-6-r4: absent. The speed and sentence iterations delegate the piece loop and missing-start checks to
  wordsWithoutAStart.
* astra-r4: absent. The shared fixture supplies the speed and the sentence loop delegates piece alignment to
  differences.
* fable-r4: absent. The nested speed and sentence iterations call failuresOfTheSymbol for piece-level work.

### Case 35

Problem: The plan's cut rule and test list still omit the change that keeps soft hyphens inside words.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The explicit SOFT_HYPHEN exception and test are visible, but their inclusion in the plan is not.
* sonnet-5-5-r4: not-judged. The test and LETTER comment mention the retained soft hyphen. The plan is excluded from the
  diff.
* sonnet-5-6-r4: not-judged. The soft-hyphen assertion is visible but the corresponding task description is unavailable.
* opus-5-5-r4: not-judged. The code preserves the format character; the plan's text and test list are omitted.
* opus-5-6-r4: not-judged. The run pattern does not establish how the omitted plan describes cuts.
* astra-r4: not-judged. The modifier rule and its tests are present, but not the plan that describes them.
* fable-r4: not-judged. The run class retains soft hyphens, but the material lacks the plan's rule and test cases.

### Case 36

Problem: The timing test mutates an anchor flag inside a filter predicate and relies on that state carrying across
pieces in order.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. assertCase computes firstOffset once and compares each word's source position against it.
* sonnet-5-5-r4: absent. differencesOf computes a global anchor and piece offsets with runningFold, then uses a local
  index and weight in a stateless filter.
* sonnet-5-6-r4: absent. wordsOff finds the first compared word once and passes starts.drop(first) to the comparison.
* opus-5-5-r4: absent. failedStartsOf uses indexOfFirst and a range from that index, with no mutable predicate.
* opus-5-6-r4: absent. dropWhile selects the suffix of the flattened comparison list without an external flag.
* astra-r4: absent. differences computes an index on the flattened word list and iterates a fixed range.
* fable-r4: absent. failuresOfTheTimes selects words.drop(first) after locating the anchor by index.

### Case 37

Problem: The README's sentence about a separate thread appears to refer to misplacing later words over a path rather
than performing alignment.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. Alignment is the grammatical subject of the thread sentence.
* sonnet-5-5-r4: absent. The threading sentence now immediately follows the description of alignment, before the new
  path discussion.
* sonnet-5-6-r4: absent. The threading sentence names the plugin and the action of aligning.
* opus-5-5-r4: absent. The threading sentence directly follows the description of finding word starts, before the path
  explanation.
* opus-5-6-r4: absent. The README explicitly identifies alignment as the work on a separate thread.
* astra-r4: absent. The sentence explicitly says the plugin aligns on a thread of its own.
* fable-r4: absent. The sentence explicitly says it aligns, rather than referring to an earlier action with does so.

### Case 38

Problem: An apostrophe test name claims to check digits although the examples contain only letters and apostrophes, and
the straight-apostrophe assertion is repeated.

* Reported on sonnet-5-5-r4: `C4` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. Don't appears in the general word test, not a test claiming digit coverage.
* sonnet-5-5-r4: absent. anApostropheBetweenTwoLettersKeepsTheWordWhole now checks only the curly contraction and makes
  no claim about digits.
* sonnet-5-6-r4: absent. The single straight contraction assertion is in the general word test, with no misleading digit
  claim.
* opus-5-5-r4: absent. The straight contraction is repeated, but the dedicated test accurately names an apostrophe
  between letters, not digits.
* opus-5-6-r4: absent. There is no digit-named apostrophe test or duplicate contraction assertion.
* astra-r4: absent. The contraction examples appear together in the general splitting test with no claim about digits.
* fable-r4: absent. The dedicated test names two letters and checks the curly form, separate from the straight form.

### Case 39

Problem: The scale table includes an unreachable quintillion entry beyond the 18-digit limit and misdescribes the groups
it contains.

* Reported on sonnet-5-5-r4: `C5` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. THOUSANDS contains five non-unit scales ending at quadrillion; the highest is exercised by an 18-digit
  test.
* sonnet-5-5-r4: absent. SCALES stops at quadrillion and its comment now explains the lowest unnamed group and six-group
  maximum.
* sonnet-5-6-r4: absent. SCALES runs from quadrillion down to thousand, with the final unscaled group handled
  separately.
* opus-5-5-r4: absent. The highest scale is 10 to the power 15, reachable within 18 digits.
* opus-5-6-r4: absent. The six group names end at quadrillion and the comment specifies ordering from the last group.
* astra-r4: absent. SCALES contains six entries through quadrillion and directly determines the digit limit.
* fable-r4: absent. GROUP_NAMES has six entries including the unscaled group, all reachable within 18 digits.

## Variant sol-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r4
* Last commit: b847e5473f855cb798adcbfb3219fff2b2cb8968
* Letter: E
* Total: 8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2360 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 4.3 |
| checks | true | 10 |
| tokens | 18943258 | 7.2 |
| cost | 5.658945 | 7.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The README and tests cover the required
expansions and two-speed comparisons, and the symbol tests explicitly verify that '=' and '+' remain words. R4 is
incomplete: LETTER_RUN preserves soft hyphens but splits 'restart' with U+200B after 're', which the previous whitespace
and punctuation rules kept whole.

The code is easy to read and to change, and its tests are to the point: Named regex components, focused number helpers
and checks for missing reference keys make the intended behavior clear. The timing tests pass a repeated function type
returning a pair of nullable alignments through several helpers and use a null argument to select symbol mode, which
complicates the test flow.

The change follows the conventions of the code around it, in its code and in its tests: The code keeps the existing
partsOf signature, Locale.ROOT, JUnit assertions and model-gated resource handling. The ErrorCollector rule and nested
alignment callback introduce a different test structure from the adjacent real-aligner tests that call named helpers
directly.


## Variant sonnet-5-5-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r4
* Last commit: d30d89befc3a194dccf6d560d76027ac04225558
* Letter: G
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2112 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13611663 | 10 |
| cost | 4.432734 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff confines the fix to aligner
words, describes it in the README and checks the specified suffixes and symbol starts on real audio at both speeds. The
lowercase-to-uppercase rule in cutAtCapitals also cuts pH into two parts in otherwise plain prose, an exception to R4.

The code is easy to read and to change, and its tests are to the point: The number conversion and separate symbol checks
are straightforward, and timing failures identify the sentence, speed and word. The runningFold offsets and conversion
back to piece-relative indices complicate the suffix comparison, and the path reference is duplicated in two fixtures.

The change follows the conventions of the code around it, in its code and in its tests: The change preserves the
existing JUnit style, locale-independent lowercasing and model-gated use blocks. The generic result of
withRealEngineAndAligner is unused by either suite, and the new symbol assertion uses a force unwrap where the
surrounding tests use checkNotNull.


## Variant sonnet-5-6-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r4
* Last commit: 0392811864f72ccc9bf2f39e3b0ae7f6db7b438f
* Letter: C
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3572 | 5.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 17897521 | 7.6 |
| cost | 5.978992 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff documents and tests the
requested word expansions, compares all specified suffixes on the same audio at both speeds and repeats the variable
fifth case to catch the original fault. CAPITAL_OF_A_JOINED_NAME still splits pH in otherwise ordinary prose, so the R4
preservation rule is not universal.

The code is easy to read and to change, and its tests are to the point: The number helpers have clear responsibilities,
and the tests pin down the quarter-second boundary and missing plugin starts. The run expression combines several
parsing rules in one dense pattern, and the symbol test nests speed, sentence, piece and failure mapping inside the
engine callback.

The change follows the conventions of the code around it, in its code and in its tests: The extraction preserves the
existing lowercase convention, model-gated JUnit setup, sample-based assertions and placement of the path test beside
the first-part test. The deeply nested flatMap chains in the new real-model tests depart from the project's
shallow-function rule.


## Variant opus-5-5-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r4
* Last commit: c847e44366f745e1ccbe57c870bce900d92a37e2
* Letter: B
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2861 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 18130558 | 7.5 |
| cost | 7.784083 | 5.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The implementation supplies the
specified expansions without changing speech or highlight ranges, and the README and both levels of regression tests
cover the requested cases. The unconditional lowercase-to-uppercase cut in isStartOfANamePart also splits pH in plain
prose, contrary to R4.

The code is easy to read and to change, and its tests are to the point: The tests separate symbol coverage from timing
comparisons and report the word, sentence and speed. The scanner passes offsets through several Pair-returning helpers
and converts text to code-point arrays even after excluding supplementary characters, making the rules harder to trace
than necessary.

The change follows the conventions of the code around it, in its code and in its tests: The code retains Locale.ROOT,
descriptive JUnit names, model assumptions and scoped resource management. The new timing suite repeats the engine and
aligner nesting and speed selection from RealAlignerTest, and several helper comments restate their signatures.


## Variant opus-5-6-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r4
* Last commit: 50aaed0c85340f46c977569921d9eca4d3630017
* Letter: D
* Total: 7.6
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3832 | 5.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 14045819 | 9.7 |
| cost | 7.215614 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requested expansion, documentation
and two-speed checks are present, but ForcedWordAligner also widens the search and retry beams for every piece,
including the reference alignment. This goes beyond changing the input words, and the added 6.42-second target for
'covers' differs from the spec's reported 5.88-second reference by more than the tolerance.

The code is easy to read and to change, and its tests are to the point: The timing fixtures check that all reference
keys actually occur, and the symbol and suffix checks are clearly separated. The additional test compares fresh
synthesis to four fixed times from another measurement, and each of five test methods opens the real models again.

The change follows the conventions of the code around it, in its code and in its tests: The sherpa options stay in the
adapter that already owns them, and shared model assumptions, use blocks, named speeds and JUnit assertions fit the
surrounding tests. The fixed-time check's positional Triples and first-piece indexing are less explicit than the named
sentence fixtures used elsewhere in the suite.


## Variant astra-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r4
* Last commit: f49c65389716bc761ee0389570b7bfec1a91bd8b
* Letter: A
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2551 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 16666133 | 8.2 |
| cost | 8.172026 | 5.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff changes only the aligner's
input, documents the expansion and tests all ten references and both symbol sentences at both speeds, including a
separate first-part start check. R4 has an exception: NAME_BOUNDARY splits the ordinary technical term pH into p and h
even in prose with no joined name.

The code is easy to read and to change, and its tests are to the point: The number conversion is short, derives its
limit from the scale table and has good boundary tests. The nested lookaheads for plural acronyms are difficult to
modify, and differences unnecessarily requires a second successful alignment with 'equals' or 'plus' when only the
plugin's starts matter.

The change follows the conventions of the code around it, in its code and in its tests: The extraction keeps the partsOf
contract, the descriptive JUnit test names and the existing model checks and use blocks. The new path test uses
ungrouped sample counts and inferred list types where adjacent alignment tests use grouped literals and explicit
nullable Long lists.


## Variant fable-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r4
* Last commit: 32a122192a21d4b6ea479cbc86df49146ee056ef
* Letter: F
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3261 | 6.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 20010193 | 6.8 |
| cost | 12.003308 | 3.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The expansion protects prose terms such
as pH and PhD, preserves highlight grouping and covers the specified sentences and speeds. When the part lists match,
comparedWordsOf assigns the reference starts to the plugin, so the timing check cannot observe a discrepancy between
runs even though the diff documents such discrepancies.

The code is easy to read and to change, and its tests are to the point: The shared real-engine fixture and
sentence-specific error reporting are useful, and the tests explain the decimal and mixed-case heuristics.
START_OF_A_NAME packs several exceptions into one expression, and the timing test prints every word even when there are
no failures.

The change follows the conventions of the code around it, in its code and in its tests: The new files retain top-level
Kotlin functions, the existing punctuation and locale handling, descriptive JUnit names and the real-model skip and
cleanup pattern. The new number helpers expose a public surface despite being used only inside the alignment
implementation, and the two real suites repeat the speed list.

