# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sonnet-5-6-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | sonnet-5-6-r4 |
| 2 | 8.6 | sol-r4 |
| 3 | 8.2 | neon-junie-r4 |
| 4 | 7.5 | opus-5-6-r4 |
| 5 | 7.4 | sonnet-5-5-r4, opus-5-5-r4 |
| 7 | 7 | neon-agy-r4 |

## Without each criterion

* Without `time`: sonnet-5-6-r4
* Without `review-rounds`: sonnet-5-6-r4
* Without `open-findings`: sol-r4 (differs from the recommended)
* Without `checks`: sonnet-5-6-r4
* Without `tokens`: sonnet-5-6-r4
* Without `cost`: sonnet-5-6-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r4
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r4

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
* The variants were cut from: c0354387123a4b2c95023ab55e17550033aaeb32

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
| 1 | yes | sol-r4, neon-junie-r4, sonnet-5-6-r4, sonnet-5-5-r4, neon-agy-r4, opus-5-5-r4 | sol-r4, opus-5-6-r4 |
| 2 | yes | sol-r4, opus-5-6-r4, opus-5-5-r4 | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, neon-agy-r4 |
| 3 | yes | neon-junie-r4, sonnet-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, neon-agy-r4 |
| 4 | yes | sol-r4, neon-junie-r4, sonnet-5-6-r4, sonnet-5-5-r4, opus-5-6-r4, neon-agy-r4, opus-5-5-r4 | sonnet-5-5-r4 |
| 5 | yes | sonnet-5-5-r4 | - |
| 6 | yes | sonnet-5-5-r4, opus-5-5-r4 | - |
| 7 | yes | sonnet-5-5-r4, opus-5-5-r4 | - |
| 8 | yes | opus-5-5-r4 | - |
| 9 | yes | sonnet-5-6-r4, sonnet-5-5-r4, opus-5-5-r4 | sol-r4, opus-5-6-r4, neon-junie-r4 |
| 10 | yes | neon-agy-r4, sonnet-5-6-r4, sonnet-5-5-r4, opus-5-5-r4 | sol-r4, opus-5-6-r4, neon-junie-r4 |
| 11 | yes | neon-agy-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, neon-junie-r4 |
| 12 | yes | neon-junie-r4, sonnet-5-6-r4 | - |
| 13 | yes | sonnet-5-6-r4, opus-5-6-r4 | - |
| 14 | yes | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, neon-junie-r4, neon-agy-r4 |
| 15 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, neon-junie-r4, neon-agy-r4 |
| 16 | yes | sonnet-5-5-r4, neon-agy-r4, opus-5-5-r4 | - |
| 17 | yes | sonnet-5-5-r4 | - |
| 18 | yes | neon-junie-r4, sonnet-5-6-r4, sonnet-5-5-r4, opus-5-6-r4, opus-5-5-r4 | sol-r4, neon-agy-r4 |
| 19 | yes | neon-junie-r4 | neon-agy-r4 |
| 20 | yes | neon-junie-r4 | sonnet-5-6-r4 |
| 21 | no | neon-junie-r4 | sonnet-5-6-r4 |
| 22 | yes | sonnet-5-6-r4 | - |
| 23 | no | sonnet-5-5-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, neon-junie-r4, neon-agy-r4 |
| 24 | no | sol-r4 | neon-agy-r4 |
| 25 | no | sol-r4 | - |
| 26 | no | neon-agy-r4 | - |
| 27 | yes | neon-agy-r4 | - |
| 28 | yes | neon-agy-r4 | opus-5-5-r4 |
| 29 | yes | neon-junie-r4 | - |
| 30 | no | neon-junie-r4, sonnet-5-6-r4 | - |
| 31 | no | sonnet-5-5-r4, neon-agy-r4, opus-5-5-r4 | - |
| 32 | yes | sonnet-5-5-r4 | - |
| 33 | yes | sonnet-5-5-r4 | - |
| 34 | no | sonnet-5-5-r4 | - |
| 35 | no | sonnet-5-5-r4 | - |

### Case 1

Problem: A long enough clause that ends directly before inline code starting with white space loses its cut: the added
opening mark stands between the punctuation of the clause and the white space the cutter needs, so the engine gets one
longer piece where the text without the marks is cut in two.

* Reported on sol-r4: `S1` in review-2026-12-23T031200Z-claude-opus-5-5.md
* Reported on neon-junie-r4: `S2` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S1` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* sol-r4: present. `quotedAfter` in `QuotedCode.kt` adds a separating space before the opening mark only where
  `endsWithASentenceEnd(before)` holds, so after a comma the mark follows it directly and no cut is made there.
* sonnet-5-5-r4: absent. `isCutAfter` cuts the words with and without the mark and puts the mark after the white space
  where it would hide a cut, so the clause is still cut, also after a closing bracket, as two tests expect.
* sonnet-5-6-r4: absent. `piecesAtSentencesAndBlocks` cuts before the mark that `opensCodeThatStartsWithWhiteSpace`
  finds, at a sentence end or a long enough clause, and a test expects the clause and the quoted code as two pieces.
* opus-5-5-r4: absent. `isCutInTheWhiteSpaceOf` takes the cuts of `sentenceAndClauseCutsOf` and puts the mark after the
  white space where a clause is cut in it, as the test with a long clause before a colon expects.
* opus-5-6-r4: present. `withQuotedCode` moves the mark only where `endsWithASentenceEnd(quoted.text)` holds, so after a
  long clause the mark stands between the comma and the white space and no cut is made there.
* neon-junie-r4: absent. `cutAfterWhiteSpace` in `TextPieces.kt` cuts before the added mark of quoted code that starts
  with white space where `endsAtPunctuation` finds a sentence end or a long enough clause, and a test expects the clause
  and the quoted code as two pieces.
* neon-agy-r4: absent. `cutsBeforeCode` asks the cutter itself through `cutsAtEnd`, with the cuts at clauses on, and the
  mark then goes after the white space, so the clause is still cut, as a test expects.

### Case 2

Problem: Where inline code that starts with white space directly follows the end of a sentence, or another place where
the text is cut, the opening mark is put after that white space. The leading white space of the code so reaches the
engine outside the quotation marks, at the end of the call before, and not as R2 asks between them.

* Reported on sol-r4: `S3` in review-2026-12-23T040901Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S1` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Before such code `quotedAfter` adds a separator of its own, with no place in the file, and keeps every
  character of the code inside the marks. Tests expect `“ Then” go.` and `“ next” comes here.` as the second piece.
* sonnet-5-5-r4: present. `quotedCodeOf` puts the mark after the leading white space where `isCutAfter` finds a cut that
  the mark would hide, and a test expects `Open “README.md”. ` and `“Then” go.`, with the space of the code in the first
  piece. The same holds after a long clause.
* sonnet-5-6-r4: absent. The marks always go around the whole code, and the cutter cuts before the added mark. A test
  expects `Open “README.md”.` and `“ Then” go.`
* opus-5-5-r4: present. `quotedCode` starts the quote at the first character that is no white space where a cut falls in
  the white space of the code, and tests expect `“Then” go.` and `“next” please.` as the second piece.
* opus-5-6-r4: present. `readCodeOf` opens the quote at the first character that is no white space where the words
  before end a sentence, and a test expects `Open “README.md”. ` and `“Then” go.`
* neon-junie-r4: absent. The marks always go around the whole code, and the cutter cuts before the added mark. A test
  expects `Open “README.md”.` and `“ Then” go.`
* neon-agy-r4: present. `quotedSpan` puts the leading white space of the code before the opening mark where
  `cutsBeforeCode` holds, and tests expect `“Then” go.` as the second piece after a sentence end and after a long
  clause.

### Case 3

Problem: A reading from the caret starts its sentence after the white space that inline code begins with, so the engine
gets the code without that white space, although a reading of the whole file gives the same code with it, inside the
quotation marks.

* Reported on neon-junie-r4: `S2` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `withLeadingCodeSpace` in `PartOfTheFile.kt` moves the start of the sentence back to the start of the
  code where only white space of the code lies between, and a test expects `“ Then” go.` from the caret.
* sonnet-5-5-r4: present. In `PartOfTheFile.kt` the diff changes only `wordStart` and `wordEnd`, so the sentence of a
  caret still starts after the whole run of white space. Where white space of the file comes before the code, as in
  ``Hello. ` x` now.``, the whole file reads `“ x” now.`, as a test expects, and the caret reads the code from its first
  character that is no white space.
* sonnet-5-6-r4: absent. `backToTheStartOfItsCode` in `PartOfTheFile.kt` moves the start of the sentence back to the
  start of its code, and tests expect `“ Then” go.` and `“ x” is next.` from the caret.
* opus-5-5-r4: present. In `PartOfTheFile.kt` the diff changes only `wordStart` and `wordEnd`. For
  ``First sentence. ` next` go.`` a test expects `“ next” go.` from the whole file, while the sentence of a caret still
  starts after the whole run of white space, at `next`.
* opus-5-6-r4: present. Nothing in the diff moves the start of the sentence of a caret back into the white space of the
  code. Where white space of the file comes before the code, the words before it end no sentence for `readCodeOf`, which
  so keeps the white space of the code in the marks for the whole file, while the slice of the caret starts after it.
* neon-junie-r4: absent. On the text without marks `cutAfterWhiteSpace` cuts at the start of code that is not blank and
  begins in the white space after a sentence end, so the sentence of the caret holds that white space. Tests expect
  `“ Then” go.` and `“ Then” continues.` from the caret.
* neon-agy-r4: present. In `PartOfTheFile.kt` the diff changes only `wordStart` and `wordEnd`. Where white space of the
  file comes before the code, `cutsBeforeCode` returns false and the whole file keeps the white space of the code in the
  marks, while the sentence of a caret still starts after the whole run of white space.

### Case 4

Problem: The full stop added to a list item trims the end of the item without regard to inline code. White space at the
end of the code is so lost before the code is quoted, as `x ` read as “x”, and code of white space only at the end of an
item disappears and is not read as one space.

* Reported on sol-r4: `S2` in review-2026-12-23T040901Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S1` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S2` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `endedAsASentence` keeps the words up to the end of the last code mark, and tests expect `Use “foo ”.`
  and `one .`
* sonnet-5-5-r4: present. White space at the end of code that is not blank is kept, and a test expects `Call “x ”.` But
  `endedAsASentence` takes code of white space only out of what it keeps, so such code at the end of an item that gets a
  full stop is still trimmed away and not read as one space.
* sonnet-5-6-r4: absent. `endedAsASentence` keeps the words up to the end of the last code mark, and a test expects
  `Use “x ”.` and `one .`
* opus-5-5-r4: absent. `endedAsASentence` keeps the words up to the end of the last code mark, and a test expects
  `Run “x ”.` and `Run .`
* opus-5-6-r4: absent. `endedAsASentence` keeps the words up to the end of the last code mark, and a test expects
  `Call “x ”.` and `Call “x” .`
* neon-junie-r4: absent. `endWithoutTrailingNonCodeWhiteSpace` trims only white space that lies in no code mark, and a
  test expects `Call “x ”.` and `Call .`
* neon-agy-r4: absent. `trailingTrimmedLength` trims only white space that lies in no code mark, and a test expects
  `Call “x ”.` and `Call .`

### Case 5

Problem: Where text that is not read, as struck out text, follows inline code at the end of a list item, the white space
of the file between the two hides the end of the code from the check that keeps the code's trailing white space, and the
trim removes that white space after all.

* Reported on sonnet-5-5-r4: `S2` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The kept length is the larger of the trimmed length and the end of the last code mark, which does not
  need the code to reach the end of the words.
* sonnet-5-5-r4: absent. `endOfCode` is the end of the last code that is not blank, wherever it lies in the words, and a
  test expects `Call “x ”.` before struck out text.
* sonnet-5-6-r4: absent. The kept length is the larger of the trimmed length and the end of the last code mark, which
  does not need the code to reach the end of the words.
* opus-5-5-r4: absent. The kept length is the larger of the trimmed length and the furthest end of a code mark, which
  does not need the code to reach the end of the words.
* opus-5-6-r4: absent. The kept length is the larger of the trimmed length and the end of the last code mark, which does
  not need the code to reach the end of the words.
* neon-junie-r4: absent. `endWithoutTrailingNonCodeWhiteSpace` steps back only over white space that lies in no code
  mark, so it stops at the white space of the code.
* neon-agy-r4: absent. `trailingTrimmedLength` steps back only over white space that lies in no code mark, so it stops
  at the white space of the code.

### Case 6

Problem: The place of the opening mark is decided by a check of clause punctuation that is not the rule of the cutter:
it leaves out the minimum length of a clause. After a short clause the leading white space of the code is so put outside
the quotation marks although the text is not cut there.

* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on opus-5-5-r4: `S5` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The mark is never put after the white space of the code: `quotedAfter` only adds a separator, and only
  after a sentence end.
* sonnet-5-5-r4: absent. `isCutAfter` runs `pieceRangesOf` itself, with the minimum length of a clause, and a test
  expects `Go,“ x” now.` and `Go,)“ x” now.`
* sonnet-5-6-r4: absent. The marks always go around the whole code, and a test expects `Yes,“ Then” go.` as one piece.
* opus-5-5-r4: absent. `isCutInTheWhiteSpaceOf` takes the cuts of the cutter itself, and a test expects `Run:“ x” now.`
* opus-5-6-r4: absent. `readCodeOf` moves the mark only after a sentence end, and no clause decides its place.
* neon-junie-r4: absent. The marks always go around the whole code, and the cut before the mark is decided in the
  cutter, by `endsALongEnoughClause`.
* neon-agy-r4: absent. `cutsAtEnd` asks `piecesAtSentencesAndBlocks` itself, which applies the minimum length of a
  clause from the start of the piece.

### Case 7

Problem: Where white space of the file already stands before inline code that starts with white space, after a sentence
or a long clause, or where the limit of a piece falls there, the opening mark is still moved after the white space of
the code. That white space so goes to the engine outside the quotation marks, although keeping it inside would lose no
cut.

* Reported on sonnet-5-5-r4: `S6` in review-2026-12-23T033815Z-google-gemini-4-neon.md
* Reported on opus-5-5-r4: `S9` in review-2026-12-23T043107Z-google-gemini-4-neon.md
* sol-r4: absent. No character of the code is ever put outside the marks.
* sonnet-5-5-r4: absent. `isCutAfter` compares the cuts with the mark and without it, and a test expects `Hello. ` and
  `“ x” now.`, and the same after a long clause.
* sonnet-5-6-r4: absent. The marks always go around the whole code, and a test from the caret expects `“ x” is next.`
  after white space of the file.
* opus-5-5-r4: absent. `isCutInTheWhiteSpaceOf` returns false where white space comes before the code and takes no cut
  at the limit of a piece, and a test expects the four cases.
* opus-5-6-r4: absent. The mark is moved only where the words before the code end a sentence, which words that end with
  white space do not, and no limit of a piece moves it.
* neon-junie-r4: absent. The marks always go around the whole code, and a test from the caret expects
  `“ Then” continues.` after white space of the file.
* neon-agy-r4: absent. `cutsBeforeCode` returns false where the words before the code end with white space, and
  `cutsAtEnd` knows no limit of a piece.

### Case 8

Problem: Whether the opening mark goes after the white space of the code is decided from the cuts of the text without
the added marks, while the pieces are cut from the text with them. The marks of earlier code count in the length of a
clause, so the two texts can be cut in different places, and the white space of the code is then put outside the marks
where no cut falls.

* Reported on opus-5-5-r4: `S10` in review-2026-12-23T044239Z-claude-opus-5-5.md
* sol-r4: absent. Only a sentence end decides, read from the text with the marks, and the white space of the code stays
  inside them in every case.
* sonnet-5-5-r4: absent. `isCutAfter` is given the words before the code as they are quoted already, so the place of the
  mark and the pieces are both decided on the text with the marks.
* sonnet-5-6-r4: absent. The cut before the mark is made by the cutter on the quoted text itself, and no mark is moved.
* opus-5-5-r4: absent. `isCutInTheWhiteSpaceOf` takes the cuts of the quoted words before the code followed by the rest,
  and a test expects `then this:“ next” please.`
* opus-5-6-r4: absent. Only a sentence end decides, read from the quoted words before the code, and no length of a
  clause is involved.
* neon-junie-r4: absent. The cut before the mark is made by the cutter on the quoted text itself, and no mark is moved.
* neon-agy-r4: absent. `cutsBeforeCode` joins the parts before the code as they are quoted already, so a clause is
  measured with its marks.

### Case 9

Problem: The characters of inline code are matched to the source from the start of the whole code span, with the
backticks that open it. For code that holds backticks itself, between a longer delimiter, the first word is so placed on
the opening delimiter: the strong highlight covers the delimiter, and a selection of only the delimiter reads the code
between quotation marks.

* Reported on sonnet-5-6-r4: `S3` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S4` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* sol-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. The search so still starts at the first backtick of the span.
* sonnet-5-5-r4: absent. `codeWordsOf` searches between the backticks that open the code and as many that close it, and
  tests expect the word after the delimiter and nothing read for a selection of the delimiter.
* sonnet-5-6-r4: absent. `offsetsOf` passes over the backticks that open a `Code` node before it searches, and a test
  expects the place of the literal and nothing read for a selection of the delimiter.
* opus-5-5-r4: absent. `codeContentOf` leaves the backticks of the delimiter out of the content that is matched, and a
  test expects the word of code with backticks on its own characters.
* opus-5-6-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. The search so still starts at the first backtick of the span.
* neon-junie-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. The search so still starts at the first backtick of the span.
* neon-agy-r4: absent. `codeContentCharacters` takes the backticks of the delimiter out of the characters that are
  matched, and a test expects the word of code with backticks on its own characters.

### Case 10

Problem: The space that the parser makes of a line break inside inline code is matched to the next real space of the
source and not to the line break. The words after it are so placed on later characters, up to the closing delimiter, and
the strong highlight and a selection there are wrong.

* Reported on neon-agy-r4: `S3` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S7` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* sol-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. It matches a character only to an equal one of the source, so the space made of a
  line break is matched to a later space.
* sonnet-5-5-r4: absent. `matches` takes a line break of the source for a space of code, and the search ends before the
  closing backticks. A test expects the words on their own characters and nothing read for the closing delimiter.
* sonnet-5-6-r4: absent. `isReadFrom` matches a space of the literal of code to a line break of the source, and a test
  expects the words of code over two lines on their own characters and nothing read for the closing delimiter.
* opus-5-5-r4: absent. `codeContentOf` adds a space between two source spans, and a test expects the words of code over
  two lines on their own characters and not on the closing backticks.
* opus-5-6-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. It matches a character only to an equal one of the source, so the space made of a
  line break is matched to a later space.
* neon-junie-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. It matches a character only to an equal one of the source, so the space made of a
  line break is matched to a later space.
* neon-agy-r4: absent. `codeContentCharacters` puts one space between two source spans, at the end of the line, and a
  test expects each word of code over a line break on its own characters.

### Case 11

Problem: For inline code over more than one line in a block quote, a list item or an indented continuation, the
characters of the code are searched in the one range from its first source span to its last, which holds the prefix of
every further line. A character of the code can so be placed on the marker of the quote or on the indentation, and the
strong highlight and a selection of the prefix are wrong.

* Reported on neon-agy-r4: `S3` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S8` in review-2026-12-23T043107Z-google-gemini-4-neon.md
* sol-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. It searches the whole range of the node, with the prefixes of its further lines in
  it.
* sonnet-5-5-r4: present. `codeWordsOf` hands `offsetsOf` one range between the delimiters, with the prefixes of the
  further lines in it, so a `>` that a further line of the code starts with in a block quote is matched to the marker of
  the quote. Code that starts its lines with other characters is placed rightly.
* sonnet-5-6-r4: present. The changed `offsetsOf` still searches the one range of the node. After a line break it takes
  the next equal character, so a `>` that a further line of the code starts with in a block quote is placed on the
  marker of the quote. Code that starts its lines with other characters is placed rightly.
* opus-5-5-r4: absent. `codeContentOf` walks `code.sourceSpans` line by line, which leave the prefixes out, and a test
  covers a list, a quote and code with backticks over two lines.
* opus-5-6-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. It searches the whole range of the node, with the prefixes of its further lines in
  it.
* neon-junie-r4: present. The diff leaves `offsetsOf` in `SpokenMarkdown.kt` as it was, and inline code still takes
  `wordsOf(inline.literal, inline)`. It searches the whole range of the node, with the prefixes of its further lines in
  it.
* neon-agy-r4: absent. `codeContentCharacters` takes the characters span by span from `inline.sourceSpans`, and a test
  in a block quote expects `>file` on its own characters and nothing read for a selection of the marker.

### Case 12

Problem: The cut before inline code that starts with white space knows the opening mark that the plugin added only by
its glyph and its place next to code. A left quotation mark that the author wrote, before code or inside it, is so taken
for an added one: the engine gets a call more, or a reading from the caret leaves out the start of its sentence.

* Reported on neon-junie-r4: `S3` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S4` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. The diff adds no cut that looks for an added mark, and `TextPieces.kt` is unchanged.
* sonnet-5-5-r4: not-applicable. `TextPieces.kt` is unchanged, and `isCutAfter` looks for no mark in the text.
* sonnet-5-6-r4: absent. `opensCodeThatStartsWithWhiteSpace` asks `CodeMark.isQuoted`, which only `quotedCodeOf` sets,
  and a test from the caret expects the whole sentence for a mark of the file before code and in code.
* opus-5-5-r4: not-applicable. The cutter is taught nothing about an added mark: `sentenceAndClauseCutsOf` only returns
  its cuts.
* opus-5-6-r4: not-applicable. The diff adds no cut that looks for an added mark, and `TextPieces.kt` is unchanged.
* neon-junie-r4: absent. `cutAfterWhiteSpace` asks `CodeMark.quoted`, which only `withQuotedCode` sets, and tests expect
  one call, and the whole sentence from the caret, where the author wrote the mark.
* neon-agy-r4: not-applicable. The cutter is taught nothing about an added mark: `cutsAtEnd` only asks it whether the
  words before the code end a piece.

### Case 13

Problem: The full stop added to a list item stands after the kept white space of its inline code, but keeps the offset
of the last character that is no white space. A selection of only that character so touches the full stop as well, and
reads the white space of the code between the two, which it does not cover.

* Reported on sonnet-5-6-r4: `S5` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S3` in review-2026-12-23T042507Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The full stop takes `words.offsets[end - 1]`, the offset of the last kept character, which is the
  white space of the code where it ends with some, so a selection of the word before does not touch it.
* sonnet-5-5-r4: absent. The full stop takes the offset of the last character of the kept text, which holds the white
  space of the code, so a selection of the word before does not touch it.
* sonnet-5-6-r4: absent. The full stop takes `words.offsets[kept - 1]`, and a test expects `“x”` for a selection of only
  `x` in ``- Use `x ` ``.
* opus-5-5-r4: absent. The full stop takes the offset of the last character of the kept text, which holds the white
  space of the code, so a selection of the word before does not touch it.
* opus-5-6-r4: absent. The full stop after kept white space has an empty place at the last character of that white
  space, and a test expects `“x”` and `x` for a selection of only `x`.
* neon-junie-r4: absent. The full stop takes `words.offsets[end - 1]`, the offset of the last kept character, which is
  the white space of the code where it ends with some, so a selection of the word before does not touch it.
* neon-agy-r4: absent. The full stop takes `words.offsets[trimmedLength - 1]`, the offset of the last kept character,
  which is the white space of the code where it ends with some, so a selection of the word before does not touch it.

### Case 14

Problem: The full stop added to a list item after the white space that ends its inline code is placed in that white
space. A selection of only that white space so touches the full stop, and the engine is given a full stop alone where a
selection of white space reads nothing.

* Reported on opus-5-6-r4: `S4` in review-2026-12-23T044211Z-google-gemini-4-neon.md
* sol-r4: present. The full stop takes the offset of the last kept character, the last white space of the code, with a
  place of one character, so a selection of that white space touches it, and nothing in the diff leaves a full stop that
  stands alone out of a selection.
* sonnet-5-5-r4: present. For code that is not blank and ends with white space, the full stop takes the offset of the
  last of that white space, with a place of one character, so a selection of the white space touches it, and nothing in
  the diff leaves a full stop that stands alone out of a selection.
* sonnet-5-6-r4: present. The full stop takes `words.offsets[kept - 1]`, the last white space of the code, with a place
  of one character, so a selection of that white space touches it, and nothing in the diff leaves a full stop that
  stands alone out of a selection.
* opus-5-5-r4: present. The full stop takes the offset of the last character of the kept text, the last white space of
  the code, with a place of one character, so a selection of that white space touches it, and nothing in the diff leaves
  a full stop that stands alone out of a selection.
* opus-5-6-r4: absent. `withoutALoneFullStop` in `PartOfTheFile.kt` leaves out a full stop with an empty place that only
  white space comes before, and tests expect nothing read for such selections.
* neon-junie-r4: present. The full stop takes the offset of the last kept character, the last white space of the code,
  with a place of one character, so a selection of that white space touches it, and nothing in the diff leaves a full
  stop that stands alone out of a selection.
* neon-agy-r4: present. The full stop takes `words.offsets[trimmedLength - 1]`, the last white space of the code, with a
  place of one character, so a selection of that white space touches it, and nothing in the diff leaves a full stop that
  stands alone out of a selection.

### Case 15

Problem: The search for the first read character at or after the caret takes the full stop added to a list item for a
read character, also where it is placed in the white space that ends the inline code of the item. A caret in that white
space so starts the reading at that item, and not at the next sentence that is read.

* Reported on opus-5-6-r4: `C2` in review-2026-12-23T044211Z-google-gemini-4-neon.md
* sol-r4: present. The full stop takes the offset of the last white space of the code with a place of one character, and
  `firstReadAtOrAfter` is unchanged, so the full stop reaches past a caret in that white space and the reading starts at
  that item.
* sonnet-5-5-r4: present. For code that is not blank, the full stop takes the offset of the last white space of the code
  with a place of one character, and `firstReadAtOrAfter` is unchanged, so the full stop reaches past a caret in that
  white space and the reading starts at that item.
* sonnet-5-6-r4: present. The full stop takes the offset of the last white space of the code with a place of one
  character, and `firstReadAtOrAfter` is unchanged, so the full stop reaches past a caret in that white space and the
  reading starts at that item.
* opus-5-5-r4: present. The full stop takes the offset of the last white space of the code with a place of one
  character, and `firstReadAtOrAfter` is unchanged, so the full stop reaches past a caret in that white space and the
  reading starts at that item.
* opus-5-6-r4: absent. `firstReadAtOrAfter` passes over a character that `standsForNothing`, and tests expect the next
  item, or the whole file after the last item, with one, two and three spaces.
* neon-junie-r4: present. The full stop takes the offset of the last white space of the code with a place of one
  character, and `firstReadAtOrAfter` is unchanged, so the full stop reaches past a caret in that white space and the
  reading starts at that item.
* neon-agy-r4: present. The full stop takes the offset of the last white space of the code with a place of one
  character, and `firstReadAtOrAfter` is unchanged, so the full stop reaches past a caret in that white space and the
  reading starts at that item.

### Case 16

Problem: A list item that ends a sentence already and then holds inline code of white space only gets a second full
stop: the end of a sentence is looked for on the text with the white space of the code kept, which ends with no
punctuation, and the added full stop is a call of the engine of its own.

* Reported on sonnet-5-5-r4: `S5` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `C4` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `S6` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `endedAsASentence` still looks for the end of a sentence on the trimmed text, and returns before
  anything is kept or added.
* sonnet-5-5-r4: absent. Code of white space only is taken out of `endOfCode`, so the end of the sentence is found, and
  a test expects the one piece `Done. ` for ``- Done. ` ` ``.
* sonnet-5-6-r4: absent. `endedAsASentence` still looks for the end of a sentence on the trimmed text, and returns
  before anything is kept or added.
* opus-5-5-r4: absent. `endedAsASentence` looks for the end of a sentence on `trimmed`, and a test expects the one piece
  `Wait! ` for ``- Wait!` ` ``.
* opus-5-6-r4: absent. `endedAsASentence` still looks for the end of a sentence on the trimmed text, and returns before
  anything is kept or added.
* neon-junie-r4: absent. `endedAsASentence` looks for the end of a sentence on `words.text.trimEnd()` before it keeps
  the white space of code.
* neon-agy-r4: absent. `endedAsASentence` looks for the end of a sentence on `words.text.trimEnd()`, and a test expects
  the one piece `Done. ` for ``- Done.` ` ``.

### Case 17

Problem: The row on inline code in the table of the pauses of the guide does not say both that the code is read within
its sentence and that it is read between added quotation marks, as R6 asks, and the section on inline code says, without
the exception of R3, that a full stop after the code stays in its piece.

* Reported on sonnet-5-5-r4: `S4` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S4` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The row reads `none; code is read within its sentence in added quotes`, and the section says nothing
  of the piece of a full stop.
* sonnet-5-5-r4: absent. The row reads `none, within its sentence between added quotation marks`, and the section names
  the exception where the limit of a piece falls directly after the code.
* sonnet-5-6-r4: absent. The row reads `none, as the code is read in its sentence between added quotation marks`, and
  the section says nothing of the piece of a full stop.
* opus-5-5-r4: absent. The row reads `none: within its sentence, between added quotation marks`, and the section says
  nothing of the piece of a full stop.
* opus-5-6-r4: absent. The row reads `none, it is read in its sentence between added quotes`, and the section says
  nothing of the piece of a full stop.
* neon-junie-r4: absent. The row reads
  `none; inline code is read within its sentence, between quotation marks that the plugin adds`, and the section says
  nothing of the piece of a full stop.
* neon-agy-r4: absent. The row reads `none; the code is read within its sentence between added quotation marks`, and the
  section says nothing of the piece of a full stop.

### Case 18

Problem: No test follows a reading of Markdown with inline code from the Read Aloud action to the stand-in engine or to
the highlights of the editor and the preview, although the stand-ins that exist allow it and the standards ask for
end-to-end coverage of a feature that can be tested so.

* Reported on neon-junie-r4: `C1` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `C1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `C1` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `C1` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* sol-r4: present. The diff changes tests of the core module only, and adds none under `src/test`.
* sonnet-5-5-r4: absent. A test in `ReadAlongHighlighterTest.kt` reads Markdown with inline code, compares the texts the
  stand-in engine made and follows the word and the sentence in the editor.
* sonnet-5-6-r4: absent. A test in `ReadAloudActionTest.kt` compares the calls of the stand-in engine, and one in
  `ReadAlongPreviewTest.kt` follows the word and the sentence in the editor and in the preview.
* opus-5-5-r4: absent. A test in `ReadAlongPreviewTest.kt` reads Markdown with inline code and follows the word and the
  sentence in the editor and in the preview.
* opus-5-6-r4: absent. A test in `ReadAlongHighlighterTest.kt` presses Read Aloud, compares the one text the stand-in
  engine made and follows the word and the sentence in the editor.
* neon-junie-r4: absent. A test in `ReadFromTheCaretTest.kt` presses the button on Markdown with inline code and
  compares the list of texts the stand-in engine made.
* neon-agy-r4: present. The diff changes tests of the core module only, and adds none under `src/test`.

### Case 19

Problem: A loop that builds the words with quoted code nests deeper than the two levels at which the standards ask for a
function to be split.

* Reported on neon-junie-r4: `C2` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The loop of `withQuotedCode` holds no branch, and `quotedAfter` one.
* sonnet-5-5-r4: absent. The loop of `withQuotedCode` holds no branch, and `quotedCodeOf` one.
* sonnet-5-6-r4: absent. The loop of `withQuotedCode` holds no branch, and `quotedCodeOf` returns early.
* opus-5-5-r4: absent. The loop of `withQuotedCode` holds no branch, and `quotedCode` returns early.
* opus-5-6-r4: absent. The loop of `withQuotedCode` holds no branch, and `readCodeOf` one.
* neon-junie-r4: absent. What is done with one span is in `quotedSpan`, a `when`, and the loop of `withQuotedCode` holds
  one `if`.
* neon-agy-r4: present. `withQuotedCode` itself stays within two levels, but `joinPlacedWords` in `PlacedPart.kt`, which
  the diff adds and `withQuotedCode` puts its result together with, holds a `for` in an `if` in a `for`.

### Case 20

Problem: The cutter decides in two places of `TextPieces.kt` that a piece ends at the end of a sentence or, where
clauses are cut, of a long enough clause: once at the white space after it and once at the added mark before code. The
same decision stands twice, so a change to it can reach one place only.

* Reported on neon-junie-r4: `C3` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. `TextPieces.kt` is unchanged, and there is no cut at an added mark.
* sonnet-5-5-r4: not-applicable. `TextPieces.kt` is unchanged, and there is no cut at an added mark.
* sonnet-5-6-r4: present. The cut before the added mark in `piecesAtSentencesAndBlocks` writes out
  `endsASentence(…) || (cutsAtClauses && endsALongEnoughClause(…))`, the condition that the unchanged cut at white space
  below it holds as well.
* opus-5-5-r4: absent. `sentenceAndClauseCutsOf` calls `piecesAtSentencesAndBlocks` and writes the decision out nowhere
  again.
* opus-5-6-r4: not-applicable. `TextPieces.kt` is unchanged, and there is no cut at an added mark.
* neon-junie-r4: absent. `endsAtPunctuation` holds the decision once, and both places of `cutAfterWhiteSpace` call it.
* neon-agy-r4: absent. `cutsAtEnd` calls `piecesAtSentencesAndBlocks` and writes the decision out nowhere again.

### Case 21

Problem: The flag on a code mark that says the quotation marks of the plugin stand around the code is kept by
`PlacedWords.slice` on a slice that leaves one of the marks or both out, against what the flag is said to mean. Nothing
fails today, but the cutter trusts the flag.

* Reported on neon-junie-r4: `C5` in review-2026-12-23T041829Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. `CodeMark` has no such flag.
* sonnet-5-5-r4: not-applicable. `CodeMark` has no such flag.
* sonnet-5-6-r4: present. `slice` copies the mark with `mark.copy(start = …, end = …)`, so `isQuoted` stays true on
  every slice of quoted code, also on one that leaves the added marks out.
* opus-5-5-r4: not-applicable. `CodeMark` has no such flag.
* opus-5-6-r4: not-applicable. `CodeMark` has no such flag.
* neon-junie-r4: absent. `slice` keeps `quoted` only where `start < mark.start && end > mark.end`, and a test checks the
  four cases of the bounds.
* neon-agy-r4: not-applicable. `CodeMark` has no such flag.

### Case 22

Problem: A test declares a variable whose name is one character, which the standards never allow.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-23T033007Z-google-gemini-4-neon.md
* sol-r4: absent. No added line declares a name of one character.
* sonnet-5-5-r4: absent. No added line declares a name of one character.
* sonnet-5-6-r4: absent. The variable of the test is named `lastWordStart`, and no added line declares a name of one
  character.
* opus-5-5-r4: absent. No added line declares a name of one character.
* opus-5-6-r4: absent. No added line declares a name of one character.
* neon-junie-r4: absent. No added line declares a name of one character.
* neon-agy-r4: absent. No added line declares a name of one character.

### Case 23

Problem: The change adds lines of Kotlin that are longer than the 120 characters the `.editorconfig` of the project
sets, in code, in comments or in tests.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-23T034750Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `C2` in review-2026-12-23T044239Z-claude-opus-5-5.md
* sol-r4: present. Two added lines of `ReadingSegmentsTest.kt` are 126 and 134 characters long. No added line of
  `core/src/main` is over 120.
* sonnet-5-5-r4: present. No added line of `core/src/main` is over 120 characters, but three of `ReadingSegmentsTest.kt`
  are, the longest of 155.
* sonnet-5-6-r4: present. Ten added lines are over 120 characters, five of them in `core/src/main`, among them a comment
  line of 156 in `ReadingSegments.kt`.
* opus-5-5-r4: absent. No added line of Kotlin is over 120 characters.
* opus-5-6-r4: present. Twelve added lines are over 120 characters, eleven of them in `core/src/main`, most of them
  comment lines of 121 to 125.
* neon-junie-r4: present. Eighteen added lines are over 120 characters, seven of them in `core/src/main`, the longest of
  143 in `PartOfTheFile.kt`.
* neon-agy-r4: present. Five added lines are over 120 characters: one of 129 in `SpokenMarkdown.kt` and four in
  `ReadingSegmentsTest.kt`.

### Case 24

Problem: The changed row of the table of the pauses in the guide is not as wide as the other rows, so its closing bar
does not line up with theirs, in a file that pads the columns of its tables.

* Reported on sol-r4: `C1` in review-2026-12-23T031200Z-claude-opus-5-5.md
* sol-r4: absent. The changed row is 107 characters wide, as the rows around it.
* sonnet-5-5-r4: absent. The changed row is 107 characters wide, as the rows around it.
* sonnet-5-6-r4: absent. The whole table is padded anew, and each of its rows is 120 characters wide.
* opus-5-5-r4: absent. The changed row is 107 characters wide, as the rows around it.
* opus-5-6-r4: absent. The changed row is 107 characters wide, as the rows around it.
* neon-junie-r4: absent. The whole table is padded anew, and each of its rows is 140 characters wide.
* neon-agy-r4: present. The changed row is 121 characters wide and the rows around it 107, so its closing bar stands 14
  columns to the right of theirs.

### Case 25

Problem: Comments of `QuotedCode.kt` end with a full stop after their last sentence, where the comments of the core
module end without one.

* Reported on sol-r4: `C2` in review-2026-12-23T031200Z-claude-opus-5-5.md
* sol-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.
* sonnet-5-5-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.
* sonnet-5-6-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.
* opus-5-5-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.
* opus-5-6-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.
* neon-junie-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.
* neon-agy-r4: absent. No comment of `QuotedCode.kt` ends with a full stop after its last sentence.

### Case 26

Problem: The check for a cut before inline code joins all the parts before the code anew for every code span, also for
code that starts with no white space, where the check can move no mark. Each join copies the text and its places, so the
preparation of a paragraph with many code spans slows down sharply.

* Reported on neon-agy-r4: `C1` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `withQuotedCode` adds to one running value and hands its text to the check, and joins nothing again.
* sonnet-5-5-r4: absent. `isCutAfter` is called only for code that starts with white space, and cuts the running value
  it is given.
* sonnet-5-6-r4: absent. `withQuotedCode` adds to one running value, and nothing is checked for each span.
* opus-5-5-r4: absent. `isCutInTheWhiteSpaceOf` returns at once where white space comes before the code. Elsewhere it
  joins and cuts the words once for that span, also where the code starts with no white space, which is one pass for a
  span and no joining again of all the parts before it.
* opus-5-6-r4: absent. The one check for each span is `endsWithASentenceEnd` on the running text.
* neon-junie-r4: absent. The parts are joined once at the end, and nothing is checked for each span.
* neon-agy-r4: absent. `quotedSpan` calls `cutsBeforeCode` only where the code starts with white space, and
  `joinPlacedWords` joins the parts in one pass.

### Case 27

Problem: `QuotedCode.kt` holds a join of placed words of its own that repeats what `PlacedWords.plus` does, and the
check for a cut repeats a part of it once more, so a change to how placed words are joined has to be made in several
places.

* Reported on neon-agy-r4: `C2` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The quoted words are put together with `slice` and `plus` only.
* sonnet-5-5-r4: absent. The quoted words are put together with `slice` and `plus` only.
* sonnet-5-6-r4: absent. The quoted words are put together with `slice` and `plus` only.
* opus-5-5-r4: absent. The quoted words are put together with `slice` and `plus` only.
* opus-5-6-r4: absent. The quoted words are put together with `slice` and `plus` only.
* neon-junie-r4: absent. The quoted words are put together with `slice` and `PlacedWords::plus` only.
* neon-agy-r4: absent. `joinPlacedWords` in `PlacedPart.kt` is the one join, and `plus`, `withQuotedCode` and
  `cutsBeforeCode` all call it.

### Case 28

Problem: The code that places the characters of inline code repeats the rule by which `offsetsOf` matches a literal to
its source: each character takes the place of the next equal one, searching forwards, and one with no match takes the
place the search is at. Only the characters that are searched differ, and the rule stands twice.

* Reported on neon-agy-r4: `C3` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. The diff adds no placing of code of its own: inline code still goes through `offsetsOf`.
* sonnet-5-5-r4: absent. `codeWordsOf` calls the one `offsetsOf` over a range, which the search for every other node
  calls as well.
* sonnet-5-6-r4: absent. What is special to code is added inside `offsetsOf`, and there is one search.
* opus-5-5-r4: present. `placesIn` gives each character of the literal the place of the next equal one of the content of
  the code, and one with no match the place of the search, which is the rule that the unchanged `offsetsOf` beside it
  holds for a range.
* opus-5-6-r4: not-applicable. The diff adds no placing of code of its own: inline code still goes through `offsetsOf`.
* neon-junie-r4: not-applicable. The diff adds no placing of code of its own: inline code still goes through
  `offsetsOf`.
* neon-agy-r4: absent. `matchedOffsets` holds the rule once, and `offsetsOf` and `codeWordsOf` both call it.

### Case 29

Problem: Commits of the unit change both what the code does and how it is written: a fix of behavior and an extraction
made for a finding on code quality stand in one commit, against the rule of the standards that a commit does one of the
two.

* Reported on neon-junie-r4: `C4` in review-2026-12-23T041829Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single commit.
* sonnet-5-5-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single
  commit.
* sonnet-5-6-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single
  commit.
* opus-5-5-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single
  commit.
* opus-5-6-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single
  commit.
* neon-junie-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single
  commit.
* neon-agy-r4: not-judged. The diff is the whole change from the commit the variant was cut from, and shows no single
  commit.

### Case 30

Problem: A ticked task of `plan.md` still gives the output of a test that a later fix replaced, so the plan contradicts
the test it describes.

* Reported on neon-junie-r4: `P1` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave out.
* sonnet-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* sonnet-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* opus-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* opus-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* neon-junie-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* neon-agy-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.

### Case 31

Problem: The approach and the list of files of `plan.md` were not brought in line with the work of the review fixes:
they say that `TextPieces.kt` does not change, or name a check that was replaced, and leave out files that the tasks
name.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P3` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `P1` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave out.
* sonnet-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* sonnet-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* opus-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* opus-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* neon-junie-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* neon-agy-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.

### Case 32

Problem: The box of `plan.md` on the run with the real speech models is ticked although the run skipped the test of the
fp32 voice and the tests with the real aligner, whose models were not in place.

* Reported on sonnet-5-5-r4: `P1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of the
  unit show them.
* sonnet-5-5-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of
  the unit show them.
* sonnet-5-6-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of
  the unit show them.
* opus-5-5-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of
  the unit show them.
* opus-5-6-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of
  the unit show them.
* neon-junie-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of
  the unit show them.
* neon-agy-r4: not-judged. What a run skipped and what `plan.md` ticks are in no diff: only a run and the documents of
  the unit show them.

### Case 33

Problem: Lines of `plan.md` and `record.md` are longer than the width the project wraps its Markdown to, so
`npx agentrite wrap --check` fails on the two files.

* Reported on sonnet-5-5-r4: `P4` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* sol-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave out.
* sonnet-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* sonnet-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* opus-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* opus-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* neon-junie-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* neon-agy-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.

### Case 34

Problem: The work that settled a finding on code quality has no task in `plan.md`, where every earlier finding got one
before its work.

* Reported on sonnet-5-5-r4: `P5` in review-2026-12-23T035152Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave out.
* sonnet-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* sonnet-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* opus-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* opus-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* neon-junie-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* neon-agy-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.

### Case 35

Problem: The entry of `record.md` on the regression run of a finding does not open in the form the role of the
implementer gives, and stands inside the entry that accepts the finding.

* Reported on sonnet-5-5-r4: `P6` in review-2026-12-23T035152Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave out.
* sonnet-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* sonnet-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* opus-5-5-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* opus-5-6-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.
* neon-junie-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs
  leave out.
* neon-agy-r4: not-judged. `plan.md` and `record.md` lie in the unit's directory under `changes/`, which the diffs leave
  out.

## Variant sol-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r4
* Last commit: 7818359784f5e68fe62edd130f63da9abd6db0b1
* Letter: A
* Total: 8.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2480 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 24550116 | 8 |
| cost | 7.197118 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All seven requirements are implemented
with the smallest change: the silences go, the marks are added after the part of the file is chosen, code of white space
only gives one space, and the README, the guide and the sample file are updated. Nothing beyond the spec is built, but
the highlights of R4 are shown only by core tests and no test of the editor or the preview, and a long clause before
code that starts with a space is no longer cut.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is 28 lines, isInsideAWord removes
the doubled loop condition, and the new tests are short and table-driven, one behaviour each. The curly marks are bare
literals in the code, which are hard to tell apart, and the piece limit is a bare 399 in a test.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names and the
helper names follow the files around them, and the docs keep the 4-space nested lists. The quotation marks are not named
constants as LIST_ITEM_END and NUMBER_COMMA are, and 399 replaces the MAXIMUM_PIECE_BYTES the test used.


## Variant sonnet-5-5-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r4
* Last commit: 15c73075dea221a5b56268a7dd2b2967c7fbdf04
* Letter: D
* Total: 7.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3322 | 7.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 14 | 2 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 28110258 | 7 |
| cost | 8.897747 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are met in the usual
case and a highlighter test shows the one call and the word highlight, but where code starts with white space after a
sentence or clause end the white space is moved outside the marks, which R2 does not allow. It also builds beyond the
request: new offsets for code between several backticks and for line breaks in code.

The code is easy to read and to change, and its tests are to the point: isCutAfter decides by cutting the text twice
with a probe character, which is hard to reason about, and offsetsOf gains an overload with a boolean flag. There are
about twenty new tests, many on edges of edges, one asserting only a size of 2 and some with very long lines.

The change follows the conventions of the code around it, in its code and in its tests: The comments are in the style of
the files and the test for the highlighter follows its file. Several test lines are far over the usual length, the guide
has a line broken mid-sentence, 399 replaces MAXIMUM_PIECE_BYTES, and the with-spaces samples are appended to an
existing paragraph.


## Variant sonnet-5-6-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r4
* Last commit: e9bef1c23628ff824a3ab9024bd76698f384ab3f
* Letter: C
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 9 | 3 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 20101516 | 9.7 |
| cost | 7.973476 | 9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met and shown: the
code stays whole between the marks, a test of the preview and the editor shows the highlights without backticks or
marks, and a test of the action shows the one call. The guide has an entry of its own on why the silence was dropped. A
small change to the offsets of code between double backticks or over two lines goes slightly beyond the request.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is small and each helper has a
comment that says why, and the cut before the opening mark is one short check. The isQuoted flag couples the cutter to
the quoting, offsetsOf now tests whether its node is Code, and a few tests of double backticks and two-line code are off
the main point.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names and tests follow
the surrounding files, the table is realigned and MAXIMUM_PIECE_BYTES is kept in the test. One comment line in
ReadingSegments.kt runs to about 160 characters, the closing brackets of the Code branch are folded onto one line, and
the README paragraph is left with a ragged line.


## Variant opus-5-5-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r4
* Last commit: dcd2d91456aa487e38fbe9d3fb86154d6a101b7f
* Letter: G
* Total: 7.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3341 | 7.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 11 | 2.5 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 33555477 | 5.8 |
| cost | 13.724444 | 5.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are met in the usual
case, a preview test shows the word and the sentence in the editor and the preview, and the guide is the most complete
on what was heard and why the silence went. The leading white space of code after a cut is moved outside the marks,
against R2, and the offsets of code are rebuilt from source spans for lists and quotes, which the spec does not ask for.

The code is easy to read and to change, and its tests are to the point: Every function has a comment that says why, and
SourceCharacter and placesIn are clean, but isCutInTheWhiteSpaceOf with the new public sentenceAndClauseCutsOf is hard
to follow for what it decides. Many of the new tests cover edges of edges, such as marks of earlier code counting in a
clause, and not the requirements.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the prose style
of the files, the test helper sits with the other helpers, MAXIMUM_PIECE_BYTES is kept, and the docs and samples are
wrapped and indented as the files are. A comment in Sentences.kt names the unit, and one in SpokenMarkdown.kt now reads
oddly about a comma before a horizontal rule.


## Variant opus-5-6-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r4
* Last commit: c20477955df884889a53b33233c0a547ea396e8e
* Letter: E
* Total: 7.5
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 4143 | 6 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 19553684 | 10 |
| cost | 9.778845 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are met in the usual
case, with a highlighter test of the one call and the highlights, but after a sentence end the leading white space of
code is put outside the marks, against R2, and a long clause before such code is not cut. It adds handling nobody asked
for: a full stop with an empty place, withoutALoneFullStop and a changed caret search for white space at the end of code
in a list item.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt itself is simple, with one
followsASentenceEnd flag, but the white space at the end of code in a list item spreads special cases over
PartOfTheFile.kt and endedAsASentence. Six of the new tests are about that corner and not about the unit's requirements.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the prose style
of the files, tests are table-driven as their neighbours and keep MAXIMUM_PIECE_BYTES, and the docs and samples are
wrapped as the files are. A few comment lines run past 120 characters and the closing brackets of the Code branch are
folded onto one line.


## Variant neon-junie-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r4
* Last commit: bc4a5024e8279f779c4f63fae9ba8fb528f874fe
* Letter: B
* Total: 8.2
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3311 | 7.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 21956822 | 8.9 |
| cost | 9.948323 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met, the code keeps
all its characters between the marks also after a sentence end or a long clause, and a test on the action shows the
sentence reaching the engine in one call. Nothing unasked is built, but no test shows the highlights of R4 in the editor
or the preview.

The code is easy to read and to change, and its tests are to the point: cutAfterWhiteSpace takes seven parameters and
behaves in two ways depending on a quoted flag that is threaded through CodeMark and slice, which ties the cutter to the
quoting and is hard to follow. The tests are to the point but verbose, with every sample written out twice in \u escapes
and indexOf repeated in the selection test.

The change follows the conventions of the code around it, in its code and in its tests: Named constants, comments in the
style of the files, the whole table realigned, the samples wrapped as the file is, and the action test in the pattern of
its file. The two while conditions run to about 135 characters, and 399 stands where MAXIMUM_PIECE_BYTES was used.


## Variant neon-agy-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r4
* Last commit: afb53b68c13f485702c756e3e1a076494916e57f
* Letter: F
* Total: 7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 21852398 | 8.9 |
| cost | 8.713556 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are met in the usual
case, but the leading white space of code after a cut is moved outside the marks, against R2, and no test shows the
highlights or the call of the engine in the plugin. Much is built that was not asked for: plus is rewritten as
joinPlacedWords, and the offsets of code are rebuilt from source spans with handling of blockquotes and stripped spaces.

The code is easy to read and to change, and its tests are to the point: joinPlacedWords is a long imperative rewrite of
a working operator, codeContentCharacters is intricate index work over List<Pair<Char, Int>>, and cutsAtEnd probes the
cutter with an appended " x". The tests are verbose, with each sample written twice in \u escapes and assertions spread
over four lines each.

The change follows the conventions of the code around it, in its code and in its tests: The refactoring of plus is mixed
with the change of behaviour, the comments are in a generic style unlike the prose of the files, and Pair stands where
the code uses small named types. In the guide the changed table row is left out of alignment and the nested list is
indented by 2 spaces where the file uses 4.

