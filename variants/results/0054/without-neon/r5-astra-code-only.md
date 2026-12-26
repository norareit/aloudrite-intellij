# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: fable-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | fable-r5 |
| 2 | 8.6 | sol-r5, opus-5-5-r5, opus-5-6-r5 |
| 5 | 8.5 | sonnet-5-5-r5 |
| 6 | 8.2 | astra-r5 |
| 7 | 7.8 | sonnet-5-6-r5 |

## Without each criterion

* Without `open-findings`: fable-r5
* Without `checks`: fable-r5
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-5-r5, opus-5-6-r5,
  fable-r5 (differs from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: fable-r5
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r5, fable-r5
  (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r5.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r5.json
* Re-weighted from the report:
  .variants/0054-the-word-after-a-spoken-symbol-comes-early/scores-2026-12-26T021038.160Z.json
* The variants were cut from: 58d6c12a807c7e22f6f2f3e9920788cc8c9a16fb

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
| 1 | yes | opus-5-6-r5, sol-r5, fable-r5, astra-r5, sonnet-5-5-r5, sonnet-5-6-r5 | sonnet-5-6-r5, opus-5-5-r5, astra-r5 |
| 2 | yes | opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 3 | yes | opus-5-6-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 4 | yes | opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 5 | no | opus-5-6-r5, opus-5-5-r5, sonnet-5-5-r5, sonnet-5-6-r5 | - |
| 6 | no | opus-5-6-r5, fable-r5, opus-5-5-r5, sonnet-5-5-r5 | - |
| 7 | yes | opus-5-6-r5 | sonnet-5-5-r5 |
| 8 | no | sol-r5, astra-r5, opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 9 | yes | sol-r5, astra-r5 | sonnet-5-6-r5, opus-5-6-r5 |
| 10 | yes | sol-r5, astra-r5, opus-5-5-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 11 | no | sol-r5 | opus-5-6-r5, fable-r5 |
| 12 | yes | sol-r5 | sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 13 | yes | fable-r5, sonnet-5-6-r5 | - |
| 14 | yes | astra-r5 | sol-r5 |
| 15 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 16 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 17 | no | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 18 | no | opus-5-5-r5 | - |
| 19 | yes | opus-5-5-r5, sonnet-5-5-r5 | sol-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 20 | no | opus-5-5-r5 | - |
| 21 | yes | opus-5-5-r5 | sonnet-5-6-r5, opus-5-5-r5 |
| 22 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 23 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | sol-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 24 | no | sonnet-5-5-r5 | - |
| 25 | yes | sonnet-5-5-r5 | - |
| 26 | no | sonnet-5-5-r5 | - |
| 27 | yes | sonnet-5-6-r5 | - |
| 28 | no | sonnet-5-6-r5 | - |

### Case 1

Problem: A standalone full stop at a piece boundary is given a spurious 'dot', including when the sentence cut retains
trailing white space.

* Reported on opus-5-6-r5: `S1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S2` in review-2026-12-26T003107Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S1` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-26T012716Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-26T013902Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S5` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. The check requires both adjacent spaces and end < lastNonBlankIndex. Tests cover a final period and a
  cut before another sentence.
* sonnet-5-5-r5: absent. The prefix and suffix must each contain nonblank text besides the adjacent spaces. Both forms
  of terminal stop have regression tests.
* sonnet-5-6-r5: present. whiteSpaceAround explicitly counts the start and end as white space and also accepts a
  trailing separator. Both flags make a lone dot spoken.
* opus-5-5-r5: present. CharactersAround maps missing and blank neighbors alike to null. isDotSaid returns true for two
  Neighbor.Edge values.
* opus-5-6-r5: absent. whiteSpaceAround requires actual preceding space and a lowercase letter beyond the following
  space. Neither an empty nor a blank suffix qualifies.
* astra-r5: present. getOrNull excludes missing neighbors, but a retained separator in 'Log the output . ' still
  satisfies both isWhitespace checks.
* fable-r5: absent. The following text must start with white space and be nonblank. The regression explicitly checks the
  piece 'Use . '.

### Case 2

Problem: A silent full stop before the closing quote of inline code is named 'dot' because the quote and following prose
make the rest of the piece nonblank.

* Reported on opus-5-6-r5: `S1` in review-2026-12-26T005854Z-openai-gpt-6.2-sol.md
* sol-r5: present. A closing quote after the space puts lastNonBlankIndex beyond the dot. No check distinguishes that
  quote from a following word.
* sonnet-5-5-r5: present. The quote makes the suffix not all blank, so the adjacent spaces count as internal white
  space.
* sonnet-5-6-r5: present. whiteSpaceAround checks only the adjacent spaces. It does not distinguish 'echo . ' before a
  quote from 'red . blue'.
* opus-5-5-r5: present. Both immediate spaces become Neighbor.Edge, which names the dot without looking past the space
  to the closing quote.
* opus-5-6-r5: absent. The next nonblank character must be lowercase. The closing quote fails that test, and the
  regression includes inline 'echo . '.
* astra-r5: present. The two adjacent spaces suffice regardless of the closing quote after the second space.
* fable-r5: present. The space followed by a quote passes both rest.firstOrNull()?.isWhitespace() and rest.isNotBlank().

### Case 3

Problem: The exclamation rule omits 'exclamation' before a non-ASCII digit in the same highlight word, such as an
Arabic-Indic digit.

* Reported on opus-5-6-r5: `S2` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: present. spokenNameOfSymbol tests the following character against '0'..'9' or isLetter, excluding Arabic-Indic
  digits.
* sonnet-5-5-r5: present. Beside.startsWithDigit checks '0'..'9', so ! before an Arabic-Indic digit is not named.
* sonnet-5-6-r5: present. isSymbolSaid still uses isAsciiDigit for !, excluding !٣.
* opus-5-5-r5: present. An Arabic-Indic digit becomes Token.Other and then Neighbor.Symbol, not the Number or Letters
  required after !.
* opus-5-6-r5: absent. startsWithADigit uses Char.isDigit independently of number formatting, with an explicit test for
  !٢.
* astra-r5: present. isSaid recognizes only '0'..'9' as digits after !.
* fable-r5: present. The exclamation rule accepts Beside.Number or Letters. Only ASCII DIGITS produce a number token.

### Case 4

Problem: An exclamation mark before a supplementary-plane digit loses its name when the digit starts a separate
highlight word.

* Reported on opus-5-6-r5: `S2` in review-2026-12-26T005854Z-openai-gpt-6.2-sol.md
* sol-r5: present. The following token is null at the word boundary and the piece supplies only a white-space flag.
* sonnet-5-5-r5: present. The Beside at the end of a word has no token, so startsWithDigit cannot see the adjacent
  supplementary digit.
* sonnet-5-6-r5: present. The rule needs a following token within the part and an ASCII digit. Neither condition holds
  for !𝟚.
* opus-5-5-r5: present. The adjacent code point is available, but neighborOf classifies only ASCII digits as Number. A
  supplementary digit is a Symbol, which ! rejects.
* opus-5-6-r5: present. startsWithADigit checks only the first Char of a local token. The next word's digit in !𝟚 never
  reaches it.
* astra-r5: present. symbolNamesOf sees no next token for ! at the end of its word, and isSaid accepts only ASCII
  digits.
* fable-r5: present. The adjacent word is represented only by EdgeOfThePart, which cannot qualify as a number after !.

### Case 5

Problem: The planned verification against model durations and before-and-after alignment shares was not completed for
the eight target paragraphs, which the sample measurement omitted.

* Reported on opus-5-6-r5: `P1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `P1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T012911Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. Neither the final verification checklist nor the measured paragraph shares are in the diff.
* sonnet-5-5-r5: not-judged. The diff cannot establish which model runs were completed or whether the three verification
  tasks remain open.
* sonnet-5-6-r5: not-judged. The sample and measurement code are visible, but not the final task wording or the shares
  actually obtained.
* opus-5-5-r5: not-judged. The final plan, record and before-and-after measurement output are outside the diff.
* opus-5-6-r5: not-judged. The diff shows the measurement's new input, not the verification task or sample coverage from
  its runs.
* astra-r5: not-judged. The measurement call site cannot show the results of a run or how the plan accounts for omitted
  pieces.
* fable-r5: not-judged. The timing tests compare alignments. They do not establish which duration measurements were made
  or recorded.

### Case 6

Problem: Two orchestration definitions for review ordering are included in the plugin fix despite serving no requirement
of the unit.

* Reported on opus-5-6-r5: `P2` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S2` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S3` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. There are no changes under variants/ in the supplied diff.
* sonnet-5-5-r5: absent. The diff includes plugin, test and documentation changes but neither review-order definition.
* sonnet-5-6-r5: absent. No variants/build-*.json file appears in the supplied diff.
* opus-5-5-r5: absent. The supplied diff changes no orchestration files under variants/.
* opus-5-6-r5: absent. Neither build-opus-sol.json nor build-sol-opus.json appears in the supplied diff.
* astra-r5: absent. Neither of the two variants/build-*.json files is in the change.
* fable-r5: absent. The diff contains no review-run JSON definitions.

### Case 7

Problem: The reverse traversal nests symbol decisions more than two levels deep instead of separating the per-token
decision from iteration.

* Reported on opus-5-6-r5: `C1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* sol-r5: absent. namesOfSymbols delegates the symbol and dot rules to spokenNameOfSymbol; the nested when expressions
  are outside the traversal.
* sonnet-5-5-r5: present. wordsOfTokens puts the if expressions selecting next and previous inside the SYMBOL branch of
  a when inside the reverse for loop.
* sonnet-5-6-r5: absent. The reverse map calls isSymbolSaid, which handles the dot branch outside the traversal.
* opus-5-5-r5: absent. saidSymbolsOf builds the neighbors and calls isSaid. The dot branches are in a separate function.
* opus-5-6-r5: absent. namesOfTheSymbolsSaid delegates classification to isSaid, which calls isDotSaid outside the loop.
* astra-r5: absent. The loop calls isSaid for the symbol decision rather than nesting its when inside the loop.
* fable-r5: absent. The reverse fold dispatches on token type, with the contextual decisions in spokenWordsOfSymbol and
  isDotSaid.

### Case 8

Problem: Plural initialisms such as APIs and URLs are given as one word because the spoken plural ending does not match
the letter name 'ess'.

* Reported on sol-r5: `S1` in review-2026-12-26T001902Z-claude-opus-5-5.md
* Reported on astra-r5: `S1` in review-2026-12-26T010130Z-claude-opus-5-5.md
* Reported on opus-5-5-r5: `S5` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* sol-r5: present. The intact probe compares APIs with A.P.I.S.; the fallback split keeps the plural intact and returns
  the lowercased word.
* sonnet-5-5-r5: present. The joined-name split leaves URLs together, and lettersOf includes S. in the sole comparison.
* sonnet-5-6-r5: present. The probe compares the entire plural with dotted capitals, and wordsOfLetters has no separate
  plural treatment.
* opus-5-5-r5: present. Both the dotted and the one-by-one probes pronounce the final s as a letter. Neither tests the
  spelled stem plus a plural sound.
* opus-5-6-r5: present. The joined-name split preserves the plural s and the probe compares all the letters, including
  S., without testing the stem.
* astra-r5: present. soundsOf compares the plural with every letter followed by a stop, so the final spoken z cannot
  match S.
* fable-r5: present. wordsOfLetters keeps the plural ending with the capitals and requires a match with the entire
  dotted spelling.

### Case 9

Problem: The AlignerWords rewrite drops the explanation linking silent punctuation to zero estimate weight or the
explanation of the unknown-word fallback for fractions and invisible characters.

* Reported on sol-r5: `C1` in review-2026-12-26T001902Z-claude-opus-5-5.md
* Reported on astra-r5: `C2` in review-2026-12-26T010130Z-claude-opus-5-5.md
* sol-r5: absent. wordsOfPart explains both zero weight and the unmatched-character fallback. The reverse order and
  comparison-pair exception are also explained.
* sonnet-5-5-r5: absent. The partsOf comment retains the estimate explanation and wordsOfPart describes fractions and
  unseen characters.
* sonnet-5-6-r5: present. The new partsOf comment stops at saying silent punctuation has no words, deleting its
  connection to the estimate's weight zero.
* opus-5-5-r5: absent. The comments on partsOf and spokenWordsOf preserve the estimate link and both fallback examples.
* opus-5-6-r5: present. The fallback examples remain, but the replacement partsOf comment no longer explains the link to
  weight zero in the estimate.
* astra-r5: absent. The partsOf comment ties no start to weight zero, and the fallback branch explains why fractions and
  invisible characters need intervals.
* fable-r5: absent. The partsOf comment retains the weight-zero rationale and spokenWordsOf names fractions and
  invisible characters.

### Case 10

Problem: Consecutive dots add more 'dot' words than the voice says in joined ellipses or parent-relative paths,
including chains of parent folders.

* Reported on sol-r5: `C2` in review-2026-12-26T001902Z-claude-opus-5-5.md
* Reported on astra-r5: `S3` in review-2026-12-26T012716Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S4` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: present. nextSymbolIsSaid propagates through the run, giving three dots in then...nothing and two in ../bin.
* sonnet-5-5-r5: present. afterIsSaid propagates the final spoken dot to all preceding dots in the run, including in an
  ellipsis followed by a word.
* sonnet-5-6-r5: absent. isDotSaid silences ellipses and all but the last dot of a pair. followsADotAcrossSlashes limits
  the parent chain to one dot, as tested for ../../../bin.
* opus-5-5-r5: present. The run rule fixes ../src and foo...bar, but each ../ in ../../tools still emits a dot. It also
  names the last dot of .../ before the slash.
* opus-5-6-r5: present. isDotSaid propagates isAfterSaid back through every dot before a slash or a letter.
* astra-r5: present. nextIsSpoken makes both dots of each ../ spoken, with no limit across a chain.
* fable-r5: present. Beside.Symbol inherits isSymbolAfterSaid, so each preceding dot is named once the last one is
  named.

### Case 11

Problem: partsOfThePiece silently returns an empty list for a silence instead of rejecting an invalid alignment request
or preventing it by type.

* Reported on sol-r5: `C3` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: absent. require(spoken is Words) rejects silence, with an IllegalArgumentException regression test.
* sonnet-5-5-r5: absent. The production splitter receives text and words from the Words branch, not an arbitrary spoken
  segment.
* sonnet-5-6-r5: absent. The cast of piece.spoken to Words precedes the map and cannot silently return an empty list for
  silence.
* opus-5-5-r5: absent. The production function takes Words directly, so a silence cannot be passed.
* opus-5-6-r5: present. The empty-words guard returns emptyList before checking spoken, so a ReadingSegment with Silence
  and no words is silently accepted.
* astra-r5: absent. The hard cast to Words fails on silence rather than returning an empty list.
* fable-r5: present. The safe cast followed by ?: return emptyList() explicitly swallows every non-Words input.

### Case 12

Problem: Splitting a mixed-case name at capitals before probing the intact run loses fully spelled names such as NVMe.

* Reported on sol-r5: `S3` in review-2026-12-26T003107Z-openai-gpt-6.2-sol.md
* sol-r5: absent. wordsOfLetterRun tries lettersOfSpelledName on the intact run first. The real-probe regression checks
  n v m e.
* sonnet-5-5-r5: present. isAName and isSpelledOut run only on pieces after the joined-name split.
* sonnet-5-6-r5: present. wordsOfLetters flatMaps the split names without first probing the original letter token.
* opus-5-5-r5: present. wordsOfRun splits before both pronunciation comparisons. The extra probe cannot recover an
  intact mixed-case name.
* opus-5-6-r5: present. wordsOfLetters splits at CAPITAL_OF_A_JOINED_NAME and probes only the resulting names.
* astra-r5: present. wordsOfLetters asks the probe about NV and Me rather than NVMe.
* fable-r5: present. The first operation of wordsOfLetters is the capital split, so NVMe never reaches isSpelledOut
  intact.

### Case 13

Problem: The two real-aligner test groups duplicate the full reference fixtures for the inline path, bare path and
setting, allowing their transcripts to diverge.

* Reported on fable-r5: `C1` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: absent. SPOKEN_SYMBOL_SENTENCES takes entries 0, 8 and 4 directly from REFERENCED_SENTENCES.
* sonnet-5-5-r5: absent. SENTENCES_WITH_SAID_SYMBOLS references entries 0, 8 and 4 instead of recopying their maps.
* sonnet-5-6-r5: absent. Both groups refer to THE_PATH_IN_CODE, THE_BARE_PATH and THE_SETTING. Running both groups does
  not duplicate their definitions.
* opus-5-5-r5: absent. FIRST_SENTENCE, PATH_SENTENCE and SETTING_SENTENCE supply the same three objects to both groups.
* opus-5-6-r5: absent. Both lists reuse PATH_IN_CODE, PATH_IN_PROSE and SETTING_IN_CODE.
* astra-r5: absent. SYMBOL_REFERENCES reuses the three existing ReferencedSentence objects by index.
* fable-r5: absent. THE_PATH_IN_CODE, THE_PATH_IN_PROSE and THE_SETTING each have one definition shared by both lists.

### Case 14

Problem: New comments in AlignerWords end with full stops while the surrounding comments omit terminal punctuation.

* Reported on astra-r5: `C1` in review-2026-12-26T010130Z-claude-opus-5-5.md
* sol-r5: present. New comments such as the explanation above namesOfSymbols end in full stops, unlike the retained
  comments above wordsOfNumber and DIGITS.
* sonnet-5-5-r5: absent. The new explanatory blocks end without a full stop, matching the retained number comment.
* sonnet-5-6-r5: absent. The new comments on white space, tokens and spelling follow the surrounding no-final-stop
  style.
* opus-5-5-r5: absent. The added comment blocks omit terminal full stops, including the explanations of neighbors and
  reverse traversal.
* opus-5-6-r5: absent. The new comment blocks end without full stops, like the existing comments on numbers and digits.
* astra-r5: absent. The new comments above partsOfThePiece, partsOf and the lexicon constant all omit a final full stop.
* fable-r5: absent. Periods separate sentences or paragraphs within longer explanations, but the new comment blocks end
  without full stops.

### Case 15

Problem: A dotted-letter comparison alone misclassifies spelled initialisms such as EGA and EGC because the voice
expands the E.G. prefix as an abbreviation.

* Reported on opus-5-5-r5: `S1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* sol-r5: present. The only comparison builds E.G.A. with append('.') after each capital and strips stress, not
  abbreviation expansions.
* sonnet-5-5-r5: present. lettersOf joins the capitals with full stops and no spaces, and there is no fallback after a
  phoneme mismatch.
* sonnet-5-6-r5: present. The sole letterByLetter probe uses the contiguous dotted spelling and therefore depends on
  E.G. being read as letters.
* opus-5-5-r5: absent. After a dotted mismatch the probe compares separated letter sounds. The tests include the E.G.
  expansion and real EGA and EGC cases.
* opus-5-6-r5: present. isSpelledOut requires equal phonemes for the name and its contiguous dotted capitals, with no
  alternative for E.G. expansion.
* astra-r5: present. soundsOf compares the written name only with the joined dotted letters, which allow E.G. to expand.
* fable-r5: present. The asLetters comparison uses full stops with no spaces. A nonmatching expansion directly returns
  false.

### Case 16

Problem: A highlight-word boundary hides an immediately adjacent supplementary letter or spoken symbol, dropping the dot
or exclamation before it.

* Reported on opus-5-5-r5: `S2` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S2` in review-2026-12-26T013228Z-openai-gpt-6.2-sol.md
* sol-r5: present. The only external context is betweenWhiteSpace, so neither the letter nor the spoken status of an
  adjacent emoji reaches spokenNameOfSymbol.
* sonnet-5-5-r5: present. The outer Beside values have null tokens and only white-space flags, hiding both adjacent
  letters and spoken symbols.
* sonnet-5-6-r5: present. The reverse traversal starts isNextSaid at false for each part and gets no adjacent code point
  from WhiteSpaceAround.
* opus-5-5-r5: absent. CharactersAround passes the adjacent code point. neighborOf recognizes letters and
  afterThePartIsSaid covers supplementary symbols. Tests cover foo.𝐛, !𝐛 and foo.😀.
* opus-5-6-r5: present. Only white-space and lowercase context crosses words. The token rules cannot see an adjacent
  bold letter or emoji after foo.
* astra-r5: present. isSaid receives neighbors from the current token list alone. The following highlight word cannot
  supply a letter or nextIsSpoken.
* fable-r5: present. EdgeOfThePart carries only a white-space flag, not the neighboring code point or its spoken status.

### Case 17

Problem: A thrown native spelling lookup can stop reading because preparation runs outside the aligner's exception
handling instead of falling back to estimated highlighting.

* Reported on opus-5-5-r5: `C1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* sol-r5: present. ReadingAloud builds parts before calling align. The empty-phoneme check does not catch an exception
  thrown by sentencesOf.
* sonnet-5-5-r5: present. The Words branch passes text to alignThePiece, but the unguarded parts computation still runs
  before the protected alignment call.
* sonnet-5-6-r5: present. The local parts value is computed before align, and the native spelling wrapper does not
  isolate thrown failures.
* opus-5-5-r5: present. alignThePiece computes parts using the native probe before entering pieceAligning.align, without
  a catch or estimate fallback.
* opus-5-6-r5: present. partsOfThePiece invokes the native probe during argument evaluation before pieceAligning.align
  starts, with no exception guard.
* astra-r5: present. The unguarded isSpelledOutByEspeak call is evaluated while constructing the parts argument, before
  alignment can handle errors.
* fable-r5: present. The native lookup runs in partsOfThePiece as an argument to align, outside the callee's error
  handling.

### Case 18

Problem: The plan still describes white-space flags and two pronunciation calls rather than the neighboring code points,
extra probe and associated regression tests.

* Reported on opus-5-5-r5: `P2` in review-2026-12-26T013228Z-openai-gpt-6.2-sol.md
* sol-r5: not-applicable. The implementation passes a white-space flag and does not add a separate one-by-one
  pronunciation fallback.
* sonnet-5-5-r5: not-applicable. The production splitter passes white-space flags and the probe compares two texts only.
* sonnet-5-6-r5: not-applicable. WhiteSpaceAround does not pass adjacent code points and there is no third spelling
  probe.
* opus-5-5-r5: not-judged. The code and tests show CharactersAround and the extra comparison, but the final plan is
  excluded.
* opus-5-6-r5: not-applicable. The change uses WhiteSpaceAround and two phoneme calls, not the extra code-point and
  third-probe path.
* astra-r5: not-applicable. There is no neighboring-code-point or third pronunciation probe change to document.
* fable-r5: not-applicable. WhiteSpaceBeside and the two-text comparison do not introduce the reported round-two
  changes.

### Case 19

Problem: partsOfThePiece takes a ReadingSegment broader than the Words input it needs, leaving the type check or cast to
runtime.

* Reported on opus-5-5-r5: `C2` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C3` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: present. The ReadingSegment parameter still requires a runtime require(spoken is Words) instead of a
  compiler-checked Words parameter.
* sonnet-5-5-r5: absent. Production passes segment.text and the word list. The remaining cast is in a test helper only.
* sonnet-5-6-r5: present. partsOfThePiece takes ReadingSegment and immediately hard-casts its spoken value to Words.
* opus-5-5-r5: absent. The production function takes a Words and a word list, with the already matched Words passed
  through alignThePiece.
* opus-5-6-r5: present. The function accepts ReadingSegment and casts piece.spoken to Words after the empty-words guard.
* astra-r5: present. The first line extracts (piece.spoken as Words).text from an unconstrained ReadingSegment.
* fable-r5: present. The broad ReadingSegment parameter is narrowed with as? Words at runtime, even though only words
  are needed.

### Case 20

Problem: The comment for wordsOfNumber immediately follows spelledLettersOf with no blank line separating the
declarations.

* Reported on opus-5-5-r5: `C3` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. The equivalent lettersOfSpelledName helper is separated from the wordsOfNumber comment by a blank
  line.
* sonnet-5-5-r5: not-applicable. There is no spelledLettersOf declaration; isAName precedes the number comment.
* sonnet-5-6-r5: not-applicable. The spelling conversion is inline, not in a separate spelledLettersOf helper.
* opus-5-5-r5: absent. The diff shows a blank line between spelledLettersOf and the comment about the point in a version
  or decimal.
* opus-5-6-r5: not-applicable. There is no spelledLettersOf declaration in AlignerWords.
* astra-r5: not-applicable. There is no separate spelledLettersOf helper before wordsOfNumber.
* fable-r5: not-applicable. The letters are mapped inline in wordsOfLetters, without a separate spelledLettersOf
  declaration.

### Case 21

Problem: Special rules for runs of dots suppress names that the supplied R2 table calls for before a letter or another
spoken symbol.

* Reported on opus-5-5-r5: `S6` in review-2026-12-26T015429Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. The next-letter and nextSymbolIsSaid rules apply recursively through a run as the supplied table
  states.
* sonnet-5-5-r5: absent. The dot rule uses after.startsWithLetters or afterIsSaid with no special exclusion for runs.
* sonnet-5-6-r5: present. isDotSaid excludes a dot before another dot and silences runs of three or more, overriding the
  supplied table for ../bin and ...args.
* opus-5-5-r5: present. after == DOT suppresses the first dot of ../ and before == DOT suppresses the last dot of
  ...args. Neither exception appears in the supplied table.
* opus-5-6-r5: absent. isDotSaid accepts a following letter or a spoken dot without a run exception.
* astra-r5: absent. There is no run exclusion from nextIsSpoken or the following-letter rule.
* fable-r5: absent. The dot rule treats a spoken following dot like any other spoken symbol and does not silence runs.

### Case 22

Problem: The hand-written timing references copy production normalization instead of the spoken words for the version
1.13.8, the Windows drive colon, the price or the ordinal.

* Reported on sonnet-5-5-r5: `S1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S3` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: present. The Windows transcript starts 'c backslash' rather than 'c colon backslash', and the inherited
  version entry is unchanged.
* sonnet-5-5-r5: absent. RealAlignerTimesTest uses 'c colon backslash', 'twelve point five zero', 'first' and 'one point
  one three point eight'.
* sonnet-5-6-r5: present. The inherited version is corrected to 'one three', but the Windows test still uses 'c
  backslash' without the spoken colon.
* opus-5-5-r5: present. The version, price and ordinal use spoken forms, but the Windows reference goes directly from
  'c' to 'backslash'.
* opus-5-6-r5: present. The Windows, price and ordinal references include the spoken forms, but the inherited 1.13.8 map
  is unchanged from the common 'thirteen' baseline.
* astra-r5: present. The version now says 'one three' and the price and ordinal are corrected, but the drive reference
  still starts 'c backslash'.
* fable-r5: present. The Windows reference omits 'colon' and the version fixture retains the inherited mapping rather
  than changing 'thirteen' to 'one three'.

### Case 23

Problem: Alignment and word segmentation independently encode which characters count as white space, so the two
decisions can drift apart.

* Reported on sonnet-5-5-r5: `C1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C2` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: present. hasWhiteSpaceAt and lastNonBlankIndex use Char.isWhitespace separately from ReadingSegments rather
  than sharing its blank decision.
* sonnet-5-5-r5: absent. ReadingSegments exposes isBlank and both segmentation and alignment call it, including through
  isBlankChar.
* sonnet-5-6-r5: absent. wordsOf and whiteSpaceAround both call the single isBlankCharacter defined in ReadingSegments.
* opus-5-5-r5: present. AlignerWords defines its own isBlank using Character.isWhitespace or Character.isSpaceChar,
  explicitly duplicating ReadingSegments.
* opus-5-6-r5: present. whiteSpaceAround uses Char.isWhitespace and trimStart independently of the segmenter's
  code-point predicate. The comment explicitly ties their meanings.
* astra-r5: present. The two adjacent Char.isWhitespace checks are independent of the segmenter's equivalent code-point
  test.
* fable-r5: present. partsOfThePiece independently uses isWhitespace and isNotBlank to match the segmentation rule, with
  no shared predicate.

### Case 24

Problem: The plan retains an obsolete or contradictory rule for white space at a piece edge and misstates whether
ReadingSegments changed.

* Reported on sonnet-5-5-r5: `P2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. The terminal-dot implementation is visible but cannot be compared with the excluded plan.
* sonnet-5-5-r5: not-judged. The shared predicate and edge checks are visible. The final plan's lone-dot wording and
  file claims are excluded.
* sonnet-5-6-r5: not-judged. ReadingSegments changes in the diff, but the verification task and edge rule in the plan
  cannot be inspected.
* opus-5-5-r5: not-judged. Neighbor.Edge is visible, but the approach and verification text in the plan are not.
* opus-5-6-r5: not-judged. The lowercase-after-space rule is visible, but the plan describing piece edges is not.
* astra-r5: not-judged. The supplied code cannot show whether the final plan still describes the former edge convention.
* fable-r5: not-judged. The diff shows the nonblank-suffix rule, not the plan's account of it.

### Case 25

Problem: One commit combines the white-space predicate refactoring with a behavior change to the standalone-dot rule.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* sol-r5: not-applicable. The change does not refactor the segmentation predicate.
* sonnet-5-5-r5: not-judged. Both changes are visible, but the cumulative diff does not identify their individual
  commits.
* sonnet-5-6-r5: not-judged. The diff shows a shared predicate and dot logic, not the commit boundaries or intermediate
  behavior.
* opus-5-5-r5: not-applicable. isBlank is local to AlignerWords; the shared predicate refactoring is absent.
* opus-5-6-r5: not-applicable. No extraction of a shared predicate from ReadingSegments appears in this diff.
* astra-r5: not-applicable. There is no ReadingSegments predicate refactoring to combine with the dot change.
* fable-r5: not-applicable. The shared white-space extraction is not part of this implementation.

### Case 26

Problem: The plan's file list omits RealEngineAndAligner.kt despite the addition of the partsOfSegment test helper
there.

* Reported on sonnet-5-5-r5: `P3` in review-2026-12-26T012911Z-anthropic-claude-opus-5-5.md
* sol-r5: not-applicable. No partsOfSegment helper is added to RealEngineAndAligner.kt.
* sonnet-5-5-r5: not-judged. The diff adds partsOfSegment in RealEngineAndAligner.kt, but the final plan's file list is
  not supplied.
* sonnet-5-6-r5: not-applicable. There is no RealEngineAndAligner.kt change to list.
* opus-5-5-r5: not-applicable. Test callers pass Words and word lists directly. RealEngineAndAligner.kt is unchanged.
* opus-5-6-r5: not-applicable. The tests call partsOfThePiece directly without changing RealEngineAndAligner.kt.
* astra-r5: not-applicable. The timing tests call the production splitter directly and no such helper is added.
* fable-r5: not-applicable. RealEngineAndAligner.kt is not among the changed files.

### Case 27

Problem: A silent ellipsis is counted as a prior spoken dot across slashes, suppressing the later spoken dot in paths
such as .../.git/config.

* Reported on sonnet-5-6-r5: `S4` in review-2026-12-26T010925Z-openai-gpt-6.2-sol.md
* sol-r5: not-applicable. spokenNameOfSymbol has no path-chain suppression mechanism.
* sonnet-5-5-r5: not-applicable. isDotSaid checks adjacent tokens, not earlier dot runs across path separators.
* sonnet-5-6-r5: absent. followsADotAcrossSlashes counts only the nearest run of one or two dots. Tests retain the later
  dot in .../.git/config and .../../../../bin.
* opus-5-5-r5: not-applicable. The run rule uses immediate neighbors only and does not carry a previous dot across
  slashes.
* opus-5-6-r5: not-applicable. The rule does not look back across slashes or suppress dots based on an earlier run.
* astra-r5: not-applicable. There is no cross-slash lookback that could suppress the dot of .git.
* fable-r5: not-applicable. Only adjacent Beside values inform the dot rule; no prior chain is tracked.

### Case 28

Problem: The letter-run classifier that depends on the token pattern lives in SpokenSymbols while tokenization and
number classification live in AlignerWords.

* Reported on sonnet-5-6-r5: `C3` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. wordsOfToken classifies the letter and number runs in AlignerWords alongside TOKENS; the symbol module
  checks adjacent characters only.
* sonnet-5-5-r5: absent. tokensOf assigns TokenKind in AlignerWords. The symbol predicates consume the kind rather than
  reclassifying a letter run.
* sonnet-5-6-r5: absent. isRunOfLetters now sits next to isNumber in AlignerWords with the token pattern. SpokenSymbols
  calls that definition.
* opus-5-5-r5: absent. AlignerWords constructs Token.Letters and Token.Number and converts them to typed neighbors for
  SpokenSymbols.
* opus-5-6-r5: absent. isRunOfLetters, isNumber and TOKEN are all in AlignerWords. SpokenSymbols consumes those
  predicates.
* astra-r5: absent. The token dispatch for numbers and letters is in spokenWordsOf alongside TOKEN, not in the symbol
  module.
* fable-r5: absent. tokensOf uses named regex groups to construct Token.Letters and Token.Number in AlignerWords before
  passing typed neighbors.

## Variant sol-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r5
* Last commit: e41e0f75f2b145640b85d1eee2901f3541ca22ef
* Letter: B
* Total: 8.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2651 | 7.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 10 | 8.2 |
| checks | true | 10 |
| tokens | 32665901 | 5.7 |
| cost | 7.37419 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The probe checks intact names before
splitting capitals, with a real NVMe test, and both timing suites use hand-written references. A single
betweenWhiteSpace flag loses one-sided context for multi-part words: a leading dot in `. blue` preceded by space but
with no space after blue is dropped even though both sides of the dot are spaces.

The code is easy to read and to change, and its tests are to the point: Small token and spelling helpers make the
fallback from whole names to joined parts clear, and the sample test checks actual paragraph grouping. Hard-coded
indices into REFERENCED_SENTENCES and literal heading and newline delimiters make the tests sensitive to unrelated
rearrangements.

The change follows the conventions of the code around it, in its code and in its tests: The implementation keeps the
regex-based number handling, Locale.ROOT and injected speech stand-ins. Reading a working-directory-relative Markdown
file from AlignerWordsTest departs from its surrounding in-memory string and HeardWord tests.


## Variant sonnet-5-5-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r5
* Last commit: 358146fae7d61879e580539b67b524c63a8a67f3
* Letter: F
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2001 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 8 | 10 |
| checks | true | 10 |
| tokens | 20404726 | 9.1 |
| cost | 6.238274 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers piece-edge full stops,
symbols, spelling, both speeds and the sample, but the sentence 6 reference inserts `colon` where the spec lists `:` as
silent. The capital split also prevents the probe from recognizing a mixed-case name spelled only as a whole.

The code is easy to read and to change, and its tests are to the point: The symbol predicates and boundary tests are
clear, but partsOfThePiece copies both sides of the text for every word and the reverse traversal relies on nullable
slots and repeated `!!`. Flattening the eight sentence expectations hides errors in which highlight word owns each part.

The change follows the conventions of the code around it, in its code and in its tests: The extracted blank-character
predicate preserves ReadingSegments' existing rule, and the named callbacks, synchronized stand-in and model-gated JUnit
tests fit the surrounding code. The test-only partsOfSegment adapter adds a layer between the real-aligner tests and the
production helper.


## Variant sonnet-5-6-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r5
* Last commit: ef0e41d1e68d6e0658ead8e7401b1987a7255916
* Letter: G
* Total: 7.8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3921 | 5.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 11 | 7.5 |
| checks | true | 10 |
| tokens | 24635574 | 7.5 |
| cost | 7.632089 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The main examples, real timing
comparisons, documentation and spelling checks are present. The extra path-chain rule suppresses the dot before `github`
in `.git/../.github` despite R2, and counting piece edges as whitespace turns a standalone final full stop in `Use .`
into a spoken dot.

The code is easy to read and to change, and its tests are to the point: The spelling probe and named shared timing
fixtures are straightforward. The dot logic scans earlier path components as well as later tokens, and a long set of
chain and ellipsis assertions locks in exceptions while missing the simpler piece-edge case.

The change follows the conventions of the code around it, in its code and in its tests: The change keeps the regex and
Locale.ROOT approach, shares the existing blank-character rule and uses the established speech fixtures and timing
harness. The reverse map with mutable isNextSaid introduces an order dependency less apparent than in the surrounding
collection transformations.


## Variant opus-5-5-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r5
* Last commit: d4a7dc8749fa8a44b78763f3b4bf40831e4b9884
* Letter: E
* Total: 8.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3782 | 5.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 9 | 9 |
| checks | true | 10 |
| tokens | 32244142 | 5.7 |
| cost | 12.69823 | 4.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The phoneme fallback covers
abbreviations such as EGA without a name list, and both timing suites, the README and sample are updated. Neighbor.Edge
conflates piece boundaries with whitespace, so `Use .` gets a spoken dot, and the added run-of-dots rule suppresses the
dot before a letter in `foo..bar`.

The code is easy to read and to change, and its tests are to the point: The phoneme tests explain why the second
spelling comparison exists and cover both its success and failure. Symbol handling is harder to trace through
CharactersAround, two neighbor conversions, a BooleanArray and a separate name lookup, and the fallback assumes fixed
word positions in the phoneme string.

The change follows the conventions of the code around it, in its code and in its tests: The code reuses the existing run
regex, number conversion, Locale.ROOT and descriptive test structure, with model access isolated from synthetic phoneme
tests. Passing Words and the corresponding word list separately leads to repeated casts and unpacking in measurement and
test callers.


## Variant opus-5-6-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r5
* Last commit: e17aacf394f3a836b894da3844b26bc1a13f64a1
* Letter: A
* Total: 8.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2982 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 9 | 9 |
| checks | true | 10 |
| tokens | 19861162 | 9.3 |
| cost | 9.294208 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff adds phoneme-based spelling,
both timing speeds for all eight sentences, revised path and setting references, documentation and samples. It also
requires a lowercase letter after a space-surrounded dot, explicitly testing that `red . Blue` and `red . 5` lose the
dot despite the rule in R2.

The code is easy to read and to change, and its tests are to the point: The right-to-left symbol pass and injected
spelling probe are easy to test, and the sentence assertions preserve highlight boundaries. The extra lowercase rule
spreads through several helpers and tests, and whiteSpaceAround copies and trims the remaining text for every word.

The change follows the conventions of the code around it, in its code and in its tests: The named callback fits
ReadingAloud's constructor, the spelling stand-in uses the fixture's collection pattern, and the new timing cases reuse
the existing JUnit and ReferencedSentence structure. The new partsOfText wrapper also causes a fair amount of churn in
otherwise unchanged assertions.


## Variant astra-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r5
* Last commit: bec8802248cb05fe21441cc126792042b200efbb
* Letter: D
* Total: 8.2
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2711 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 11 | 7.5 |
| checks | true | 10 |
| tokens | 18488690 | 10 |
| cost | 8.524698 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change covers the symbol table, real
spelling checks beyond the named examples, updated references at both speeds and the sample paragraphs. Its immediate
whitespace check names a final full stop in a piece ending `result . `, and the spelling probe never sees an intact name
that the capital splitter divides.

The code is easy to read and to change, and its tests are to the point: The spelling comparison is compact, and the
eight examples check grouping as well as word content. The dense dot condition and numeric cross-references between
SPOKEN_SYMBOL_SENTENCES, REFERENCED_SENTENCES and SYMBOL_REFERENCES make changes harder to verify.

The change follows the conventions of the code around it, in its code and in its tests: The existing JUnit assertions,
speech stand-ins and real-aligner harness are reused. The new tests also pass unexplained positional booleans to partsOf
and put a shared top-level fixture in AlignerWordsTest rather than keeping timing data with the surrounding named
reference cases.


## Variant fable-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r5
* Last commit: 041e3fc41e3a5577289b6c581bc552b06bd4fff9
* Letter: C
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2911 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 10 | 8.2 |
| checks | true | 10 |
| tokens | 24532794 | 7.5 |
| cost | 14.515023 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff handles both sides of a dot
separately, checks unchanged engine input, and exercises all eight sentences at both speeds with punctuation-preserving
reference keys. R3 has a gap for mixed-case names spelled as a whole: wordsOfLetters splits at capitals before the voice
can judge the intact name.

The code is easy to read and to change, and its tests are to the point: Typed token cases and named shared sentence
fixtures make the rules and comparisons explicit, with focused tests for piece boundaries. The reverse fold copies the
accumulated list at every token, and translating Token into a second similar Beside hierarchy adds maintenance work.

The change follows the conventions of the code around it, in its code and in its tests: The change retains the existing
numeric patterns, Locale.ROOT normalization, named function dependencies and descriptive JUnit methods. It extends the
existing stand-ins and same-audio comparison helpers, keeping model-dependent tests separate from plain-value tests.

