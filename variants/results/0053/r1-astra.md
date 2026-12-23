# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | opus-5-6 |
| 2 | 8.4 | sol |
| 3 | 8.3 | sonnet-5-5, opus-5-5 |
| 5 | 8.1 | neon-agy |
| 6 | 8 | sonnet-5-6, neon-junie |

## Without each criterion

* Without `time`: opus-5-6
* Without `review-rounds`: opus-5-6
* Without `open-findings`: opus-5-6
* Without `checks`: opus-5-6
* Without `tokens`: opus-5-6
* Without `cost`: opus-5-6
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-seven.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* The variants were cut from: ea5ade9b7537f2f7252d718133c5f5690d15637d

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
| 1 | yes | neon-agy, sonnet-5-6, sol, opus-5-5, neon-junie | sonnet-5-5, neon-junie, neon-agy |
| 2 | yes | opus-5-6 | sonnet-5-5, opus-5-5, neon-junie, neon-agy |
| 3 | yes | neon-agy, sol, opus-5-5, neon-junie | - |
| 4 | no | opus-5-5, sonnet-5-5 | sonnet-5-6, sol |
| 5 | yes | sol | sonnet-5-6, sol |
| 6 | no | opus-5-5 | sonnet-5-5, sonnet-5-6, opus-5-6 |
| 7 | yes | neon-agy, neon-junie | sol |
| 8 | yes | neon-agy, sol, opus-5-5, neon-junie | - |
| 9 | yes | sonnet-5-6 | sonnet-5-6 |
| 10 | no | sonnet-5-6, opus-5-5, sonnet-5-5, neon-junie | sonnet-5-5, sonnet-5-6, opus-5-6, opus-5-5, sol, neon-junie, neon-agy |
| 11 | yes | sonnet-5-5 | opus-5-6 |
| 12 | no | neon-junie | - |
| 13 | yes | neon-agy, opus-5-5, sonnet-5-5, neon-junie | sonnet-5-5, sonnet-5-6, sol |
| 14 | yes | sonnet-5-6 | sonnet-5-5, opus-5-6, neon-agy |
| 15 | yes | neon-agy, neon-junie | - |
| 16 | no | opus-5-5 | - |
| 17 | yes | sonnet-5-5 | - |
| 18 | no | neon-junie | sonnet-5-5, sonnet-5-6, opus-5-5, sol, neon-agy |
| 19 | no | neon-agy, neon-junie | opus-5-5 |
| 20 | no | opus-5-6 | - |
| 21 | no | neon-agy, opus-5-6 | neon-junie |
| 22 | no | sol | neon-agy |
| 23 | no | neon-agy, opus-5-6, sonnet-5-6, opus-5-5, sonnet-5-5, neon-junie | - |
| 24 | no | neon-agy, opus-5-6, sonnet-5-5 | - |
| 25 | no | sonnet-5-6 | - |
| 26 | no | sonnet-5-6 | - |
| 27 | yes | neon-junie | - |
| 28 | no | neon-junie | - |
| 29 | yes | neon-junie | - |

### Case 1

Problem: The splitter discards an attached combining mark or an internal format character such as a soft hyphen or
zero-width space, changing the aligner words for ordinary prose under R4.

* Reported on neon-agy: `S1` in review-2026-12-22T015526Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6: `S2` in review-2026-12-22T023708Z-openai-gpt-6.2-sol.md
* Reported on sol: `S1` in review-2026-12-22T015815Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5: `S2` in review-2026-12-22T025032Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S2` in review-2026-12-22T110605Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S3` in review-2026-12-22T020231Z-openai-gpt-6.2-sol.md
* sonnet-5-5: present. RUN retains marks after a letter but excludes Cf, so an internal zero-width space or soft hyphen
  splits a word.
* sonnet-5-6: absent. OF_A_WORD excludes punctuation, symbols and ASCII digits, not marks or format characters. The
  tests include both U+200B and U+00AD.
* opus-5-6: absent. LETTERS includes both marks and format characters within the letter run, with tests for both.
* opus-5-5: absent. endOfLetters retains all three mark categories and FORMAT through goesWithALetter.
* sol: absent. TEXT_RUN includes both M and Cf, and the prose tests cover decomposed accents and a soft hyphen.
* neon-junie: present. endOfLetterRun keeps decomposed accents but not format characters. It stops at U+200B and the
  scanner resumes after it.
* neon-agy: present. letterRunEnd retains combining marks but not FORMAT. A soft hyphen still ends the run in
  high\u00ADlight.

### Case 2

Problem: A format character before the first letter of an ordinary word is stripped, so the aligner receives a different
token under R4.

* Reported on opus-5-6: `S1` in review-2026-12-22T015914Z-openai-gpt-6.2-sol.md
* sonnet-5-5: present. The letter branch of RUN starts with a letter, skipping a leading zero-width space.
* sonnet-5-6: absent. OF_A_WORD can start at U+200B and includes the following letters in the same match.
* opus-5-6: absent. LETTERS accepts a prefix of marks and format characters. The segmentation test expects the leading
  U+200B on read.
* opus-5-5: present. runsOf requires a letter to open a letter run. FORMAT is accepted only after the run has started.
* sol: absent. TEXT_RUN permits Cf at the first position and splitJoinedName takes its first substring from offset zero.
* neon-junie: present. runsOfPart skips any leading character that is neither a letter nor an ASCII digit, including
  U+200B.
* neon-agy: present. runsOf advances past a leading U+200B before starting the letter run at read.

### Case 3

Problem: A non-punctuation word with no ordinary letter or ASCII digit run, such as a symbol with a variation selector
or a standalone fraction or Roman numeral, yields no part and therefore loses its start.

* Reported on neon-agy: `S3` in review-2026-12-22T015526Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S4` in review-2026-12-22T021556Z-anthropic-claude-opus-5-5.md
* Reported on sol: `S2` in review-2026-12-22T015815Z-anthropic-claude-opus-5-5.md
* Reported on sol: `S3` in review-2026-12-22T022402Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S4` in review-2026-12-22T115042Z-claude-opus-5-5.md
* Reported on neon-junie: `C4` in review-2026-12-22T022550Z-anthropic-claude-opus-5-5.md
* sonnet-5-5: absent. partsOfAPart substitutes the unknown word if RUN finds nothing, including for a decorated heart
  and a digit of another script.
* sonnet-5-6: absent. OF_A_WORD retains non-ASCII numbers and even a selector, and an empty match list has a fallback. A
  bare selector is a separate defect, not an empty list.
* opus-5-6: absent. spokenWordsOf uses an unknown-word fallback for every nonempty part with no matches, including
  decorated symbols and fractions.
* opus-5-5: absent. wordsOfAPart falls back to the unknown word for an empty result. Tests cover decorated symbols,
  fractions, superscripts and a Roman numeral.
* sol: absent. SYMBOL_WITH_VARIATION handles decorated symbols, while NON_ASCII_NUMBER keeps fractions and Roman
  numerals as text.
* neon-junie: absent. wordsOfPart supplies the unknown word for an empty result containing any symbol or number, with
  tests for both groups.
* neon-agy: absent. wordsOfPart substitutes the unknown word when the runs produce nothing. Tests cover a decorated
  heart and a fraction.

### Case 4

Problem: The scanner emits a bare run of combining marks as an aligner word after a symbol or digit, for example the
selector of a decorated heart or the marks of a keycap digit.

* Reported on opus-5-5: `C4` in review-2026-12-22T114024Z-google-gemini-4-neon.md
* Reported on sonnet-5-5: `C5` in review-2026-12-22T021644Z-google-gemini-4-neon.md
* sonnet-5-5: absent. RUN requires an initial letter. Tests check both the standalone decorated heart and a decorated
  check mark after done.
* sonnet-5-6: present. U+FE0F prevents the all-symbol check from matching a decorated heart. OF_A_WORD then matches the
  selector alone, and also matches marks after a digit.
* opus-5-6: absent. Even with its optional prefix of marks, LETTERS requires at least one letter.
* opus-5-5: absent. runsOf only starts a letter run at a letter. Tests expect the unknown word for a decorated heart and
  just one for the keycap digit.
* sol: present. SYMBOL_WITH_VARIATION consumes a heart's selector, but TEXT_RUN accepts marks alone. After the integer
  in 1\uFE0F\u20E3 it emits the two marks as a word.
* neon-junie: absent. runsOfPart starts runs only at letters or ASCII digits. Marks cannot start another run after
  either a symbol or a digit.
* neon-agy: absent. Only a letter can start a letter run. A selector after a symbol or digit cannot become a separate
  run.

### Case 5

Problem: A trailing numeric footnote marker makes the plural exception fail, splitting an initialism such as APIsⅰ into
ap and isⅰ.

* Reported on sol: `S4` in review-2026-12-22T023123Z-openai-gpt-6.2-sol.md
* sonnet-5-5: absent. The letter match ends at s, so endsWithAPluralS protects APIs. The following numeral is not in
  that run.
* sonnet-5-6: present. OF_A_WORD includes ⅰ and ¹. The negative lookahead for a capital followed by final s no longer
  protects the I in APIsⅰ.
* opus-5-6: absent. LETTERS ends before the numeral and the s-at-end exception applies to APIs. The marker itself is not
  retained.
* opus-5-5: absent. endOfLetters stops before the numeric marker, so the s ends the run for isCutBefore. The marker is
  dropped rather than causing a split.
* sol: present. CASE_CHARACTERS includes NON_ASCII_NUMBER in caseOffsets. At I, index + 2 is not the size, so
  nextEndsRun is false and the name splits.
* neon-junie: absent. endOfLetterRun excludes the numeral. The final s still protects APIs from splitting, although the
  numeral is lost.
* neon-agy: absent. The marker is outside the letter run. The s is final for isCapitalBoundary, so APIs is not split,
  though the marker is dropped.

### Case 6

Problem: Combining accents hide a joined-name boundary because the case check examines an adjacent mark rather than the
base letter before or after a capital.

* Reported on opus-5-5: `C1` in review-2026-12-22T025032Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `C1` in review-2026-12-22T110605Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `C1` in review-2026-12-22T112951Z-openai-gpt-6.2-sol.md
* sonnet-5-5: present. startsAWord uses place - 1 and place + 1 directly, although RUN keeps combining marks at those
  positions.
* sonnet-5-6: present. The capital-boundary lookarounds require adjacent lowercase or uppercase letters and do not look
  past marks retained by OF_A_WORD.
* opus-5-6: present. CAPITAL_OF_A_JOINED_NAME requires adjacent case categories. The accent before Count or immediately
  after the final capital of XMLA prevents the match.
* opus-5-5: absent. isCutBefore searches both ways past goesWithALetter characters. Tests cover cafe with an accent
  before Count and XMLA with an accent before rbol.
* sol: absent. splitJoinedName derives the previous and next case positions from CASE_CHARACTERS, which excludes
  combining marks.
* neon-junie: absent. startsCapitalWord uses previousBaseChar and nextBaseIndex to skip marks on each side.
* neon-agy: absent. previousBaseChar and nextBaseIndex skip combining marks in both directions.

### Case 7

Problem: Unit tests do not exercise the logic that looks past combining marks at internal capital boundaries,
particularly a mark immediately after an acronym's last capital.

* Reported on neon-agy: `C2` in review-2026-12-22T020811Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `C2` in review-2026-12-22T021650Z-openai-gpt-6.2-sol.md
* sonnet-5-5: not-applicable. startsAWord uses direct neighbor indices, with no mark-skipping scan.
* sonnet-5-6: not-applicable. There is no mark-aware neighbor search in the capital-boundary regex.
* opus-5-6: not-applicable. The boundary regex has no mark-skipping logic to exercise. It checks immediately adjacent
  case categories.
* opus-5-5: absent. cafe\u0301Count and XMLA\u0301rbol place a mark immediately before and immediately after the
  relevant capital.
* sol: present. cafe\u0301Menu covers a mark before the capital, but XMLPa\u0308rser puts the mark after a, not between
  P and a. It does not test looking forward past a mark from P.
* neon-junie: absent. Cafe\u0301Parser and XE\u0301clair exercise the two directions of the base-character search.
* neon-agy: absent. Foo\u0301Bar and XMLP\u0301arser exercise the backward and forward scans respectively.

### Case 8

Problem: The 1.0× regression check does not reliably expose the pre-fix error in sentence 5: on some recordings the
reference start for 'before' is within tolerance of the old start.

* Reported on neon-agy: `S2` in review-2026-12-22T015526Z-openai-gpt-6.2-sol.md
* Reported on sol: `C2` in review-2026-12-22T015815Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5: `S1` in review-2026-12-22T025032Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S1` in review-2026-12-22T020231Z-openai-gpt-6.2-sol.md
* sonnet-5-5: not-judged. The 1.0× test includes sentence 5, but its pre-fix outcome on different recordings is not
  determined by the diff.
* sonnet-5-6: not-judged. The test inserts equals, unlike the supplied reference. Whether that reliably makes the old
  implementation fail at 1.0× requires model runs.
* opus-5-6: not-judged. The reference ends in following one, but whether a pre-fix run falls within 0.25 seconds depends
  on the generated audio and aligner output.
* opus-5-5: not-judged. The test uses the listed words and fresh audio. The spec gives one measurement, not evidence
  that the old result reliably exceeds tolerance.
* sol: not-judged. The fixture and tolerance are visible, but not how often the old alignment passes on newly
  synthesized samples.
* neon-junie: not-judged. Reusing equal alignments does not determine the pre-fix result, where the transcripts differ.
  The start differences require running the models.
* neon-agy: not-judged. The test synthesizes fresh audio and uses the listed reference. The diff cannot establish the
  distribution of pre-fix errors against that audio.

### Case 9

Problem: The timing test inserts 'equals' into sentence 5's reference, so it does not check the reference listed in the
supplied spec.

* Reported on sonnet-5-6: `S1` in review-2026-12-22T023708Z-openai-gpt-6.2-sol.md
* sonnet-5-5: absent. The Case for the assignment uses following one, not following equals one.
* sonnet-5-6: present. TimedSentence explicitly uses following equals one. The supplied spec lists following one, so the
  comparison uses a different transcript.
* opus-5-6: absent. The assignment's reference ends in following one without an extra word.
* opus-5-5: absent. TIMED_SENTENCES uses the listed five-word expansion for the assignment.
* sol: absent. The replacement for the lowercased assignment uses the five listed words without equals.
* neon-junie: absent. TimedSentence 5 uses the exact listed expansion, with no word for the equals sign.
* neon-agy: absent. ReferenceSentence 5 maps the assignment to aloudrite measure highlight following one, as listed.

### Case 10

Problem: The path transcript and its timing reference both omit the spoken trailing slash. The test can therefore pass
while 'covers' is highlighted during the last sound of the path.

* Reported on sonnet-5-6: `C1` in review-2026-12-22T023708Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S3` in review-2026-12-22T025032Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S3` in review-2026-12-22T110605Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `C2` in review-2026-12-22T020147Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S2` in review-2026-12-22T020231Z-openai-gpt-6.2-sol.md
* sonnet-5-5: present. partsOfAPart trims the slash, and PATH_SAID ends at outs in both cases. The comparison cannot
  detect this shared omission.
* sonnet-5-6: present. The special handling of equals and plus does not cover the trimmed slash. RESEARCH_PATH_SPOKEN
  also ends at outs.
* opus-5-6: present. The path is trimmed and WORDS_OF_THE_PATH omits slash. The README explicitly describes the
  resulting early start.
* opus-5-5: present. The trimmed path and WORDS_OF_THE_PATH both omit the final slash. The test compares those
  alignments, not a separate voice onset.
* sol: present. partsOf trims the slash from the token and RESEARCH_PATH has no spoken slash before covers.
* neon-junie: present. The slash is stripped and both reference maps end at outs. Reusing an identical alignment does
  not check the spoken separator.
* neon-agy: present. partsOf trims the slash and both path overrides end in run outs. Neither alignment reserves a word
  for the final slash.

### Case 11

Problem: The timing regression test accepts a missing start for a word in the required comparison range rather than
failing the check.

* Reported on sonnet-5-5: `S1` in review-2026-12-22T020147Z-openai-gpt-6.2-sol.md
* sonnet-5-5: absent. WordTimes.isOff treats either missing start as a failure, and failuresOf rejects missing piece
  alignments.
* sonnet-5-6: absent. alignedWordsOf converts each start with checkNotNull before constructing AlignedWord.
* opus-5-6: present. isNearTheReference rejects a missing plugin start when the reference is present, but returns true
  when both are null. It does not require a start on both sides for every compared word.
* opus-5-5: absent. The failure filter explicitly includes a null start or a null referenceStart.
* sol: absent. timingFailures reports the comparison if either actual or reference is null.
* neon-junie: absent. wordStartFailure reports either missing start, including when both come from a reused alignment.
* neon-agy: absent. wordTimingMismatch returns a failure if either start is null.

### Case 12

Problem: The real timing test intermittently reports different starts for the same samples and identical transcripts
when it runs the aligner twice.

* Reported on neon-junie: `C7` in review-2026-12-22T112407Z-anthropic-claude-opus-5-5.md
* sonnet-5-5: not-judged. timesOfPiece makes two calls even when the words match, but intermittent failures cannot be
  inferred from that alone.
* sonnet-5-6: not-judged. alignedWordsOf runs both alignments separately. Sentence 5 has different transcripts, and only
  execution could show flakiness on the identical ones.
* opus-5-6: not-judged. comparedWordsOf makes two calls on the same samples. The diff cannot establish intermittent
  divergence.
* opus-5-5: not-judged. startsOfThePiece computes both alignments independently. Their repeatability is a property of
  the running aligner.
* sol: not-judged. comparePiece calls startsOf twice, but the code alone does not show whether the results vary on
  identical inputs.
* neon-junie: absent. checkTimedSegment reuses pluginAlignment when the two parts lists are equal, ruling out a
  disagreement between two calls on identical inputs.
* neon-agy: not-judged. pieceTimingFailures aligns twice, but whether identical inputs actually yield inconsistent
  starts requires repeated model runs.

### Case 13

Problem: New test functions exceed two levels of nesting by combining fixture or trial traversal with further iteration,
alignment or per-word checks.

* Reported on neon-agy: `C1` in review-2026-12-22T015526Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `C2` in review-2026-12-22T025032Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `C2` in review-2026-12-22T110605Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `C1` in review-2026-12-22T020147Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `C3` in review-2026-12-22T021644Z-google-gemini-4-neon.md
* Reported on neon-junie: `C1` in review-2026-12-22T020231Z-openai-gpt-6.2-sol.md
* sonnet-5-5: present. The trial and per-piece comparisons are split out, but the symbol entry point still nests
  engine.use, aligner.use, SPEEDS.flatMap and the sentence flatMap.
* sonnet-5-6: present. The symbol test nests the model callback, sentence flatMap and piece filter, then maps words,
  aligns and checks for null starts inside the filter.
* opus-5-6: absent. Speed-specific entry points delegate to sentence and piece helpers. The trial test iterates a
  flattened word list.
* opus-5-5: absent. failuresAtBothSpeeds separates case generation and resource use. missingStarts and startsOfThePiece
  perform the per-piece work separately.
* sol: present. Both test entry points nest the fixture callback, speed flatMap and case traversal. symbolFailures also
  nests a per-word null conditional inside piece and word traversal.
* neon-junie: absent. Fixture ownership, speed and sentence traversal, segment alignment and per-word failure checks are
  separated. The trial test flattens the segments.
* neon-agy: absent. The timing and symbol entry points delegate traversal, piece alignment and word comparisons to
  separate helpers. The trial test flattens segments before traversing words.

### Case 14

Problem: A timing helper that already has the audio depends on the speech engine just to obtain the sample rate instead
of taking the rate and aligner it needs.

* Reported on sonnet-5-6: `C2` in review-2026-12-22T023708Z-openai-gpt-6.2-sol.md
* sonnet-5-5: present. startsOf takes engine: KokoroSpeechEngine alongside samples and uses only engine.sampleRate.
* sonnet-5-6: absent. startsOf takes sampleRate: Int and WordAligner, with the engine used by the caller to produce
  samples.
* opus-5-6: present. startsOf is an extension on RealEngineAndAligner. It uses only the aligner and engine.sampleRate
  from that receiver for existing samples.
* opus-5-5: absent. startsInSeconds receives the rate and aligner separately. Its caller owns synthesis.
* sol: absent. startsOf takes rate: Int and the aligner rather than the engine.
* neon-junie: absent. alignPiece accepts the sample rate directly and depends on WordAligner for alignment.
* neon-agy: present. alignPiece takes the entire AlignmentSession for its aligner and engine.sampleRate, although it
  already has the samples and needs neither synthesis nor the voice.

### Case 15

Problem: Reference token conversion mutates a caller-owned set of matched keys, coupling transcript computation to a
later assertion.

* Reported on neon-agy: `C3` in review-2026-12-22T020811Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `C3` in review-2026-12-22T021650Z-openai-gpt-6.2-sol.md
* sonnet-5-5: absent. referencePartsOf reads case.said or computes plain parts without a mutable output argument.
* sonnet-5-6: absent. lateOrEarlyWords compares reference keys to the sentence words separately from the pure reference
  mapping in alignedWordsOf.
* opus-5-6: absent. referenceWordsOf reads the sentence map and returns words without passing or mutating a key set.
* opus-5-5: absent. timingFailures collects keys from the pieces. referencePartsOf only reads the reference map.
* sol: absent. TimingCase.referenceParts looks up replacements and returns parts without accumulating matched keys.
* neon-junie: absent. checkTimedSentence builds wordTexts and validates keys itself. referencePartsForWord only returns
  tokens.
* neon-agy: absent. referencePartsOf only maps words. sentenceTimingFailures derives usedReferenceKeys separately from
  the pieces.

### Case 16

Problem: The timing fixture opens the speech engine without ensuring it is closed if construction of the forced aligner
throws.

* Reported on opus-5-5: `C3` in review-2026-12-22T112951Z-openai-gpt-6.2-sol.md
* sonnet-5-5: absent. Both timing and symbol checks enter realEngineIn(...).use before opening the aligner.
* sonnet-5-6: absent. withTheRealModels constructs the aligner inside models.newEngine().use.
* opus-5-6: absent. The engine's use scope encloses construction of ForcedWordAligner and the fixture.
* opus-5-5: absent. openedTools catches setup failures, closes the engine and rethrows before returning a RealTools
  owner.
* sol: absent. The engine is under use before ForcedWordAligner is constructed.
* neon-junie: absent. withRealEngineAndAligner owns the engine in an outer use scope while opening the aligner.
* neon-agy: absent. withRealEngineAndAligner constructs the aligner inside the engine's use scope.

### Case 17

Problem: The supplementary-character test name still claims that a heart is passed through unchanged even though
standalone hearts now map to the unknown word.

* Reported on sonnet-5-5: `C4` in review-2026-12-22T021644Z-google-gemini-4-neon.md
* sonnet-5-5: absent. The method name now ends in AlsoWithPunctuation. The heart is covered by the standalone-symbol
  test.
* sonnet-5-6: absent. The test name no longer claims heart pass-through. A separate symbol test expects the unknown
  word.
* opus-5-6: absent. The supplementary-character test name ends at punctuation, and the standalone-symbol test includes
  the heart.
* opus-5-5: absent. The supplementary-character name omits the heart claim, and the heart appears in the unknown-word
  tests.
* sol: absent. The test name only describes supplementary characters and punctuation. The symbol test covers the heart.
* neon-junie: absent. The method name describes the lexicon fallback and punctuation without claiming that hearts are
  unchanged.
* neon-agy: absent. The renamed test explicitly describes both supplementary characters and standalone symbols as
  unknown words.

### Case 18

Problem: The splitter tests leave the typographic apostrophe or the rejection of a four-digit group after a comma
untested.

* Reported on neon-junie: `C9` in review-2026-12-22T113509Z-google-gemini-4-neon.md
* sonnet-5-5: present. The apostrophe test checks U+2019, but the grouping test lacks a four-digit suffix such as
  1,2345.
* sonnet-5-6: present. The apostrophe test includes U+2019, but the only malformed comma example is 1,23.
* opus-5-6: absent. Explicit assertions cover Don\u2019t and 1,2345 as two numbers.
* opus-5-5: present. The tests exercise Don't and 1,23 but not the typographic apostrophe or four digits after a comma.
* sol: present. The tests include the straight apostrophe and short comma group, not the typographic apostrophe or the
  four-digit suffix.
* neon-junie: absent. AlignerWordsTest explicitly checks both Don\u2019t and 1,2345.
* neon-agy: present. The tests use Don't and 1,23, but neither U+2019 nor 1,2345.

### Case 19

Problem: The README's thread sentence follows the new explanation of the highlight with an ambiguous pronoun, making it
unclear that alignment runs on its own thread.

* Reported on neon-agy: `C4` in review-2026-12-22T021556Z-anthropic-claude-opus-5-5.md
* Reported on neon-junie: `C6` in review-2026-12-22T022550Z-anthropic-claude-opus-5-5.md
* sonnet-5-5: absent. The new text follows the existing thread sentence, preserving its connection to the alignment
  description.
* sonnet-5-6: absent. The thread sentence explicitly says the plugin aligns on its own thread.
* opus-5-6: absent. The README explicitly names the aligning as the work done on its own thread.
* opus-5-5: present. The sentence beginning 'It aligns on a thread of its own' immediately follows 'The highlight still
  covers the whole word', leaving the highlight as the apparent subject.
* sol: absent. The sentence names the alignment as its subject.
* neon-junie: absent. The thread sentence precedes the new discussion of tokenization and the highlight.
* neon-agy: absent. The thread sentence immediately follows the description of the plugin aligning the piece, before the
  new tokenization explanation.

### Case 20

Problem: The README describes the lead after a trailing slash as a fixed half second rather than a speed- and
sample-dependent observation.

* Reported on opus-5-6: `C1` in review-2026-12-22T015914Z-openai-gpt-6.2-sol.md
* sonnet-5-5: not-applicable. No trailing-slash timing example is included in the README.
* sonnet-5-6: not-applicable. The new README text makes no quantitative claim about a slash.
* opus-5-6: absent. The README says the word can be early, identifies two sentences at 1.0× and gives a separate range
  for 1.5×.
* opus-5-5: not-applicable. The README gives a path example but no estimate for a trailing slash.
* sol: not-applicable. The README does not estimate the lead after a slash.
* neon-junie: not-applicable. The new explanation does not quantify the effect of a trailing slash.
* neon-agy: not-applicable. The README adds no timing estimate for a trailing slash.

### Case 21

Problem: The splitter comment describes only symbols and supplementary characters as unknown words, overlooking the
fallback for other parts with no recognized run.

* Reported on neon-agy: `C5` in review-2026-12-22T022259Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6: `C2` in review-2026-12-22T021633Z-anthropic-claude-opus-5-5.md
* sonnet-5-5: absent. The comment on the empty-result fallback explicitly includes a digit from another script.
* sonnet-5-6: absent. The wordsOfAPart comment explicitly covers a part from which nothing remains after cutting.
* opus-5-6: absent. The spokenWordsOf comment states the no-letter-or-ASCII-digit rule and gives a fraction as an
  example.
* opus-5-5: absent. The fallback comment explicitly covers parts with no run, including a non-ASCII number such as ½.
* sol: not-applicable. There is no general no-run fallback. The unknown-word branch is specific to supplementary
  characters and standalone symbols, and other numbers are retained as text.
* neon-junie: present. The partsOf comment lists supplementary characters and standalone symbols but omits the
  number-only fallback implemented by isSymbolOrNumber, including ½ and ².
* neon-agy: absent. The partsOf comment explicitly includes any part with no letter or ASCII digit.

### Case 22

Problem: The comment on punctuation-only words drops the explanation that their lack of aligned parts agrees with their
zero weight in the estimate.

* Reported on sol: `C1` in review-2026-12-22T015815Z-anthropic-claude-opus-5-5.md
* sonnet-5-5: absent. The comment above partsOf still explains the correspondence to weight 0 in the estimate.
* sonnet-5-6: absent. The partsOf comment connects no parts for punctuation to weight 0 in the estimate.
* opus-5-6: absent. The partsOf comment retains the explanation about weight 0 in the estimate.
* opus-5-5: absent. The partsOf comment retains the zero-weight explanation.
* sol: absent. The comment explicitly says that unhighlighted punctuation-only words match their zero weight in the
  estimate.
* neon-junie: absent. The comment links the absence of punctuation-only parts to zero weight in the estimate.
* neon-agy: present. The new partsOf comment says punctuation-only words are never shown by alignment but drops the
  connection to zero weight in the estimate.

### Case 23

Problem: The checked trial verification overstates the measurement evidence by claiming equal before-and-after shares or
a repeatability margin the recorded runs do not establish.

* Reported on neon-agy: `P1` in review-2026-12-22T015526Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `P1` in review-2026-12-22T015914Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6: `P2` in review-2026-12-22T023708Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `P1` in review-2026-12-22T025032Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `P1` in review-2026-12-22T110605Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `P1` in review-2026-12-22T112951Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `P1` in review-2026-12-22T020147Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `P1` in review-2026-12-22T020231Z-openai-gpt-6.2-sol.md
* sonnet-5-5: not-judged. The unit's plan and record are excluded, so the claimed equality cannot be checked.
* sonnet-5-6: not-judged. The diff excludes the plan's verification claim and the record of measured shares.
* opus-5-6: not-judged. The trial input test is visible, but the plan and the recorded measurement comparison are not.
* opus-5-5: not-judged. The final plan wording and repeated measurement figures are not in the supplied diff.
* sol: not-judged. Neither the completed verification task nor its measurement evidence is supplied in the diff.
* neon-junie: not-judged. The diff shows trial token comparisons, not what the verification task claims about measured
  shares.
* neon-agy: not-judged. The final verification checkbox and recorded trial measurements are outside the diff.

### Case 24

Problem: The plan's splitting rule or test list omits implemented handling of combining marks, format characters,
variation selectors or the fallback for parts producing no runs.

* Reported on neon-agy: `P2` in review-2026-12-22T020811Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `P2` in review-2026-12-22T021633Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5: `P2` in review-2026-12-22T021644Z-google-gemini-4-neon.md
* sonnet-5-5: not-judged. The fallback and its test are visible, but the plan task list is not.
* sonnet-5-6: not-judged. The final plan's account of the splitter and its fallback is not in the diff.
* opus-5-6: not-judged. The regex and fallback are visible, but plan.md is not supplied for comparison.
* opus-5-5: not-judged. The implementation and tests are supplied without the plan that would describe them.
* sol: not-judged. The diff cannot show whether the plan records the Unicode cases and tests.
* neon-junie: not-judged. The plan is excluded, so its coverage of mark handling and the fallback cannot be checked.
* neon-agy: not-judged. The mark and symbol handling is visible, but the final plan's rule and test list are excluded.

### Case 25

Problem: The plan leaves the README task unchecked despite the documentation change being completed.

* Reported on sonnet-5-6: `P1` in review-2026-12-22T023708Z-openai-gpt-6.2-sol.md
* sonnet-5-5: not-judged. The changed README is supplied without its plan checkbox.
* sonnet-5-6: not-judged. The final plan is excluded, so the README checkbox cannot be inspected.
* opus-5-6: not-judged. The README diff does not include the plan task's completion state.
* opus-5-5: not-judged. The plan's task list is outside the supplied diff.
* sol: not-judged. The README change does not establish whether the plan task is ticked.
* neon-junie: not-judged. The unit plan is excluded, including the state of its documentation task.
* neon-agy: not-judged. README changes are visible but the plan checkbox is excluded.

### Case 26

Problem: The plan runs the empty-result fallback sentence into the plural-initialism example and places it under the
capital-splitting step instead of the preceding cutting step.

* Reported on sonnet-5-6: `P3` in review-2026-12-22T112149Z-claude-opus-5-5.md
* sonnet-5-5: not-judged. The fallback code does not show where or how the plan describes it.
* sonnet-5-6: not-judged. Neither the sentence boundary nor the step containing the fallback is visible without plan.md.
* opus-5-6: not-judged. The diff does not show the numbered rule in plan.md.
* opus-5-5: not-judged. The plan text needed to check the run-on sentence is absent from the diff.
* sol: not-judged. The supplied material does not show how the plan phrases or orders the steps.
* neon-junie: not-judged. The unit plan and its numbered splitting rule are not supplied.
* neon-agy: not-judged. The wording and placement of the plan's splitting steps are excluded.

### Case 27

Problem: A single commit combines a behavioral change to combining-mark handling with a behavior-preserving refactor of
the timing tests.

* Reported on neon-junie: `C5` in review-2026-12-22T022550Z-anthropic-claude-opus-5-5.md
* sonnet-5-5: not-judged. The diff shows only the net changes, not their commit grouping.
* sonnet-5-6: not-judged. The final tree comparison cannot establish the contents of individual commits.
* opus-5-6: not-judged. The diff has no commit boundaries for behavior and refactoring.
* opus-5-5: not-judged. No per-commit patches are supplied to distinguish refactoring from behavior changes.
* sol: not-judged. The aggregate diff does not show whether the two kinds of changes were committed together.
* neon-junie: not-judged. The cumulative diff cannot establish the contents or boundaries of the reported commit.
* neon-agy: not-judged. The aggregate diff does not show which edits shared a commit.

### Case 28

Problem: The plan task addressing intermittent failures on identical aligner inputs omits its requirement number, R5.

* Reported on neon-junie: `P2` in review-2026-12-22T113509Z-google-gemini-4-neon.md
* sonnet-5-5: not-judged. The diff does not include plan.md or the references attached to its tasks.
* sonnet-5-6: not-judged. There is no final plan text to check for an R5 annotation.
* opus-5-6: not-judged. The supplied diff does not show the plan's tasks or their requirement numbers.
* opus-5-5: not-judged. The plan is excluded, so the existence and labeling of the task cannot be checked.
* sol: not-judged. The unit's task list is outside the diff.
* neon-junie: not-judged. The reuse of equal alignments is visible, but the plan task and its requirement annotation are
  not.
* neon-agy: not-judged. The plan and its requirement annotations are excluded.

### Case 29

Problem: Two log entries put the variant phrase before the implementer role and repeat it, preventing the role and entry
text from being parsed correctly.

* Reported on neon-junie: `C8` in review-2026-12-22T113509Z-google-gemini-4-neon.md
* sonnet-5-5: not-judged. The record is excluded, so the order of role and variant phrases cannot be checked.
* sonnet-5-6: not-judged. The final log entry wording cannot be inspected without the record.
* opus-5-6: not-judged. No record.md entries appear in the supplied diff.
* opus-5-5: not-judged. The unit's log is outside the supplied diff.
* sol: not-judged. The aggregate diff omits the unit record and role attribution.
* neon-junie: not-judged. The final form of the reported entries is not present in the diff because record.md is
  excluded.
* neon-agy: not-judged. The unit's record and its log entries are excluded.

## Variant sonnet-5-5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5
* Last commit: 6d86ef874975cd2de4c38ff22f4a2726a2bc1f06
* Letter: F
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3473 | 8.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 23234924 | 7.2 |
| cost | 7.028851 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff supplies the specified
expansions, checks all timed suffixes and symbol starts at both speeds, and leaves speech and highlight ranges alone.
Under R4, RUN still changes plain text containing a format character: a soft hyphen inside a word now separates two
letter runs.

The code is easy to read and to change, and its tests are to the point: WordTimes.isOff makes the tolerance and
missing-start checks explicit, and NumberWordsTest targets scale boundaries and zero groups. The all-symbol scan
duplicates the empty-run fallback, and the timing tests repeat engine setup without checking that every reference
override was used.

The change follows the conventions of the code around it, in its code and in its tests: The extracted helpers keep the
old partsOf interface, descriptive test names, list assertions, model assumptions and nested use blocks. The new suite
varies between separate tests per speed and a shared speed loop, and repeats the aligner-folder check already present in
the lexicon test.


## Variant sonnet-5-6

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6
* Last commit: de04def611a4ee170ef64dd06d093758739383d6
* Letter: C
* Total: 8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3442 | 8.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 19810735 | 8.4 |
| cost | 8.228676 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the paths, numbers,
first-part mapping and standalone symbols, but changes sentence 5's reference from 'following one' to 'following equals
one'. It also inserts unknown words for embedded plus and equals signs, so the two-speed test does not establish R1
against the specified reference as R5 requires.

The code is easy to read and to change, and its tests are to the point: The tests check that all reference keys occur
and that the comparison starts at a unique word. The special cases for embedded operators are encoded in both RUN and
wordsOfARun, and the timing helpers pass a long list of model and case arguments through several layers.

The change follows the conventions of the code around it, in its code and in its tests: The change retains the partsOf
contract, the existing style of explanatory comments and sentence-like JUnit names, and the real tests' model checks and
resource handling. Printing a line for every successful word comparison is a departure from the existing
assertion-focused tests.


## Variant opus-5-6

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6
* Last commit: cc7866f14aaa6d20f6c899ea975989d93e5374af
* Letter: B
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2942 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 16694668 | 10 |
| cost | 7.94071 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The expansions match the supplied
references, the tests compare the same audio at both speeds, and the README explains both the mapping and its limits. R4
is not fully preserved: a Roman numeral such as Ⅳ in 'Read chapter Ⅳ' matches neither LETTERS nor DIGITS and becomes the
emoji placeholder rather than the previous lowercase numeral.

The code is easy to read and to change, and its tests are to the point: Named patterns, a scale-derived digit limit and
assertParts make the rules and examples easy to inspect. The timing tests silently fall back to plain text for unmatched
reference keys, accept two missing starts as equal and print every comparison even on success.

The change follows the conventions of the code around it, in its code and in its tests: The top-level Kotlin helpers,
locale-independent lowercasing, descriptive JUnit tests and assumption-gated real engine follow the existing code
closely. The new tests add unconditional timing output and reopen the same models for each speed instead of iterating as
RealAlignerTest does.


## Variant opus-5-5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5
* Last commit: 6c19c7389133f93363aba8415ebed5e836bdefd6
* Letter: E
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3932 | 7.5 |
| review-rounds | 7 | 8.8 |
| blocking-findings | 6 | 2.9 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 29981965 | 5.6 |
| cost | 12.667152 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests check the supplied same-audio
references at both speeds, verify the reference keys and exercise the real word segmentation for the path. R4 has
exceptions: runsOf skips leading format characters, and a test explicitly changes a standalone Roman numeral from its
original lowercased text to the emoji placeholder.

The code is easy to read and to change, and its tests are to the point: The scanner has well-named steps and useful
tests for grouping, accents and start mapping. However, isCutBefore copies a growing prefix at each capital, and the
timing suite introduces custom resource ownership, nullable triples and parallel lists of formatted lines for a simple
comparison.

The change follows the conventions of the code around it, in its code and in its tests: The production helpers and moved
JUnit assertions largely match the existing naming, comments and lowercasing. The timing suite uses a custom
RealTools.close and catch block instead of the nested use pattern still used by RealAlignerTest, and prints every
comparison.


## Variant sol

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol
* Last commit: 053229998341cca5a344ee46e1e11e0382816ab5
* Letter: D
* Total: 8.4
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3412 | 8.6 |
| review-rounds | 6 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 31072551 | 5.4 |
| cost | 8.613738 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The two-speed tests use the stated
references, reject missing starts and exercise both symbol sentences, while the path test verifies the actual word
boundaries and first start. A standalone operator such as <-> falls through SYMBOLS because of the internal hyphen, then
loses every part in mapNotNull instead of getting an unknown word.

The code is easy to read and to change, and its tests are to the point: The scale-based cardinal conversion, concise
timing cases and per-word failure messages make the behavior easy to verify. The overlapping symbol and text patterns
and the separate case-offset scan take more effort to reason about, and the test does not check for unused replacement
keys.

The change follows the conventions of the code around it, in its code and in its tests: The diff keeps the top-level
functions, Locale.ROOT handling, JUnit assertions, model assumptions and use-based resource management. The special
logging by sentence number and compact multi-line case formatting are small departures from the surrounding tests.


## Variant neon-junie

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--neon-junie
* Last commit: d22fed38d629552d691a5f274ce000528643a079
* Letter: G
* Total: 8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 4953 | 5.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 2.5 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 23103305 | 7.2 |
| cost | 11.471204 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code expands the required technical
forms without changing speech or word ranges, and the tests cover the ten references and both symbol sentences at both
speeds. R4 is incomplete because endOfLetterRun drops format characters such as a soft hyphen, turning one previously
intact prose word into two aligner words.

The code is easy to read and to change, and its tests are to the point: The scanner has explicit boundaries and useful
accent and grouping tests, but the timing suite duplicates orchestration and passes a checking flag through several
helpers. When the parts agree it compares the plugin alignment with itself, and the path-start test hardcodes the parts
instead of exercising partsOf.

The change follows the conventions of the code around it, in its code and in its tests: The code retains locale-safe
lowercasing, sentence-like JUnit names, model assumptions and scoped engine use. The repeated speed and voice setup and
extensive mutable failure collection depart from the simpler shared loop and direct assertions in RealAlignerTest.


## Variant neon-agy

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--neon-agy
* Last commit: 6599882ceec335725eff9cefe91718f1d0b8465f
* Letter: A
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3293 | 8.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 23339410 | 7.2 |
| cost | 8.301331 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff confines expansion to aligner
input, documents it, and checks all ten references and both symbol sentences at both speeds. R4 has an exception:
letterRunEnd splits an ordinary word containing a discretionary soft hyphen (U+00AD), which the old whitespace split
kept intact.

The code is easy to read and to change, and its tests are to the point: The number conversion and first-part test are
clear, and unused reference keys cause failures. Separate Digits and PointedNumber paths, a PieceCheckResult threaded
across pieces, and a special report for sentences 1 and 10 add considerable machinery to the core checks.

The change follows the conventions of the code around it, in its code and in its tests: The extracted functions retain
Locale.ROOT, descriptive JUnit names, model assumptions and nested use blocks. The timing suite departs from the
existing direct assertions with a custom reporting pipeline, and the revised lexicon comment incorrectly says unknown
words get no interval.

