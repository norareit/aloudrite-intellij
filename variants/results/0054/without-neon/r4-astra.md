# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-6-r4, astra-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | sonnet-5-6-r4, astra-r4 |
| 3 | 8.5 | opus-5-6-r4 |
| 4 | 8.4 | sonnet-5-5-r4 |
| 5 | 8.1 | sol-r4 |
| 6 | 7.9 | fable-r4 |
| 7 | 7.8 | opus-5-5-r4 |

## Without each criterion

* Without `time`: sonnet-5-6-r4 (differs from the recommended)
* Without `review-rounds`: sonnet-5-6-r4, astra-r4
* Without `open-findings`: sonnet-5-6-r4 (differs from the recommended)
* Without `checks`: sonnet-5-6-r4, astra-r4
* Without `tokens`: sonnet-5-6-r4 (differs from the recommended)
* Without `cost`: astra-r4 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: astra-r4 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r4, astra-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r4 (differs
  from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r4.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
* The variants were cut from: 58d6c12a807c7e22f6f2f3e9920788cc8c9a16fb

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
| 1 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 2 | yes | fable-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, sonnet-5-6-r4, sol-r4 | sonnet-5-5-r4, astra-r4 |
| 3 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 4 | no | fable-r4, sol-r4 | - |
| 5 | no | fable-r4 | sonnet-5-5-r4 |
| 6 | yes | fable-r4 | - |
| 7 | no | fable-r4 | - |
| 8 | no | astra-r4 | sol-r4, opus-5-6-r4, astra-r4 |
| 9 | no | astra-r4 | - |
| 10 | yes | astra-r4, sol-r4 | sol-r4, opus-5-6-r4 |
| 11 | yes | astra-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4 |
| 12 | yes | astra-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 13 | yes | sonnet-5-5-r4 | sol-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 14 | no | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4 | - |
| 15 | yes | sonnet-5-5-r4 | - |
| 16 | no | sonnet-5-5-r4, opus-5-5-r4 | - |
| 17 | no | sonnet-5-5-r4 | - |
| 18 | no | sonnet-5-5-r4 | - |
| 19 | no | sonnet-5-5-r4 | opus-5-5-r4, fable-r4 |
| 20 | yes | opus-5-5-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 21 | yes | opus-5-5-r4, opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 22 | yes | opus-5-5-r4 | - |
| 23 | yes | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, fable-r4 |
| 24 | yes | opus-5-5-r4 | - |
| 25 | yes | opus-5-5-r4 | - |
| 26 | no | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 27 | yes | opus-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4 |
| 28 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 29 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 30 | no | opus-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, fable-r4 |
| 31 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-6-r4, fable-r4 |
| 32 | no | sonnet-5-6-r4 | - |
| 33 | no | sol-r4 | - |
| 34 | no | sol-r4 | - |
| 35 | no | sol-r4 | - |
| 36 | no | sol-r4 | - |

### Case 1

Problem: Parent-directory paths such as ../x and ../../../../gradlew get multiple dot tokens where the voice says just
one.

* Reported on fable-r4: `S1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: present. spokenSymbolAt uses nextSymbolIsSpoken without excluding adjacent periods or repeated parent steps.
* sonnet-5-5-r4: present. isSaidDot accepts any spoken following symbol, including a dot already marked before the
  slash.
* sonnet-5-6-r4: present. isSaidDot accepts isNextSaid for both dots before /, and wordsOfTokens emits each.
* opus-5-5-r4: present. isADotThatIsSaid returns isTheNextSaid for another symbol, so both periods before / are named.
* opus-5-6-r4: present. The reverse scan marks the dot before / and then the dot before that spoken dot, without a run
  limit.
* astra-r4: present. symbolNamesOf propagates nextIsSaid from the slash through both periods at every parent step.
* fable-r4: absent. isDotSaid rejects a dot before another dot, and withOneDotToARunOfSymbols keeps only one eligible
  dot across the slashes. Both paths are tested.

### Case 2

Problem: A detached full stop at a speech-piece boundary can be supplied as dot, including when a sentence cut leaves
trailing whitespace.

* Reported on fable-r4: `S2` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S2` in review-2026-12-25T205752Z-openai-gpt-6.2-sol.md
* sol-r4: absent. partsOfWord requires a strictly interior position in spokenExtent. Tests cover a leading dot and a
  spaced sentence ending, including the latter's alignment.
* sonnet-5-5-r4: present. isBlankAt rejects a missing character but accepts the trailing space in a piece ending in 'red
  . '. There is no check for further content, and the test for 'It is . here' expects dot.
* sonnet-5-6-r4: absent. isWhiteSpaceAt only counts spaces within the first-to-last nonblank range, excluding both ends
  and trailing spaces.
* opus-5-5-r4: absent. The after flag requires another word in the same piece, so a sentence-ending dot or a dot in a
  piece by itself cannot qualify even with trailing space.
* opus-5-6-r4: absent. The neighbors must be whitespace and text.substring(end) must be nonblank. The tests cover
  paragraph, sentence and list endings.
* astra-r4: present. Both getOrNull checks use != false, so even a missing neighbor qualifies. There is no last-word
  guard.
* fable-r4: absent. The caller requires real whitespace on both sides and another word in the piece. Tests include a
  final dot with and without a following sentence.

### Case 3

Problem: The spelling probe treats ordinal suffixes such as nd, rd and th as independent names, splitting the previous
parts of 2nd, 3rd and 4th into letters.

* Reported on fable-r4: `S3` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfRun handles the digits and suffix separately, and wordsOfJoinedName tests the suffix in
  isolation.
* sonnet-5-5-r4: present. wordsOfTokens passes only the letter token to wordsOfLetters, so the two-letter suffix gets
  the standalone spelling test.
* sonnet-5-6-r4: present. wordsOfRun passes the suffix as a name on its own; the contextual phoneme query has no
  preceding number.
* opus-5-5-r4: present. wordsOfToken discards the preceding number when asking about a letter run. The extra letter
  check does not distinguish an ordinal suffix from a spelled name.
* opus-5-6-r4: present. After expanding the number, wordsOfLetters checks the suffix alone with canBeSpelledOut and
  isSpelledOut.
* astra-r4: present. The numeric token and following run are processed independently. spellingOf tests nd, rd or th
  without the number.
* fable-r4: absent. numberBefore is passed with the first name after a number. The real spelling tests reject the
  ordinal endings with their numbers and still accept FA in 2FA.

### Case 4

Problem: The product diff also includes the two unrelated orchestration definitions variants/build-opus-sol.json and
variants/build-sol-opus.json.

* Reported on fable-r4: `P1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `P2` in review-2026-12-25T205752Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `P2` in review-2026-12-25T210757Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The diff includes measurement changes but no orchestration definitions.
* sonnet-5-5-r4: absent. Neither orchestration JSON file appears among the changed paths.
* sonnet-5-6-r4: absent. The diff contains neither of the two setup files.
* opus-5-5-r4: absent. The supplied changes do not include either runner definition.
* opus-5-6-r4: absent. No variants/ configuration is added or modified in the diff.
* astra-r4: absent. The diff includes no files under variants/.
* fable-r4: absent. Neither runner definition is in the supplied diff.

### Case 5

Problem: Documentation attributes the same pronunciation to different comparison pairs instead of distinguishing greater
or equal, less or equal and not equals.

* Reported on fable-r4: `C1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The shared README statement concerns standalone alignment only, not the sounds of the operators.
* sonnet-5-5-r4: present. The README lists three operators but gives only 'greater or equal' and 'not equals' for them,
  leaving <= grouped under the wrong descriptions.
* sonnet-5-6-r4: absent. The README describes the unknown-word treatment without claiming identical pronunciations.
* opus-5-5-r4: absent. The README uses 'greater or equal' as an example and the source explicitly assigns it to >= and
  'not equals' to !=.
* opus-5-6-r4: absent. The README and source say the pairs are spoken in one breath without assigning a common phrase.
* astra-r4: absent. The README groups the pairs by their alignment treatment, not by a purported shared pronunciation.
* fable-r4: absent. Both the README and the pair comment list all three pronunciations in order.

### Case 6

Problem: An earlier silent period in a symbol run suppresses a later spoken dot before a filename or extension, as in
file.-.txt and dir.-/.git.

* Reported on fable-r4: `S4` in review-2026-12-25T223836Z-openai-gpt-6.2-sol.md
* sol-r4: absent. spokenSymbolAt recognizes the later dot from its following letter, without any run-wide suppression.
* sonnet-5-5-r4: absent. isSaidDot accepts the later dot before a letter run and does not consult previous dots in the
  run.
* sonnet-5-6-r4: absent. isSaidDot checks the next run and the single-letter exception, not whether an earlier period
  occurred.
* opus-5-5-r4: absent. The later period qualifies before Token.Letters independently of any earlier period.
* opus-5-6-r4: absent. The right-to-left scan accepts the later dot before letters without tracking earlier periods.
* astra-r4: absent. The decision before txt or git depends on the neighboring tokens, with no veto from an earlier
  silent period.
* fable-r4: absent. Only a dot with said[place] set consumes the run's allowance. Both counterexamples have regression
  assertions.

### Case 7

Problem: The symbol-context comment says a piece edge counts as whitespace even though the caller now requires actual
whitespace.

* Reported on fable-r4: `C2` in review-2026-12-25T223836Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The piece comment notes that trailing space does not turn a full stop into dot, consistent with
  spokenExtent.
* sonnet-5-5-r4: absent. The edge comment correctly distinguishes an absent character from real whitespace in
  isBlankBefore and isBlankAt.
* sonnet-5-6-r4: absent. WhiteSpaceBeside documents that whitespace outside the nonblank extent does not count.
* opus-5-5-r4: absent. WhiteSpaceAround documents the actual asymmetric rule: the start may count, but a word must
  follow the space on the right.
* opus-5-6-r4: absent. The comment on isBetweenWhiteSpace explicitly excludes trailing whitespace, matching its suffix
  check.
* astra-r4: not-applicable. There is no such symbol-context field or comment, and the caller still treats missing
  neighbors as spaces.
* fable-r4: absent. The isPartBetweenWhiteSpace comment explicitly excludes a piece edge and requires a subsequent word.

### Case 8

Problem: The parts tests omit the terminal-period case 1.13.8., leaving the path after a version number untested.

* Reported on astra-r4: `P1` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: present. The dot test checks index. and e.g. but not a period after the numeric version.
* sonnet-5-5-r4: absent. The negative dot test includes 1.13.8. and expects no final dot token.
* sonnet-5-6-r4: absent. The dot rule test passes 1.13.8. to assertParts and expects only the version words.
* opus-5-5-r4: absent. AlignerWordsTest explicitly asserts the parts of 1.13.8. without a trailing dot word.
* opus-5-6-r4: present. The terminal-dot assertions do not include 1.13.8.; the version in the timing test is followed
  by a space.
* astra-r4: present. dotsDependOnTheNextSoundAndSingleLetters checks index. but not 1.13.8.; the timing sentence has no
  final period on the version.
* fable-r4: absent. The dot test asserts 'one point thirteen point eight' for 1.13.8. with the final period.

### Case 9

Problem: A dot in the middle of a whitespace-containing highlight word inherits the outer word's whitespace flag and can
be dropped despite its own surrounding spaces.

* Reported on astra-r4: `P2` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: absent. partsOfWord computes the actual piece offsets and neighboring characters for each nonblank part.
* sonnet-5-5-r4: absent. isInTheMiddle is ORed into the whitespace flag passed to spokenWordsOf.
* sonnet-5-6-r4: absent. besideThePart sets both sides for an interior index even if neither outer edge is blank.
* opus-5-5-r4: absent. Both sides are derived separately from the part index and WhiteSpaceAround, so an interior part
  has both spaces.
* opus-5-6-r4: absent. insideTheWord makes an interior part eligible regardless of the outer flag.
* astra-r4: absent. insideWord overrides the outer flag for interior parts, and the quoted-word regression exercises
  this.
* fable-r4: absent. partsOf explicitly treats a part at neither end as surrounded by spaces, with an assertion for 'a .
  b' and a false outer flag.

### Case 10

Problem: Rewriting AlignerWords removes explanations the code cannot convey, including the zero weight of silent
punctuation in the estimate and why the aligner needs expansions and unknown-word intervals.

* Reported on astra-r4: `C1` in review-2026-12-25T214420Z-claude-opus-5-5.md
* Reported on sol-r4: `C1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: present. The ifEmpty comment restores the zero-weight link, but the diff still deletes why a whole path or
  number displaces later words and the explanation of the fraction and invisible-character cases.
* sonnet-5-5-r4: absent. The parts and fallback comments preserve the estimate link, placement rationale, lexicon check
  and examples.
* sonnet-5-6-r4: absent. The comments still connect punctuation to the estimate and explain whole-path timing, missing
  intervals and the fallback examples.
* opus-5-5-r4: absent. The comments explain early placement, silent punctuation's zero weight and the reason for using a
  word absent from the lexicon.
* opus-5-6-r4: present. The new partsOf comment says silent punctuation is never shown by alignment but removes the
  connection to weight zero in the estimate.
* astra-r4: absent. The plain-values header and comments on expansion, zero weight, reserved intervals, the lexicon test
  and nonpunctuation fallbacks are present.
* fable-r4: absent. The comments retain the weight-zero link, early placement after whole paths, lexicon test, and
  fraction and invisible-character fallback.

### Case 11

Problem: The piece-alignment helper relies on unchecked input assumptions: it can cast a non-word segment to Words or
use a failed ordered word search as an offset.

* Reported on astra-r4: `C2` in review-2026-12-25T214420Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. The helper casts after checking only that the word list is nonempty and passes an unchecked search
  offset to partsOfWord.
* sonnet-5-5-r4: absent. The cast is safe, and the code guards both the cursor update and the whitespace lookups with
  start >= 0.
* sonnet-5-6-r4: present. The production signature now takes text and words, removing the silence cast, but it still
  uses an unchecked indexOf result to set end and determine both edges.
* opus-5-5-r4: present. Silence is handled safely, but a failed indexOf still updates from and can lead to text[start -
  1] with a negative index.
* opus-5-6-r4: present. The empty-words check is not a type check before as Words, and the code uses indexOf without
  guarding -1.
* astra-r4: absent. require checks both the spoken type and each ordered search before the offsets are used. Both errors
  have tests.
* fable-r4: absent. A safe cast returns an empty list for silence, and check(start >= 0) guards every lookup.

### Case 12

Problem: Splitting mixed-case names at capitals before probing the whole run loses spelled letters in names such as
NVMe.

* Reported on astra-r4: `S1` in review-2026-12-25T215803Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfJoinedName tests only split names, not the original run containing the internal capital
  boundary.
* sonnet-5-5-r4: present. wordsOfLetters probes each piece after the capital split, never NVMe as a whole.
* sonnet-5-6-r4: present. wordsOfRun calls wordsOfName only on the capital-split fragments.
* opus-5-5-r4: present. The phoneme checks receive only names produced by run.split, so they cannot recognize whole-run
  spelling across that boundary.
* opus-5-6-r4: present. wordsOfLetters splits before canBeSpelledOut and isSpelledOut, leaving Me as a separate
  candidate.
* astra-r4: absent. For multiple parts, wordsOfLetters tries spellingOf(run) first. A real eSpeak test expects n, v, m,
  e through the piece path.
* fable-r4: present. wordsOfToken splits at CAPITAL_OF_A_JOINED_NAME and passes only the resulting names to wordsOfName.

### Case 13

Problem: A genuinely spelled uppercase name such as EG is rejected when its contextual dotted reference E.G. expands to
'for example' instead of letter names.

* Reported on sonnet-5-5-r4: `S1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: present. The contextual dotted form is the sole spelling reference, with no fallback when it expands.
* sonnet-5-5-r4: absent. The probe also tries E-G when the dotted form differs, and the real spelling test includes
  uppercase EG.
* sonnet-5-6-r4: absent. The dotted sequence is queried alone, not before 'is here', and its sounds are sought in the
  contextual name.
* opus-5-5-r4: present. asWritten != asLetters returns false before isolated letters can be considered, so expanded E.G.
  still vetoes EG.
* opus-5-6-r4: present. The only reference is 'the E.G. is here' and equality is required after removing stress.
* astra-r4: present. soundsOf compares EG only to contextual E.G.; a mismatch ends the check.
* fable-r4: present. For a name without a preceding number the sole comparison is against dotted capitals in the same
  lowercase sentence.

### Case 14

Problem: The plan marks the new section's before-and-after alignment shares as verified even though the measurement
excluded those pieces.

* Reported on sonnet-5-5-r4: `P1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `P1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The new grouping and reporting code shows capability, not the checklist wording or the shares
  actually obtained.
* sonnet-5-5-r4: not-judged. The diff excludes the plan and record, so the claimed measurement cannot be compared with
  the run.
* sonnet-5-6-r4: not-judged. No verification checkbox or actual measurement report is visible.
* opus-5-5-r4: not-judged. The timing tests do not establish what the plan checked off or which pieces a separate
  measurement included.
* opus-5-6-r4: not-judged. The plan and the account of the measured shares are outside the supplied diff.
* astra-r4: not-judged. Neither the completed plan nor the section-level run results are supplied.
* fable-r4: not-judged. The verification checklist and measurement output are not in the diff.

### Case 15

Problem: The aligner and spelling classifier independently encode the same eligibility rule of at least two characters,
all letters.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: absent. canBeSpelled is the sole definition used by wordsOfJoinedName and isSpelledOut.
* sonnet-5-5-r4: absent. The code-point count and letter check are defined once in isAName and reused at both
  boundaries.
* sonnet-5-6-r4: absent. wordsOfName and isSpelledOut both use canBeSpelledOut.
* opus-5-5-r4: absent. Both wordsOfLetters and the classifier delegate eligibility to isAName.
* opus-5-6-r4: absent. canBeSpelledOut holds the predicate; the phoneme comparator does not repeat it.
* astra-r4: absent. spellingOf and isSpelledOut share canBeSpelled.
* fable-r4: absent. Both call sites use the same canBeSpelledOut predicate.

### Case 16

Problem: The plan still describes superseded symbol rules and spelling probes, in particular an inaccurate number of
eSpeak calls after the fixes.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-25T210256Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P2` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `P2` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The supplied material does not show the plan's current approach or cost statements.
* sonnet-5-5-r4: not-judged. The hyphen fallback is visible, but the plan's account of when it costs a third call is
  not.
* sonnet-5-6-r4: not-judged. The implementation is available but not the plan or any superseding tasks.
* opus-5-5-r4: not-judged. The symbol checks and per-letter calls are visible, but the plan's description of them is
  not.
* opus-5-6-r4: not-judged. The diff cannot establish what the plan says about digit recognition or probe cost.
* astra-r4: not-judged. There is no plan text to check against the implemented rules.
* fable-r4: not-judged. The code shows the probes but the plan's cost and edge descriptions are excluded.

### Case 17

Problem: The lone-dot decision is placed in AlignerWords contrary to the plan's assignment of the whole symbol decision
to SpokenSymbols.

* Reported on sonnet-5-5-r4: `P3` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The part == "." decision lives in SpokenSymbols.spokenSymbolAt.
* sonnet-5-5-r4: absent. SpokenSymbols.isSaid now handles the lone DOT using isBetweenWhiteSpace.
* sonnet-5-6-r4: absent. SpokenSymbols.isSaidSymbol applies both whitespace flags to a one-token dot.
* opus-5-5-r4: absent. symbolIsSaid in SpokenSymbols decides the lone-dot case using SymbolPlace.
* opus-5-6-r4: absent. The tokens.size == 1 dot branch is in SpokenSymbols.isSaid.
* astra-r4: absent. The standalone-dot branch of isSaid is in SpokenSymbols, not AlignerWords.
* fable-r4: absent. SpokenSymbols.isDotSaid handles the case with no tokens on either side.

### Case 18

Problem: The rule for naming a dot is split between two production modules, each identifying the period separately for
standalone and embedded cases.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The spokenSymbolAt period branch decides both cases; the tokenizer only provides context.
* sonnet-5-5-r4: absent. DOT and the standalone and embedded rules are all in SpokenSymbols; AlignerWords supplies a
  whitespace flag.
* sonnet-5-6-r4: absent. SpokenSymbols contains both the one-token branch and isSaidDot.
* opus-5-5-r4: absent. Both the standalone check and isADotThatIsSaid are in SpokenSymbols.
* opus-5-6-r4: absent. The dot entry in SpokenSymbols.isSaid handles both cases, with no separate lone-dot constant in
  AlignerWords.
* astra-r4: absent. The two dot cases are branches of the same symbol decision in SpokenSymbols.
* fable-r4: absent. SpokenSymbols owns both isDotSaid and run suppression. AlignerWords provides generic context.

### Case 19

Problem: Two parts tests repeat the same no-parts assertions for a standalone dash and ellipsis.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The existing punctuation-only test is extended with underscore rather than duplicated.
* sonnet-5-5-r4: absent. The old punctuation test is removed and a single standalone-punctuation test checks -, _ and
  ... .
* sonnet-5-6-r4: absent. The punctuation-only test checks dash and ellipsis, and the additional assertion is for
  underscore.
* opus-5-5-r4: present. aWordOfPunctuationOnlyHasNoParts checks - and ..., then the standalone silent punctuation loop
  checks both again.
* opus-5-6-r4: absent. One punctuation loop covers all three inputs rather than retaining a separate dash and ellipsis
  test.
* astra-r4: absent. aSilentDashAndAnEllipsisHaveNoParts covers both; the other silent-symbol test adds underscore
  without repeating them.
* fable-r4: present. aWordOfPunctuationOnlyHasNoParts checks - and ..., and aWordOfPunctuationThatIsNotSaidHasNoParts
  repeats both in its loop.

### Case 20

Problem: Matching a lowercase abbreviation such as eg to its dotted expansion is taken as proof of spelling even when
both forms mean 'for example' rather than the letters.

* Reported on opus-5-5-r4: `S1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. The same lowercase frame surrounds the name and dotted capitals, and matching nonblank expansions are
  accepted.
* sonnet-5-5-r4: present. joinedLetters.any accepts the dotted match immediately. The hyphen fallback helps a mismatch,
  not a shared expansion.
* sonnet-5-6-r4: absent. The dotted letters are queried alone, and both stand-in and real eSpeak tests reject eg.
* opus-5-5-r4: absent. A contextual match must also resemble the isolated letter sounds. A real eSpeak test explicitly
  rejects lowercase eg.
* opus-5-6-r4: present. ofTheName and ofItsLetters are both contextual, and equality after removing stress is the sole
  positive criterion.
* astra-r4: present. soundsOf compares both forms in the same frame and accepts any nonempty equality, including
  matching expansions.
* fable-r4: present. With no number, equal nonempty contextual pronunciations of eg and E.G. suffice; the reference is
  not checked for actual letter sounds.

### Case 21

Problem: The exclamation rule misses non-ASCII digits, including supplementary decimal digits separated into another
highlight word.

* Reported on opus-5-5-r4: `S3` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-25T215532Z-openai-gpt-6.2-sol.md
* sol-r4: present. spokenSymbolAt checks the following Char within part against the ASCII digit range.
* sonnet-5-5-r4: present. The ! rule accepts only a number token or a letter run. Other digits are not ASCII number
  tokens, and there is no cross-word lookahead.
* sonnet-5-6-r4: present. isNumber tests only the ASCII range and isSaidSymbol only sees tokens within the part.
* opus-5-5-r4: present. Char.isDigit covers BMP symbol tokens, but the next token must be in the same part. No following
  code point is read across a word boundary.
* opus-5-6-r4: present. after.first().isDigit() fixes BMP digits but inspects only one UTF-16 unit in the same part, not
  an adjacent supplementary digit.
* astra-r4: present. The only digit test for ! is membership in '0'..'9' on the next token's first character.
* fable-r4: present. The ! branch uses isAsciiDigit on a Char within the current part.

### Case 22

Problem: The symbol decision takes an arbitrary token list and index and casts that token to Symbol without its
signature guaranteeing that type.

* Reported on opus-5-5-r4: `C1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: absent. spokenSymbolAt reads a character and returns early for a missing table entry; it does not assume a
  token subtype.
* sonnet-5-5-r4: absent. The caller safely filters with as? Token.Symbol and passes the code point to isSaid.
* sonnet-5-6-r4: not-applicable. isSaidSymbol accepts string tokens and can return false for any non-symbol without a
  subtype cast.
* opus-5-5-r4: absent. The caller narrows to Token.Symbol and passes its character and SymbolPlace; the decision makes
  no unchecked current-token cast.
* opus-5-6-r4: not-applicable. The tokens are strings and the decision uses a string switch, with no Symbol subtype to
  cast to.
* astra-r4: absent. singleOrNull and a table lookup precede isSaid, which takes a Char and its neighbors.
* fable-r4: absent. isSaid receives SymbolInItsPart containing a symbol character and context, not a token to downcast.

### Case 23

Problem: The new whitespace lookup reimplements the segmenter's union of Character.isWhitespace and
Character.isSpaceChar instead of using a shared or standard predicate.

* Reported on opus-5-5-r4: `C2` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: present. The edge checks use isWhitespace, but the new NON_WHITE_SPACE regex separately encodes the same union
  of javaWhitespace and Unicode separator categories for the part lookup.
* sonnet-5-5-r4: present. isBlank spells out the two Character checks even though its comment identifies the equivalent
  Kotlin predicate.
* sonnet-5-6-r4: present. The new isBlank(Char) explicitly combines isWhitespace and isSpaceChar to duplicate
  ReadingSegments.
* opus-5-5-r4: absent. The two neighboring characters use Char.isWhitespace directly.
* opus-5-6-r4: absent. isWhiteSpaceAt delegates to Char.isWhitespace and the remaining-content check uses isNotBlank.
* astra-r4: absent. The neighboring characters are checked with Kotlin isWhitespace().
* fable-r4: present. The new isBlank explicitly combines both Character predicates and comments that this matches
  ReadingSegments.

### Case 24

Problem: Checking separately pronounced letters too strictly rejects spelled names such as SCSS and NK when sounds merge
or change where letters meet.

* Reported on opus-5-5-r4: `S4` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. The dotted letters are spoken together in the same context as the candidate; no isolated
  phonemes are concatenated.
* sonnet-5-5-r4: not-applicable. Both alternatives pronounce a complete sequence, not each letter separately.
* sonnet-5-6-r4: not-applicable. The entire dotted sequence is pronounced in one call, not assembled from independent
  pronunciations at each boundary.
* opus-5-5-r4: absent. The comparison permits up to letters.size - 1 edits after joining. Tests cover shared and changed
  sounds, including real SCSS and NK.
* opus-5-6-r4: not-applicable. Only complete contextual pronunciations are compared; there is no per-letter
  normalization step.
* astra-r4: not-applicable. The code compares two complete phrases and never joins isolated letter phonemes.
* fable-r4: not-applicable. The reference is the whole dotted sequence in context, with no separately pronounced letter
  check.

### Case 25

Problem: A fix commit combines independent type and whitespace refactoring with behavior changes.

* Reported on opus-5-5-r4: `C3` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The patch shows the final tree changes, not the contents of individual commits.
* sonnet-5-5-r4: not-judged. The aggregate patch cannot show which refactorings landed with behavior changes.
* sonnet-5-6-r4: not-judged. The final diff does not establish how the edits were grouped into commits.
* opus-5-5-r4: not-judged. The individual fix commit is not supplied, only the cumulative result.
* opus-5-6-r4: not-judged. There is no per-commit history in the supplied patch.
* astra-r4: not-judged. The changes cannot be assigned to separate commits from this diff.
* fable-r4: not-judged. The cumulative diff has no individual commit boundaries.

### Case 26

Problem: Plural forms such as APIs, URLs and PRs are sent as one word when the voice spells the base name and adds a
plural sound.

* Reported on opus-5-5-r4: `S5` in review-2026-12-25T220703Z-claude-opus-5-5.md
* sol-r4: present. wordsOfJoinedName retains URLs as one candidate and compares against all four letter names.
* sonnet-5-5-r4: present. Both dotted and hyphenated references include the final S as a letter, not the plural sound.
* sonnet-5-6-r4: present. The required sequence includes the full letter name S; there is no fallback for the singular
  letters plus a plural ending.
* opus-5-5-r4: present. The full-name comparison requires the dotted form including S to match before the edit allowance
  is applied.
* opus-5-6-r4: present. The split explicitly preserves the s of URLs, and only the complete plural is compared with
  spelled letters.
* astra-r4: present. The whole-name and split paths both keep the plural suffix attached, with no separate probe of the
  singular.
* fable-r4: present. The capital split keeps plural s and the probe compares the entire name to letters ending in S,
  never the base name.

### Case 27

Problem: The two timing suites independently encode comparison words and pronunciation mappings for identical
research-path and setting sentences.

* Reported on opus-5-6-r4: `C1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* sol-r4: absent. SYMBOL_SENTENCES takes the first three cases directly from REFERENCED_SENTENCES at indices 0, 8 and 4.
* sonnet-5-5-r4: present. The two unit lists build separate ReferencedSentence objects and maps, including the repeated
  setting override. Sharing WORDS_OF_THE_PATH alone does not share the mappings.
* sonnet-5-6-r4: present. Both unit lists independently construct the path and setting references, repeating the
  comparison words and setting map.
* opus-5-5-r4: present. SENTENCES_WITH_SPOKEN_SYMBOLS restates the two path references and setting reference from
  REFERENCED_SENTENCES, including their comparison words.
* opus-5-6-r4: absent. The 0053 group reuses entries 0, 2 and 1 of REFERENCED_SENTENCES_WITH_SPOKEN_SYMBOLS.
* astra-r4: absent. SPOKEN_SYMBOLS reuses REFERENCED_SENTENCES entries 0, 8 and 4.
* fable-r4: absent. Both groups reuse the same named ReferencedSentence values for the path in code, the prose path and
  the setting.

### Case 28

Problem: The symbol table treats a colon inside a word as silent, so production alignment omits the spoken colon in
addresses, ratios and paths.

* Reported on opus-5-6-r4: `S3` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r4: `S3` in review-2026-12-25T221928Z-anthropic-claude-opus-5-5.md
* sol-r4: present. spokenSymbolAt returns an empty list for colon because SPOKEN_SYMBOLS does not include it.
* sonnet-5-5-r4: present. The production symbol map has no colon and the silent-symbol test includes it.
* sonnet-5-6-r4: present. The symbol table lacks colon and the embedded-symbol test expects no word for it.
* opus-5-5-r4: present. A colon is neither in SAID_EVERYWHERE nor a conditional case, and the tests expect it to
  disappear.
* opus-5-6-r4: present. The Windows-path reference includes colon, but WORDS_OF_THE_SYMBOLS and the production parts
  omit it.
* astra-r4: present. No colon entry exists in SYMBOL_NAMES, so symbolNamesOf skips it inside a word.
* fable-r4: present. NAMES_OF_SYMBOLS omits colon, and the embedded-symbol test explicitly drops it.

### Case 29

Problem: An ellipsis joined to the next word, as in Wait...what, produces spoken dot tokens even though the voice says
none.

* Reported on opus-5-6-r4: `S4` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r4: `S4` in review-2026-12-25T221928Z-anthropic-claude-opus-5-5.md
* sol-r4: present. The following letter makes the final period spoken, and nextSymbolIsSpoken propagates through the
  rest.
* sonnet-5-5-r4: present. isSaidDot accepts the final dot before a letter run, then each preceding dot before a spoken
  symbol.
* sonnet-5-6-r4: present. isRunOfLetters or isNextSaid succeeds for each of the three dots, and no single-letter
  exception applies.
* opus-5-5-r4: present. The reverse traversal marks all three periods through the letter and isTheNextSaid branches.
* opus-5-6-r4: present. startsWithALetter marks the last period and isTheNextSaid marks the preceding two; the code has
  no ellipsis exception.
* astra-r4: present. The last dot precedes a letter and nextIsSaid propagates that decision to both earlier dots.
* fable-r4: present. The run rule reduces the ellipsis to one dot, but its final period still qualifies before what. The
  required silent result is not reached.

### Case 30

Problem: The unit 0053 timing reference uses 'one point thirteen point eight' for 1.13.8 instead of the voice's 'one
point one three point eight'.

* Reported on opus-5-6-r4: `S5` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The version override in RealAlignerTimesTest now gives the fractional digits separately.
* sonnet-5-5-r4: present. The diff leaves the original 0053 version mapping untouched. The other patches against the
  same test base show it used thirteen.
* sonnet-5-6-r4: absent. The 0053 reference replaces 'thirteen' with the two digits 'one three'.
* opus-5-5-r4: present. There is no edit to the 1.13.8 mapping in the shared baseline, whose old line in the supplied
  diffs uses thirteen.
* opus-5-6-r4: absent. The version reference now says 'one point one three point eight' independently of the plugin's
  number expansion.
* astra-r4: absent. The timing reference explicitly replaces thirteen with one three.
* fable-r4: present. The version sentence remains in RealAlignerTimesTest without a change to the shared baseline's
  'thirteen' mapping, visible in the other diffs' removed lines.

### Case 31

Problem: The README describes unnamed standalone symbols as unknown words without distinguishing silent punctuation such
as -, _ and ... that receives no alignment word.

* Reported on sonnet-5-6-r4: `S3` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. The README limits the unknown-word rule to standalone symbols but still applies it to symbols with no
  spoken name without excluding silent punctuation.
* sonnet-5-5-r4: present. The standalone rule says a symbol that is not said receives the missing word, without
  excluding punctuation-only inputs.
* sonnet-5-6-r4: absent. The README explicitly distinguishes -, _ and ... from nonpunctuation such as <.
* opus-5-5-r4: absent. The README separately says other punctuation, including underscore, gets no word and describes
  the unknown-word case with <.
* opus-5-6-r4: present. The README gives an unqualified unknown-word rule for standalone symbols not said by name,
  omitting the punctuation exception.
* astra-r4: absent. The README only gives the specific example of a standalone symbol like < and the comparison pairs,
  without stating an unknown-word rule for all unnamed punctuation.
* fable-r4: present. The no-word explanation is confined to punctuation inside a word; the standalone fallback is stated
  for any symbol with no such name.

### Case 32

Problem: The WordAlignmentTest path-fixture task was added to the plan without logging why it was added in the unit
record.

* Reported on sonnet-5-6-r4: `P1` in review-2026-12-25T212439Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The fixture change cannot establish what was recorded about its purpose.
* sonnet-5-5-r4: not-judged. No task history or unit log accompanies the WordAlignmentTest diff.
* sonnet-5-6-r4: not-judged. The diff shows the changed expected start, not the record or when the plan gained the task.
* opus-5-5-r4: not-judged. Neither the plan addition nor the corresponding record entry is in the supplied changes.
* opus-5-6-r4: not-judged. The assertion update is visible but the unit's log is not.
* astra-r4: not-judged. The test edit does not show whether the reason for the task was logged.
* fable-r4: not-judged. The path assertion changes, but the plan and record are excluded.

### Case 33

Problem: The README does not clearly restrict the unknown-word treatment of < to the case where it stands alone, as
opposed to a<b.

* Reported on sol-r4: `S1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The sentence about < itself ends with 'when it stands alone'; comparison pairs are addressed
  separately.
* sonnet-5-5-r4: absent. The README specifies a symbol that stands alone before giving the < example.
* sonnet-5-6-r4: absent. The standalone condition governs both branches of the punctuation versus unknown-word
  explanation.
* opus-5-5-r4: absent. The standalone condition is in the clause introducing <, not just the comparison pairs.
* opus-5-6-r4: absent. The README identifies the subject as a symbol that stands alone and gives < as the example.
* astra-r4: absent. The phrase 'such as `<` standing alone' directly qualifies the symbol.
* fable-r4: absent. The subject of the fallback sentence is explicitly a symbol that stands alone, with < as the
  example.

### Case 34

Problem: The plan's file list omits the changes to HighlightFollowing.kt and HighlightFollowingTest.kt, and the
measurement task omits the corresponding README addition.

* Reported on sol-r4: `P1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The grouping files and README paragraph are visible, but the plan's file list and task wording are
  excluded.
* sonnet-5-5-r4: not-applicable. Neither HighlightFollowing.kt nor its test is changed.
* sonnet-5-6-r4: not-applicable. The two grouping files and the new section-specific measurement documentation are not
  part of this change.
* opus-5-5-r4: not-applicable. No split-word grouping or reporting feature changes the two named files.
* opus-5-6-r4: not-applicable. The diff changes the measurement's alignment call but not the grouping helper and test.
* astra-r4: not-applicable. The measurement caller is updated without the two grouping-file changes.
* fable-r4: not-applicable. There is no change to the grouping helper, its test or the measurement reporting
  documentation.

### Case 35

Problem: The reverse symbol traversal lacks a comment explaining that a dot's decision depends on the already computed
result for the following symbol.

* Reported on sol-r4: `C2` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment immediately before the loop says a dot needs to know whether the symbol to its right is
  spoken.
* sonnet-5-5-r4: absent. The wordsOfTokens comment explains why a dot needs the later decision.
* sonnet-5-6-r4: absent. The reverse scan comment explains that each symbol needs to know whether the next one is said.
* opus-5-5-r4: absent. The comment above saidSymbolsOf ties the reverse order to the following symbol's pronunciation.
* opus-5-6-r4: absent. placesOfTheSaidSymbols describes why a dot requires the right-hand result first.
* astra-r4: absent. symbolNamesOf explains that the following symbol must be settled first, using ./gradlew.
* fable-r4: absent. The comment above saidSymbolsOf explains the last-to-first order using the dot rule.

### Case 36

Problem: Production exposes a per-word partsOf helper used only by tests, all of which supply the same whitespace flag.

* Reported on sol-r4: `C3` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The per-word partsOf wrapper is now private to the test; production uses a private partsOfWord called
  by partsOfThePiece.
* sonnet-5-5-r4: absent. The piece helper calls partsOf with the result of its real text and whitespace lookups.
* sonnet-5-6-r4: absent. The production piece path calls partsOf with separately computed WhiteSpaceBeside flags.
* opus-5-5-r4: absent. partsOf is used by production with a WhiteSpaceAround value computed for each word.
* opus-5-6-r4: absent. The internal partsOf function is called from partsOfThePiece with isBetweenWhiteSpace's result.
* astra-r4: absent. Production passes the per-word betweenWhiteSpace result from partsOfThePiece to partsOf.
* fable-r4: absent. partsOfThePiece calls partsOf with a computed flag based on both neighbors and the word index.

## Variant sol-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r4
* Last commit: ca1189501cbe39341994ee486477e4f8f1796bf9
* Letter: G
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 10 | 6.4 |
| checks | true | 10 |
| tokens | 24476011 | 7.1 |
| cost | 6.313246 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the symbol table,
standalone and sentence-final dots, names beyond the spec and all eight same-audio comparisons at both speeds. It also
adds a sample-heading-specific grouping mode and new phoneme and duration reports beyond the requested fix and
regression tests.

The code is easy to read and to change, and its tests are to the point: Computing each part's actual offsets gives a
clear whitespace check, and the sample assertions preserve word boundaries. Both the tests and measurement code now
depend on literal Markdown headings, and the extra grouping and reporting paths make a sample edit capable of changing
how measurements are calculated.

The change follows the conventions of the code around it, in its code and in its tests: The change retains the existing
casing, number expansion, speech stand-ins and two-speed test harness. Reading a Markdown file in AlignerWordsTest and
replacing isolated HeardWord fixtures with parsed Markdown in WordAlignmentTest move those tests away from the
surrounding plain-value style.


## Variant sonnet-5-5-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r4
* Last commit: b177e2fe16a21bb13b74f56e39b243455761c71c
* Letter: C
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3342 | 6.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 9 | 7 |
| checks | true | 10 |
| tokens | 22550497 | 7.7 |
| cost | 6.602208 | 9.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbol table, comparison exceptions,
two-speed timing cases and extra eSpeak names are covered. The spelling check accepts a match to either dotted or
hyphenated text even when the dotted form expands to words rather than letters, and the sentence 6 reference includes
`colon` despite the spec's silent-colon rule.

The code is easy to read and to change, and its tests are to the point: The sealed token types and separate symbol rules
make the cases explicit, and the phoneme tests explain the alternate spelling probe. The timing suites duplicate three
complete cases, and flattening the eight sentence expectations loses evidence of which highlighted word owns each
expansion.

The change follows the conventions of the code around it, in its code and in its tests: The diff reuses
RUN_OF_LETTERS_OR_NUMBER, the capital and number helpers, the stand-in reading flow and the same-audio JUnit checks. The
new comment saying punctuation-only words never have parts is out of step with the new standalone slash and ampersand
tests.


## Variant sonnet-5-6-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r4
* Last commit: 20461a6a063a3fd472d6e1b3cc7b31d031eee84f
* Letter: F
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3802 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 8.8 |
| checks | true | 10 |
| tokens | 21287519 | 8.2 |
| cost | 6.619136 | 9.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff preserves both sides of
whitespace, tests full stops and abbreviation expansions, and supplies hand-written references at both speeds without
changing production number readings. The R3 check still accepts letter sounds anywhere in the entire probe sentence
rather than establishing that they are the pronunciation of the name itself.

The code is easy to read and to change, and its tests are to the point: WhiteSpaceBeside makes the edge cases explicit,
and the tests explain why the dotted letters are pronounced alone. The tests repeat the shared timing sentences and
flatten the sentence-level parts, so a misplaced expansion could pass the text comparison.

The change follows the conventions of the code around it, in its code and in its tests: The code keeps the existing word
helpers, descriptive JUnit tests, stand-in injection and same-audio comparisons. The test-only partsOfTheSegment adapter
in RealEngineAndAligner introduces a second way to assemble the text and words that production passes separately.


## Variant opus-5-5-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r4
* Last commit: 550f9280d135198f07f1e46590f4f23d82557b8c
* Letter: D
* Total: 7.8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3142 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 7 | 8.8 |
| checks | true | 10 |
| tokens | 33202910 | 5.3 |
| cost | 12.375145 | 5.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests cover all eight sentences at
both speeds and distinguish expanded abbreviations from spelling without a name list. However, `start == 0` counts as
preceding whitespace for a standalone dot, and spelling requires a dotted rendering to match even when eSpeak expands
that rendering as an abbreviation.

The code is easy to read and to change, and its tests are to the point: The abbreviation and joined-sound tests give
useful examples, but the classifier makes a separate phoneme call per letter and computes edit distance against the
entire carrier sentence. Its global edit allowance does not enforce the stated rule of one change at each letter
boundary, making its decisions difficult to reason about.

The change follows the conventions of the code around it, in its code and in its tests: The typed token cases preserve
the existing run regex and number helpers, and the new tests use the established descriptive names, speech stand-ins and
model assumptions. The long bar-delimited sentence expectations are less direct than the surrounding list-based
assertions.


## Variant opus-5-6-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r4
* Last commit: 3a347b53ec1885aedc6becee553bd7cfb9ff0cc9
* Letter: E
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3162 | 7.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 9 | 7 |
| checks | true | 10 |
| tokens | 17965363 | 9.7 |
| cost | 8.717714 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the symbol positions,
standalone fallbacks, both timing speeds, updated 0053 references and sample paragraphs. R3 is less complete for
mixed-case names: wordsOfLetters always cuts at capitals before asking eSpeak, so it cannot detect a name spelled only
as a whole.

The code is easy to read and to change, and its tests are to the point: The symbol table and spelling comparison are
compact, and sharing the sentences keeps the unit and timing inputs consistent. The timing references are paired by a
positional zip that can silently drop a case, and the whitespace check copies the remaining text for each space-bounded
word just to detect a final dot.

The change follows the conventions of the code around it, in its code and in its tests: The change extends the existing
token pattern and Locale.ROOT conversions, uses TrialSentences for shared inputs, and adds a synchronized spelling set
alongside the synchronized stand-in collections. The new timing checks reuse the same JUnit helpers and real-engine
setup.


## Variant astra-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r4
* Last commit: 20d7f69c7ad16d99b0a9054bcaa6829cc3dbc9e5
* Letter: B
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2281 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 6 | 10 |
| checks | true | 10 |
| tokens | 17467933 | 10 |
| cost | 8.569826 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The real tests cover both speeds, and
the spelling check handles whole mixed-case names such as NVMe as well as joined names. In partsOfThePiece, both missing
neighbors satisfy `?.isWhitespace() != false`, so a final full stop in `Use .` gets a spoken dot despite R2 and R4.

The code is easy to read and to change, and its tests are to the point: The reverse scan resolves dependent symbols
directly, and the spelling tests distinguish whole names from their components. Reusing timing cases by positions 0, 8
and 4 and parsing the sample by heading text and literal blank lines make the tests sensitive to unrelated
rearrangements.

The change follows the conventions of the code around it, in its code and in its tests: The implementation extends the
existing token regex, injects spelling alongside pieceAligning and reuses the real-engine test harness. The file read
and pipe-delimited expectations in AlignerWordsTest depart from the surrounding in-memory word fixtures and list
assertions.


## Variant fable-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r4
* Last commit: 0d188397963146aaf007ebf53d68e9a36d36887c
* Letter: A
* Total: 7.9
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3381 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 6 | 10 |
| checks | true | 10 |
| tokens | 24800688 | 7 |
| cost | 15.708105 | 4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers all eight timing cases
at both speeds and explicitly checks that the engine text is unchanged. But the new one-dot-per-run rule gives only one
dot for `./.x` even though both qualify under R2, and the spelling probe adds a preceding number instead of always
judging the name between lowercase words as R3 specifies.

The code is easy to read and to change, and its tests are to the point: The per-word expectations and named shared
timing cases make failures easy to locate. Carrying numberBefore through the spelling API and building parallel symbol
and Boolean lists for a second dot-filtering pass make the core rules harder to follow and change.

The change follows the conventions of the code around it, in its code and in its tests: The change retains the existing
numeric and joined-name rules, Locale.ROOT casing, descriptive JUnit methods and injected speech stand-ins. The repeated
explicit whitespace and spelling arguments in simple word tests are more verbose than the surrounding helper-based
assertions.

