# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.4 | opus-5-6-r2 |
| 2 | 8 | sonnet-5-6-r2, fable-r2 |
| 4 | 7.3 | astra-r2 |
| 5 | 7.2 | opus-5-5-r2 |
| 6 | 6.9 | sol-r2, sonnet-5-5-r2 |

## Without each criterion

* Without `time`: opus-5-6-r2
* Without `review-rounds`: opus-5-6-r2
* Without `open-findings`: opus-5-6-r2
* Without `checks`: opus-5-6-r2
* Without `tokens`: opus-5-6-r2
* Without `cost`: opus-5-6-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r2
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r2
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r2

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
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
| 1 | yes | sonnet-5-6-r2, opus-5-5-r2, sonnet-5-5-r2, fable-r2, sol-r2 | astra-r2 |
| 2 | yes | astra-r2, sonnet-5-5-r2, sol-r2 | - |
| 3 | yes | opus-5-6-r2, sonnet-5-5-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, astra-r2 |
| 4 | yes | sonnet-5-6-r2 | opus-5-6-r2, fable-r2 |
| 5 | yes | astra-r2 | astra-r2 |
| 6 | yes | sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, sonnet-5-5-r2, fable-r2, sol-r2 | - |
| 7 | no | opus-5-5-r2 | - |
| 8 | no | sonnet-5-6-r2 | sonnet-5-6-r2, opus-5-6-r2, fable-r2 |
| 9 | yes | sonnet-5-6-r2, opus-5-5-r2, sonnet-5-5-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 10 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 11 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 12 | yes | opus-5-5-r2, sonnet-5-5-r2, fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 13 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 14 | no | astra-r2, sol-r2 | - |
| 15 | no | fable-r2 | sol-r2 |
| 16 | no | sol-r2 | astra-r2 |
| 17 | yes | opus-5-5-r2 | sol-r2, astra-r2 |
| 18 | no | astra-r2 | sol-r2, opus-5-6-r2 |
| 19 | no | opus-5-5-r2, opus-5-6-r2, sonnet-5-5-r2, fable-r2 | - |
| 20 | no | opus-5-5-r2 | - |
| 21 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, astra-r2 |
| 22 | no | opus-5-6-r2 | - |
| 23 | no | sonnet-5-5-r2 | - |
| 24 | no | sonnet-5-5-r2 | - |
| 25 | no | sonnet-5-5-r2 | - |
| 26 | no | sonnet-5-5-r2 | - |
| 27 | no | sonnet-5-5-r2 | sonnet-5-5-r2 |
| 28 | no | fable-r2 | - |
| 29 | no | sol-r2 | - |

### Case 1

Problem: A plain word that holds an invisible format character between its letters, such as a soft hyphen (U+00AD), a
zero width space (U+200B) or a word joiner (U+2060), is cut at that character, so the aligner is given two words where
it was given one before. The character is neither punctuation, nor a symbol, nor a digit, so requirement 4 is false for
such a sentence.

* Reported on sonnet-5-6-r2: `S1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S3` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* Reported on fable-r2: `S1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S2` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* sol-r2: absent. LETTER_RUN takes format characters after its first letter, and tests pin words with a soft hyphen, a
  zero width space and a word joiner inside as one part each.
* sonnet-5-5-r2: absent. LETTERS keeps the format characters after a letter, and
  anInvisibleFormatCharacterInsideAPlainWordDoesNotCutIt pins a soft hyphen and a zero width space inside a word.
* sonnet-5-6-r2: absent. A run of letters takes the marks and format characters after each letter, and
  aFormatCharacterDoesNotCutItsWord pins a word with a soft hyphen inside as one part.
* opus-5-5-r2: absent. lettersAt keeps formatting characters that stand between two letters, and a test pins a word with
  a word joiner inside as one part.
* opus-5-6-r2: absent. LETTER takes the marks and format characters written after a letter, so the run goes on through
  them and the word stays one part.
* astra-r2: present. LETTER_RUN takes only letters and marks, so a format character ends the run and is dropped: a word
  with a soft hyphen inside is given as two parts. No test covers such a word.
* fable-r2: absent. OF_A_WORD takes every character that is neither punctuation, nor a symbol, nor an ASCII digit, and a
  test pins a word with a soft hyphen inside as one part.

### Case 2

Problem: A plain word written with a combining mark, such as a decomposed accent, is cut at the mark or loses it, so the
aligner is given other words than before: decomposed "naïve" becomes two parts, and decomposed "café" loses its accent.
A mark is neither punctuation nor a symbol, so requirement 4 is false for such a sentence.

* Reported on astra-r2: `S2` in review-2026-12-24T162832Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `C1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. LETTER_RUN takes marks after its first letter, and combiningMarksInPlainWordsArePreserved pins
  decomposed "Café" and "Naïve".
* sonnet-5-5-r2: absent. LETTERS keeps the combining marks of a letter, and
  aLetterKeepsItsCombiningMarksSoThatAPlainWordIsGivenWhole pins decomposed "Naïve".
* sonnet-5-6-r2: absent. A letter keeps the marks after it in the run, and aCombiningMarkStaysWithTheLetterBeforeIt pins
  a decomposed word as one part.
* opus-5-5-r2: absent. isOfALetter counts a mark as part of a run of letters, and a test pins decomposed "Café" as one
  part with its accent.
* opus-5-6-r2: absent. LETTER takes the marks written after a letter, and a test pins a decomposed accent inside a word
  as no cut.
* astra-r2: absent. LETTER_RUN takes marks after its first letter, and combiningAccentsStayWithTheirLettersInProse pins
  decomposed "naïve" and "café" as given whole.
* fable-r2: absent. OF_A_WORD takes marks as characters of a word, and a test pins decomposed "Café" as one part with
  its accent.

### Case 3

Problem: A format character that stands before the first letter of a plain word, such as a zero width space or a soft
hyphen, is dropped from what the aligner is given, where the word was given with it before. It is neither punctuation,
nor a symbol, nor a digit, so requirement 4 is false for such a sentence.

* Reported on opus-5-6-r2: `S1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S3` in review-2026-12-24T154810Z-anthropic-claude-opus-5-5.md
* sol-r2: present. LETTER_RUN starts with a letter and takes format characters only after it, so one before the first
  letter is dropped.
* sonnet-5-5-r2: present. LETTERS must start with a letter, so a format character before it falls outside the run and is
  dropped. No test covers a word that starts with one.
* sonnet-5-6-r2: absent. RUN lets format characters stand before a run of letters as part of it, and
  aFormatCharacterDoesNotCutItsWord pins a word that starts with a zero width space.
* opus-5-5-r2: present. runsOf starts a run only at a letter, a mark or a digit and skips every other character, so a
  formatting character before the first letter is dropped.
* opus-5-6-r2: present. LETTER starts with a letter and takes format characters only after it, so one before the first
  letter falls outside every run and is dropped.
* astra-r2: present. A run must start with a letter and never holds a format character, so one before the first letter
  is dropped from the part.
* fable-r2: absent. OF_A_WORD takes a format character at any place of a run, also the first, so the word is given with
  it as before.

### Case 4

Problem: The plural of an initialism that is followed by a format character, such as "URLs" with a zero width space
after the "s", is cut before its last capital, because the exception for the plural holds only where the "s" is the very
last character of the run. Plain "URLs" stays one part, so the cut comes from a character that is neither punctuation
nor a symbol, and requirement 4 is false.

* Reported on sonnet-5-6-r2: `S2` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf decides the boundaries on the letters alone, so the plural "s" is still the last of them and
  the word stays whole.
* sonnet-5-5-r2: absent. The cut at capitals is decided on the base letters, without marks and format characters, so the
  "s" is still the last of them and the word stays whole.
* sonnet-5-6-r2: absent. The exception for the plural allows marks and format characters on both sides of the "s", and
  thePluralOfAnInitialismStaysOneAlsoWithFormatCharacters pins both forms.
* opus-5-5-r2: absent. A formatting character with no letter after it stays outside the run, and the check of the plural
  looks past marks and formatting characters, so the word is not cut.
* opus-5-6-r2: present. The run keeps the format character after the "s", and the exception is a look ahead for an "s"
  at the very end, which fails when anything follows it, so the word is cut before its last capital.
* astra-r2: absent. A format character is never part of a run, so the run ends at the "s", the exception holds and no
  cut is made before the last capital.
* fable-r2: present. A run keeps a trailing format character, and the exception for the plural wants the end of the run
  directly after the "s", so the word is cut before its last capital.

### Case 5

Problem: The plural of a word in capitals whose last capital is written with a combining mark, such as decomposed
"RÉSUMÉs", is cut before that capital, because the exception for the plural expects the "s" directly after the capital.
The precomposed spelling stays one part and the word was given whole before, so requirement 4 is false.

* Reported on astra-r2: `S2` in review-2026-12-24T163420Z-openai-gpt-6.2-sol.md
* sol-r2: absent. isNameBoundary works on the base letters alone, where the plural "s" follows the last capital
  directly.
* sonnet-5-5-r2: absent. The cut is decided on the base letters without their marks, where the "s" follows the last
  capital directly and ends the name.
* sonnet-5-6-r2: absent. The exception for the plural lets marks and format characters stand between the last capital
  and the "s", so the word is not cut.
* opus-5-5-r2: absent. isCutBeforeACapital finds the letter after the capital past its marks, and holds the plural where
  that letter is an "s" that ends the run.
* opus-5-6-r2: absent. The look ahead takes the marks after the last capital before it tests for the plural "s" at the
  end, so no cut is made there.
* astra-r2: present. BEFORE_CAPITAL lets marks follow the next capital when it looks for a lowercase letter, but its
  exception for the plural wants the "s" directly after the capital, so the word is cut before the accented capital.
* fable-r2: absent. The exception for the plural allows marks between the last capital and the "s" that ends the run.

### Case 6

Problem: A joined name is not cut at a capital when the lowercase letter before it is written with a combining mark,
because the check for the capital looks only at the character directly before it: "caféConfig" is cut in its precomposed
spelling and stays one unknown word in its decomposed one. Where the run of letters takes marks, no test covers a mark
at such a boundary.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C3` in review-2026-12-24T153717Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `C1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `C2` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf decides on the base letters, and nameBoundariesUseTheCaseOfTheBaseLetters pins both spellings
  of "caféParser".
* sonnet-5-5-r2: absent. textsCutAtCapitals decides on the base letters, and
  aCombiningMarkDoesNotHideTheCapitalOfAJoinedName pins both spellings.
* sonnet-5-6-r2: absent. The look behind skips the marks of the lowercase letter, and
  aJoinedNameIsCutAtACapitalAlsoAfterACombiningMark pins the decomposed spelling.
* opus-5-5-r2: absent. letterBefore looks past marks and formatting characters, and a test pins "caféConfig" as cut
  alike in both spellings.
* opus-5-6-r2: absent. The look behind skips what is written after the letter, and a test pins "caféClient" as cut in
  both spellings.
* astra-r2: absent. BEFORE_CAPITAL takes the marks of the lowercase letter before the capital, and
  anAccentDoesNotHideTheCapitalOfTheNextWord pins it.
* fable-r2: absent. The look behind skips the marks of the letter before the capital, and a test pins "caféConfig" as
  cut in both spellings.

### Case 7

Problem: The cut between a run of capitals and the word after it is missed when the capital that starts that word is
written with a combining mark, because the check looks at the character directly after the capital and finds the mark,
not the lowercase letter: "APIÉtat" is cut in its precomposed spelling and is one part in its decomposed one.

* Reported on opus-5-5-r2: `C2` in review-2026-12-24T160204Z-openai-gpt-6.2-sol.md
* sol-r2: absent. isNameBoundary works on the base letters, and a test pins a capital with a combining mark after "XML"
  as a cut.
* sonnet-5-5-r2: absent. The cut is decided on the base letters without their marks, so a mark on the capital hides
  nothing.
* sonnet-5-6-r2: absent. The look ahead lets marks stand between the capital and the lowercase letter, and a test pins a
  decomposed accented capital after "XML" as a cut.
* opus-5-5-r2: absent. letterAfter looks past the marks on the capital, and
  aRunOfCapitalsBeforeAnAccentedCapitalIsCutAlikeInBothUnicodeForms pins both spellings.
* opus-5-6-r2: absent. The look ahead skips what is written after the capital, and a test pins a decomposed accented
  capital after a run of capitals as a cut.
* astra-r2: absent. BEFORE_CAPITAL lets marks follow the next capital before the lowercase letter it looks for, so the
  cut is made in both spellings.
* fable-r2: absent. The look ahead allows marks between the capital and the lowercase letter after it, so the cut is
  made in both spellings.

### Case 8

Problem: The look behind that finds the letter before a capital skips at most a fixed number of combining marks or
format characters, so a letter that carries more of them than the limit still hides the capital, and the joined name is
given as one part.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf decides on the base letters alone, so the number of marks on a letter does not matter.
* sonnet-5-5-r2: absent. The cut is decided on the base letters, with every mark and format character left out, so no
  limit applies.
* sonnet-5-6-r2: present. CAPITAL_OF_A_JOINED_NAME skips at most eight marks or format characters in each look behind,
  so a letter with nine still hides the capital.
* opus-5-5-r2: absent. letterBefore and letterAfter loop over marks and formatting characters without a limit.
* opus-5-6-r2: present. BETWEEN_LETTERS bounds what stands between two letters at nine characters for the look behind,
  so a letter with ten still hides the capital.
* astra-r2: absent. BEFORE_CAPITAL matches the letter and any number of its marks forward, with no look behind and no
  limit.
* fable-r2: present. MARKS_OF_THE_LETTER_BEFORE bounds the look behind at four marks, so a letter with five still hides
  the capital.

### Case 9

Problem: Functions of the new test of the times with the real engine and aligner nest deeper than two levels, which the
standards rule on nesting forbids: loops, callbacks and conditions are stacked inside the callback that holds the engine
and the aligner, or inside the checks of a piece.

* Reported on sonnet-5-6-r2: `C1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T160204Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: present. assertReferenceTimes holds takeUnless inside mapNotNull inside flatMapIndexed inside the callback,
  four levels, and assertSymbolStarts is as deep.
* sonnet-5-5-r2: present. Both tests put a flatMap over the sentences inside a flatMap over the speeds inside the
  callback of withRealEngineAndAligner, three nested lambdas.
* sonnet-5-6-r2: absent. No function of RealAlignerTimesTest goes past two levels: each test holds one callback with one
  loop, and the check of a piece uses the named predicate hasAStartForEveryWord.
* opus-5-5-r2: present. The two test functions are flat, but symbolFailuresOf holds a lambda in a branch of a when
  inside the lambda of mapNotNull, three levels, the form of nesting that was reported on another variant's helper.
* opus-5-6-r2: present. Both tests hold two or three for loops inside the callback of withRealEngineAndAligner, with
  further lambdas inside the loops, four levels and more.
* astra-r2: present. everyWordIncludingTheSymbolHasAStart holds lambdas inside a for loop inside the callback of
  withRealEngineAndAligner, three levels, and that helper holds a for loop inside two nested use blocks.
* fable-r2: present. Both tests put a flatMap over the sentences inside a flatMap over the speeds inside the callback of
  withTheRealEngineAndAligner, and startsOf holds a let inside a map inside a flatMap, three levels each.

### Case 10

Problem: The description of the test of the times, in the README or in the comment of the test, presents the reference
as the words the voice says. The reference is the list of words of the spec and leaves out symbols that the voice reads,
such as the "=" of a setting, so a pass can be mistaken for a check against where the words are heard. The description
also has to keep the sentences with a symbol that stands alone apart, since they are aligned once and have no reference.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The README says the starts are compared with a reference alignment of the same audio using explicitly
  expanded words, and names the check of the symbol sentences apart. Nothing presents the reference as what the voice
  says.
* sonnet-5-5-r2: present. The README says each sentence is aligned with the words the voice says for the code, the path
  and the numbers, and the comment of the test says the same.
* sonnet-5-6-r2: absent. The README and the comment of the test both say that the reference is that of the spec and no
  transcription of the voice, that a pass does not show where a word is heard, and that the symbol sentences are aligned
  once.
* opus-5-5-r2: present. The README is neutral, but the comment of RealAlignerTimesTest says the reference has the code,
  the path and each number written in the words the voice says, with no word of the symbols it leaves out.
* opus-5-6-r2: present. The comment of the test says the reference is the same audio aligned with the words that the
  voice says, and the test is named for words that start where the voice says them. The README says the test checks the
  times themselves.
* astra-r2: absent. The README says only that the starts are compared with those of an alignment of the same audio with
  a reference transcript, and names the check of the symbol sentences apart. It does not present the reference as what
  the voice says, though it does not say what the reference leaves out either.
* fable-r2: present. The README says the reference has the code, path or number written out as the words the voice says,
  and the comment of the test concludes that the reference is where the voice says the word.

### Case 11

Problem: The cut at capitals is made in every run of letters, also in a name that the lexicon of the aligner holds
whole: "McDonald" is given as "mc", which the lexicon lacks, and "donald", and "LaTeX" as "la", "te" and "x", which the
lexicon spells as letters. Such a word was one known word before and now gets the treatment of an unknown or spelled
word.

* Reported on sonnet-5-6-r2: `C3` in review-2026-12-24T155427Z-claude-opus-5-5.md
* sol-r2: present. namesOf cuts every run of letters at an inner capital by its characters alone, and nothing consults
  the lexicon.
* sonnet-5-5-r2: present. textsCutAtCapitals cuts every run of letters at an inner capital by its characters alone, and
  nothing consults the lexicon.
* sonnet-5-6-r2: present. CAPITAL_OF_A_JOINED_NAME cuts every run of letters at an inner capital by its characters
  alone, and nothing consults the lexicon.
* opus-5-5-r2: present. namesOf cuts every run of letters at an inner capital by its characters alone, and nothing
  consults the lexicon.
* opus-5-6-r2: present. wordsOfJoinedName cuts every run of letters at an inner capital by its characters alone, and
  nothing consults the lexicon.
* astra-r2: present. wordsOfName cuts every run of letters at an inner capital by its characters alone, and nothing
  consults the lexicon.
* fable-r2: present. wordsOfARun cuts every run of the characters of a word at an inner capital by its characters alone,
  and nothing consults the lexicon.

### Case 12

Problem: The test of the times does not reliably fail before the fix for sentence 5, the one with
`ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1`, though requirement 5 asks that at 1.0× it fails for every sentence shown to
be wrong. The voice says "equals" and the reference has no word for it, so in some makings of the audio "before" lies
within 0.25 seconds of the reference without the fix, and the test passes for that sentence on the broken tree.

* Reported on opus-5-5-r2: `S1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S2` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S2` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* sol-r2: present. The test makes sentence 5 once at each speed and compares it at 0.25 seconds with the reference that
  has no word for the "=". Nothing in it makes the failure before the fix reliable.
* sonnet-5-5-r2: present. Sentence 5 is left out of the test of the times, with a comment that it cannot be compared
  with a reference, so no test fails for it before the fix.
* sonnet-5-6-r2: present. The test makes sentence 5 once at each speed and compares it at 0.25 seconds with the
  reference that has no word for the "=". Nothing in it makes the failure before the fix reliable.
* opus-5-5-r2: present. The test makes sentence 5 once at each speed and compares it at 0.25 seconds with the reference
  that has no word for the "=". Nothing in it makes the failure before the fix reliable.
* opus-5-6-r2: absent. Sentence 5 is made ten times at each speed, with a comment that its fault shows in only some
  makings, so that the fault shows before the fix.
* astra-r2: present. The test makes sentence 5 once at each speed and compares it at 0.25 seconds with the reference
  that has no word for the "=". Nothing in it makes the failure before the fix reliable.
* fable-r2: present. The test makes sentence 5 once at each speed and compares it at 0.25 seconds with the reference
  that has no word for the "=". Nothing in it makes the failure before the fix reliable.

### Case 13

Problem: The assertion on sentence 5 in the test of the times is not settled by its input: two alignments of the same
audio with the same words can put "before" about 0.6 seconds apart, as a trial showed in 2 of 300 makings, so the test
can fail in a run of the suite without any change of code.

* Reported on sonnet-5-6-r2: `C4` in review-2026-12-24T155427Z-claude-opus-5-5.md
* sol-r2: present. Sentence 5 is asserted at 0.25 seconds between two alignments of the same audio, both given the same
  words for its code, as in the test the finding was reported on.
* sonnet-5-5-r2: absent. Sentence 5 is left out of the test of the times, so no assertion on it can fail.
* sonnet-5-6-r2: present. Sentence 5 is asserted at 0.25 seconds between two alignments of the same audio, both given
  the same words for its code. The failure itself shows only in runs; the diff holds the assertion it was reported on.
* opus-5-5-r2: present. Sentence 5 is asserted at 0.25 seconds between two alignments of the same audio, both given the
  same words for its code, as in the test the finding was reported on.
* opus-5-6-r2: present. Sentence 5 is asserted at 0.25 seconds in each of its ten makings at each speed, between two
  alignments of the same audio with the same words, so every making can show the difference.
* astra-r2: present. Sentence 5 is asserted at 0.25 seconds between two alignments of the same audio, both given the
  same words for its code, as in the test the finding was reported on.
* fable-r2: present. Sentence 5 is asserted at 0.25 seconds between two alignments of the same audio, both given the
  same words for its code, as in the test the finding was reported on.

### Case 14

Problem: An emoji written as a symbol of the basic plane with a variation selector, such as "⚠️" or "❤️", is left out of
what the aligner is given. The selector is a mark and not a symbol, so the part fails the test for a symbol and gives no
word: the emoji has no start and is never highlighted, and the word after it can come early, which the spec's decision
on a symbol that stands alone rejects.

* Reported on astra-r2: `S1` in review-2026-12-24T161756Z-claude-opus-5-5.md
* Reported on sol-r2: `S1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. STANDALONE_SYMBOL takes the variation selectors with the symbol, and
  presentationControlsDoNotHideAStandaloneSymbol covers "⚠️", "❤️" and "✔️".
* sonnet-5-5-r2: absent. A part in which RUNS finds nothing is given as the unknown word, which covers a symbol with its
  selector.
* sonnet-5-6-r2: absent. A part with no run of letters or digits is given as the unknown word, and a test covers a heart
  with its variation selector.
* opus-5-5-r2: absent. The selector is a mark and forms a run of its own, so the emoji is given as a part that holds
  only the selector, which the lexicon lacks. The word is not left out and has a start.
* opus-5-6-r2: absent. A part in which no run is found is given as the unknown word, and a test covers a heart with its
  variation selector.
* astra-r2: absent. wordsOfPart gives the unknown word where no run is found and the part holds a symbol, and a test
  covers "❤️" and "⚠️".
* fable-r2: absent. The selector is a character of a word and forms a run, so the emoji is given as a part of the
  selector alone, which the lexicon lacks. The word is not left out and has a start.

### Case 15

Problem: An operator that stands alone and holds punctuation between its symbols, such as "=/=", is left out of what the
aligner is given, because it is not made of symbols only and holds no letter or digit. It has no start, and the word
after it can come about a second early.

* Reported on fable-r2: `S3` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* sol-r2: present. STANDALONE_SYMBOL matches only symbols and presentation marks, so "=/=" fails it, WORD_RUN finds
  nothing in it, and wordsOfPart returns no parts. No test covers such an operator.
* sonnet-5-5-r2: absent. A part in which RUNS finds nothing is given as the unknown word, and a test covers "=-=".
* sonnet-5-6-r2: absent. A part with no run of letters or digits is given as the unknown word, whatever punctuation it
  holds between its symbols.
* opus-5-5-r2: absent. A part that gives no run is given as the unknown word by the ifEmpty of wordsOfAPart.
* opus-5-6-r2: absent. A part in which no run is found is given as the unknown word, and a test covers "</>".
* astra-r2: absent. A part with no run that holds a symbol is given as the unknown word, and the test of symbols covers
  "=/=".
* fable-r2: absent. A part in which RUN finds nothing is given as the unknown word, a test covers "=/=", and the README
  names such an operator.

### Case 16

Problem: A keycap emoji that stands alone, such as "#" followed by U+FE0F and U+20E3, is left with no part: its base is
trimmed as punctuation and the marks that remain give no word, so it has no start and is never highlighted, against the
decision that a symbol that stands alone is given as the unknown word.

* Reported on sol-r2: `S3` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* sol-r2: absent. isStandaloneKeycap is checked before the trim, and standaloneKeycapsKeepTheirPlaceInTheAlignment
  covers the keycaps of "#", of a digit and of "*".
* sonnet-5-5-r2: absent. After the "#" is trimmed the marks give no run, and a part with no run is given as the unknown
  word. The keycap of a digit is still given as the number.
* sonnet-5-6-r2: absent. After the "#" is trimmed the marks give no run, and a part with no run is given as the unknown
  word. The keycap of a digit is still given as the number.
* opus-5-5-r2: absent. The marks left after the trim count as characters of a letter and form a run, so the keycap is
  given as a part that the lexicon lacks and has a start.
* opus-5-6-r2: absent. After the "#" is trimmed the marks give no run, and a part with no run is given as the unknown
  word. The keycap of a digit is still given as the number.
* astra-r2: present. After the "#" is trimmed the marks give no run and hold no symbol, so wordsOfPart returns no words
  and the keycap has no start.
* fable-r2: absent. The marks left after the trim are characters of a word and form a run, so the keycap is given as a
  part that the lexicon lacks and has a start.

### Case 17

Problem: A word made only of number characters that are not ASCII digits, such as "½" or "Ⅻ", is left out of what the
aligner is given: it gives no run and is no symbol, so it has no start and the words after it move, where it was given
whole as a word the lexicon lacks before. It holds neither a digit nor a symbol, so requirement 4 is false for such a
sentence.

* Reported on opus-5-5-r2: `S3` in review-2026-12-24T160937Z-claude-opus-5-5.md
* sol-r2: present. "½" and "Ⅻ" are no symbols for STANDALONE_SYMBOL and give no match of WORD_RUN, so wordsOfPart
  returns no parts and the word has no start.
* sonnet-5-5-r2: absent. A part in which RUNS finds nothing is given as the unknown word, so the word keeps a start.
* sonnet-5-6-r2: absent. A part with no run is given as the unknown word, and the test of such parts covers "½".
* opus-5-5-r2: absent. wordsOfAPart gives the unknown word for a part that gives no run, and a test covers "½" and "Ⅻ".
* opus-5-6-r2: absent. A part in which no run is found is given as the unknown word, so the word keeps a start.
* astra-r2: present. "½" and "Ⅻ" give no run and are no symbols, so wordsOfPart returns no words and the word has no
  start.
* fable-r2: absent. OF_A_WORD takes every character that is neither punctuation, nor a symbol, nor an ASCII digit, so
  "½" and "Ⅻ" form a run and are given as before.

### Case 18

Problem: The README says that the cut inside a word applies to code and paths, while it applies to every word: a
hyphenated word or an abbreviation in prose is cut as well, and a reader takes prose words to be given whole as before.

* Reported on astra-r2: `C1` in review-2026-12-24T161756Z-claude-opus-5-5.md
* sol-r2: present. The README opens the rule with "For code, paths and other technical text", while partsOf cuts every
  word, as the test with "(Well-Known)!" shows.
* sonnet-5-5-r2: absent. The README states the cut for a word in general, with a path, a version and a name as examples.
* sonnet-5-6-r2: absent. The README says that a word of the piece is cut at the punctuation and symbols inside it,
  without limiting it to code or paths.
* opus-5-5-r2: absent. The README states the cut for a word in general, and names a path or a name in code only as what
  is so given as several words.
* opus-5-6-r2: present. The README says that code, a path or a joined name is cut at the punctuation and symbols inside
  it, while partsOf cuts every word, as the test with "(Well-Known)!" shows.
* astra-r2: absent. The README says that words are split in prose, code and paths alike.
* fable-r2: absent. The README states the cut for a word in general, and then names what is given so.

### Case 19

Problem: The check in the plan that the shares of the highlight-following measurement on the trial sentences are the
same before and after the fix does not hold as written: the shares come from separate makings of the audio and differ
between runs of one tree, so the box does not say what was verified.

* Reported on opus-5-5-r2: `P1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `P1` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.
* opus-5-5-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.
* opus-5-6-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.
* astra-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.
* fable-r2: not-judged. The finding is on plan.md and record.md of the unit, which the diffs leave out.

### Case 20

Problem: The rule that the plan states for cutting a part no longer describes the work: it says that every character
other than a letter, a mark or an ASCII digit is a cut, and leaves out the formatting characters kept between letters
and the look past marks on both sides of a capital, which were added during the work.

* Reported on opus-5-5-r2: `P2` in review-2026-12-24T160937Z-claude-opus-5-5.md
* sol-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* opus-5-5-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* opus-5-6-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* astra-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* fable-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.

### Case 21

Problem: The set of characters that stay with a letter, such as combining marks and format characters, is written out in
more than one place: in the pattern of a run of letters, and again in the pattern or set that finds the capital of a
joined name. Both encode one decision, and a change to one alone makes the two disagree, against the standards rule to
extract knowledge the second time it appears.

* Reported on opus-5-6-r2: `C2` in review-2026-12-24T161638Z-openai-gpt-6.2-sol.md
* sol-r2: absent. LETTER_RUN alone lists marks and format characters, and namesOf finds the boundaries on the letters,
  sharing only the constant APOSTROPHES.
* sonnet-5-5-r2: present. Marks and format characters are written as a class in LETTERS and again as the set of
  character types COMBINING_MARKS that the cut at capitals skips.
* sonnet-5-6-r2: present. The class of marks and format characters is written in WITH_A_LETTER and again, with a bound,
  in both look behinds of CAPITAL_OF_A_JOINED_NAME.
* opus-5-5-r2: absent. MARK_TYPES and isFormatting each state their set once, and the run and the cut at capitals both
  go through isOfALetter and isMarkOrFormatting.
* opus-5-6-r2: absent. WRITTEN_AFTER_A_LETTER names the class once, and LETTER and BETWEEN_LETTERS each add their own
  quantifier to it.
* astra-r2: present. The category of marks is written in LETTER_RUN and again, three times, in BEFORE_CAPITAL, with no
  shared name, so the run and the cut at capitals can come to disagree. It is one category here, not a class of two.
* fable-r2: absent. A run is defined by what it leaves out and lists no such set, and the marks skipped at a capital
  appear only in the one pattern that cuts joined names.

### Case 22

Problem: Three items of the plan's tasks hold a line broken in the middle, with one or two words on a line of their own,
where text was added into lines already wrapped.

* Reported on opus-5-6-r2: `P2` in review-2026-12-24T162850Z-claude-opus-5-5.md
* sol-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* opus-5-5-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* opus-5-6-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* astra-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* fable-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.

### Case 23

Problem: A grouped number with a decimal part, such as "1,234.56", loses the "point" that the voice says: the grouped
digits are matched before the decimal rule can act, so the aligner is given the two numbers with nothing between them.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: absent. WORD_RUN joins number groups by points, each of which may be grouped, so the decimal part keeps its
  "point".
* sonnet-5-5-r2: absent. The pattern of a grouped number takes the points and digits after it, and a test pins
  "1,234.56" with "point".
* sonnet-5-6-r2: absent. The pattern of a grouped number takes the points and digits after it, and a test pins "1,234.5"
  with "point".
* opus-5-5-r2: absent. numberAt joins the runs of digits after a point to the number, also where its first run is
  grouped.
* opus-5-6-r2: absent. A number is whole numbers joined by points, each of which may be grouped, and a test pins
  "1,234.5" with "point".
* astra-r2: absent. A point between two digits is a run of its own that gives "point", also after a grouped number.
* fable-r2: absent. A number is groups of digits joined by points, each of which may be grouped, so the decimal part
  keeps its "point".

### Case 24

Problem: The plan still marks the timing suite of ten sentences and the check before the fix for sentence 5 as done,
though sentence 5 was taken out of the test of the times by a recorded decision.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-24T153717Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* opus-5-5-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* opus-5-6-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* astra-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.
* fable-r2: not-judged. The finding is on plan.md of the unit, which the diffs leave out.

### Case 25

Problem: The unknown word is given to every part in which no letter or digit is found, which is more than the step of
the plan that gives it to a part made only of symbols: a part such as "½" or one of format characters gets it too, and
the plan and the comment on the constant describe less than the code does.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.
* sonnet-5-5-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.
* sonnet-5-6-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.
* opus-5-5-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.
* opus-5-6-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.
* astra-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.
* fable-r2: not-judged. The finding measures the code against a step of plan.md, which the diffs leave out.

### Case 26

Problem: In the README, the sentence that says the aligning is done on a thread of its own no longer follows the
sentence about aligning: the new text on what the aligner is given stands between them and ends with the highlight and
the voice, so "It does so" reads as the highlight or the voice.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The sentence now reads that alignment runs on its own thread.
* sonnet-5-5-r2: absent. The sentence now reads that the aligning runs on a thread of its own.
* sonnet-5-6-r2: absent. The new text comes after the sentence on the thread, which still follows the sentence about
  aligning directly.
* opus-5-5-r2: absent. The new text comes after the sentence on the thread, which still follows the sentence about
  aligning directly.
* opus-5-6-r2: absent. The sentence now reads that the aligning runs on a thread of its own.
* astra-r2: absent. The sentence now reads that the plugin aligns the audio on a thread of its own.
* fable-r2: absent. The sentence now names the aligner as its subject, so it no longer reads as the highlight or the
  voice, though its "does so" still follows the sentence on the highlight.

### Case 27

Problem: The set named COMBINING_MARKS, which the cut at capitals skips, also holds format characters, which are no
combining marks, so its name says less than it holds.

* Reported on sonnet-5-5-r2: `C5` in review-2026-12-24T154810Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. The change names no set of marks; namesOf picks the letters and apostrophes and leaves every
  other character out.
* sonnet-5-5-r2: present. COMBINING_MARKS holds Character.FORMAT beside the three types of marks.
* sonnet-5-6-r2: absent. The constant that holds marks and format characters is named WITH_A_LETTER, which fits both.
* opus-5-5-r2: absent. MARK_TYPES holds only the three types of marks, and the check that adds formatting characters is
  named isMarkOrFormatting.
* opus-5-6-r2: absent. The class of marks and format characters is named WRITTEN_AFTER_A_LETTER, which fits both.
* astra-r2: not-applicable. The change names no set of marks; the category is written in the patterns directly.
* fable-r2: absent. MARKS_OF_THE_LETTER_BEFORE holds marks only, as its name says.

### Case 28

Problem: The exception of the plan that keeps an apostrophe between two letters is narrower than the matcher, which
keeps an apostrophe between any two characters of a word, so that "x²'s" is given as one part where the plan implies
two.

* Reported on fable-r2: `P2` in review-2026-12-24T162720Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.
* sonnet-5-5-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.
* sonnet-5-6-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.
* opus-5-5-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.
* opus-5-6-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.
* astra-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.
* fable-r2: not-judged. The finding measures the matcher against the wording of plan.md, which the diffs leave out.

### Case 29

Problem: The comment of partsOf does not say what the aligner is given: it says only that the highlight stays one word
and that a word of punctuation has no parts, while the rule sits in patterns without comments, so a reader has to work
the rule out from them.

* Reported on sol-r2: `P1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The comment of partsOf now states the cuts, the spelled numbers with "point", the grouped numbers, the
  unknown word for a symbol that stands alone and no parts for punctuation alone.
* sonnet-5-5-r2: absent. The comment of partsOf states the cuts, the lowercasing, the numbers in words with "point" and
  the grouped number.
* sonnet-5-6-r2: absent. The comment of partsOf states the cuts, the numbers in words and the lowercasing, and each
  pattern has a comment of its own.
* opus-5-5-r2: absent. The comment of partsOf states the whole rule: the split, the unknown word, the cuts and the
  numbers in words.
* opus-5-6-r2: absent. The comment of partsOf says the aligner is given the words the voice says, and the patterns above
  it each carry a comment on what they cut.
* astra-r2: absent. The comment of partsOf says, briefly, that the aligner is given the words of a path or joined name
  and numbers spelled out, and why. It does not list each cut.
* fable-r2: absent. The comment of partsOf states the split, the cuts, the lower case and the numbers in words, and each
  pattern has a comment of its own.

## Variant sol-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r2
* Last commit: 4d2dbcb2986a7c65c7ed1d404d78aa59d4eba1b6
* Letter: G
* Total: 6.9
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2261 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 15824348 | 8 |
| cost | 4.929184 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The required kinds of word, the ten
sentences, the symbol sentences with a check that the symbol is a word, and the README are all there. It also builds
handling of keycaps, zero width joiners and variation selectors with tests of their own, which the spec does not ask
for, and rewords existing README sentences.

The code is easy to read and to change, and its tests are to the point: The keycap and standalone-symbol special cases
add a second path through wordsOfPart that the reader must hold, with terse comments. The times test has no description,
an inline 0.25, a println only for sentences 1 and 10, and loads the engine four times by splitting each check by speed.

The change follows the conventions of the code around it, in its code and in its tests: The comments are short and in
another voice than the surrounding ones, the tests hold literal symbols and accented letters where the file used
escapes, and names such as presentationControlsDoNotHideAStandaloneSymbol differ from the sentence form around them.
Data classes and instance properties replace the companion object, the helper file has no comments, and the README
sentences around the addition were rewritten in a different style.


## Variant sonnet-5-5-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r2
* Last commit: 7bf407901bbbee5750de7296ab8c63f827c85658
* Letter: E
* Total: 6.9
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3011 | 7.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 17682932 | 7.2 |
| cost | 5.543875 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cutting, the model-free tests, the
symbol sentences and the README are there, but sentence 5 is left out of the times test, with a comment that its times
vary, and the README says nine sentences. Requirement 5 asks for the times of requirement 1, which names sentences 1 to
8, so the test falls short and sentence 5 is not shown to meet requirement 1.

The code is easy to read and to change, and its tests are to the point: The run regex and the number routine are
compact, but wordsOfRun holds a very long flatMapIndexed line, the capitals are cut by index arithmetic over a filtered
copy of the letters, and COMBINING_MARKS also holds format characters. The tests are clear though wordy with literal
word lists, and the path test computes part of its expectation.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, escapes,
Locale.ROOT and the companion object match the surrounding code, and the README text is in the paragraph's voice. Small
departures are Math.abs, non-null assertions, a type parameter named T, the new WordAlignmentTest case put at the end of
the file away from its sibling, and README lines broken after single words.


## Variant sonnet-5-6-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r2
* Last commit: 5117503d5bca90a5c2a42c24fac7ed025b61e2e5
* Letter: A
* Total: 8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3722 | 6.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 21697815 | 5.9 |
| cost | 6.526202 | 7.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOf cuts paths, joined names,
hashes, numbers, versions and grouped numbers and gives a lone symbol as the word the lexicon lacks, with model-free
tests for each, a times test of all ten sentences and both symbol sentences at both speeds, and the README text. Beyond
the request it only keeps combining marks and format characters whole and rewraps the whole README paragraph, and
sentence 5 is made once only.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and NumberWords.kt are short,
with small single-purpose functions and comments that say why, but the two regexes sit on very long dense lines. The
tests are direct through assertParts, while the path test in WordAlignmentTest computes its expected starts with a
runningFold instead of stating them, and the times test needs three helper classes.

The change follows the conventions of the code around it, in its code and in its tests: Comments, sentence-like test
names, Locale.ROOT and unicode escapes match the surrounding code. The times test keeps its constants and classes at
file level where RealAlignerTest uses a private companion object, and the README change reflows the whole paragraph, far
more lines than the text added.


## Variant opus-5-5-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r2
* Last commit: 44a16bb5f3c7ec3f691d78ee10eb6ec8e6c6c76d
* Letter: C
* Total: 7.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3301 | 6.8 |
| review-rounds | 5 | 8.3 |
| blocking-findings | 7 | 2.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 25287549 | 5 |
| cost | 9.924018 | 5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every kind of word of requirement 5 is
tested without a model, the times test covers sentences 1 to 10 and both symbol sentences at both speeds against a
reference aligned on the same audio, and the README names code, paths, numbers and symbols. It adds handling of marks,
format characters and characters such as a fraction, which serves requirement 4 more than it exceeds the spec, and
sentence 5 is made once only.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is a hand-written scanner of 170
lines with mutable indexes, a sealed Run type, FoundRun and offset arithmetic such as at + 4 in isGroupAt, which is much
more to follow and to change than the cutting needs. Each function is small and commented and the tests are clear,
though pieceTimeFailuresOf takes six parameters and uses a non-null assertion.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names, Locale.ROOT,
unicode escapes, sentence-like test names and the private companion object all match the surrounding code, and the
README text is added in the voice of the paragraph without touching the rest. The reference!! with an assertTrue on null
stands against the checkNotNull the tests around it use.


## Variant opus-5-6-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r2
* Last commit: 52524d3155d832b090bbb40c72505c97c8277a10
* Letter: D
* Total: 8.4
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3082 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13220121 | 9.6 |
| cost | 6.800373 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All kinds of word are tested without a
model, the times test covers the ten sentences and the symbol sentences at both speeds, and sentence 5 is made ten times
so that its fault before the fix shows, which requirement 5 asks for. The README states what the aligner is given, and
little is added beyond keeping marks and format characters with their letter.

The code is easy to read and to change, and its tests are to the point: The regex is built from named, commented pieces
with a named group for the number, and the functions are one-liners that read as the rule. The times test is short
because RealEngineAndAligner carries engine, aligner and voice, though its loops are nested on one line and its map keys
are lowercased names that are hard to read.

The change follows the conventions of the code around it, in its code and in its tests: Comments, Locale.ROOT in the
main code, the companion object and the README voice follow the surroundings. It departs with expression-bodied tests,
literal curly quotes beside escapes, a heardWord moved to file level and shared, and a wider rewrite of RealAlignerTest
than the new test needed.


## Variant astra-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r2
* Last commit: 34668cbc9a9c5e5f7c6e7a6406a5d08b014e6e27
* Letter: B
* Total: 7.3
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2262 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 7 | 3.8 |
| checks | true | 10 |
| tokens | 12699097 | 10 |
| cost | 6.736224 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: All seven kinds of word are covered
without a model, the times test holds all ten sentences and the symbol test also checks that the symbol is a word of the
piece, and the README says what the aligner is given. A word with a format character such as a soft hyphen is now cut
where it was whole before, against requirement 4 at its edge, and existing README sentences were reworded without being
asked.

The code is easy to read and to change, and its tests are to the point: The smallest change of the seven: a few named
regex pieces, a short wordsOfPart and a compact number routine, with tests that state input and expected words on one
line. The comments are sparse, the tolerance 0.25 is a bare literal, and differences() in the times test does several
things at once.

The change follows the conventions of the code around it, in its code and in its tests: The comments are terse and in
another voice than the descriptive ones around them, lowercase() drops the Locale.ROOT the replaced code used, and the
tests hold literal curly quotes and emoji where the file used escapes. Test names such as
numbersHaveNoAndAndSkipEmptyGroups, the uncommented helper file and the reworded README sentences also stand apart from
the surrounding style.


## Variant fable-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r2
* Last commit: e80316e2ddcf22fda82fe7062d1ecdd44c1c83c4
* Letter: F
* Total: 8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2611 | 8.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 15465046 | 8.2 |
| cost | 10.577928 | 4.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every kind of word is tested without a
model, the times test covers the ten sentences and both symbol sentences at both speeds against a reference on the same
audio, and the README says what is given for code, paths, numbers and symbols, in all three places that name the tests.
It adds only an operator such as =/= and keeps soft hyphens and marks whole, and sentence 5 is made once only.

The code is easy to read and to change, and its tests are to the point: Short functions over named regex pieces, each
with a comment that gives the reason, and a number routine split into small steps. The times test reads well but threads
voice, engine and aligner through five-parameter functions, and the model-free tests spell every expected list out word
by word.

The change follows the conventions of the code around it, in its code and in its tests: The comments, the test names,
the unicode escapes, Locale.ROOT, the companion object and the parameter lists of the real tests all match the code
around them, and the README text keeps the paragraph's voice. Math.abs and a test that repeats the Don't case of its
neighbour are small departures.

