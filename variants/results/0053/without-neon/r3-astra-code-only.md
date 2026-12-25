# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: astra-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | astra-r3 |
| 2 | 8.7 | sonnet-5-5-r3 |
| 3 | 8.5 | opus-5-5-r3, fable-r3 |
| 5 | 8.2 | sol-r3 |
| 6 | 8.1 | opus-5-6-r3 |
| 7 | 7.8 | sonnet-5-6-r3 |

## Without each criterion

* Without `open-findings`: astra-r3
* Without `checks`: astra-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: fable-r3 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r3 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r3

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
* Re-weighted from the report:
  .variants/0053-the-word-highlight-runs-ahead-after-code/scores-2026-12-24T223359.614Z.json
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
| 1 | no | astra-r3 | sonnet-5-6-r3 |
| 2 | no | sol-r3, sonnet-5-6-r3, opus-5-5-r3 | astra-r3 |
| 3 | yes | sonnet-5-6-r3 | sol-r3, astra-r3 |
| 4 | yes | astra-r3, sol-r3 | sol-r3 |
| 5 | yes | astra-r3, sol-r3, sonnet-5-5-r3, opus-5-5-r3 | - |
| 6 | yes | opus-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3 |
| 7 | no | astra-r3, opus-5-6-r3, sonnet-5-5-r3, opus-5-5-r3 | sonnet-5-6-r3, astra-r3, fable-r3 |
| 8 | no | sonnet-5-5-r3 | sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 9 | no | sol-r3 | sol-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 10 | no | astra-r3, fable-r3, opus-5-6-r3, sol-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 11 | no | fable-r3 | fable-r3 |
| 12 | yes | sol-r3, sonnet-5-5-r3 | opus-5-6-r3 |
| 13 | no | fable-r3, opus-5-6-r3, sonnet-5-6-r3, opus-5-5-r3 | - |
| 14 | no | fable-r3 | - |
| 15 | no | opus-5-6-r3 | sonnet-5-5-r3, sonnet-5-6-r3, fable-r3 |
| 16 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 17 | no | sonnet-5-6-r3 | - |
| 18 | no | sonnet-5-5-r3 | - |
| 19 | no | sol-r3 | astra-r3 |
| 20 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 21 | yes | opus-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, fable-r3 |
| 22 | yes | sonnet-5-5-r3 | sonnet-5-6-r3 |
| 23 | yes | sonnet-5-5-r3 | sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, fable-r3 |
| 24 | yes | opus-5-5-r3 | sol-r3, opus-5-6-r3, astra-r3 |
| 25 | no | sol-r3 | - |
| 26 | no | sol-r3 | - |
| 27 | no | sonnet-5-6-r3, sonnet-5-5-r3, opus-5-5-r3 | - |
| 28 | no | sonnet-5-5-r3, opus-5-5-r3 | - |
| 29 | no | sonnet-5-5-r3 | - |

### Case 1

Problem: A presentation selector can cause a standalone symbol such as the emoji heart to lose its aligner word.

* Reported on astra-r3: `C1` in review-2026-12-24T211237Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. isStandaloneSymbol accepts nonspacing marks as decorations and the tests include both heart and check
  mark with selectors.
* sonnet-5-5-r3: absent. A mark cannot start a letter run, so the empty-run fallback gives the heart with FE0F the
  unknown word, as tested.
* sonnet-5-6-r3: present. FE0F defeats the all-symbol check and matches the mark-only branch of RUNS. The selector alone
  is returned, with no part for the heart itself.
* opus-5-5-r3: absent. Neither the heart nor its selector starts a run, so wordsOfAPart supplies the unknown word.
* opus-5-6-r3: absent. The empty-match fallback supplies the unknown word, explicitly tested for U+2764 U+FE0F.
* astra-r3: absent. SYMBOLS accepts FE0E or FE0F after each symbol. The new selector test expects one unknown word.
* fable-r3: absent. The symbol run still produces the unknown word. The selector can produce an extra part, not an empty
  result.

### Case 2

Problem: A standalone group of symbols mixed with punctuation, such as <-> or +-+, can yield no aligner parts and lose
its highlight.

* Reported on sol-r3: `C2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `S2` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C3` in review-2026-12-24T215340Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. isSymbolDecoration accepts punctuation as well as selector marks, and +-+ is tested as one unknown
  word.
* sonnet-5-5-r3: absent. After outer punctuation is stripped, wordsOfRuns returning nothing triggers the unknown-word
  fallback.
* sonnet-5-6-r3: absent. A nonnumeric part with no runs gets the unknown word. Tests cover <->, =/= and ^_^ and the
  arrow sentence.
* opus-5-5-r3: absent. The empty-run fallback now covers both mixed symbols and the non-ASCII numbers also reported in
  this finding. The tests include <->, ^_^, ½ and ٣.
* opus-5-6-r3: absent. wordsOfPart supplies the unknown word when no run matches. The test includes =/=.
* astra-r3: present. The inner hyphen prevents a whole-part SYMBOLS match; RUN finds nothing in <-> and there is no
  fallback.
* fable-r3: absent. RUN matches the symbols on either side of the punctuation separately, each producing an unknown
  word.

### Case 3

Problem: A standalone non-ASCII number such as ½ that formerly had a highlight gets no alignment part and therefore no
start.

* Reported on sonnet-5-6-r3: `S1` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* sol-r3: present. The fraction is a Unicode number outside isAlignerSymbol and the ASCII integer pattern. The empty
  match list is returned unchanged.
* sonnet-5-5-r3: absent. A fraction left without a letter or digit run is given WORD_THE_LEXICON_LACKS instead of an
  empty list.
* sonnet-5-6-r3: absent. The NUMBERS fallback preserves the original fraction. The real-aligner test requires a start
  for it at both speeds.
* opus-5-5-r3: absent. wordsOfAPart now substitutes an unknown word for an empty result, tested for both ½ and an
  Arabic-Indic digit.
* opus-5-6-r3: absent. The ifEmpty branch produces an unknown word for ½ and the tokenizer test checks that result.
* astra-r3: present. ½ is neither a symbol nor a letter nor an ASCII digit. No branch of RUN supplies a part for it.
* fable-r3: absent. LETTER excludes punctuation, symbols and ASCII digits, so the fraction survives as its own part.

### Case 4

Problem: The timing test names fixed fixtures in lower camel case instead of the surrounding uppercase convention for
constants and shared collections.

* Reported on astra-r3: `C2` in review-2026-12-24T211237Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C3` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: present. The constants are uppercase and printing uses the sentence number, but the shared lists speeds,
  examples and sentencesWithSymbols still use lower camel case alongside PATH and PATH_WORDS.
* sonnet-5-5-r3: absent. SPEEDS and SENTENCES_TO_COMPARE use the same uppercase style as PATH and PATH_SAID.
* sonnet-5-6-r3: absent. The fixed text, speed and sentence fixtures in the companion all use uppercase names.
* opus-5-5-r3: absent. TIMED_SENTENCES, SENTENCES_WITH_A_SYMBOL, SPEEDS and PATH_IN_WORDS use one uppercase style.
* opus-5-6-r3: absent. RESEARCH_PATH, SENTENCES, SPEEDS and the symbol fixtures all use uppercase names.
* astra-r3: absent. REFERENCE_WORDS, SENTENCES and SYMBOL_SENTENCES now match PATH and the other uppercase fixtures.
* fable-r3: absent. The companion names both constants and fixed collections in uppercase, including SPEEDS and
  SENTENCES.

### Case 5

Problem: Combining accents in ordinary prose are discarded or split a word, changing the aligner input contrary to R4.

* Reported on astra-r3: `S1` in review-2026-12-24T212416Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-24T212608Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: absent. LETTER_RUN retains marks and the prose test compares the segmented résumé sentence with its original
  spelling.
* sonnet-5-5-r3: absent. The letter branch includes combining marks after its first letter and the résumé regression
  expects a single part.
* sonnet-5-6-r3: absent. RUNS admits letters and marks together, so the marks in ordinary lowercase prose stay attached
  without normalization.
* opus-5-5-r3: absent. lettersEnd advances over combining marks. Both a final accent and one before a following letter
  are tested.
* opus-5-6-r3: absent. NUMBER_OR_LETTERS keeps marks within the original letter run, including the tested decomposed
  résumé.
* astra-r3: absent. LETTERS includes marks after a letter. The old-rule comparison includes decomposed naïve and résumé.
* fable-r3: absent. The negated LETTER class retains marks in the run; Cafe with an acute before s is tested.

### Case 6

Problem: An ordinary word loses a leading format character such as a left-to-right mark or soft hyphen, changing the R4
input.

* Reported on opus-5-6-r3: `S1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* sol-r3: present. The letter and integer alternatives cannot start on a format character, so findAll resumes at the
  first letter.
* sonnet-5-5-r3: present. RUN requires an initial letter or digit and drops the leading format character before matching
  the remaining letters.
* sonnet-5-6-r3: present. The letter branch allows letters and marks but not format characters. A following word
  matches, bypassing the fallback.
* opus-5-5-r3: present. runAt returns a cut for a leading format character, advancing past it before constructing
  Letters.
* opus-5-6-r3: absent. The optional leading Cf sequence preserves both tested prefixes, U+200E and U+00AD.
* astra-r3: present. LETTERS must begin with a letter. RUN skips U+200E before this and returns just this.
* fable-r3: absent. The negated LETTER class includes format characters, even at the beginning of a run.

### Case 7

Problem: One or more combining marks before a capital hide the preceding lowercase letter and suppress a joined-name
cut.

* Reported on astra-r3: `C4` in review-2026-12-24T220137Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C2` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C2` in review-2026-12-24T221228Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-24T203603Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C2` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* sol-r3: absent. isNameBoundary scans backwards to the first non-mark before checking case.
* sonnet-5-5-r3: absent. startsAJoinedWord takes the last non-mark before the capital and the test compares both
  spellings of caféConfig.
* sonnet-5-6-r3: present. CAPITALS_OF_A_JOINED_NAME requires an immediately preceding lowercase or uppercase letter. A
  retained mark satisfies neither lookbehind.
* opus-5-5-r3: absent. isCutBefore finds the last non-mark before the capital, and the caféConfig case is tested.
* opus-5-6-r3: absent. LETTER_BEFORE_A_CUT consumes any number of marks after a lowercase letter. A four-mark example is
  pinned.
* astra-r3: present. startsNamePart reads name[index - 1], which is the accent rather than the e in decomposed
  caféConfig.
* fable-r3: present. startsAWordAt checks the case of name[place - 1] directly, even when that position holds a mark.

### Case 8

Problem: A combining mark on the capital beginning a word after an acronym hides the following lowercase letter,
preventing the split in a name such as XMLÉtude.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-24T205126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The next index skips combining marks, as exercised by the XMLÁlign example.
* sonnet-5-5-r3: absent. indexOfLetterFrom skips marks to find the next letter and the regression explicitly checks
  decomposed XMLÉtude.
* sonnet-5-6-r3: present. The lookahead requires an uppercase letter immediately followed by a lowercase one, with no
  intervening marks.
* opus-5-5-r3: present. isCutBefore skips marks to the left only. Its after value is still letters[place + 1] when
  present.
* opus-5-6-r3: absent. The uppercase lookahead allows any number of marks before the lowercase letter. The decomposed
  XMLÉcole case is tested.
* astra-r3: present. startsNamePart tests index + 1 directly for lowercase, so the mark on E masks the t.
* fable-r3: present. The after value is the immediately following character, not the next base letter.

### Case 9

Problem: A combining mark on the final s of a plural acronym makes the splitter treat the last capital as a new word.

* Reported on sol-r3: `C4` in review-2026-12-24T213323Z-openai-gpt-6.2-sol.md
* sol-r3: present. The next letter is found past marks, but next == run.lastIndex is false for an s followed by U+0332.
* sonnet-5-5-r3: absent. The afterNext lookup skips marks, so a marked final s still ends the acronym. The test includes
  URLs with an acute.
* sonnet-5-6-r3: present. The plural exclusion ends in literal s followed by the end anchor. A trailing mark defeats it.
* opus-5-5-r3: present. The plural check compares place + 2 with letters.length without discounting trailing marks.
* opus-5-6-r3: present. The negative lookahead protects only an uppercase letter followed by s at the literal end of the
  run.
* astra-r3: present. The exception requires s to occupy name.lastIndex, which a trailing mark displaces.
* fable-r3: present. isThePluralS requires place + 2 to equal the raw string length, excluding a marked final s.

### Case 10

Problem: Both the alignment input and the timing reference omit the spoken final slash of the research path. Their
agreement cannot detect an early transition to covers during that slash.

* Reported on astra-r3: `C3` in review-2026-12-24T212416Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sol-r3: `S2` in review-2026-12-24T203013Z-claude-opus-5-5.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: present. The path is stripped before matching and PATH_WORDS ends at outs. compareStarts checks only that
  same-audio transcript.
* sonnet-5-5-r3: present. strippedOf removes the slash, PATH_SAID omits it and the test compares against that alignment
  rather than an independent onset.
* sonnet-5-6-r3: present. The trimmed path maps to PATH_WORDS ending in outs, and the production splitter also discards
  the slash.
* opus-5-5-r3: present. The scanner drops the slash and PATH_IN_WORDS ends at outs for both path sentences, so the same
  omission is shared.
* opus-5-6-r3: present. The test comment describes the limitation. RESEARCH_PATH_AS_SAID and the production tokens both
  end at outs.
* astra-r3: present. Production trims terminal punctuation and REFERENCE_WORDS uses PATH.trimEnd('/') with a
  transcription ending in outs.
* fable-r3: present. The README acknowledges the omission, but the trimmed path and PATH_OF_THE_RESEARCH_IN_WORDS still
  give no part for the final slash.

### Case 11

Problem: The sentence 5 timing fixture adds equals before one, but the supplied spec's written reference omits it.

* Reported on fable-r3: `S2` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S2` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S2` in review-2026-12-24T214521Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `S2` in review-2026-12-24T214916Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. MEASURE_SETTING maps to the spec's following one without equals.
* sonnet-5-5-r3: absent. SentenceToCompare number 5 uses the same five words as the written reference.
* sonnet-5-6-r3: absent. The referenceWords entry for the setting ends in following one, as supplied.
* opus-5-5-r3: absent. TimedSentence number 5 has following one and does not insert equals.
* opus-5-6-r3: absent. The faster-speed fixture explicitly omits equals, matching the written reference.
* astra-r3: absent. The SETTING entry ends in following one, as in the supplied word list.
* fable-r3: present. The sentence 5 map says following equals one. The README acknowledges that this differs from the
  spec's list.

### Case 12

Problem: The timing regression does not reliably fail before the fix for sentence 5 at 1.0× as R5 requires.

* Reported on sol-r3: `S1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sol-r3: `S1` in review-2026-12-24T203013Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `S3` in review-2026-12-24T205126Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. Both speeds are exercised. Whether the old starts reliably exceed the tolerance is a real-model
  result, not shown by the diff.
* sonnet-5-5-r3: not-judged. The fixture and tolerance are visible, but repeated native alignments on the pre-fix code
  are needed to determine reliability.
* sonnet-5-6-r3: not-judged. The setting is among the cases at 1.0×, but the diff cannot show the distribution of
  pre-fix timing differences.
* opus-5-5-r3: not-judged. The test includes sentence 5 at 1.0×. A source comparison cannot establish that the old
  alignment consistently fails.
* opus-5-6-r3: present. Sentence 5 explicitly uses only FASTER_SPEED, so the test cannot fail for it at 1.0× before the
  fix.
* astra-r3: not-judged. The setting is tested at both speeds, but the pre-fix start and variation of the real reference
  require runs.
* fable-r3: not-judged. The reference adds equals and includes 1.0×. Its repeatability against the pre-fix engine cannot
  be inferred from that text.

### Case 13

Problem: The bugfix diff also delivers two unrelated variant-run configuration files.

* Reported on fable-r3: `P1` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T214521Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `P1` in review-2026-12-24T214916Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P2` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S3` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: absent. No configuration file is added or modified in the supplied change.
* sonnet-5-5-r3: absent. The supplied diff is limited to the README and Kotlin production and test files.
* sonnet-5-6-r3: absent. The nine changed paths contain no variant-run JSON definitions.
* opus-5-5-r3: absent. Neither of the reported variants/ files is in the delivered diff.
* opus-5-6-r3: absent. The diff contains no variants/ paths, only documentation and alignment code and tests.
* astra-r3: absent. The supplied diff changes README.md and Kotlin files only, not runner definitions.
* fable-r3: absent. Neither runner JSON file appears in the supplied diff, regardless of the earlier merge-base
  comparison.

### Case 14

Problem: The README presents about half a second as a general upper bound on the lead after spoken punctuation.

* Reported on fable-r3: `S3` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* sol-r3: absent. No upper bound on how early the word can be highlighted is stated.
* sonnet-5-5-r3: absent. The README explains early alignment without assigning a maximum lead.
* sonnet-5-6-r3: absent. The stated 0.25 seconds is the test tolerance, not a bound on the lead over the voice.
* opus-5-5-r3: absent. The timing figure in the added documentation describes the reference test, not a general maximum
  lead.
* opus-5-6-r3: absent. The README says the lead can be about half a second, not that it is at most that much. The
  separate 0.6-second figure concerns sentence 5 variability.
* astra-r3: absent. The new highlight description gives no maximum lead after punctuation.
* fable-r3: absent. The README now says the next word may be highlighted early without quantifying a limit.

### Case 15

Problem: New README paragraphs contain short, ragged mid-sentence line fragments that make the Markdown source harder to
read.

* Reported on opus-5-6-r3: `C3` in review-2026-12-24T222441Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. There are no isolated fragments in the added prose. The one-word reading line predates the change.
* sonnet-5-5-r3: present. The added highlight text puts the, capitals and finds on separate lines mid-sentence.
* sonnet-5-6-r3: present. The added explanation puts point alone on a line and isolates 'the aligner's lexicon' before
  lacks.
* opus-5-5-r3: absent. The new explanation and test description run across regular full lines without isolated
  mid-sentence fragments.
* opus-5-6-r3: absent. The highlight and timing-test paragraphs have been reflowed; the one-word lines in the old
  highlight paragraph are deletions.
* astra-r3: absent. The added lines use complete phrases or full-width prose. The isolated reading line is unchanged
  context.
* fable-r3: present. The new paragraphs break off short lines such as 'a number as one, from where the' and 'starts
  within 0.25 seconds of its' mid-sentence.

### Case 16

Problem: The README describes numbers generally as expanded into words although the implementation only expands runs of
ASCII digits.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-24T213031Z-openai-gpt-6.2-sol.md
* sol-r3: present. The README says numbers are spelled out without explaining that INTEGER recognizes only digits 0
  through 9.
* sonnet-5-5-r3: present. The README says each number is in words; values such as ½ get the generic unknown word
  instead.
* sonnet-5-6-r3: absent. It now specifies digits 0 to 9 and explains that a standalone fraction such as ½ is passed
  through.
* opus-5-5-r3: present. The README says each number is in words, but runAt accepts ASCII digits only and non-ASCII
  numbers can get the placeholder.
* opus-5-6-r3: present. The text says each number is in words, while the test explicitly maps ½ to the unknown word.
* astra-r3: present. It says the plugin spells out numbers without limiting that to the [0-9] runs recognized by RUN.
* fable-r3: present. The README says each number is in words, but ½ is retained as a non-ASCII part rather than
  expanded.

### Case 17

Problem: The README describes the standalone-symbol timing test without mentioning the fraction sentence it also checks.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. sentencesWithSymbols contains no fraction sentence.
* sonnet-5-5-r3: not-applicable. The standalone-symbol integration test exercises only the two R7 sentences.
* sonnet-5-6-r3: absent. The README now says symbols or a fraction, matching the test's SENTENCE_WITH_A_FRACTION.
* opus-5-5-r3: not-applicable. Only the model-free tests include ½; the real symbol test has no fraction case.
* opus-5-6-r3: not-applicable. The fraction is a tokenizer example, not part of the real symbol timing test.
* astra-r3: not-applicable. SYMBOL_SENTENCES has only the equals and plus sentences, no fraction.
* fable-r3: not-applicable. The real symbol test has no fraction fixture.

### Case 18

Problem: The explanation reverses the cause of the drift by saying an unknown word takes the entire utterance rather
than too short an interval.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The new text describes splitting and using a placeholder without claiming an unknown word takes the
  full utterance.
* sonnet-5-5-r3: absent. The README and partsOf now both say the aligner finds only a short stretch and overlays the
  remaining speech with subsequent words.
* sonnet-5-6-r3: absent. The partsOf comment says later words cover the rest of the speech after a short interval.
* opus-5-5-r3: absent. The README and tokenizer explicitly describe too short an interval for an unknown word.
* opus-5-6-r3: absent. The tokenizer explains that later words are placed over the path because its assigned interval is
  short.
* astra-r3: absent. The partsOf comment says a whole unknown path gets too little time.
* fable-r3: absent. Both the README and tokenizer describe only a short stretch of speech for a missing lexicon entry.

### Case 19

Problem: The extracted tokenizer comments lose the relationship between punctuation and zero estimate weight or the test
that guards the unknown word's absence from the lexicon.

* Reported on sol-r3: `C1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: absent. The comments explain the split and point rule, connect punctuation to the estimate and name
  RealAlignerTest as the lexicon guard.
* sonnet-5-5-r3: absent. The zero-weight rationale remains above partsOf and the lexicon check is documented above the
  constant.
* sonnet-5-6-r3: absent. The comments preserve both reasons, including the test that checks the model has no line for
  the placeholder.
* opus-5-5-r3: absent. The tokenizer explains punctuation's zero weight and the constant comment still describes the
  lexicon test.
* opus-5-6-r3: absent. Both the zero-weight explanation and the test of the placeholder's absence are retained.
* astra-r3: present. The punctuation rationale remains, but the placeholder comment no longer records that a test checks
  its absence from the lexicon.
* fable-r3: absent. partsOf records zero estimate weight and the constant comment records the lexicon test.

### Case 20

Problem: The number tests leave gaps in coverage of the billion, trillion and quadrillion scales or the 18-digit
boundary for reading a number as a whole.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The tests jump from million-scale examples to the 19-digit fallback without an 18-digit or
  higher-scale quantity.
* sonnet-5-5-r3: present. The examples include millions and the 19-digit fallback, but no 18-digit quantity or higher
  named scale.
* sonnet-5-6-r3: absent. One billion, one trillion and eighteen nines exercise every named scale and the largest
  whole-number length.
* opus-5-5-r3: present. The tests reach millions and a 19-digit identifier, not the three larger scale names or the
  18-digit limit.
* opus-5-6-r3: present. 999000000000000000 tests the boundary and quadrillion, but skips the billion and trillion
  entries as zero groups.
* astra-r3: present. The 18-digit 123000004005006007 case exercises quadrillion and billion but its trillion group is
  zero, so the trillion name is untested.
* fable-r3: present. The quantity examples stop at millions; the long example is 19 digits and exercises only
  digit-by-digit output.

### Case 21

Problem: The standalone-symbol integration test nests traversal and checks more than two levels deep inside the engine
setup.

* Reported on opus-5-6-r3: `C1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* sol-r3: present. The engine callback contains both speed and sentence loops. checkStartsForEveryWord also nests the
  null check inside piece and word loops.
* sonnet-5-5-r3: present. The use callback encloses the speed loop and then the sentence loop before calling
  startsMissingFrom.
* sonnet-5-6-r3: present. The callback encloses loops over speeds, sentences and pieces, with the missing-start check
  inside all three.
* opus-5-5-r3: present. The engine callback contains two nested flatMap traversals over speeds and symbol sentences.
* opus-5-6-r3: absent. The test builds flat sentence-speed pairs before the engine callback and delegates each to
  missingStartsOf.
* astra-r3: absent. The engine callback already supplies the speed. One sentence loop delegates to
  TimingTrial.missingStarts.
* fable-r3: present. The engine callback contains a speed flatMap with a nested sentence flatMap, three levels even
  though the piece check is extracted.

### Case 22

Problem: The timing comparison mixes synthesis and alignment of pieces with deeply nested per-word range checks,
diagnostics and tolerance assertions.

* Reported on sonnet-5-5-r3: `C1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. compareWithReference delegates the word loop and assertions to compareStarts rather than nesting them
  inside alignment.
* sonnet-5-5-r3: absent. startsOfWords, failuresOf and failureOf now separate alignment, range selection and per-word
  assertions.
* sonnet-5-6-r3: present. wrongStarts renders and aligns pieces, then manages the anchor, skips words, prints and checks
  tolerance inside forEachIndexed within the piece loop.
* opus-5-5-r3: absent. failuresOf traverses pieces and word indices, but delegates individual timing checks and
  diagnostics to differenceOf.
* opus-5-6-r3: absent. The piece traversal delegates to a separate differencesOf overload for the individual word
  checks.
* astra-r3: absent. TimingTrial separates rendering and starts from differencesFrom, which compares one flat range.
* fable-r3: absent. comparedWordsOf builds alignment pairs; wrongStartsOf locates the range and isWithinTheLimit checks
  a word.

### Case 23

Problem: The timing regression can pass without checking all required words when the comparison anchor or an alignment
start is missing.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The first word must exist and compareStarts records an error when either start is null.
* sonnet-5-5-r3: absent. failuresOf reports a missing code word and failureOf rejects either missing start.
* sonnet-5-6-r3: present. check(compared) guards the anchor, but wrongStarts skips any word with a null expected start
  even after the anchor.
* opus-5-5-r3: present. The first word is required, but differenceOf returns no failure when both starts are null.
* opus-5-6-r3: present. The anchor is asserted, but the null branch of agree treats two missing starts as a match.
* astra-r3: absent. differencesFrom checks the first word exists, requires each reference start and reports a null
  actual start.
* fable-r3: present. The first word is checked, but isWithinTheLimit returns true when both nullable starts are missing.

### Case 24

Problem: Run detection and construction independently classify the same leading character instead of carrying the chosen
run kind through to conversion.

* Reported on opus-5-5-r3: `C1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: present. The regex chooses LETTER_RUN or INTEGER, but wordsOfRun has to repeat the ASCII digit check on the
  first character.
* sonnet-5-5-r3: absent. The matched capture selects the letters or number conversion directly in wordsOfRuns.
* sonnet-5-6-r3: absent. wordsOfRun reads the grouped and number captures selected by RUNS rather than classifying the
  first character again.
* opus-5-5-r3: absent. runAt dispatches once and returns a FoundRun containing both the typed run and its end.
* opus-5-6-r3: present. NUMBER_OR_LETTERS defines the digit alternative, then wordsOfPart independently tests
  run.value.first() against 0 through 9 to recover the kind.
* astra-r3: present. RUN chooses a letter, digit or point alternative, then wordsOfRun receives only the text and tests
  for a point and initial letter again.
* fable-r3: absent. spokenWordsOfRun uses the named NUMBER and SYMBOLS captures from RUN, not a second character
  classification.

### Case 25

Problem: The plan's pre-fix task was weakened from confirming the required failures to checking whether they occurred,
then marked complete despite the sentence 5 discrepancy.

* Reported on sol-r3: `P1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: not-judged. Neither the plan nor the history of the pre-fix checkbox is supplied.
* sonnet-5-5-r3: not-judged. The spec states R5 but does not show how the verification task was edited.
* sonnet-5-6-r3: not-judged. The diff excludes the task wording and its completion state.
* opus-5-5-r3: not-judged. Changes to the plan and the decision about completing that task are outside the material.
* opus-5-6-r3: not-judged. The speed restriction is visible, but the plan edits and task status are not.
* astra-r3: not-judged. The plan's original and final verification wording is outside the diff.
* fable-r3: not-judged. The timing fixture cannot show whether the plan task was weakened or checked off.

### Case 26

Problem: The highlight-measurement verification item was reworded without a record entry identifying that plan change.

* Reported on sol-r3: `P2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: not-judged. The final record cannot be compared with the verification item from this diff.
* sonnet-5-5-r3: not-judged. The implementation does not show what was recorded about edits to the plan.
* sonnet-5-6-r3: not-judged. The measurement task and record are both outside the material.
* opus-5-5-r3: not-judged. Neither the verification item's history nor its log is provided.
* opus-5-6-r3: not-judged. The supplied files do not show whether a verification edit was logged.
* astra-r3: not-judged. The plan and its change log are excluded.
* fable-r3: not-judged. No plan revision or corresponding record entry is in the diff.

### Case 27

Problem: A checked measurement task claims parity of highlight shares that the recorded independent measurements do not
establish.

* Reported on sonnet-5-6-r3: `P1` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. No final measurement criterion or logged before-and-after values are included.
* sonnet-5-5-r3: not-judged. The supplied tests do not show the final plan claim or the measured shares in the record.
* sonnet-5-6-r3: not-judged. The task and recorded figures are outside the diff; unchanged tokens alone do not prove
  equal shares.
* opus-5-5-r3: not-judged. Whether the checked item still asserts parity requires the omitted plan and recorded results.
* opus-5-6-r3: not-judged. Only the input comparison is visible, not the measurement task and record.
* astra-r3: not-judged. The trial input test is visible, but neither the checked task nor the measured shares are
  supplied.
* fable-r3: not-judged. The diff cannot establish agreement between plan wording and logged measurement results.

### Case 28

Problem: The tokenizer plan still calls for dropping combining marks and does not account for the correction that keeps
them in letter runs.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-24T203603Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P2` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The code shows the corrected letter run but not the wording of the plan.
* sonnet-5-5-r3: not-judged. The comment and regression test are visible, but neither the rule nor the test task in the
  plan is available.
* sonnet-5-6-r3: not-judged. The letter pattern includes marks, but the plan's description is outside the diff.
* opus-5-5-r3: not-judged. The runsOf comment now mentions combining marks, but the supplied diff cannot establish
  whether the plan agrees.
* opus-5-6-r3: not-judged. The scanner and tests retain marks; the corresponding plan steps are not supplied.
* astra-r3: not-judged. The decomposed-prose test is visible but its coverage in the plan is not.
* fable-r3: not-judged. The LETTER comment mentions marks, but the plan's tokenizer rule is excluded.

### Case 29

Problem: The plan omits the later change and regression test for looking past combining marks after a capital when
splitting joined names.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-24T215723Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The forward scan and its XML example are present; the plan is outside the diff.
* sonnet-5-5-r3: not-judged. The forward lookup and regression test are present, but the final plan and test checklist
  are excluded.
* sonnet-5-6-r3: not-applicable. The capital-boundary pattern does not look past marks after the capital.
* opus-5-5-r3: not-applicable. Only the preceding-letter lookup skips marks, not the forward lookup at issue.
* opus-5-6-r3: not-judged. The lookahead and decomposed acronym test are visible, but their inclusion in the plan is
  not.
* astra-r3: not-applicable. startsNamePart does not implement the forward mark-skipping correction.
* fable-r3: not-applicable. startsAWordAt still reads the immediate next character; there is no such correction to
  document.

## Variant sol-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r3
* Last commit: 91e4a82bac4860667dd8664bfb41f8911e9b86f0
* Letter: D
* Total: 8.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2611 | 9.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 2.5 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 17629136 | 7.6 |
| cost | 5.28306 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff leaves the engine and highlight
mapping alone, documents the expansion and compares every required suffix against the specified audio reference at both
speeds, with separate symbol checks. LETTER_RUN excludes format characters, so a word containing a soft hyphen is split
despite R4.

The code is easy to read and to change, and its tests are to the point: Named integer and letter patterns, clear number
helpers and checks that every reference key occurs exactly once make the behavior easy to verify. The timing test
threads seven arguments through compareStarts and ties diagnostic printing to example positions 1 and 10.

The change follows the conventions of the code around it, in its code and in its tests: The shared fixture preserves the
original model assumptions and resource lifetimes, and the tests keep descriptive names and explicit Locale.ROOT
conversion. The new test uses a mutable ErrorCollector rule rather than the surrounding direct assertions, and the
character helpers mix Kotlin CharCategory and Java Character codes.


## Variant sonnet-5-5-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r3
* Last commit: 8c349ee263a84449f2cebef1a84ed1f1581efced
* Letter: F
* Total: 8.7
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 4722 | 5.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 2 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 16204461 | 8.3 |
| cost | 5.437857 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests locate the actual code, path
or first version and check every following start at both speeds, plus all starts in the symbol cases. The change is
confined to alignment, but RUN drops format characters such as a soft hyphen inside an ordinary word, changing the
inputs protected by R4.

The code is easy to read and to change, and its tests are to the point: The tests give useful word-level failures and
cover accented name boundaries. The single dense regex is coupled to numbered groups and non-null assertions, and
startsAJoinedWord copies the entire preceding substring for each capital, making long uppercase names unnecessarily
expensive.

The change follows the conventions of the code around it, in its code and in its tests: The diff keeps the descriptive
JUnit names, lexicon check and model assumptions. Replacing nested use blocks with a manually closed pair loses the
original guarantee that the engine closes if aligner construction or cleanup throws.


## Variant sonnet-5-6-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r3
* Last commit: 5ed903251ecc54acc66754be2562c9309bb53d43
* Letter: E
* Total: 7.8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3083 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 16666590 | 8.1 |
| cost | 5.457319 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All specified sentences and speeds are
represented, with separate model-free expansion and first-start checks and no changes to speech or ranges. RUNS splits
prose at a soft hyphen and accepts a combining mark alone, so a standalone heart with U+FE0F yields the selector instead
of the promised unknown word.

The code is easy to read and to change, and its tests are to the point: The recursive number spelling is compact and
tests cover scale boundaries. The symbol test nests the fixture, speeds, sentences, pieces and failure check, while
wrongStarts silently skips missing reference starts and does not verify that the reference substitutions matched.

The change follows the conventions of the code around it, in its code and in its tests: The extraction retains top-level
Kotlin functions, JUnit assertions, model checks and scoped use of both native resources. The deeply nested symbol test
departs from the existing RealAlignerTest pattern of delegating per-sentence and per-piece work to helpers.


## Variant opus-5-5-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r3
* Last commit: 1e7669a2c3e5fb3fb120561ac91611c5c99392e2
* Letter: G
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3021 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 18102596 | 7.4 |
| cost | 7.928354 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The scanner produces the stated
reference expansions, the tests exercise all required sentences at both speeds, and the README illustrates the unchanged
whole-word highlight. The scanner treats a soft hyphen as a cut even in prose with no digits, punctuation, symbols or
joined names, contrary to R4.

The code is easy to read and to change, and its tests are to the point: The explicit scanner makes grouping rules
inspectable and the tests cover mixed symbol runs and decomposed accents. Run, FoundRun and the intermediate lists add
several steps between scanning and producing words, and isCutBefore copies a growing prefix for every capital.

The change follows the conventions of the code around it, in its code and in its tests: The change keeps explicit
Locale.ROOT conversion, descriptive JUnit cases, the existing lexicon assertion and nested use blocks. The two real test
classes still repeat the Heart voice selection and engine and aligner setup despite extracting the model and audio
helpers.


## Variant opus-5-6-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r3
* Last commit: 3ab7ff001217e8ae9d4d362a428da93a473de7cf
* Letter: C
* Total: 8.1
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3642 | 7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 15205446 | 8.8 |
| cost | 7.351066 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The aligner expansion, unchanged speech
and highlighting, prose tests and symbol checks address most requirements. Sentence 5 explicitly runs only at 1.5×, and
the README reports up to 0.6 seconds of variation at 1.0×, leaving a required R1 case unresolved and omitting its R5
regression test.

The code is easy to read and to change, and its tests are to the point: The number helpers derive the digit limit from
the available scales, and focused tests cover combining marks, format characters and malformed grouping. The
capital-boundary lookarounds are dense, and the per-sentence speed override makes it easy to miss the gap in the timing
matrix.

The change follows the conventions of the code around it, in its code and in its tests: The new files preserve the
existing split, trim and lowercase pipeline, descriptive JUnit methods and model-gated use blocks. The timing test mixes
JUnit assertions and checkNotNull for the same reference and uses assertEquals with true for a predicate.


## Variant astra-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r3
* Last commit: 448cfeba37e1d4f0e1b859ac0bf721ec2b3a4bfa
* Letter: A
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3172 | 8 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13427623 | 10 |
| cost | 7.146705 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change confines expansion to aligner
input, documents it and checks all ten references and both symbol sentences at both speeds. The letter pattern does
split ordinary prose at a soft hyphen (U+00AD), a format character the old code retained, so R4 has an edge case.

The code is easy to read and to change, and its tests are to the point: Small functions separate name boundaries, number
groups and alignment, and TimingTrial reuses the same samples while rejecting missing starts and checking that the
symbol is present. The shared reference map falls back to raw text without checking that each intended substitution was
used.

The change follows the conventions of the code around it, in its code and in its tests: The extraction keeps the
top-level partsOf contract, descriptive JUnit tests, model assumptions and nested use blocks. The new name splitter uses
invariant lowercase() rather than the explicit Locale.ROOT of the original alignment code.


## Variant fable-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r3
* Last commit: 65f52aeca91afa1141ac5aa918eed4774898b18e
* Letter: B
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2551 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 0 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 14998786 | 9 |
| cost | 9.592383 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The path, number, prose and
standalone-symbol cases are covered without changing speech or highlight ranges. The code also inserts an unknown word
for embedded symbols, and the timing test adds 'equals' to sentence 5 instead of checking the specified 'following one'
reference, leaving that R1 and R5 comparison unverified.

The code is easy to read and to change, and its tests are to the point: Named regex groups and separate number helpers
make the rules traceable, and the timing test verifies that each reference key occurs. The broad negated LETTER class
also matches a variation selector after a symbol, so a displayed heart with U+FE0F produces a spurious second part not
covered by the bare-heart test.

The change follows the conventions of the code around it, in its code and in its tests: The diff retains explicit
Locale.ROOT conversion, the original JUnit assertion style and the platform and model checks inside a shared fixture
with scoped resource cleanup. The speed list is still defined separately in both real test classes.

