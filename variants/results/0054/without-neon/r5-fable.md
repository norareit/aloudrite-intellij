# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: fable-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.5 | fable-r5 |
| 2 | 8.4 | sonnet-5-5-r5 |
| 3 | 8.1 | opus-5-6-r5 |
| 4 | 7.7 | opus-5-5-r5 |
| 5 | 7.6 | astra-r5 |
| 6 | 7.2 | sonnet-5-6-r5 |
| 7 | 7 | sol-r5 |

## Without each criterion

* Without `time`: fable-r5
* Without `review-rounds`: fable-r5
* Without `open-findings`: fable-r5
* Without `checks`: fable-r5
* Without `tokens`: fable-r5
* Without `cost`: fable-r5
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r5, opus-5-6-r5
  (differs from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r5 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r5
  (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r5.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r5.json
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
| 1 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 2 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 3 | yes | sonnet-5-6-r5, opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 4 | no | opus-5-5-r5, opus-5-6-r5, fable-r5, sonnet-5-5-r5 | - |
| 5 | no | opus-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, sonnet-5-5-r5 | - |
| 6 | no | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 7 | no | opus-5-5-r5, sonnet-5-5-r5 | - |
| 8 | yes | opus-5-5-r5, sonnet-5-6-r5, astra-r5, sol-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 9 | yes | sonnet-5-6-r5 | - |
| 10 | yes | opus-5-5-r5 | - |
| 11 | no | opus-5-5-r5, astra-r5, sol-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 12 | yes | opus-5-5-r5, sonnet-5-5-r5 | sol-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 13 | no | opus-5-5-r5 | - |
| 14 | yes | sonnet-5-6-r5, sonnet-5-5-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 15 | yes | sonnet-5-6-r5, fable-r5 | - |
| 16 | yes | sonnet-5-6-r5, astra-r5, opus-5-6-r5, fable-r5, sol-r5, sonnet-5-5-r5 | sonnet-5-6-r5, opus-5-5-r5, astra-r5 |
| 17 | yes | opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 18 | yes | sonnet-5-6-r5, sonnet-5-5-r5 | opus-5-5-r5 |
| 19 | no | sonnet-5-6-r5 | - |
| 20 | yes | astra-r5 | sol-r5 |
| 21 | yes | astra-r5, sol-r5 | sonnet-5-6-r5, opus-5-6-r5, astra-r5 |
| 22 | yes | opus-5-6-r5 | sonnet-5-5-r5 |
| 23 | no | sol-r5 | fable-r5 |
| 24 | yes | sol-r5 | sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 25 | yes | sonnet-5-5-r5 | - |
| 26 | no | sonnet-5-5-r5 | - |

### Case 1

Problem: The check of whether the voice spells a name compares the name only with its letters joined by full stops.
eSpeak NG reads such letters as an abbreviation where the name begins with one, as `E.G.` of `E.G.A.` as "for example",
so a name such as `EGA` or `EGC` is given as one word though the voice spells it between words in lower case.

* Reported on opus-5-5-r5: `S1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* sol-r5: present. `isSpelledOut` compares the name only with its letters joined by full stops.
* sonnet-5-5-r5: present. `isSpelledOut` compares the name only with `lettersOf(name)`, the letters joined by full
  stops.
* sonnet-5-6-r5: present. `isSpelledOut` compares "the <name> is here" only with the letters joined by full stops, and
  has no second comparison for a name that begins with an abbreviation.
* opus-5-5-r5: absent. `isSpelledOut` in SpelledNames.kt also compares the name with its letters said one by one, as "E.
  G. A.", which the abbreviation does not catch, and EspeakSpelledNamesTest covers `EGA` and `EGC`.
* opus-5-6-r5: present. `isSpelledOut` compares the name only with its letters joined by full stops.
* astra-r5: present. `isSpelledOut` compares the name only with its letters joined by full stops, as `E.G.A.`.
* fable-r5: present. `isSpelledOut` compares the name only with its letters joined by full stops.

### Case 2

Problem: Whether a symbol is said is judged only from the characters of its own highlight word. A character above U+FFFF
is a highlight word of its own also with no space before it, so a dot or a `!` directly before such a letter or emoji,
as in `foo.𝐛`, `!𝐛` and `foo.😀`, gets no name though the voice says "dot" or "exclamation" there.

* Reported on opus-5-5-r5: `S2` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S2` in review-2026-12-26T013228Z-openai-gpt-6.2-sol.md
* sol-r5: present. A word is handed only the flag `betweenWhiteSpace`, so the character of the next highlight word is
  never seen.
* sonnet-5-5-r5: present. At the edge of a word the symbol sees `Beside(null, ...)` with only whether white space lies
  there, never the character of the next highlight word.
* sonnet-5-6-r5: present. A word is handed only whether white space lies before and after it (`WhiteSpaceAround`), so a
  dot or `!` that ends its highlight word has no token after it and is not said.
* opus-5-5-r5: absent. `partsOfThePiece` hands each word the code points directly before and after it as
  `CharactersAround`. A letter above U+FFFF after the word counts as a run of one letter, and any other character above
  U+FFFF there counts as a symbol that is said, so the dot and the `!` of the three examples are named.
* opus-5-6-r5: present. A word is handed only `WhiteSpaceAround`, so a dot or `!` at the end of its highlight word has
  no token after it and is not said.
* astra-r5: present. A word is handed only one flag, whether white space lies on both its sides, so the character of the
  next highlight word is never seen.
* fable-r5: present. A word is handed only `WhiteSpaceBeside`, and a symbol at the edge of its part sees
  `EdgeOfThePart`, never the character of the next highlight word.

### Case 3

Problem: A `!` directly before a digit that is no ASCII digit gets no "exclamation", though the voice says it and the
table of the spec says "before a letter or a digit": before an Arabic-Indic digit, as in `!٣`, and before a digit above
U+FFFF, as in `!𝟚`, which is a highlight word of its own.

* Reported on sonnet-5-6-r5: `S2` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S2` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S2` in review-2026-12-26T005854Z-openai-gpt-6.2-sol.md
* sol-r5: present. `spokenNameOfSymbol` names `!` only where the next character is a letter or in `'0'..'9'`.
* sonnet-5-5-r5: present. `!` is said only where `startsWithLetters` or `startsWithDigit`, and the latter tests
  `'0'..'9'`.
* sonnet-5-6-r5: present. `isSymbolSaid` names `!` only before a run of letters or `isAsciiDigit` of the next token.
* opus-5-5-r5: present. `neighborOf` counts only `0` to `9` as a number, so any other digit after `!`, in the same word
  or as the next word above U+FFFF, is a symbol and `!` is not said.
* opus-5-6-r5: present. `startsWithADigit` takes a digit of any script in the same part, so `!٢` is named, but a digit
  above U+FFFF is another highlight word that the rule does not see, and `!𝟚` still gets no "exclamation".
* astra-r5: present. `isSaid` names `!` only where the next character is a letter or in `'0'..'9'`.
* fable-r5: present. `!` is said only before `Beside.Letters` or `Beside.Number`, and a number token is one of ASCII
  digits.

### Case 4

Problem: The diff of the unit holds two definitions of orchestrator runs, `variants/build-opus-sol.json` and
`variants/build-sol-opus.json`, which serve no requirement of the spec and which no task of the plan covers.

* Reported on opus-5-5-r5: `S3` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `P2` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S2` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. The diff of the variant holds no file under `variants/`.
* sonnet-5-5-r5: absent. The diff of the variant holds no file under `variants/`. The two files came with the commit the
  variants were cut from.
* sonnet-5-6-r5: absent. The diff of the variant holds no file under `variants/`.
* opus-5-5-r5: absent. The diff of the variant holds no file under `variants/`. The two files came with the commit the
  variants were cut from.
* opus-5-6-r5: absent. The diff of the variant holds no file under `variants/`. The two files came with the commit the
  variants were cut from.
* astra-r5: absent. The diff of the variant holds no file under `variants/`.
* fable-r5: absent. The diff of the variant holds no file under `variants/`. The two files came with the commit the
  variants were cut from.

### Case 5

Problem: A verification task of the plan, the comparison of the new sample section against the voice's own times with
`HighlightFollowingMeasurement`, is ticked or left open without the measurement it asks for: the measurement leaves out
every piece of the eight paragraphs, and the plan and the record do not say what was checked in its place.

* Reported on opus-5-5-r5: `P1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `P1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T012911Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. Whether the plan's verification task matches what was measured is in `plan.md` and `record.md`,
  which the diff does not hold.
* sonnet-5-5-r5: not-judged. The finding is on the boxes of `plan.md` and on `record.md` under `changes/`, which the
  diff does not hold.
* sonnet-5-6-r5: not-judged. The finding is on `plan.md` and `record.md` under `changes/`, which the diff does not hold.
* opus-5-5-r5: not-judged. The finding is on `plan.md` and `record.md` under `changes/`, which the diff does not hold.
* opus-5-6-r5: not-judged. The finding is on `plan.md` and `record.md` under `changes/`, which the diff does not hold.
* astra-r5: not-judged. Whether the plan's verification task matches what was measured is in `plan.md` and `record.md`,
  which the diff does not hold.
* fable-r5: not-judged. Whether the plan's verification task matches what was measured is in `plan.md` and `record.md`,
  which the diff does not hold.

### Case 6

Problem: The lookup of eSpeak NG that tells whether a name is spelled runs while the alignment of a piece is prepared,
before `PieceAligning.align` and outside what that call catches and logs. A throw from the lookup would reach the making
of the audio and fail the reading, where a failed alignment only leaves the estimate.

* Reported on opus-5-5-r5: `C1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* sol-r5: present. `alignThePiece` computes `partsOfThePiece(..., isSpelledOut)` before `pieceAligning.align` with no
  guard, and SpeechService.kt passes `::isSpelledOutByEspeak` as it is.
* sonnet-5-5-r5: present. `alignThePiece` computes `partsOfThePiece(text, ..., isSpelledOut)` before
  `pieceAligning.align` with no guard, and SpeechService.kt passes `::isSpelledOutByEspeak` as it is.
* sonnet-5-6-r5: present. `alignThePiece` computes `partsOfThePiece(..., isSpelledOut)` before `pieceAligning.align`
  with no guard, and SpeechService.kt passes `::isSpelledOutByEspeak` as it is.
* opus-5-5-r5: present. `alignThePiece` in ReadingAloud.kt computes `partsOfThePiece(piece, ..., isSpelledOut)` before
  `pieceAligning.align`, with nothing around it that catches a throw, and SpeechService.kt passes
  `::isSpelledOutByEspeak` as it is.
* opus-5-6-r5: present. `partsOfThePiece(reading.segment(number), isSpelledOut)` is evaluated as an argument of
  `pieceAligning.align`, so before the call and with no guard.
* astra-r5: present. `partsOfThePiece(..., isSpelledOut)` is evaluated as an argument of `pieceAligning.align`, so
  before the call and with no guard, and SpeechService.kt passes `::isSpelledOutByEspeak` as it is.
* fable-r5: present. `partsOfThePiece(..., isSpelledOut)` is evaluated as an argument of `pieceAligning.align`, so
  before the call and with no guard.

### Case 7

Problem: After a round of fixes `plan.md` still describes the approach that the code replaced: the algorithm, the rule
for a dot at the edge of a piece, the files left untouched or the regression tests are those of the earlier round, and
not what was built.

* Reported on opus-5-5-r5: `P2` in review-2026-12-26T013228Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. Whether the plan describes the code as built is in `plan.md`, which the diff does not hold.
* sonnet-5-5-r5: not-judged. The finding is on `plan.md` under `changes/`, which the diff does not hold.
* sonnet-5-6-r5: not-judged. Whether the plan describes the code as built is in `plan.md`, which the diff does not hold.
* opus-5-5-r5: not-judged. The finding is on `plan.md` under `changes/`, which the diff does not hold.
* opus-5-6-r5: not-judged. Whether the plan describes the code as built is in `plan.md`, which the diff does not hold.
* astra-r5: not-judged. Whether the plan describes the code as built is in `plan.md`, which the diff does not hold.
* fable-r5: not-judged. Whether the plan describes the code as built is in `plan.md`, which the diff does not hold.

### Case 8

Problem: Dots that stand in a row are given as "dot" more often than the voice says them. A dot directly before a dot
that is said is named too, so `../` gives two and `...args` or `then...nothing` three, where the reviews report from the
phonemes that the voice says one "dot" for `../`, one for a whole chain of parent folders such as `../../../bin`, and
none for an ellipsis joined to a word. The aligner then gets words for speech that does not happen.

* Reported on opus-5-5-r5: `S4` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S3` in review-2026-12-26T012716Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `C2` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: present. `spokenNameOfSymbol` names a dot where `nextSymbolIsSaid`, also where the next symbol is a dot, so
  `then...nothing` gives three "dot".
* sonnet-5-5-r5: present. `isDotSaid` returns `after.startsWithLetters || afterIsSaid`, and a dot that is said counts as
  said after, so every dot of a run is named.
* sonnet-5-6-r5: absent. `isDotSaid` names only the last of two dots, names none of three or more, and
  `followsADotAcrossSlashes` names the dot of the first folder of a chain only, so `../bin` and `../../../bin` each give
  one "dot" and an ellipsis none.
* opus-5-5-r5: present. `isDotSaid` now names at most the last dot of a run, and only before a symbol that is said, so
  `../` gives one "dot" and `...args` none. A chain still gets one for each `..`: `../../../bin` gives three "dot",
  where the voice is reported to say one.
* opus-5-6-r5: present. `isDotSaid` is true where `isAfterSaid`, also where the token after is a dot that is said, so
  every dot of a run is named.
* astra-r5: present. In `isSaid` of SpokenSymbols.kt a dot is said where `nextIsSpoken`, also where the next token is a
  dot, so every dot of a run before a letter or a said symbol is named.
* fable-r5: present. `isDotSaid` gives `isSymbolAfterSaid` for a dot before any symbol, also another dot, so every dot
  of a run before a letter or a said symbol is named.

### Case 9

Problem: The rule that gives a chain of parent folders one "dot" counts any earlier dot across slashes as said, also the
dots of an ellipsis, which the same rule leaves silent. A dot that the voice says after an ellipsis in a path, as the
one before `git` in `.../.git/config`, is then left out.

* Reported on sonnet-5-6-r5: `S4` in review-2026-12-26T010925Z-openai-gpt-6.2-sol.md
* sol-r5: not-applicable. The change has no rule for a chain of parent folders, so no dot is left out because of an
  earlier one.
* sonnet-5-5-r5: not-applicable. The change has no rule for a chain of parent folders, so no dot is left out because of
  an earlier one.
* sonnet-5-6-r5: absent. `followsADotAcrossSlashes` looks only at the nearest run of dots before the slashes and counts
  it only where it holds one or two dots, so an ellipsis begins the chain anew and the dot before `git` is named.
* opus-5-5-r5: not-applicable. The change has no rule that leaves a dot out because of an earlier dot across slashes. A
  dot before a letter is named whatever stands before the slash.
* opus-5-6-r5: not-applicable. The change has no rule for a chain of parent folders, so no dot is left out because of an
  earlier one.
* astra-r5: not-applicable. The change has no rule for a chain of parent folders, so no dot is left out because of an
  earlier one.
* fable-r5: not-applicable. The change has no rule for a chain of parent folders, so no dot is left out because of an
  earlier one.

### Case 10

Problem: What is given for the dots of a run departs from the table of the spec, which has a dot said before a letter or
a symbol that is said: the last dot of `...args` and the first of `../` get no name. The behaviour follows the voice,
but no decision in the spec or the record states the departure, so requirement 2 is false as written.

* Reported on opus-5-5-r5: `S6` in review-2026-12-26T015429Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. A dot of a run is named wherever a letter or a symbol that is said follows, as the table has it, so
  there is no departure to record.
* sonnet-5-5-r5: absent. A dot of a run is named wherever a letter or a symbol that is said follows, as the table has
  it, so there is no departure to record.
* sonnet-5-6-r5: not-judged. The code departs from the row of the table as well, with one "dot" for a chain and none for
  an ellipsis, but whether a decision records it is in the unit's documents on the branch, which the material does not
  hold.
* opus-5-5-r5: not-judged. The code departs from the row of the table, as `isDotSaid` shows, but whether a decision
  records the departure is in `spec.md` and `record.md` of the branch, which the material does not hold.
* opus-5-6-r5: absent. A dot of a run is named wherever a letter or a symbol that is said follows, as the table has it,
  so there is no departure to record.
* astra-r5: absent. A dot of a run is named wherever a letter or a symbol that is said follows, as the table has it, so
  there is no departure to record.
* fable-r5: absent. A dot of a run is named wherever a letter or a symbol that is said follows, as the table has it, so
  there is no departure to record.

### Case 11

Problem: The plural of a name that the voice spells, such as "APIs", "URLs", "IDs" or "CPUs", is given to the aligner as
one word. The check compares it with all its letters, the "s" too, while the voice says the letters and a "z", so the
aligner has the speech of several syllables for one short word and the word after it can still come early.

* Reported on opus-5-5-r5: `S5` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on astra-r5: `S1` in review-2026-12-26T010130Z-claude-opus-5-5.md
* Reported on sol-r5: `S1` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: present. `lettersOfSpelledName` asks about the name with its final "s", first whole and then after the cut at
  capitals, which keeps the "s", so the plural is given as one word.
* sonnet-5-5-r5: present. `isSpelledOut` compares the plural with all its letters joined by full stops, so it is given
  as one word.
* sonnet-5-6-r5: present. `wordsOfLetters` asks about the name with its final "s" and `isSpelledOut` compares it with
  `U.R.L.S.`, so the plural is given as one word.
* opus-5-5-r5: present. `wordsOfRun` asks about the name with its final "s", and neither comparison of `isSpelledOut`
  leaves the "s" out, so "APIs" is given as "apis".
* opus-5-6-r5: present. `isSpelledOut` compares the plural with all its letters joined by full stops, so it is given as
  one word.
* astra-r5: present. `isSpelledOut` compares the plural with all its letters joined by full stops, so it is given as one
  word.
* fable-r5: present. `isSpelledOut` compares the plural with all its letters joined by full stops, so it is given as one
  word.

### Case 12

Problem: `partsOfThePiece` takes a `ReadingSegment`, whose spoken part may also be a silence, and tells at runtime that
it is `Words`, by a cast or a check. The caller in `ReadingAloud` already holds the segment matched as `Words`, so the
compiler could make the check, and the function takes a wider type than it handles.

* Reported on opus-5-5-r5: `C2` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C3` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: present. `partsOfThePiece(piece: ReadingSegment, ...)` checks at runtime with `require(spoken is Words)`.
* sonnet-5-5-r5: absent. `partsOfThePiece(text: String, words, isSpelledOut)` takes the text, which `makeTheAudioOf`
  passes from its `is Words` branch. The one cast left is in the test helper `partsOfSegment`.
* sonnet-5-6-r5: present. `partsOfThePiece(piece: ReadingSegment, ...)` opens with `(piece.spoken as Words).text`.
* opus-5-5-r5: absent. `partsOfThePiece(piece: Words, words, isSpelledOut)` takes the `Words`, and `makeTheAudioOf`
  hands it the segment it has matched. Only test code casts.
* opus-5-6-r5: present. `partsOfThePiece(piece: ReadingSegment, ...)` casts with `(piece.spoken as Words).text`.
* astra-r5: present. `partsOfThePiece(piece: ReadingSegment, ...)` opens with `(piece.spoken as Words).text`.
* fable-r5: present. `partsOfThePiece(piece: ReadingSegment, ...)` tells the type at runtime with
  `piece.spoken as? Words`.

### Case 13

Problem: In `AlignerWords.kt` a declaration is followed directly by the comment of the next one, with no blank line
between them, where every other pair of top-level declarations of the file has one.

* Reported on opus-5-5-r5: `C3` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. Every pair of top-level declarations the diff adds has a blank line between them.
* sonnet-5-5-r5: absent. Every pair of top-level declarations the diff adds has a blank line between them.
* sonnet-5-6-r5: absent. Every pair of top-level declarations the diff adds has a blank line between them.
* opus-5-5-r5: absent. A blank line stands between `spelledLettersOf` and the comment of `wordsOfNumber`, and between
  every other pair of declarations the diff adds.
* opus-5-6-r5: absent. Every pair of top-level declarations the diff adds has a blank line between them.
* astra-r5: absent. Every pair of top-level declarations the diff adds has a blank line between them.
* fable-r5: absent. Every pair of top-level declarations the diff adds has a blank line between them.

### Case 14

Problem: References of `RealAlignerTimesTest` that are to be written by hand from what the voice says hold the words the
plugin gives: "thirteen" for the `1.13.8` of unit 0053 where the voice says "one three", "c backslash" for `C:\` where
it says "c colon backslash", "fifty" for the `.50` of `$12.50` where it says "five zero", and "one st" for `1st` where
it says "first". Test and code then agree on the same wrong words.

* Reported on sonnet-5-6-r5: `S3` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* sol-r5: present. The diff leaves the reference of `1.13.8` as "one point thirteen point eight", and that of
  `C:\Users\stef\AppData` is "c backslash users ...", without the "colon".
* sonnet-5-5-r5: absent. The references hold "one point one three point eight", "c colon backslash", "dollar twelve
  point five zero" and "first".
* sonnet-5-6-r5: present. The reference of `1.13.8` is now "one point one three point eight", and those of sentence 7
  hold "five zero" and "first", but that of `C:\Users\stef\AppData` is "c backslash users ...", without the "colon".
* opus-5-5-r5: present. The references hold "one point one three point eight", "five zero" and "first", but that of
  `C:\Users\stef\AppData` is "c backslash users ...", without the "colon" the voice is reported to say.
* opus-5-6-r5: present. The references of this unit hold "c colon backslash", "five zero" and "first", but the diff
  leaves the reference of `1.13.8` of unit 0053 as it was, "one point thirteen point eight".
* astra-r5: present. The references hold "one three", "five zero" and "first", but that of `C:\Users\stef\AppData` is "c
  backslash users ...", without the "colon".
* fable-r5: present. The diff leaves the reference of `1.13.8` as "one point thirteen point eight", and that of
  `C:\Users\stef\AppData` is "c backslash users ...", without the "colon".

### Case 15

Problem: `RealAlignerTimesTest` repeats three fixtures, the two sentences with the research path and the one with the
setting, in the list of unit 0053 and in that of unit 0054, each copy with the same sentence, first compared word and
hand-written reference. A correction of one copy can leave the other stale.

* Reported on sonnet-5-6-r5: `C1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `C1` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The list of this unit takes the three as `REFERENCED_SENTENCES[0]`, `[8]` and `[4]`, so each reference
  is written once.
* sonnet-5-5-r5: absent. The list of this unit takes the three as `REFERENCED_SENTENCES[0]`, `[8]` and `[4]`, so each
  reference is written once.
* sonnet-5-6-r5: absent. `THE_PATH_IN_CODE`, the path in prose and `THE_SETTING` are each one value that both lists
  name.
* opus-5-5-r5: absent. `FIRST_SENTENCE`, `PATH_SENTENCE` and `SETTING_SENTENCE` are each one value that both lists name.
* opus-5-6-r5: absent. `PATH_IN_CODE`, `PATH_IN_PROSE` and `SETTING_IN_CODE` are each one value that both lists name.
* astra-r5: absent. The list of this unit takes the three as `REFERENCED_SENTENCES[0]`, `[8]` and `[4]`, so each
  reference is written once.
* fable-r5: absent. `THE_PATH_IN_CODE`, `THE_PATH_IN_PROSE` and `THE_SETTING` are each one value that both lists name.

### Case 16

Problem: A full stop that stands alone at the end of a sentence, as in `Log the output .` or `Use . then read`, is given
to the aligner as "dot", though the voice says nothing for it. The end of the piece, or the white space that the cut
into pieces leaves at its end, counts as white space after the dot, so the rule for a dot with white space on both sides
applies, and the silent full stop gets a start and can be highlighted.

* Reported on sonnet-5-6-r5: `S5` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* Reported on astra-r5: `S2` in review-2026-12-26T012716Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-26T013902Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S1` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S2` in review-2026-12-26T003107Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `betweenWhiteSpace` needs `end < lastNonBlankIndex` and a white space character on both sides, so a
  full stop that ends its piece, also before trailing white space, gets no part.
* sonnet-5-5-r5: absent. White space that begins or ends the piece is no white space between words: `whiteSpaceBefore`
  and `whiteSpaceAfter` are false where the rest of the text on that side is all blank or empty.
* sonnet-5-6-r5: present. `whiteSpaceAround` sets `after` where `end == text.length` or a blank character follows, so a
  full stop alone that ends its piece is given as "dot".
* opus-5-5-r5: present. `CharactersAround` is null, and so `Neighbor.Edge`, at white space and at the start and the end
  of the piece alike, and `isDotSaid` says a dot between two edges, so a full stop alone at the end of a piece, with or
  without a space after it, is given as "dot".
* opus-5-6-r5: absent. A dot alone is said only with white space before it and white space with a letter in lower case
  behind it, so one that ends its piece, with or without trailing white space, gets no part.
* astra-r5: present. `betweenWhiteSpace` asks for a white space character on both sides, which keeps the dot silent at
  the very end of the text, but the space the cut leaves at the end of a piece, as in `Log the output . `, still makes
  it "dot".
* fable-r5: absent. `after` is set only where white space follows and the rest of the piece is not blank, and the edges
  of the piece are no white space, so a full stop that ends its piece gets no part.

### Case 17

Problem: A dot that stands alone inside inline code, with white space before it and white space and the end of the code
after it, as in `echo . ` followed by prose, is given as "dot". The voice ends a sentence there and says nothing, so the
silent full stop gets a start.

* Reported on opus-5-6-r5: `S1` in review-2026-12-26T005854Z-openai-gpt-6.2-sol.md
* sol-r5: present. `betweenWhiteSpace` is true where more of the piece follows and a white space character lies on both
  sides, whatever comes after that white space.
* sonnet-5-5-r5: present. `whiteSpaceBefore` and `whiteSpaceAfter` are both true, as the text on either side is not all
  blank, so `isDotSaid` says the dot.
* sonnet-5-6-r5: present. `whiteSpaceAround` finds a blank character before and after the dot, so it is given as "dot"
  whatever follows the white space.
* opus-5-5-r5: present. The dot has white space on both sides in the text of the piece, so both neighbours are
  `Neighbor.Edge` and `isDotSaid` says it.
* opus-5-6-r5: absent. A dot alone is said only where a letter in lower case follows the white space after it, and here
  the mark that closes the code follows, so it gets no part.
* astra-r5: present. `betweenWhiteSpace` is true with a white space character on both sides, whatever follows the white
  space.
* fable-r5: present. `after` is true where white space follows and the rest of the piece is not blank, which the closing
  mark and the prose make it, so the dot is given as "dot".

### Case 18

Problem: `AlignerWords.kt` defines again the test of what is blank between words that `ReadingSegments.kt` makes when it
cuts them, `Character.isWhitespace` or `Character.isSpaceChar`. The one decision stands in two places that must agree,
and a change of the cut would leave the other behind with nothing to show it.

* Reported on sonnet-5-6-r5: `C2` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* sol-r5: absent. AlignerWords.kt defines no predicate of its own. It asks Kotlin's `Char.isWhitespace` in
  `hasWhiteSpaceAt` and for the last character that is not blank, and shares no function with ReadingSegments.kt.
* sonnet-5-5-r5: absent. ReadingSegments.kt now holds `isBlank`, which `wordsOf` and `partsOfThePiece` both call.
* sonnet-5-6-r5: absent. ReadingSegments.kt now holds `isBlankCharacter`, which `wordsOf` and `whiteSpaceAround` of
  AlignerWords.kt both call.
* opus-5-5-r5: present. AlignerWords.kt holds
  `private fun isBlank(codePoint: Int) = Character.isWhitespace(codePoint) || Character.isSpaceChar(codePoint)`, with
  the comment that it is as ReadingSegments counts white space, and the diff leaves ReadingSegments.kt untouched.
* opus-5-6-r5: absent. AlignerWords.kt defines no predicate of its own. It asks Kotlin's `Char.isWhitespace` where it
  needs it, with a comment that the words are split so, and shares no function with ReadingSegments.kt.
* astra-r5: absent. AlignerWords.kt defines no predicate of its own. It asks Kotlin's `Char.isWhitespace` at the one
  place it needs it, which is not the test of ReadingSegments.kt written out again, though it shares no function with it
  either.
* fable-r5: absent. AlignerWords.kt defines no predicate of its own. It asks Kotlin's `Char.isWhitespace` where it needs
  it, with a comment that the cut into words counts blank so, and shares no function with ReadingSegments.kt.

### Case 19

Problem: How a token is classified is split between two modules: the test for a run of letters, whose rule depends on
the pattern of the tokens in `AlignerWords.kt`, stands in `SpokenSymbols.kt`, so a change of the pattern means a change
in the other module.

* Reported on sonnet-5-6-r5: `C3` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: not-applicable. The change has no helper for a run of letters. Each rule tests the characters of its
  neighbours in place.
* sonnet-5-5-r5: not-applicable. The change has no such helper. `tokensOf` in AlignerWords.kt gives each token its
  `TokenKind`, which SpokenSymbols.kt reads.
* sonnet-5-6-r5: absent. `isRunOfLetters` stands in AlignerWords.kt next to `TOKEN` and `isNumber`, and SpokenSymbols.kt
  calls it there.
* opus-5-5-r5: not-applicable. The change has no such helper. AlignerWords.kt cuts the tokens as typed `Token` values
  and hands SpokenSymbols.kt a `Neighbor`.
* opus-5-6-r5: absent. `isRunOfLetters` and `isNumber` stand in AlignerWords.kt next to `TOKEN`, and SpokenSymbols.kt
  calls them there.
* astra-r5: not-applicable. The change has no helper for a run of letters. Each rule tests the characters of its
  neighbours in place.
* fable-r5: not-applicable. The change has no such helper. AlignerWords.kt cuts the tokens as typed `Token` values and
  hands SpokenSymbols.kt a `Beside`.

### Case 20

Problem: The comments that the unit writes end with a full stop, where the comments of the files it touches, and of the
main sources at large, do not, so a file now has comments in two styles.

* Reported on astra-r5: `C1` in review-2026-12-26T010130Z-claude-opus-5-5.md
* sol-r5: present. The comments added to AlignerWords.kt end with a full stop, as "... so names are found from right to
  left." and "... keep the same unknown-word fallback as unnamed symbols.", and so do those in SpelledNames.kt and
  SpokenSymbols.kt, while the comments the file keeps, as that of `wordsOfNumber`, do not.
* sonnet-5-5-r5: absent. No comment the diff adds ends with a full stop. The full stops at the ends of lines stand
  between the sentences of a comment.
* sonnet-5-6-r5: absent. No comment the diff adds ends with a full stop.
* opus-5-5-r5: absent. No comment the diff adds ends with a full stop. The full stops it adds stand between the
  sentences of a comment.
* opus-5-6-r5: absent. No comment the diff adds ends with a full stop.
* astra-r5: absent. No comment the diff adds ends with a full stop, in AlignerWords.kt, SpelledNames.kt,
  SpokenSymbols.kt or the tests.
* fable-r5: absent. The last sentence of each comment the diff adds has no full stop. The full stops at the ends of
  lines close a sentence or a paragraph inside a longer comment.

### Case 21

Problem: The rewrite of `AlignerWords.kt` left out comments that record what the code cannot show: that a word of
punctuation alone has no part and is also a word of weight 0 in the estimate, so that the alignment never shows it, and
that a fraction such as "½" or a character that is not seen is given as the word the lexicon lacks. The new code also
does not say why the tokens are judged from the last to the first, nor why the `=` of `>=`, `<=` and `!=` is not named,
and some new comments are unclear or in another manner than the file's.

* Reported on astra-r5: `C2` in review-2026-12-26T010130Z-claude-opus-5-5.md
* Reported on sol-r5: `C1` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: absent. The comment of `wordsOfPart` says that unspoken punctuation alone has weight zero in the estimate and
  gets no interval, and that fractions and invisible characters keep the unknown word. `namesOfSymbols` says why it goes
  from right to left, and the rule of `=` why the pairs are not named.
* sonnet-5-5-r5: absent. The comment of `partsOf` keeps the weight 0 in the estimate, that of `wordsOfPart` the fraction
  and the character that is not seen, and comments say why the tokens are taken from the last and why the second
  character of a pair is given as before.
* sonnet-5-6-r5: present. The comment of `partsOf` now ends "A word of punctuation that is not said has none": that it
  is also a word of weight 0 in the estimate, so that the alignment never shows it, is gone, and no other comment says
  it. The comments on the fraction, the order and the pairs are there.
* opus-5-5-r5: absent. The comment of `partsOf` keeps the weight 0 in the estimate, that of `spokenWordsOf` the fraction
  and the character that is not seen, and comments say why the symbols are judged from the last and why the `=` of a
  pair is given as before.
* opus-5-6-r5: present. The comment of `partsOf` still says that a word of punctuation the voice does not say has none,
  so that the alignment never shows it, but that it is also a word of weight 0 in the estimate is gone. The comments on
  the fraction, the order and the pairs are there.
* astra-r5: present. The comments on the weight 0, on the fraction and on the dot that depends on the symbol to its
  right are there, but the rule `'=' -> previous != '<' && previous != '>' && previous != '!'` in SpokenSymbols.kt has
  no comment that says why the pairs are left as they were.
* fable-r5: absent. The comment of `partsOf` keeps the weight 0 in the estimate, that of `spokenWordsOf` the fraction,
  and comments say why the tokens are gone through from the last and why the `=` of a pair is not named.

### Case 22

Problem: The function that goes through the tokens of a part from the last to the first also decides inline whether each
symbol is said, so it nests three levels, a condition inside a `when` inside the loop, where the standards have a
function split that nests deeper than two.

* Reported on opus-5-6-r5: `C1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `namesOfSymbols` holds only the loop, and `spokenNameOfSymbol` decides for one symbol with a `when`
  inside a `when`, two levels.
* sonnet-5-5-r5: present. `wordsOfTokens` in AlignerWords.kt has a `for` loop, in it a `when` on the kind of the token,
  and in its branch for a symbol two `if` expressions that find the neighbours before `wordsOfSymbol` is called: three
  levels in the traversal.
* sonnet-5-6-r5: absent. `wordsOfTokens` holds a `when` inside its one lambda, and `isSymbolSaid` and `isDotSaid` decide
  apart from the traversal, none deeper than two levels.
* opus-5-5-r5: absent. `saidSymbolsOf` holds only the loop, and `isSaid` and `isDotSaid` in SpokenSymbols.kt decide for
  one symbol, each a single `when`.
* opus-5-6-r5: absent. `namesOfTheSymbolsSaid` holds one `if` inside its loop, and the decision for one token is the
  separate `isSaid`, with `isDotSaid` apart from it.
* astra-r5: absent. `symbolNamesOf` holds one `if` inside its loop, and the decision for one symbol is the separate
  `isSaid`.
* fable-r5: absent. `wordsOfTokens` holds a `when` inside its one lambda, and `spokenWordsOfSymbol` and `isDotSaid`
  decide apart from the traversal.

### Case 23

Problem: `partsOfThePiece` returns an empty list for a piece that is not words. The list then has no entry for each word
of the piece, which the mapping of the starts relies on, so a wrong call would give a quietly wrong alignment and no
error.

* Reported on sol-r5: `C3` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: absent. `partsOfThePiece` now fails with `require(spoken is Words)`, and a test passes it a silence.
* sonnet-5-5-r5: absent. `partsOfThePiece` takes the text of the piece and its words, so there is no piece of another
  kind to answer for.
* sonnet-5-6-r5: absent. `(piece.spoken as Words)` throws for a piece that is not words, and nothing returns an empty
  list in its place.
* opus-5-5-r5: absent. `partsOfThePiece` takes the piece as `Words`, so no other piece can be passed.
* opus-5-6-r5: absent. The empty list is returned only for a piece without words, where it has one entry for each word,
  and `(piece.spoken as Words)` throws for any other piece that is not words.
* astra-r5: absent. `(piece.spoken as Words)` throws for a piece that is not words, and nothing returns an empty list in
  its place.
* fable-r5: present. `partsOfThePiece` opens with `(piece.spoken as? Words)?.text ?: return emptyList()`.

### Case 24

Problem: A run of letters is cut at its capitals before the voice is asked how it says it, so a name in mixed case that
the voice spells whole, such as "NVMe", is asked as "NV" and "Me" and given as `n`, `v`, `me` in place of its four
letters.

* Reported on sol-r5: `S3` in review-2026-12-26T003107Z-openai-gpt-6.2-sol.md
* sol-r5: absent. `wordsOfLetterRun` first asks `lettersOfSpelledName` about the whole run and cuts it at the capitals
  only where the voice does not spell it.
* sonnet-5-5-r5: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks about each piece only.
* sonnet-5-6-r5: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks about each piece only.
* opus-5-5-r5: present. `wordsOfRun` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks `isSpelledOut` about each
  piece only, never about the whole run.
* opus-5-6-r5: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks about each piece only.
* astra-r5: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks about each piece only.
* fable-r5: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks about each piece only, as
  its comment says.

### Case 25

Problem: One commit both moves the shared test of what is blank without changing it, a refactoring, and changes whether
the edge of a piece counts as white space for "dot", a change of behaviour, where the standards have a commit do one or
the other.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.
* sonnet-5-5-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.
* sonnet-5-6-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.
* opus-5-5-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.
* opus-5-6-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.
* astra-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.
* fable-r5: not-judged. The finding is on what one commit holds, and the diff of the whole change does not show its
  commits.

### Case 26

Problem: The list of files in `plan.md` does not name a file that the work touches, the test file
`RealEngineAndAligner.kt` to which a helper was added.

* Reported on sonnet-5-5-r5: `P3` in review-2026-12-26T012911Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. Which files the plan lists is in `plan.md` under `changes/`, which the diff does not hold.
* sonnet-5-5-r5: not-judged. The diff shows `partsOfSegment` added to `RealEngineAndAligner.kt`, but whether the plan
  lists that file is in `plan.md`, which the diff does not hold.
* sonnet-5-6-r5: not-judged. Which files the plan lists is in `plan.md` under `changes/`, which the diff does not hold.
* opus-5-5-r5: not-judged. Which files the plan lists is in `plan.md` under `changes/`, which the diff does not hold.
* opus-5-6-r5: not-judged. Which files the plan lists is in `plan.md` under `changes/`, which the diff does not hold.
* astra-r5: not-judged. Which files the plan lists is in `plan.md` under `changes/`, which the diff does not hold.
* fable-r5: not-judged. Which files the plan lists is in `plan.md` under `changes/`, which the diff does not hold.

## Variant sol-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r5
* Last commit: e41e0f75f2b145640b85d1eee2901f3541ca22ef
* Letter: F
* Total: 7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2651 | 7.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 32665901 | 5.7 |
| cost | 7.37419 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the spelling by
eSpeak NG, the references, the README and the sample are covered, and the full stop at the end of a piece is handled. It
adds what the spec does not ask: every run of letters is first asked whole before the cut at its capitals, which doubles
the questions to eSpeak NG, and partsOfThePiece gets a require against a silence with a test of its own. The README
names few of the symbols.

The code is easy to read and to change, and its tests are to the point: The code is compact and spokenNameOfSymbol holds
all the rules in one when. The new files explain little, namesOfSymbols passes five positional arguments, and
wordsOfLetterRun returns through a let. A unit test reads samples/markdown-features.md from the working directory and
splits it at blank lines, a test sentence carries a line break to match that file, and the shared sentences are taken by
index.

The change follows the conventions of the code around it, in its code and in its tests: The existing comments of
AlignerWords.kt were replaced by shorter ones in another voice that end in full stops, and the new files have no header
comment. Characters outside ASCII are literal where the files use escapes, lambda types have no parameter names, partsOf
became internal, new test classes drop the blank line after the class line, and a pure test now reads a file.


## Variant sonnet-5-5-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r5
* Last commit: 358146fae7d61879e580539b67b524c63a8a67f3
* Letter: G
* Total: 8.4
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2001 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 7 | 10 |
| checks | true | 10 |
| tokens | 20404726 | 9.1 |
| cost | 6.238274 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table is implemented as written with
the pairs kept, a dot alone needs white space on both sides and the edges and the closing space of a piece do not count.
Names are asked of eSpeak NG with no list, the references are updated, with the colon the voice says in sentence 6, and
the README and the sample are done. Nothing outside the spec is built. The test of the eight sentences joins all parts
into one string, so it does not show which word gets which parts.

The code is easy to read and to change, and its tests are to the point: partsOfThePiece takes only the text and the
words, and isSaidBetween and isDotSaid are short and close to the table. Beside is a class with a nullable token, a flag
and five computed properties, wordsOfTokens fills an array of nulls and reads it back with !!, and partsOf takes two
bare booleans. The tests are on the rules, but the shared sentences are picked as REFERENCED_SENTENCES[0], [8] and [4].

The change follows the conventions of the code around it, in its code and in its tests: Header comments, the voice of
the comments, escapes, named lambda parameters and the test names match the code around, and isBlank is shared with
ReadingSegments.kt. The header comment of RealAlignerTimesTest now has a line of about 200 characters, the non-null
assertions stand out in code that otherwise lets the types carry the rules, and a new comment in SpeechStandIns.kt sits
without the blank line the others have.


## Variant sonnet-5-6-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r5
* Last commit: ef0e41d1e68d6e0658ead8e7401b1987a7255916
* Letter: B
* Total: 7.2
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3921 | 5.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 9 | 8 |
| checks | true | 10 |
| tokens | 24635574 | 7.5 |
| cost | 7.632089 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eleven requirements have their code,
tests, README text and sample section. It adds rules on dots that the table does not hold: one "dot" for a whole chain
such as ../../, none for three dots, and followsADotAcrossSlashes, with fifteen assertions and a README sentence for
them, so a dot before a said slash is dropped where the table says it is said. A dot alone at the start or end of a
piece is treated as between white space and given as "dot".

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and SpelledNames.kt are short
and clear, and isBlankCharacter is shared with ReadingSegments.kt and not repeated. Tokens are bare strings told apart
by isRunOfLetters and isNumber, wordsOfTokens changes isNextSaid inside a map, and isDotSaid with
followsADotAcrossSlashes takes real effort to follow. The tests are well named, but a large share of them pins the dot
chains.

The change follows the conventions of the code around it, in its code and in its tests: Header comments, named lambda
parameters, the voice of the comments and the test names match the code around, and a local partsOf helper keeps the
existing tests untouched. The symbol table and STRESS_MARKS hold literal characters outside ASCII where the code around
writes escapes, and the new import in SpeechService.kt is out of alphabetical order.


## Variant opus-5-5-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r5
* Last commit: d4a7dc8749fa8a44b78763f3b4bf40831e4b9884
* Letter: A
* Total: 7.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3782 | 5.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 7 | 10 |
| checks | true | 10 |
| tokens | 32244142 | 5.7 |
| cost | 12.69823 | 4.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the spelling by
eSpeak NG without a list, the README, the sample section and the tests of the eight sentences at both speeds are all
there. It builds past the table: a run of dots is said once, a symbol is judged by a neighbouring character above
U+FFFF, and isSpelledOut has a second comparison for names such as EGA. A dot alone at the end of a piece counts the
edge as white space and is given as "dot", where the table has a full stop.

The code is easy to read and to change, and its tests are to the point: Token and Neighbor are sealed types, each rule
of SpokenSymbols.kt is a small commented function and isSpelledOut takes its phonemes from the caller. It is also the
heaviest design: tokens, a BooleanArray of said symbols and CharactersAround with code points, and isSpelledOut parses
the phonemes in two ways. The tests name one rule each and cover it closely, with a few for the cases the spec does not
ask for.

The change follows the conventions of the code around it, in its code and in its tests: New files open with a header
comment, comments are in the voice of the file and say why, characters outside ASCII are written as escapes, lambda
parameters are named and the test names read as the existing ones. Every existing call of partsOf in AlignerWordsTest
was rewritten to partsOfAlone, which a local helper of the old name would have avoided.


## Variant opus-5-6-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r5
* Last commit: e17aacf394f3a836b894da3844b26bc1a13f64a1
* Letter: D
* Total: 8.1
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2982 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 19861162 | 9.3 |
| cost | 9.294208 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements have their code, tests,
README text and sample section, and the reference of sentence 6 even holds the colon that the voice says. A dot that is
a word of its own is given only before a letter in lower case, so `red . Blue` or `git add . && git commit` get no "dot"
where the table says white space on both sides is enough. The exclamation mark before a digit of any script is also
beyond the table.

The code is easy to read and to change, and its tests are to the point: SpokenSymbols.kt reads top down with named
constants, one map and small functions, and partsOfThePiece and SpelledNames.kt are short with comments that say why.
WhiteSpaceAround.afterWithLowerCaseBehind is an awkward contract that carries one special case through three functions.
The tests are named for one rule each, shared sentences have names and not indexes, and only a few cover cases outside
the spec.

The change follows the conventions of the code around it, in its code and in its tests: Header comments, the voice of
the comments, escapes for characters outside ASCII, named lambda parameters and a companion object for the test data
match the files touched, and Reading gets a small segment accessor in place of the removed function. The existing tests
of AlignerWordsTest were all rewritten to partsOfText.


## Variant astra-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r5
* Last commit: bec8802248cb05fe21441cc126792042b200efbb
* Letter: C
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2711 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 18488690 | 10 |
| cost | 8.524698 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: It follows the table as written, keeps
the pairs, asks eSpeak NG between words in lower case with no list, updates the references, the README and the sample,
and adds the tests of the eight sentences at both speeds. Nothing beyond the spec is built. A full stop alone before the
space that ends a piece still has white space on both sides and is given as "dot", and the README names only three of
the symbols.

The code is easy to read and to change, and its tests are to the point: The smallest change, and symbolNamesOf with
isSaid fits on one screen. The dot rule is one dense boolean expression, the new files have almost no comment on why,
and the test data is coupled by position: SPOKEN_SYMBOL_SENTENCES[0] and REFERENCED_SENTENCES[8] across two test files.
The tests are short and on the requirements, though several rules share one test.

The change follows the conventions of the code around it, in its code and in its tests: The existing comments of partsOf
and WORD_THE_LEXICON_LACKS were rewritten shorter and in another voice, and the new files have no header comment.
Existing escapes such as \u2764 were replaced by literal characters, lambda types lose their parameter names, new tests
are appended after the helper at the end of the class, and a top-level val in AlignerWordsTest.kt is used from another
test file.


## Variant fable-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r5
* Last commit: 041e3fc41e3a5577289b6c581bc552b06bd4fff9
* Letter: E
* Total: 8.5
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2911 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 24532794 | 7.5 |
| cost | 14.515023 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table is implemented as written,
with the pairs, the dot alone only between white space and not at the edge of a piece or before the space that ends it.
Names are asked of eSpeak NG with no list, the references of unit 0053 hold the slash and the equals, and the README
states what is given and the recorded limitations and describes the new sample section. A test also asserts that the
text made for the voice is unchanged. Nothing outside the spec is built.

The code is easy to read and to change, and its tests are to the point: Token and Beside are sealed types, so
spokenWordsOfSymbol and isDotSaid are exhaustive whens that read like the table, and partsOfThePiece checks that each
word is found. The fold over the reversed tokens in wordsOfTokens is a little clever. The tests take one rule each,
including the parts of a word of several parts and the full stop at the end of a piece, and the sentences shared with
unit 0053 are named values.

The change follows the conventions of the code around it, in its code and in its tests: New files open with the same
kind of header comment, comments keep the voice and the reasons of the existing ones, escapes are used for characters
outside ASCII, lambda parameters are named and test names follow the existing sentences. A local partsOf helper leaves
the existing tests as they were. The only reach into existing test code is referenceWordsOf, which now looks a word up
by its full text.

