# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: fable-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.1 | fable-r3 |
| 2 | 7.6 | opus-5-5-r3 |
| 3 | 7.5 | sonnet-5-5-r3, sonnet-5-6-r3 |
| 5 | 7.4 | opus-5-6-r3, astra-r3 |
| 7 | 6.9 | sol-r3 |

## Without each criterion

* Without `time`: fable-r3
* Without `review-rounds`: fable-r3
* Without `open-findings`: sonnet-5-6-r3 (differs from the recommended)
* Without `checks`: fable-r3
* Without `tokens`: fable-r3
* Without `cost`: fable-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: fable-r3
* Without `The code is easy to read and to change, and its tests are to the point`: fable-r3
* Without `The change follows the conventions of the code around it, in its code and in its tests`: fable-r3

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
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
| 1 | no | fable-r3, astra-r3, sol-r3, opus-5-6-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 2 | no | fable-r3 | fable-r3 |
| 3 | no | fable-r3, sonnet-5-6-r3, opus-5-6-r3, opus-5-5-r3 | - |
| 4 | no | fable-r3 | opus-5-6-r3 |
| 5 | yes | sonnet-5-5-r3, astra-r3, sol-r3, opus-5-5-r3 | - |
| 6 | yes | opus-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3 |
| 7 | yes | sonnet-5-5-r3 | - |
| 8 | no | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3 | - |
| 9 | yes | sonnet-5-5-r3, opus-5-6-r3 | sol-r3, sonnet-5-6-r3 |
| 10 | no | sonnet-5-5-r3 | - |
| 11 | no | sonnet-5-5-r3, opus-5-5-r3 | - |
| 12 | no | sonnet-5-5-r3, astra-r3, opus-5-6-r3, opus-5-5-r3 | sonnet-5-6-r3, astra-r3, fable-r3 |
| 13 | no | sonnet-5-5-r3 | sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 14 | no | sol-r3 | sol-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 15 | yes | sonnet-5-5-r3, sol-r3 | opus-5-6-r3 |
| 16 | yes | astra-r3, sonnet-5-6-r3, sol-r3, opus-5-5-r3 | sol-r3, astra-r3 |
| 17 | yes | astra-r3, sol-r3 | sol-r3 |
| 18 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 19 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 20 | no | sonnet-5-6-r3 | - |
| 21 | no | sol-r3 | - |
| 22 | no | sol-r3 | - |
| 23 | no | sol-r3 | astra-r3 |
| 24 | no | opus-5-6-r3 | sonnet-5-5-r3, sonnet-5-6-r3, fable-r3 |
| 25 | yes | opus-5-5-r3 | - |

### Case 1

Problem: The words given to the aligner for a path leave out the separators that the voice says, such as the slash that
ends the path, and the reference of the test of the times leaves them out too. The highlight therefore still reaches the
word after the path about half a second before the voice does, and the test cannot show it.

* Reported on fable-r3: `S1` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `C3` in review-2026-12-24T212416Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sol-r3: `S2` in review-2026-12-24T203013Z-claude-opus-5-5.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: present. The runs of a part are letters and numbers only, so no word stands for the spoken slash, and the
  reference of the test is the same list of words.
* sonnet-5-5-r3: present. wordsOfRuns gives only the runs of letters and the numbers of a part, nothing for a slash or a
  dash, and the reference of RealAlignerTimesTest holds the same words.
* sonnet-5-6-r3: present. RUNS cuts at every character that is neither a letter nor part of a number and gives no word
  for it, and the reference words of the path in RealAlignerTimesTest hold no slash.
* opus-5-5-r3: present. runAt drops every character that is neither a letter nor an ASCII digit, so the slash of a path
  has no word, and the reference of the test leaves it out as well.
* opus-5-6-r3: present. wordsOfPart gives no word for a symbol or punctuation inside or at the end of a word. The README
  and the comment of RealAlignerTimesTest record that the word after it comes early, and the behaviour is unchanged.
* astra-r3: present. RUN matches only letters, digits and the point between digits, so the slash that ends a path has no
  word, and REFERENCE_WORDS leaves it out too.
* fable-r3: present. partsOf gives the unknown word for a symbol but leaves out the punctuation between runs, so the
  slash that ends a path has no word, and the reference of RealAlignerTimesTest leaves it out as well. The README says
  the word after it may be highlighted early.

### Case 2

Problem: The words that the spec lists as the reference of sentence 5 leave out the "equals" that the test of the times
puts before "one", so the reference of the test is not the one the spec gives.

* Reported on fable-r3: `S2` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S2` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S2` in review-2026-12-24T214521Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `S2` in review-2026-12-24T214916Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The reference of sentence 5 is "aloudrite measure highlight following one", as in the spec.
* sonnet-5-5-r3: absent. The reference of sentence 5 in RealAlignerTimesTest is "aloudrite measure highlight following
  one", the words the spec lists.
* sonnet-5-6-r3: absent. The reference of sentence 5 is "aloudrite measure highlight following one", as in the spec.
* opus-5-5-r3: absent. The reference of sentence 5 is "aloudrite measure highlight following one", as in the spec.
* opus-5-6-r3: absent. The reference of sentence 5 is "aloudrite measure highlight following one", as in the spec, and
  its comment says that neither side gives a word for the equals sign.
* astra-r3: absent. REFERENCE_WORDS gives the setting of sentence 5 as "aloudrite measure highlight following one", as
  the spec lists it.
* fable-r3: present. RealAlignerTimesTest gives sentence 5 the reference "aloudrite measure highlight following equals
  one", while the spec as the material holds it lists "aloudrite measure highlight following one".

### Case 3

Problem: Two definitions of variant runs under variants/ are in the diff of the unit, though no requirement of the spec
and no task of the plan asks for them.

* Reported on fable-r3: `P1` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T214521Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `P1` in review-2026-12-24T214916Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `P2` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S3` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The diff holds no file under variants/.
* sonnet-5-5-r3: absent. The diff holds no file under variants/.
* sonnet-5-6-r3: absent. The diff holds no file under variants/.
* opus-5-5-r3: absent. The diff holds no file under variants/.
* opus-5-6-r3: absent. The diff holds no file under variants/.
* astra-r3: absent. The diff holds no file under variants/.
* fable-r3: absent. The diff holds no file under variants/: it changes the README, three files of core/src/main and the
  tests.

### Case 4

Problem: The README gives about half a second as how early the word after spoken punctuation can be highlighted, as a
figure that holds in general, while other sentences and speeds measured came about a second and more early.

* Reported on fable-r3: `S3` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The README text added gives no figure for an early highlight.
* sonnet-5-5-r3: absent. The README text added says nothing of how early a word can come.
* sonnet-5-6-r3: absent. The README text added gives no figure for an early highlight.
* opus-5-5-r3: absent. The README text added gives no figure for an early highlight.
* opus-5-6-r3: present. The README says that the word after a symbol the voice says can be highlighted about half a
  second early, as a general statement that is not tied to the sentence and the speeds measured.
* astra-r3: absent. The README text added gives no figure for an early highlight.
* fable-r3: absent. The README says only that the word after spoken punctuation may be highlighted early, and gives no
  figure.

### Case 5

Problem: A combining mark is no letter to the cut into runs, so an ordinary word written with a decomposed accent, such
as résumé or naïve, is split or loses its accent. The aligner is then not given the same word as before, and R4 is false
for prose that holds such a word.

* Reported on sonnet-5-5-r3: `S1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-24T212416Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-24T212608Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: absent. LETTER_RUN keeps marks after a letter, and ordinaryProseKeepsDecomposedAccentsInTheirOriginalSpelling
  pins the sentence with a decomposed résumé.
* sonnet-5-5-r3: absent. The letter run of RUN is a letter followed by letters and marks, and a test pins a decomposed
  résumé as one word.
* sonnet-5-6-r3: absent. The letter run of RUNS is of letters and marks, so a word with a combining accent stays whole
  as written.
* opus-5-5-r3: absent. lettersEnd goes on over a combining mark, and aLetterWithACombiningMarkStaysInItsWord pins it.
* opus-5-6-r3: absent. The run of letters keeps marks and format characters after a letter, and a test pins a decomposed
  résumé as itself.
* astra-r3: absent. LETTERS keeps marks after a letter, and the comparison with the old rule covers a sentence with
  decomposed naïve and résumé.
* fable-r3: absent. LETTER is every character that is neither punctuation, a symbol nor an ASCII digit, so a combining
  mark stays in its run, and aCombiningMarkStaysInItsRunOfLetters pins it.

### Case 6

Problem: A format character at the start of an ordinary word or inside it, such as a left-to-right mark or a soft
hyphen, is dropped or cuts the word, so the aligner is not given the same word as before and R4 is false for such prose.

* Reported on opus-5-6-r3: `S1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* sol-r3: present. LETTER_RUN holds letters and marks only, so a format character before or inside a word is dropped or
  cuts it.
* sonnet-5-5-r3: present. A letter run of RUN starts at a letter and goes on over letters and marks only, so a
  left-to-right mark before a word is dropped and a soft hyphen inside one cuts it.
* sonnet-5-6-r3: present. The letter run of RUNS is of letters and marks only, so a leading left-to-right mark is
  dropped and a soft hyphen inside a word is a cut.
* opus-5-5-r3: present. runAt starts a run of letters only at a letter and lettersEnd goes on over letters, marks and an
  apostrophe only, so a format character is a cut and is dropped.
* opus-5-6-r3: absent. NUMBER_OR_LETTERS takes format characters before the first letter and after a letter into the
  run, and tests pin a left-to-right mark and a soft hyphen as staying in their word.
* astra-r3: present. LETTERS holds letters and marks only, so a format character before a word is dropped and one inside
  it cuts the word in two.
* fable-r3: absent. LETTER is every character that is neither punctuation, a symbol nor an ASCII digit, so a format
  character stays in the run and the word is given as before.

### Case 7

Problem: The test of the times lets a regression pass: it compares a word only when both alignments give it a start, so
a word that lost its start is skipped, and it compares nothing when the word that marks where the comparison begins is
not found.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. compareWithReference fails by check when the first word is not found, and compareStarts adds an error
  when either start is null.
* sonnet-5-5-r3: absent. failuresOf reports a failure when the word of the code is not among the words, and failureOf
  fails a word that lacks a start in either alignment.
* sonnet-5-6-r3: absent. wrongStarts fails by check when the first word compared is never met, and counts a word whose
  start is null as wrong. Only a word with no start in the reference is skipped.
* opus-5-5-r3: absent. failuresOf fails by check when the first word is not found, and differenceOf reports a word that
  has a start in only one of the two alignments.
* opus-5-6-r3: absent. The test asserts that the first word compared is in the sentence, and a start that only one of
  the two alignments lacks is a difference.
* astra-r3: absent. differencesFrom fails by check when the first word is missing or the reference has no start, and
  reports a word whose start is null.
* fable-r3: absent. wrongStartsOf fails by check when the first word compared is not found, and isWithinTheLimit lets a
  missing start pass only when the reference has none either.

### Case 8

Problem: The ticked verification task of plan.md on the highlight measurement claims that the shares are the same before
and after, or sets a criterion for it, which the figures in record.md do not show.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P1` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves
  out.
* sonnet-5-6-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves
  out.
* opus-5-5-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* opus-5-6-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* astra-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* fable-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.

### Case 9

Problem: A function of RealAlignerTimesTest nests deeper than two levels, as it holds the traversal of speeds, sentences
or pieces together with the check of a piece or of a word.

* Reported on sonnet-5-5-r3: `C1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* sol-r3: present. checkStartsForEveryWord nests the loop over pieces, the loop over words and the condition on the
  start, three levels.
* sonnet-5-5-r3: absent. The tests hold only the loops over speeds and sentences inside the block that holds the engine,
  startsOfWords has one loop with one condition, and the check of a word is failureOf.
* sonnet-5-6-r3: present. everyWordOfASentenceWithSymbolsOrAFractionThatStandAloneHasAStart nests the loops over speeds,
  sentences and pieces and the condition on the starts inside the block of the engine, and wrongStarts nests a loop over
  pieces, a loop over words and two conditions.
* opus-5-5-r3: absent. The tests go over speeds and sentences in two nested calls of flatMap, and failuresOf,
  wordsWithoutAStartIn and differenceOf stay within two levels.
* opus-5-6-r3: absent. The tests go over a flat list of pairs of sentence and speed, and the pieces and words are
  checked in missingStartsOf and the two differencesOf, none deeper than two levels.
* astra-r3: absent. Each test has one loop over the sentences, and TimingTrial does the comparison in functions of one
  level.
* fable-r3: absent. The tests go over speeds and sentences in two nested calls of flatMap inside the block that holds
  the engine, and the work on a sentence, a piece and a word is in functions of their own, none deeper than two levels.

### Case 10

Problem: The README and the comment of partsOf say that an unknown word takes the speech of the whole path or number,
when the aligner gives such a word only a short stretch and lays the words after it over the rest.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Neither the README nor the comments say that an unknown word takes the whole speech: they do not
  describe how it is placed.
* sonnet-5-5-r3: absent. The README and the comment of partsOf say that the aligner finds only a short stretch of speech
  for the unknown word and lays the words after it over the rest.
* sonnet-5-6-r3: absent. The comment of partsOf says that the aligner finds only a short stretch of speech for a word
  its lexicon lacks and lays the words after it over the rest.
* opus-5-5-r3: absent. The README and the comment of partsOf say that the aligner finds only a short stretch of speech
  for a word the lexicon lacks.
* opus-5-6-r3: absent. The comment of partsOf says that the aligner finds only a short stretch of speech for a word it
  lacks, so that the words after a path would be placed over its speech.
* astra-r3: absent. The comment of partsOf says that a whole path as one unknown word gets too little time, which brings
  the words after it forward. The README does not say how an unknown word is placed.
* fable-r3: absent. The README and the comment at the head of AlignerWords.kt say that the aligner finds only a short
  stretch of speech for a word the lexicon lacks, and that the words after it are laid over its speech.

### Case 11

Problem: plan.md does not describe what the code does with combining marks: its rule for cutting still has them dropped
or leaves out where they are skipped, and its test task does not name the tests added for them.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-24T203603Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P3` in review-2026-12-24T215723Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `P2` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* sonnet-5-6-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* opus-5-5-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out. The comment of
  runsOf, which the finding named beside the plan, does name the combining mark after a letter in the diff.
* opus-5-6-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* astra-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* fable-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.

### Case 12

Problem: A combining mark between a lowercase letter and the capital after it hides the cut of a joined name, so a name
written with a decomposed accent, such as caféConfig with its é as e and U+0301, stays one word where the precomposed
spelling is cut in two.

* Reported on sonnet-5-5-r3: `C3` in review-2026-12-24T203603Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `C4` in review-2026-12-24T220137Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C2` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C2` in review-2026-12-24T221228Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C2` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* sol-r3: absent. isNameBoundary takes the last character before the capital that is no combining mark, and a test pins
  the decomposed caféMenu as two words.
* sonnet-5-5-r3: absent. startsAJoinedWord takes as the letter before a capital the last character that is no combining
  mark, and a test pins the decomposed caféConfig as two words.
* sonnet-5-6-r3: present. The run of letters keeps the mark, and CAPITALS_OF_A_JOINED_NAME looks for a lowercase letter
  directly behind the capital, where the mark stands, so the name is not cut.
* opus-5-5-r3: absent. isCutBefore takes the last character before the capital that is no combining mark, and a test
  pins the decomposed caféConfig as two words.
* opus-5-6-r3: absent. LETTER_BEFORE_A_CUT matches a lowercase letter with any number of marks before a capital, and
  tests pin one mark and four marks.
* astra-r3: present. LETTERS keeps the mark, and startsNamePart reads name[index - 1], the mark, as the character before
  the capital, so the name is not cut.
* fable-r3: present. The run of letters keeps the mark, and startsAWordAt tests name[place - 1], which is then the mark
  and neither lowercase nor a capital, so no word starts at the capital.

### Case 13

Problem: A combining mark on the letter after a capital hides the cut before the last capital of a run of capitals, so a
name such as XMLÉtude with its É as E and U+0301 stays one word where the precomposed spelling is cut into two.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-24T205126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. isNameBoundary takes the first character after the capital that is no combining mark, and a test pins
  the cut for a decomposed accent on that capital.
* sonnet-5-5-r3: absent. startsAJoinedWord finds the letters after the capital through indexOfLetterFrom, which goes
  past combining marks, and a test pins the cut.
* sonnet-5-6-r3: present. CAPITALS_OF_A_JOINED_NAME asks for a lowercase letter directly after the last capital, where
  the mark stands, so the name is not cut.
* opus-5-5-r3: present. isCutBefore looks past marks only for the letter before the capital, and reads letters[place +
  1], the mark, as the one after it, so no cut is made.
* opus-5-6-r3: absent. LETTER_BEFORE_A_CUT lets marks stand between the last capital and the lowercase letter after it,
  and a test pins the cut.
* astra-r3: present. startsNamePart reads name[index + 1], the mark, as the character after the capital, and it is not
  lowercase, so the name is not cut.
* fable-r3: present. startsAWordAt reads name[place + 1] as the letter after the capital, which is the mark and not
  lowercase, so no word starts at the last capital.

### Case 14

Problem: A combining mark on the final s of the plural of an acronym makes the s no longer count as the end of the word,
so URLs with a mark on its s is cut into two parts where URLs stays whole.

* Reported on sol-r3: `C4` in review-2026-12-24T213323Z-openai-gpt-6.2-sol.md
* sol-r3: present. isNameBoundary knows the plural s by next == run.lastIndex, which a mark after the s makes false, so
  the name is cut before the last capital.
* sonnet-5-5-r3: absent. startsAJoinedWord looks for the letter after the s past combining marks and finds none, so the
  s still ends the word, and a test pins URLs with a mark on the s as one word.
* sonnet-5-6-r3: present. CAPITALS_OF_A_JOINED_NAME leaves the plural whole only where the s is followed by the end of
  the run, and the mark after the s stands there, so the name is cut.
* opus-5-5-r3: present. isCutBefore knows the plural s by place + 2 == letters.length, which a mark after the s makes
  false, so the name is cut before the last capital.
* opus-5-6-r3: present. LETTER_BEFORE_A_CUT leaves the plural whole only where the s is followed by the end of the run,
  which a mark after the s prevents, so the name is cut.
* astra-r3: present. startsNamePart knows the plural s by index + 1 == name.lastIndex, which a mark after the s makes
  false, so the name is cut before the last capital.
* fable-r3: present. startsAWordAt knows the plural s by place + 2 == name.length, which a mark after the s makes false,
  so a word starts at the last capital.

### Case 15

Problem: R5 is false for sentence 5: before the fix, the test of the times does not fail for it at 1.0×, or fails only
in some runs, because the reference of that sentence moves between two times.

* Reported on sonnet-5-5-r3: `S3` in review-2026-12-24T205126Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `S1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sol-r3: `S1` in review-2026-12-24T203013Z-claude-opus-5-5.md
* sol-r3: not-judged. The test compares sentence 5 at 1.0×. Whether it fails there before the fix depends on the times
  the aligner gives, which only a run shows.
* sonnet-5-5-r3: not-judged. The test compares sentence 5 at 1.0×. Whether it fails there before the fix depends on the
  times the aligner gives, which only a run shows.
* sonnet-5-6-r3: not-judged. The test compares sentence 5 at 1.0×. Whether it fails there before the fix depends on the
  times the aligner gives, which only a run shows.
* opus-5-5-r3: not-judged. The test compares sentence 5 at 1.0×. Whether it fails there before the fix depends on the
  times the aligner gives, which only a run shows.
* opus-5-6-r3: present. RealAlignerTimesTest compares sentence 5 at 1.5× only, as its list of speeds and the README say,
  so it cannot fail for that sentence at 1.0× before the fix.
* astra-r3: not-judged. The test compares sentence 5 at 1.0×. Whether it fails there before the fix depends on the times
  the aligner gives, which only a run shows.
* fable-r3: not-judged. The test compares sentence 5 at 1.0×. Whether it fails there before the fix depends on the times
  the aligner gives, which only a run shows.

### Case 16

Problem: A word that is not punctuation only, but holds no letter and no ASCII digit, is given no word for the aligner,
so it has no start and is never highlighted: a symbol with a variation selector, symbols with punctuation between them
such as <->, or a number not written in ASCII digits such as ½, which had a word before the unit.

* Reported on astra-r3: `C1` in review-2026-12-24T211237Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S2` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C3` in review-2026-12-24T215340Z-anthropic-claude-opus-5-5.md
* sol-r3: present. isStandaloneSymbol covers a symbol with marks or punctuation, but ½, a superscript digit or a digit
  outside ASCII is no symbol and matches no run, so wordsOfPart gives it nothing.
* sonnet-5-5-r3: absent. wordsOfPart gives the unknown word to every part that has no run of letters or digits, and a
  test pins a heart with a variation selector.
* sonnet-5-6-r3: absent. A part with no run is given as it is when it holds a number and as the unknown word otherwise,
  with tests for ½ and <->. A heart with a variation selector is given the selector as its word through the letter run,
  not the unknown word, but it is not left without one.
* opus-5-5-r3: absent. wordsOfAPart gives the unknown word to every part without a run, and a test pins <->, ^_^, ½ and
  a digit outside ASCII.
* opus-5-6-r3: absent. wordsOfPart gives the unknown word to every part without a number or a run of letters, and a test
  pins =/=, a heart with a selector and ½.
* astra-r3: present. A part is the unknown word only when it is all symbols with their selectors. <->, ^_^ and ½ match
  neither SYMBOLS nor RUN, so partsOf gives them nothing. The symbol with a selector is covered.
* fable-r3: absent. RUN gives the unknown word for each run of symbols and takes every character that is neither
  punctuation, a symbol nor an ASCII digit into a run of letters, so <-> has two unknown words, ½ is given as it is and
  a selector after a symbol is a word of its own. None is left without a word.

### Case 17

Problem: RealAlignerTimesTest names its values in two styles: lists, maps or constants in lower camel case beside others
in upper case with underscores, against the rest of the code base. One variant also chose what to print by the start of
a message and not by the number of the sentence.

* Reported on astra-r3: `C2` in review-2026-12-24T211237Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C3` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: present. The companion object holds speeds, examples and sentencesWithSymbols in lower camel case beside PATH,
  PATH_WORDS, SOURCE_FILE, TEST_NAME and MEASURE_SETTING. The print is now chosen by the number of the sentence.
* sonnet-5-5-r3: absent. Every value of the companion object is in upper case with underscores.
* sonnet-5-6-r3: absent. Every value of the companion object is in upper case with underscores.
* opus-5-5-r3: absent. Every value of the companion object is in upper case with underscores.
* opus-5-6-r3: absent. Every value of the companion object is in upper case with underscores.
* astra-r3: absent. The top-level values are PATH, FILE, METHOD, SETTING, REFERENCE_WORDS, SENTENCES and
  SYMBOL_SENTENCES, all in one style.
* fable-r3: absent. Every value of the companion object is in upper case with underscores.

### Case 18

Problem: The README says that numbers are given to the aligner in words without limiting this to numbers written in the
digits 0 to 9, while a number such as ½ is given otherwise.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-24T213031Z-openai-gpt-6.2-sol.md
* sol-r3: present. The README says the plugin spells out numbers, and ½ is given no word at all.
* sonnet-5-5-r3: present. The README says each number is given in words, and ½ has no run and is given as the unknown
  word.
* sonnet-5-6-r3: absent. The README limits the words to a number written in the digits 0 to 9 and says that another
  number that stands alone, such as ½, is given as it is.
* opus-5-5-r3: present. The README says each number is given in words, and ½ is given as the unknown word.
* opus-5-6-r3: present. The README says each number is given in words, and ½ is given as the unknown word.
* astra-r3: present. The README says the plugin spells out numbers, and ½ is given no word at all.
* fable-r3: present. The README says each number is given in words, and ½ goes into a run of letters and is given as it
  is.

### Case 19

Problem: The tests of the number words do not reach every scale above a million, or the longest run of digits said as
one number, so a wrong entry of the table of scales or a wrong limit of digits would pass every test.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The tests go up to one million and to 19 digits said digit by digit, with no higher scale and no
  number of 18 digits.
* sonnet-5-5-r3: present. The tests go up to one million and to 19 digits said digit by digit, with no higher scale and
  no number of 18 digits.
* sonnet-5-6-r3: absent. aNumberIsGivenInWords covers one billion, one trillion and 999999999999999999, which goes
  through every scale and is the longest run said as one number.
* opus-5-5-r3: present. The tests go up to one million and to 19 digits said digit by digit, with no higher scale and no
  number of 18 digits.
* opus-5-6-r3: present. Only in part: 999000000000000000 covers 18 digits and quadrillion, but no test reaches billion
  or trillion.
* astra-r3: present. Only in part: a number of 18 digits reaches quadrillion, billion, million and thousand, but its
  group of trillions is zero, so the entry for trillion is not tested.
* fable-r3: present. The tests through partsOf go up to one million and to 19 digits said digit by digit, with no
  billion, trillion or quadrillion and no number of 18 digits.

### Case 20

Problem: The README says that the second test of RealAlignerTimesTest checks sentences with a symbol that stands alone,
while that test also checks a sentence with a fraction.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. The second test checks only the two sentences with a symbol that stands alone, and no
  fraction.
* sonnet-5-5-r3: not-applicable. The second test checks only the two sentences with a symbol that stands alone, and no
  fraction.
* sonnet-5-6-r3: absent. The README says that the test checks sentences with symbols or a fraction that stand alone,
  which is what the test does.
* opus-5-5-r3: not-applicable. The second test checks only the two sentences with a symbol that stands alone, and no
  fraction.
* opus-5-6-r3: not-applicable. The second test checks only the two sentences with a symbol that stands alone, and no
  fraction.
* astra-r3: not-applicable. The second test checks only the two sentences with a symbol that stands alone, and no
  fraction.
* fable-r3: not-applicable. The second test checks only the two sentences with a symbol that stands alone, and no
  fraction.

### Case 21

Problem: A task of plan.md that asked to confirm the failures of the tests before the fix was reworded to fit what the
run gave and ticked, where the contradiction with the spec was to go back to the specifier and the human.

* Reported on sol-r3: `P1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* sonnet-5-6-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* opus-5-5-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* opus-5-6-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* astra-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.
* fable-r3: not-judged. plan.md is in the unit's directory under changes/, which the diff leaves out.

### Case 22

Problem: A verification item of plan.md was changed without an entry in record.md that says the item was changed.

* Reported on sol-r3: `P2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves
  out.
* sonnet-5-6-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves
  out.
* opus-5-5-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* opus-5-6-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* astra-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.
* fable-r3: not-judged. plan.md and record.md are in the unit's directory under changes/, which the diff leaves out.

### Case 23

Problem: The comments of partsOf and of the word that the lexicon lacks lost what the code cannot show: why a word of
punctuation only has no parts, that a test checks that the lexicon holds no line for the word, or what the aligner is
given.

* Reported on sol-r3: `C1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: absent. The comment of partsOf says what the aligner is given and why punctuation alone has no parts, and that
  of the constant names RealAlignerTest as the check of the lexicon.
* sonnet-5-5-r3: absent. The comment of partsOf says what the aligner is given and why punctuation alone has no parts,
  and that of the constant says that a test checks the lexicon.
* sonnet-5-6-r3: absent. The comment of partsOf says what the aligner is given and why punctuation alone has no parts,
  and that of the constant says that a test checks the lexicon.
* opus-5-5-r3: absent. The comment of partsOf says what the aligner is given and why punctuation alone has no parts, and
  that of the constant says that a test checks the lexicon.
* opus-5-6-r3: absent. The comment of partsOf keeps why punctuation alone has no parts, and that of the constant says
  that a test checks the lexicon.
* astra-r3: present. The comment of WORD_THE_LEXICON_LACKS no longer says that a test checks that the lexicon holds no
  line for the word. The comment of partsOf still gives the weight of zero for punctuation alone.
* fable-r3: absent. The comment of partsOf says what the aligner is given and why punctuation alone has no parts, and
  that of the constant says that a test checks the lexicon.

### Case 24

Problem: The README text that the unit adds is broken into ragged lines, some ending after a word or a few in the middle
of a paragraph, as breaks made by hand that the wrapper then split.

* Reported on opus-5-6-r3: `C3` in review-2026-12-24T222441Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The added lines are filled to the width, and none ends after a word or two.
* sonnet-5-5-r3: present. The added paragraph on the highlight holds lines of one word, "the", "capitals" and "finds",
  and a short line before its last.
* sonnet-5-6-r3: present. The added paragraph on the highlight holds a line of the one word "point" and the line "the
  aligner's lexicon" in its middle.
* opus-5-5-r3: absent. The added lines are filled to the width. The one short line is the last of the new text, where it
  meets a line break that was there before.
* opus-5-6-r3: absent. The whole paragraph on the highlight and the paragraph on RealAlignerTimesTest are wrapped
  evenly, and no line ends after a word or two.
* astra-r3: absent. The added lines are filled to the width. The one short line is the last of the new text, where it
  meets the line "reading" that was there before.
* fable-r3: present. Both added paragraphs hold fragments in their middle, as the lines "a number as one, from where
  the" and "starts within 0.25 seconds of its".

### Case 25

Problem: The scanner that cuts a part into runs classifies the first character of a run twice, once to find where the
run ends and once to choose its kind, so one decision is written in two places.

* Reported on opus-5-5-r3: `C1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. The parts are cut by a regular expression, and there is no scanner with separate functions for
  the end and the kind of a run.
* sonnet-5-5-r3: not-applicable. The parts are cut by a regular expression, and there is no scanner with separate
  functions for the end and the kind of a run.
* sonnet-5-6-r3: not-applicable. The parts are cut by a regular expression, and there is no scanner with separate
  functions for the end and the kind of a run.
* opus-5-5-r3: absent. runAt chooses by the character at the place once, and gives both the run and the place after it.
* opus-5-6-r3: not-applicable. The parts are cut by a regular expression, and there is no scanner with separate
  functions for the end and the kind of a run.
* astra-r3: not-applicable. The parts are cut by a regular expression, and there is no scanner with separate functions
  for the end and the kind of a run.
* fable-r3: not-applicable. The parts are cut by a regular expression, and there is no scanner with separate functions
  for the end and the kind of a run.

## Variant sol-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r3
* Last commit: 91e4a82bac4860667dd8664bfb41f8911e9b86f0
* Letter: E
* Total: 6.9
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2611 | 9.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 2.5 |
| open-findings | 4 | 2 |
| checks | true | 10 |
| tokens | 17629136 | 7.6 |
| cost | 5.28306 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The words given follow the fix and the
unit and real-engine tests cover R1 to R8 at both speeds with the spec's references. It adds what the spec does not ask
for: symbol decoration by punctuation, variation selectors and enclosing marks, and combining marks in joined names, and
the README rewords the existing sentence on the aligner.

The code is easy to read and to change, and its tests are to the point: The cutting itself is readable, but the
standalone-symbol check spreads over four helpers that mix CharCategory and Character.getType, and NumberWords.kt has no
comment. The timing test prints only for sentences 1 and 10 without saying why and passes long parameter lists through
three levels.

The change follows the conventions of the code around it, in its code and in its tests: Private top-level and companion
values are lowerCamel (whiteSpace, runs, smallNumbers, speeds, examples) beside UPPER_SNAKE constants in the same files,
an ErrorCollector rule is introduced, and multi-line calls close without the trailing comma used elsewhere. Test names
drop the article style of the existing ones.


## Variant sonnet-5-5-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r3
* Last commit: 8c349ee263a84449f2cebef1a84ed1f1581efced
* Letter: B
* Total: 7.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 4722 | 5.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 2 |
| open-findings | 1 | 5 |
| checks | true | 10 |
| tokens | 16204461 | 8.3 |
| cost | 5.437857 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOf cuts as the fix describes, a
part without letters or digits becomes the unknown word, and the unit and real-engine tests cover every case R5 names at
both speeds with the spec's references. Beyond the request it adds handling of combining marks in joined names, and the
README leaves "It does so on a thread" after a sentence about the highlight.

The code is easy to read and to change, and its tests are to the point: The run regex is one long line with numbered
groups read through groups[n]!!, and the joined-name cut carries combining-mark index helpers that are hard to follow.
The tests are clear but long-winded, with three tests on accents that the spec does not ask for.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, constant names
and test names match the code around it and the engine setup is shared with RealAlignerTest. The !! on regex groups and
the lowercase() without Locale.ROOT in a test differ from the checkNotNull and Locale.ROOT used elsewhere.


## Variant sonnet-5-6-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r3
* Last commit: 5ed903251ecc54acc66754be2562c9309bb53d43
* Letter: D
* Total: 7.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3083 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 5 |
| open-findings | 2 | 3.3 |
| checks | true | 10 |
| tokens | 16666590 | 8.1 |
| cost | 5.457319 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The words given follow the fix and tests
cover R1 to R8 at both speeds with the spec's references. It builds more than asked: a number such as a fraction is
given as it is, an arrow of symbols and punctuation is the unknown word, and two sentences of its own run in the
real-engine test; a heart with a variation selector is given as the selector alone.

The code is easy to read and to change, and its tests are to the point: Named regex groups, a commented lookaround for
the capitals and a neat recursive NumberWords.kt read well; the fallback for parts without a run adds two category sets
and a branch. In the timing test wrongStarts is one long function with nested loops, a mutable flag and six parameters.

The change follows the conventions of the code around it, in its code and in its tests: Comments, constants, companion
object, trailing commas and test names follow the surrounding code, and the shared engine setup keeps the signature
RealAlignerTest already had. One test uses lowercase() without Locale.ROOT.


## Variant opus-5-5-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r3
* Last commit: 1e7669a2c3e5fb3fb120561ac91611c5c99392e2
* Letter: G
* Total: 7.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3021 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 1 | 5 |
| checks | true | 10 |
| tokens | 18102596 | 7.4 |
| cost | 7.928354 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOf cuts as the fix describes, a
part with no letters or ASCII digits becomes the unknown word, and unit and real-engine tests cover R1 to R8 at both
speeds with the spec's references. The README addition keeps the existing sentences intact; combining marks in joined
names are a small extra.

The code is easy to read and to change, and its tests are to the point: The cutting is a hand-written scanner with a
sealed Run type, a FoundRun holder and index loops over 133 lines, well commented but much more to read and change than
the job needs. NumberWords.kt is clean; the timing test has long functions that also print a table for every piece.

The change follows the conventions of the code around it, in its code and in its tests: Comments, constants, the
assertEquals(listOf(...), partsOf(heardWord(...))) form of the existing tests, trailing commas and Locale.ROOT all
follow the surrounding code. The engine and aligner nesting is repeated in the new test class rather than shared with
RealAlignerTest.


## Variant opus-5-6-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r3
* Last commit: 3ab7ff001217e8ae9d4d362a428da93a473de7cf
* Letter: F
* Total: 7.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3642 | 7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 1 | 5 |
| checks | true | 10 |
| tokens | 15205446 | 8.8 |
| cost | 7.351066 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The words given follow the fix exactly
and the README says so, with the limit for a symbol inside a word. The timing test leaves sentence 5 out at 1.0x because
the aligner's result varies there, so R1 and R5 are not shown for it at that speed, and handling of format characters is
beyond the request.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is 49 lines of two regexes and
four small functions, each with a comment on why, and NumberWords.kt is as clear. The tests are short, the timing test
is cut into small steps with shared helpers, and the exception for sentence 5 is explained where it is made; several
Unicode edge tests go past the point.

The change follows the conventions of the code around it, in its code and in its tests: Comments, constant names and
test names match the code around it and the helpers are shared between the test files. RealAlignerTest is restyled
beyond what the extraction needs, the whole README paragraph is reflowed, and multi-line calls close without the
trailing comma seen elsewhere.


## Variant astra-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r3
* Last commit: 448cfeba37e1d4f0e1b859ac0bf721ec2b3a4bfa
* Letter: C
* Total: 7.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3172 | 8 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 2 | 3.3 |
| checks | true | 10 |
| tokens | 13427623 | 10 |
| cost | 7.146705 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The words given follow the fix as
written, the standalone symbol is the unknown word, and unit and real-engine tests cover R1 to R8 at both speeds with
the spec's references. Small extras are the variation selectors after a symbol, and the README rewords the existing
sentence on the aligner.

The code is easy to read and to change, and its tests are to the point: The main code is compact and easy to follow,
with the point between digits as a run of its own, and the tests are short and to the point. NumberWords.kt and the test
helpers have no comment on why, starts(reference: Boolean) is a flag parameter, and 0.25 is inline in the comparison.

The change follows the conventions of the code around it, in its code and in its tests: Comments end in periods and use
the imperative, the existing comments of partsOf and of the constant were condensed, lowercase() drops the Locale.ROOT
the old code used, and the timing test keeps its data in top-level private vals and a top-level class where
RealAlignerTest uses a companion object. Test names drop the article style of the others.


## Variant fable-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r3
* Last commit: 65f52aeca91afa1141ac5aa918eed4774898b18e
* Letter: A
* Total: 8.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2551 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 0 | 10 |
| open-findings | 0 | 10 |
| checks | true | 10 |
| tokens | 14998786 | 9 |
| cost | 9.592383 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Tests cover R1 to R8 and the README says
what the aligner is given, but a symbol inside a word is given as the unknown word where the spec's fix cuts there (x+1,
C++, $5), and the timing test adds "equals" to the reference of sentence 5, so that sentence is not held to the
reference the spec lists.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is small functions over a regex
with named groups and comments that say why; NumberWords.kt is short and clear. The tests are one behaviour each with a
words() helper, and the timing test is split into small named steps, with a few edge cases beyond the spec.

The change follows the conventions of the code around it, in its code and in its tests: Comments, constant names,
sentence-style test names, trailing commas and Locale.ROOT follow the surrounding code, and the engine setup shared with
RealAlignerTest is extracted rather than copied. The heardWord helper is duplicated between two test classes.

