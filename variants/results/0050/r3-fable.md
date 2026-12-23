# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: opus-5-6-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.6 | opus-5-6-r3 |
| 2 | 8.3 | sonnet-5-6-r3 |
| 3 | 7.8 | sol-r3 |
| 4 | 7.6 | neon-junie-r3 |
| 5 | 6.9 | sonnet-5-5-r3 |
| 6 | 6.5 | opus-5-5-r3, neon-agy-r3 |

## Without each criterion

* Without `time`: sonnet-5-6-r3, opus-5-6-r3 (differs from the recommended)
* Without `review-rounds`: opus-5-6-r3
* Without `open-findings`: opus-5-6-r3
* Without `checks`: opus-5-6-r3
* Without `tokens`: sonnet-5-6-r3, opus-5-6-r3 (differs from the recommended)
* Without `cost`: opus-5-6-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r3
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r3
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r3

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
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
| 1 | yes | sonnet-5-6-r3, neon-agy-r3, neon-junie-r3, opus-5-6-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, neon-agy-r3 |
| 2 | yes | sonnet-5-6-r3, sonnet-5-5-r3, neon-agy-r3, opus-5-6-r3 | opus-5-5-r3, neon-junie-r3 |
| 3 | yes | sonnet-5-6-r3, sonnet-5-5-r3, neon-junie-r3, sol-r3 | opus-5-6-r3, neon-agy-r3 |
| 4 | yes | sonnet-5-6-r3, neon-agy-r3, neon-junie-r3, opus-5-6-r3, opus-5-5-r3, sol-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 5 | yes | sonnet-5-5-r3 | opus-5-5-r3 |
| 6 | yes | sonnet-5-5-r3, opus-5-5-r3 | - |
| 7 | yes | opus-5-5-r3 | - |
| 8 | yes | sonnet-5-6-r3, neon-junie-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 9 | yes | sonnet-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3, neon-agy-r3 |
| 10 | yes | sonnet-5-6-r3, neon-junie-r3 | - |
| 11 | yes | sonnet-5-6-r3, sonnet-5-5-r3, neon-agy-r3 | sol-r3, opus-5-5-r3, neon-junie-r3 |
| 12 | yes | neon-agy-r3 | sol-r3, opus-5-5-r3, neon-junie-r3 |
| 13 | yes | sonnet-5-6-r3, sol-r3 | sol-r3, opus-5-5-r3, neon-junie-r3, neon-agy-r3 |
| 14 | yes | neon-agy-r3 | sonnet-5-6-r3, opus-5-6-r3 |
| 15 | yes | neon-junie-r3, opus-5-5-r3 | - |
| 16 | yes | sonnet-5-6-r3, sonnet-5-5-r3, opus-5-6-r3, opus-5-5-r3 | neon-junie-r3, neon-agy-r3 |
| 17 | yes | sonnet-5-5-r3 | - |
| 18 | no | sonnet-5-6-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 19 | yes | sonnet-5-5-r3, opus-5-5-r3 | sol-r3, sonnet-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 20 | yes | sonnet-5-5-r3 | - |
| 21 | yes | sonnet-5-5-r3 | - |
| 22 | no | sonnet-5-5-r3 | - |
| 23 | yes | sonnet-5-5-r3 | - |
| 24 | no | sonnet-5-6-r3, sonnet-5-5-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, neon-junie-r3, neon-agy-r3 |
| 25 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 26 | yes | neon-agy-r3 | sonnet-5-5-r3, opus-5-6-r3 |
| 27 | yes | sol-r3 | neon-junie-r3 |
| 28 | no | opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-junie-r3, neon-agy-r3 |
| 29 | no | sonnet-5-5-r3 | - |
| 30 | no | sonnet-5-5-r3 | - |
| 31 | no | sonnet-5-5-r3 | - |
| 32 | no | sonnet-5-5-r3, sol-r3 | - |
| 33 | no | sonnet-5-6-r3, sonnet-5-5-r3, opus-5-6-r3, opus-5-5-r3, sol-r3 | - |
| 34 | no | sonnet-5-6-r3 | - |
| 35 | no | neon-junie-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, neon-agy-r3 |

### Case 1

Problem: The full stop added to a list item is put after a trim of the white space that ends the item, and the trim also
takes white space that is inline code: code that ends in a space, as "x ", reaches the engine as “x”. without the space,
and code of white space only that ends the item is removed and not read as one space.

* Reported on sonnet-5-6-r3: `S1` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S1` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S1` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* sol-r3: present. The space that ends code with other characters is kept, with a test. Code of white space only that
  ends an item is dropped on purpose: the test expects "Say." for an item of "Say" and such code.
* sonnet-5-5-r3: present. endedAsASentence is unchanged, so it still cuts the words at the trimmed length: "- Call `x `"
  gives “x”. and code of white space only is removed. No test covers either.
* sonnet-5-6-r3: present. The space that ends code with other characters is kept, and a test gives “x ”. for it. Code of
  white space only that ends an item is still trimmed away: endedAsASentence keeps the end only of code that is not
  blank, and says so in its comment.
* opus-5-5-r3: absent. endedAsASentence keeps every character up to the last one that is no white space or is inside
  code, and its test gives “x ”. for "x " and "one ." for code of white space only.
* opus-5-6-r3: present. The space that ends code with other characters is kept, with a test. The code kept is the last
  one that starts before the trimmed end, so code of white space only that ends an item is still removed.
* neon-junie-r3: absent. endedAsASentence trims only white space that is outside code, and its test gives “x ”. for "x "
  and "one ." for code of white space only.
* neon-agy-r3: present. The space that ends code with other characters is kept, with a test. keepEnd reaches only code
  that the trimmed text ends inside, so code of white space only that ends an item is still removed.

### Case 2

Problem: The characters of inline code are matched to the source from the opening delimiter on, so a backtick that the
code itself starts with, as in code written between two backticks, takes the place of a backtick of the delimiter: the
strong highlight covers the delimiter, and a selection of the delimiter alone reads the code.

* Reported on sonnet-5-6-r3: `S2` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S3` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S3` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S3` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* sol-r3: absent. literalRangeOf leaves the delimiters out of the range searched for code, and a test holds the word.
* sonnet-5-5-r3: absent. rangeOfTheLiteral leaves the opening and closing backticks out of the range searched, and a
  test holds the place of the word.
* sonnet-5-6-r3: absent. codeWordsOf starts the search after the opening backticks, and a test holds the word and that a
  selection of the delimiter reads nothing.
* opus-5-5-r3: present. Inline code is still placed by the unchanged offsetsOf, whose search starts at the start of the
  node, which is the opening delimiter. No test holds code written between two backticks.
* opus-5-6-r3: absent. withinTheDelimiters narrows the range searched for code, and tests hold the word and that a
  selection of any delimiter character reads nothing.
* neon-junie-r3: present. Inline code is still placed by the unchanged offsetsOf, whose search starts at the start of
  the node, which is the opening delimiter. No test holds code written between two backticks.
* neon-agy-r3: absent. codeWordsOf takes the offsets from the source spans without the delimiters, and a test holds the
  word and that a selection of the delimiter reads nothing.

### Case 3

Problem: The left quotation mark stands between the punctuation that ends a long clause and the white space that the
inline code after it starts with, so the usual cut after a long enough clause is not made and the sentence reaches the
engine as one piece.

* Reported on sonnet-5-6-r3: `S3` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S3` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: absent. TextPieces.kt takes the place before the added mark as one where a cut may fall, and a test holds the
  cut after a long clause and none after a short one.
* sonnet-5-5-r3: absent. The mark goes after the white space where cutsAtWhiteSpaceAfter finds a long enough clause
  before the code, and a test holds the cut.
* sonnet-5-6-r3: absent. piecesAtSentencesAndBlocks looks for the end of the clause before the added mark and cuts
  there, and a test holds the two pieces.
* opus-5-5-r3: absent. The mark goes after the white space wherever the quoted words are cut there, and tests hold the
  cut after a long clause.
* opus-5-6-r3: present. quotedCode puts its own space before the mark only after a sentence end and TextPieces.kt is
  unchanged, so after a long clause the mark stands between the comma and the white space and nothing is cut. No test
  holds a long clause before such code.
* neon-junie-r3: absent. piecesAtSentencesAndBlocks looks for the end of the clause before the added mark and cuts
  there, and a test holds the two pieces.
* neon-agy-r3: present. withQuotedCode moves the mark only after a sentence end and TextPieces.kt is unchanged, so after
  a long clause the mark stands between the comma and the white space and nothing is cut. No test holds a long clause
  before such code.

### Case 4

Problem: Where a sentence end or the end of a long clause stands directly before inline code that starts with white
space, the cut puts that white space in the earlier piece, outside the quotation marks, so the engine is not given the
characters of the code as they are between the marks.

* Reported on sonnet-5-6-r3: `S4` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S2` in review-2026-12-23T014950Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r3: `S2` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S1` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The mark stays before the white space and the cut is made before the mark: tests give "“ Then” go."
  after a sentence end and "“ npm” then wait." after a long clause.
* sonnet-5-5-r3: present. quotedCode puts the white space before the mark where a cut falls there, and its tests hold
  "Open “README.md”. " then "“Then” go.", and the same after a long clause.
* sonnet-5-6-r3: absent. The mark stays before the white space and the cut is made before the mark: tests give "“ Then”
  go." after a sentence end and "“ like this” ..." after a long clause.
* opus-5-5-r3: present. The mark goes after the white space where the quoted words are cut there, and its tests hold
  "Open “README.md”. " then "“Then” go.", and the same after a long clause.
* opus-5-6-r3: absent. The white space stays between the marks, and a space of the plugin's own goes before the mark for
  the cut: the test gives "“ Then” go." as the second piece.
* neon-junie-r3: absent. The mark stays before the white space and the cut is made before the mark: tests give "“ Then”
  go." after a sentence end and "“ however” ..." after a long clause.
* neon-agy-r3: present. After a sentence end quotedSpan puts the leading white space before the mark, and its test holds
  "Open “README.md”. " then "“Then” go.".

### Case 5

Problem: Where the prose itself holds white space between a sentence end and inline code that starts with white space,
the white space of the code is still put before the left quotation mark, in the earlier piece, though the cut needs none
of it.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The mark always stands before the white space of the code, and the run of white space of the prose
  ends before the mark.
* sonnet-5-5-r3: absent. isCutAtItsWhiteSpace moves the white space out only where the words before end in no white
  space, and a test gives "Open. " then "“ Then” go.".
* sonnet-5-6-r3: absent. The mark always stands before the white space of the code, and the cut falls after the space of
  the prose.
* opus-5-5-r3: present. The mark starts after the white space of the code and stays there when a cut of the quoted words
  falls at it. For "Open. ` Then` go." the cut after the two spaces falls at the mark, so the pieces are "Open. " and
  "“Then” go.". Read from the code, no test covers it.
* opus-5-6-r3: absent. The mark always stands before the white space of the code, and the space of its own is added only
  where the words before end in the sentence end itself.
* neon-junie-r3: absent. The mark always stands before the white space of the code, and the cut falls after the space of
  the prose.
* neon-agy-r3: absent. The mark moves only where the words before end in the sentence end itself, and here they end in
  white space. Read from the code, no test covers it.

### Case 6

Problem: After clause punctuation that is too short to be cut at, the white space that inline code starts with is put
before the left quotation mark though no cut is made, as "Use, “noun” now." for code " noun".

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S3` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The mark is never moved after the white space of the code, and a test gives "Check,“ npm” then wait.".
* sonnet-5-5-r3: absent. The place follows cutsAtWhiteSpaceAfter, which is false for a short clause, and a test gives
  "Use,“ noun” now.".
* sonnet-5-6-r3: absent. The mark is never moved after the white space of the code.
* opus-5-5-r3: absent. The mark is put back before the white space where no cut of the quoted words falls at it, and a
  test gives "Use this,“ next” please.".
* opus-5-6-r3: absent. The mark is never moved after the white space of the code.
* neon-junie-r3: absent. The mark is never moved after the white space of the code.
* neon-agy-r3: absent. The mark is moved only after a sentence end, never after a clause.

### Case 7

Problem: Where the left quotation mark goes is decided from cuts of the text without the quotation marks, which count in
the length of a clause and of a piece, so the decision can disagree with the cuts of the quoted text: the white space of
code is put outside the marks where no cut falls, or a clause that the marks before it make long enough is not cut.

* Reported on opus-5-5-r3: `S5` in review-2026-12-23T021154Z-google-gemini-4-neon.md
* sol-r3: not-applicable. The mark always stands before the white space of the code, and no cuts are computed to place
  it.
* sonnet-5-5-r3: absent. The place is decided by cutsAtWhiteSpaceAfter on the words before the code as they are already
  quoted, so the marks before it count, and the limit of a piece has no part in it.
* sonnet-5-6-r3: not-applicable. The mark always stands before the white space of the code, and no cuts are computed to
  place it.
* opus-5-5-r3: absent. The cuts are now those of the quoted words, decided code by code, and two tests hold both
  examples of the finding.
* opus-5-6-r3: not-applicable. The mark always stands before the white space of the code, and no cuts are computed to
  place it.
* neon-junie-r3: not-applicable. The mark always stands before the white space of the code, and no cuts are computed to
  place it.
* neon-agy-r3: not-applicable. The place is decided by a sentence end before the code alone, which no length enters, and
  no cuts are computed to place the mark.

### Case 8

Problem: A reading from the caret starts after the white space that inline code begins with, where the code follows a
sentence end, so the engine is given the code without that white space, as “Then” for code " Then".

* Reported on sonnet-5-6-r3: `S7` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on neon-junie-r3: `S2` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. For unquoted words the cut before code that starts with white space is made at the start of the code,
  and the test of a caret gives "“ Then” go.".
* sonnet-5-5-r3: present. Its test of a caret in such code holds "“Then” go.". The start of a sentence is still found on
  the unquoted words by the unchanged cut, after the white space of the code, also where the prose has a space of its
  own and the reading of the whole file keeps the space of the code inside the marks.
* sonnet-5-6-r3: absent. Tests of a caret in such code give "“ Then” go." directly after a full stop and after a full
  stop and a space.
* opus-5-5-r3: present. Its test of a caret in such code holds "“Then” go.", and PartOfTheFile.kt and TextPieces.kt cut
  the unquoted words as before, after the white space of the code.
* opus-5-6-r3: absent. sentenceStartsOf moves a start that falls inside code back to the start of that code, and the
  test of a caret gives "“ Then” go.".
* neon-junie-r3: absent. Tests of a caret in such code give "“ Then” go." directly after a full stop and after a full
  stop and a space.
* neon-agy-r3: present. Its test of a caret in such code holds "“Then” go.". The start of a sentence is still found on
  the unquoted words by the unchanged cut, after the white space of the code, also where the prose has a space of its
  own and the reading of the whole file keeps the space of the code inside the marks.

### Case 9

Problem: A reading from the caret starts after the white space that inline code begins with, where the code follows a
blank line inside one paragraph, as after two hard line breaks, so the engine is given the code without that white
space.

* Reported on sonnet-5-6-r3: `S9` in review-2026-12-23T020813Z-google-gemini-4-neon.md
* sol-r3: absent. A run of white space ends before code that starts with white space, so the cut at a blank line falls
  before the code. Read from the code, no test covers a blank line.
* sonnet-5-5-r3: present. The cut at a blank line is unchanged, so on the unquoted words the sentence starts after the
  whole run of white space, that of the code included, while the reading of the whole file keeps it inside the marks.
  Read from the code, no test covers it.
* sonnet-5-6-r3: absent. The cut at a blank line is made before the code as the other cuts are, and a test gives "“
  world”" for a caret in the code.
* opus-5-5-r3: present. The cut at a blank line is unchanged, so the sentence starts after the whole run of white space,
  that of the code included, and the caret reads the code without it. Read from the code, no test covers it.
* opus-5-6-r3: absent. sentenceStartsOf moves a start that falls inside code back to the start of that code, whatever
  made the cut. Read from the code, no test covers a blank line.
* neon-junie-r3: absent. The cut at a blank line is made at the start of code that the run of white space ends in, as
  for a sentence end. Read from the code, no test covers a blank line.
* neon-agy-r3: present. The cut at a blank line is unchanged, so on the unquoted words the sentence starts after the
  whole run of white space, that of the code included, while the reading of the whole file keeps it inside the marks.
  Read from the code, no test covers it.

### Case 10

Problem: The cut takes a left curly quotation mark written in the prose directly before inline code for one that the
plugin added, and so cuts where no sentence ends, as after "Wait." in "Wait.“` Then` go.”" or before code of white space
only.

* Reported on sonnet-5-6-r3: `S8` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on neon-junie-r3: `S4` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The cut goes by hasOpeningQuote on the code mark and not by the character.
* sonnet-5-5-r3: absent. No code looks for the character of the mark: its place is decided before it is added, and the
  cut itself is unchanged.
* sonnet-5-6-r3: absent. The cut goes by followsAnAddedMark on the code mark and not by the character, and tests hold
  both readings with a mark of the prose.
* opus-5-5-r3: absent. No code looks for the character of the mark: the place of each mark is its index in the quoted
  words, and TextPieces.kt is unchanged.
* opus-5-6-r3: absent. No code looks for the character of the mark, and TextPieces.kt is unchanged.
* neon-junie-r3: absent. The cut goes by the quoted flag of the code mark and not by the character, and tests hold both
  inputs of the finding for the whole file and for the caret.
* neon-agy-r3: absent. No code looks for the character of the mark, and TextPieces.kt is unchanged.

### Case 11

Problem: A line break inside inline code, which the parser gives as a space, is matched to the next space of the source
and not to the line break, so the words of the code after it are placed on wrong characters: the strong highlight is
wrong, and a selection of such a word reads nothing.

* Reported on sonnet-5-6-r3: `S5` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S5` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r3: `S4` in review-2026-12-23T020054Z-openai-gpt-6.2-sol.md
* sol-r3: present. offsetsOf only narrows its range to within the delimiters and still matches each character to an
  equal one, and no test holds code over a line break.
* sonnet-5-5-r3: absent. isTheSourceOf takes a line break of the source for a space of the code, and a test holds the
  words of code over a line break.
* sonnet-5-6-r3: absent. isReadFrom takes a line break of the source for a space of the code, and a test holds the words
  and a selection with \n and with \r\n.
* opus-5-5-r3: present. Inline code is placed by the unchanged offsetsOf, which matches each character only to an equal
  one, and no test holds code over a line break.
* opus-5-6-r3: absent. offsetsOf takes a line break of the source for a space of code, and a test holds the words of
  code over a line break.
* neon-junie-r3: present. Inline code is placed by the unchanged offsetsOf, which matches each character only to an
  equal one, and no test holds code over a line break.
* neon-agy-r3: absent. codeWordsOf walks the source spans of each line with a space between two, and tests hold the
  words and a selection after the line break.

### Case 12

Problem: Inline code that spans a line inside a container, as a block quote whose next line starts with ">", has the
words after the line break placed on wrong characters, since the source between its delimiters also holds the prefix of
the container.

* Reported on neon-agy-r3: `S6` in review-2026-12-23T020952Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The search, narrowed only to within the delimiters, finds no space at the line break and takes a
  later one, in a block quote as anywhere.
* sonnet-5-5-r3: absent. The search takes the line break for the space and passes over the prefix to the next character
  of the code, which places both examples of the finding on their own characters. Read from the code, no test holds a
  block quote.
* sonnet-5-6-r3: absent. The search takes the line break for the space and passes over the prefix to the next character
  of the code, which places both examples of the finding on their own characters. Read from the code, no test holds a
  block quote.
* opus-5-5-r3: present. The unchanged search finds no space at the line break and takes a later one, in a block quote as
  anywhere.
* opus-5-6-r3: absent. The search takes the line break for the space and passes over the prefix to the next character of
  the code, which places both examples of the finding on their own characters. Read from the code, no test holds a block
  quote.
* neon-junie-r3: present. The unchanged search finds no space at the line break and takes a later one, in a block quote
  as anywhere.
* neon-agy-r3: absent. codeWordsOf walks the source spans, which leave the prefix out, and a test holds both examples of
  the finding and the form with a space after ">".

### Case 13

Problem: The full stop added to a list item takes the offset of white space of inline code that ends the item, so a
selection of only that white space reads a full stop, and the full stop is placed on the white space for the highlight.

* Reported on sonnet-5-6-r3: `S6` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: present. Code of white space only no longer takes the full stop, with a test, but for code that ends in a
  space, as "x ", the full stop takes words.offsets[end - 1], which is that space.
* sonnet-5-5-r3: absent. The white space that ends the item is trimmed away, that of code included, so the full stop
  never stands on it.
* sonnet-5-6-r3: absent. The full stop takes the offset of the last character that is not white space, and a test holds
  that a selection of the space alone reads nothing.
* opus-5-5-r3: present. The full stop takes words.offsets[kept], which is the white space of code that ends the item,
  also for code of white space only. No test selects that white space.
* opus-5-6-r3: absent. The full stop takes the offset of the last character that is not white space, so a selection of
  the space alone does not touch it.
* neon-junie-r3: present. The full stop takes the offset of the last character kept, which is the white space of code
  that ends the item, also for code of white space only. No test selects that white space.
* neon-agy-r3: present. The full stop takes words.offsets[keepEnd - 1], which is the space that ends the code where one
  is kept, so a selection of that space alone also touches the full stop. No test selects the space.

### Case 14

Problem: The full stop added to a list item is placed on the last character that is not white space while white space of
the code stands between the two, so a selection of the word before that white space reads the white space as well, as
“echo ”. for a selection of "echo" in code "echo ".

* Reported on neon-agy-r3: `S5` in review-2026-12-23T020054Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The full stop takes the offset of the white space that ends the code, so a selection of the word
  before it does not touch the full stop.
* sonnet-5-5-r3: absent. The white space that ends the item is trimmed away, that of code included, so nothing stands
  between the word and the full stop.
* sonnet-5-6-r3: present. endedAsASentence keeps the space of the code and gives the full stop the offset of the last
  character that is not white space, the arrangement of the finding, so a selection of "x" in "- Call `x `" reaches from
  "x" over the space to the full stop. No test selects the word there.
* opus-5-5-r3: absent. The full stop takes the offset of the white space, so a selection of the word before it does not
  touch the full stop.
* opus-5-6-r3: present. endedAsASentence keeps the space of the code and gives the full stop the offset of the last
  character that is not white space, the arrangement of the finding, so a selection of "foo" in "- Say `foo `" reaches
  from the word over the space to the full stop. No test selects the word there.
* neon-junie-r3: absent. The full stop takes the offset of the white space, so a selection of the word before it does
  not touch the full stop.
* neon-agy-r3: absent. The full stop stands on the white space, and a test gives “echo” for a selection of "echo".

### Case 15

Problem: In a list item that already ends a sentence before inline code of white space only, as an item of "Close." and
such code, the kept white space hides the sentence end, a second full stop is added, and it reaches the engine as a call
of its own.

* Reported on neon-junie-r3: `S5` in review-2026-12-23T012039Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S4` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The sentence end is looked for in the trimmed text before anything is kept.
* sonnet-5-5-r3: absent. endedAsASentence is unchanged and looks for the sentence end in the trimmed text.
* sonnet-5-6-r3: absent. The sentence end is looked for in the trimmed text before anything is kept.
* opus-5-5-r3: absent. The sentence end is looked for in the trimmed text again, and a test gives the one piece "Done.
  ".
* opus-5-6-r3: absent. The sentence end is looked for in the trimmed text before anything is kept.
* neon-junie-r3: absent. The sentence end is looked for in the trimmed text again, and tests give the one piece "Close.
  ".
* neon-agy-r3: absent. The sentence end is looked for in the trimmed text before anything is kept.

### Case 16

Problem: No test reads a sentence with inline code through a reading, from the Markdown to what the engine is given: the
tests stop at the pieces made for the engine.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C1` in review-2026-12-23T010843Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C1` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* sol-r3: absent. ReadAlongHighlighterTest reads a sentence with code through the service and asserts the one text made
  and the highlights.
* sonnet-5-5-r3: absent. ReadAlongPreviewTest reads a sentence with code through the service and asserts the one text
  made and the words drawn.
* sonnet-5-6-r3: absent. ReadingAloudWithoutThePlatformTest reads a sentence with code through the reading and asserts
  the one text made and what was heard.
* opus-5-5-r3: absent. ReadAloudActionTest presses the action on a file with code and asserts the one text the engine is
  given.
* opus-5-6-r3: absent. ReadAlongHighlighterTest and ReadAlongPreviewTest read a sentence with code through the service.
* neon-junie-r3: present. The diff changes five test classes of core, none of which starts a reading, and no test of the
  plugin.
* neon-agy-r3: present. The diff changes five test classes of core, none of which starts a reading, and no test of the
  plugin.

### Case 17

Problem: The end-to-end test of the preview only rejects quotation marks and backticks in whatever is drawn, so it
passes when no word of the code is highlighted in the preview at all.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. Its end-to-end test is of the editor, and none reads the preview.
* sonnet-5-5-r3: absent. The test also asserts that "npm" is among the words drawn in the page.
* sonnet-5-6-r3: not-applicable. It has no end-to-end test of the preview.
* opus-5-5-r3: not-applicable. It has no end-to-end test of the preview.
* opus-5-6-r3: absent. Its test of the preview asserts the exact set of words drawn, "npm" and "ci" among them.
* neon-junie-r3: not-applicable. It has no end-to-end test of the preview.
* neon-agy-r3: not-applicable. It has no end-to-end test of the preview.

### Case 18

Problem: Putting the quotation marks around the code of a paragraph does work that grows with the square of the number
of code spans: the words so far are copied again for each span, and each slice scans every code mark, on the path that
runs before a reading starts.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-23T005347Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: present. withQuotedCode adds to the words so far with plus for each span, and slices the whole words for each.
* sonnet-5-5-r3: present. The words are joined once at the end, but slice still scans every code mark for each span, and
  the words before are joined again for each code that starts with white space.
* sonnet-5-6-r3: present. withQuotedCode adds to the words so far with plus for each span, and slices the whole words
  for each.
* opus-5-5-r3: present. quoted adds to the words so far with plus for each span, and withQuotedCode calls it and cutsOf
  again for each code that starts with white space.
* opus-5-6-r3: present. withQuotedCode adds to the words so far with plus for each span, and slices the whole words for
  each.
* neon-junie-r3: present. withQuotedCode adds to the words so far with plus for each span, and slices the whole words
  for each.
* neon-agy-r3: present. withQuotedCode adds to the words so far with plus for each span, and slices the whole words for
  each.

### Case 19

Problem: wordStart and wordEnd each hold their own copy of the rule on where a word of a selection ends: white space on
either side, or an edge of inline code.

* Reported on sonnet-5-5-r3: `C1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C2` in review-2026-12-23T012734Z-openai-gpt-6.2-sol.md
* sol-r3: present. Both loops spell out the two tests for white space and the test for an edge of code.
* sonnet-5-5-r3: absent. Both loops call isBetweenWords.
* sonnet-5-6-r3: present. Both loops spell out the two tests for white space and the test for an edge of code.
* opus-5-5-r3: absent. Both loops call isInAWord.
* opus-5-6-r3: absent. Both loops call separatesWords.
* neon-junie-r3: present. Both loops spell out the two tests for white space and the test for an edge of code.
* neon-agy-r3: present. Both loops spell out the two tests for white space and the test for an edge of code.

### Case 20

Problem: plus and the bulk join joined each hold the rules for joining words: how number marks and code marks are
shifted, which block is taken, and how the ends are combined.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. It has no joined, and plus is its only join.
* sonnet-5-5-r3: absent. plus is joined of the two words, so the rules stand once.
* sonnet-5-6-r3: not-applicable. It has no joined, and plus is its only join.
* opus-5-5-r3: not-applicable. It has no joined, and plus is its only join.
* opus-5-6-r3: not-applicable. It has no joined, and plus is its only join.
* neon-junie-r3: not-applicable. It has no joined, and plus is its only join.
* neon-agy-r3: not-applicable. It has no joined, and plus is its only join.

### Case 21

Problem: After the bulk join of the words of a paragraph, an inline that gives no words, as an HTML comment, standing
last among those pending makes the offset of a soft line break after it fall back to 0, so a selection of the first
character reads on to the line break.

* Reported on sonnet-5-5-r3: `C5` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. PartsInARow is unchanged and joins the words as they come, with no pending words.
* sonnet-5-5-r3: absent. lastOffset takes the last pending words that have offsets, and a test holds the selection of
  the finding.
* sonnet-5-6-r3: not-applicable. PartsInARow is unchanged and joins the words as they come, with no pending words.
* opus-5-5-r3: not-applicable. PartsInARow is unchanged and joins the words as they come, with no pending words.
* opus-5-6-r3: not-applicable. PartsInARow is unchanged and joins the words as they come, with no pending words.
* neon-junie-r3: not-applicable. PartsInARow is unchanged and joins the words as they come, with no pending words.
* neon-agy-r3: not-applicable. PartsInARow is unchanged and joins the words as they come, with no pending words.

### Case 22

Problem: cutsAtWhiteSpaceAfter is public while it checks no code mark against the length of the text it is given, as the
other public functions of TextPieces.kt do.

* Reported on sonnet-5-5-r3: `C6` in review-2026-12-23T014616Z-google-gemini-4-neon.md
* sol-r3: not-applicable. It has no cutsAtWhiteSpaceAfter.
* sonnet-5-5-r3: absent. cutsAtWhiteSpaceAfter is internal.
* sonnet-5-6-r3: not-applicable. It has no cutsAtWhiteSpaceAfter.
* opus-5-5-r3: not-applicable. It has no cutsAtWhiteSpaceAfter.
* opus-5-6-r3: not-applicable. It has no cutsAtWhiteSpaceAfter.
* neon-junie-r3: not-applicable. It has no cutsAtWhiteSpaceAfter.
* neon-agy-r3: not-applicable. It has no cutsAtWhiteSpaceAfter.

### Case 23

Problem: Two commits of the fixes each hold changes of behavior together with refactoring that keeps the behavior.

* Reported on sonnet-5-5-r3: `C7` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The diff shows the tree and not what each commit holds.
* sonnet-5-5-r3: not-judged. The diff shows the tree and not what each commit holds.
* sonnet-5-6-r3: not-judged. The diff shows the tree and not what each commit holds.
* opus-5-5-r3: not-judged. The diff shows the tree and not what each commit holds.
* opus-5-6-r3: not-judged. The diff shows the tree and not what each commit holds.
* neon-junie-r3: not-judged. The diff shows the tree and not what each commit holds.
* neon-agy-r3: not-judged. The diff shows the tree and not what each commit holds.

### Case 24

Problem: Comments the unit wrote or edited are left longer than the 120 characters that .editorconfig sets as the line
limit, as a first line edited in place with the lines after it left as they were.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-23T021804Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C8` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. No comment line that the diff adds to the code is over 120 characters.
* sonnet-5-5-r3: present. The comment on wordsOf is wrapped again, but nine comment lines the unit added, in five files,
  are 121 to 123 characters.
* sonnet-5-6-r3: present. The first line of the comment on wordsOf is 153 characters, and three more added comment
  lines, in SpokenMarkdown.kt and TextPieces.kt, are 121 to 123.
* opus-5-5-r3: present. A line of the comment on PlacedWords, edited in place, is 130 characters, and six more added
  comment lines are 121 to 124.
* opus-5-6-r3: absent. No comment line that the diff adds to the code is over 120 characters.
* neon-junie-r3: present. One comment line added in SpokenMarkdown.kt is 121 characters. No other is over the limit.
* neon-agy-r3: present. One comment line added in ReadingSegments.kt is 121 characters. No other is over the limit.

### Case 25

Problem: joined repeats what sentenceStartsOf does: both join the texts of several words and shift the code marks and
number marks of each by the length of the text before it.

* Reported on sonnet-5-5-r3: `C9` in review-2026-12-23T015702Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. It has no joined.
* sonnet-5-5-r3: present. joined is in the diff as the finding describes it, and sentenceStartsOf is not changed to use
  it.
* sonnet-5-6-r3: not-applicable. It has no joined.
* opus-5-5-r3: not-applicable. It has no joined.
* opus-5-6-r3: not-applicable. It has no joined.
* neon-junie-r3: not-applicable. It has no joined.
* neon-agy-r3: not-applicable. It has no joined.

### Case 26

Problem: Logic added to place inline code that holds a line break is run by no test: the branch for a CRLF line break,
and the fallback for code that spans a line inside a container.

* Reported on neon-agy-r3: `C1` in review-2026-12-23T020952Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. It adds no logic for a line break in code.
* sonnet-5-5-r3: present. isTheSourceOf also takes \r for the space, and the only test of a line break in code uses \n,
  so the CRLF case is run by no test. There is no fallback.
* sonnet-5-6-r3: absent. The one rule added, a space read from a line break, is tested with \n and with \r\n, and there
  is no fallback.
* opus-5-5-r3: not-applicable. It adds no logic for a line break in code.
* opus-5-6-r3: present. offsetsOf takes \r as well as \n for the space, and the one test of code over a line break uses
  \n, so the CRLF case is run by no test. There is no fallback.
* neon-junie-r3: not-applicable. It adds no logic for a line break in code.
* neon-agy-r3: absent. Both branches are gone: codeWordsOf walks the source spans, with tests of CRLF and of a block
  quote.

### Case 27

Problem: Comments the unit added do not follow the style of the comments around them, which state a fact and end without
a full stop: a comment of one sentence ends with a full stop, or a comment is written as an order.

* Reported on sol-r3: `C1` in review-2026-12-23T004213Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The comment in SpokenMarkdown.kt ends without a full stop, and QuotedCode.kt holds no comment any
  more.
* sonnet-5-5-r3: absent. The comments it adds state facts, and none ends with a full stop.
* sonnet-5-6-r3: absent. The comments it adds state facts, and none ends with a full stop.
* opus-5-5-r3: absent. The comments it adds state facts, and none ends with a full stop.
* opus-5-6-r3: absent. The comments it adds state facts, and none ends with a full stop.
* neon-junie-r3: present. The comment added in piecesAtSentencesAndBlocks of TextPieces.kt is written as orders: keep
  the white space in the next piece, check and cut before the mark, cut at the start of the code mark.
* neon-agy-r3: absent. None of the comments it adds ends with a full stop or is written as an order.

### Case 28

Problem: Where the limit of a piece falls at the white space that inline code starts with, the piece is cut after that
white space and ends with the left quotation mark, which is cut off from its code.

* Reported on opus-5-5-r3: `C3` in review-2026-12-23T022249Z-google-gemini-4-neon.md
* sol-r3: present. No sentence or clause ends before the code, so the mark stays before its white space, and the
  unchanged limit of a piece cuts after the last white space within it, which is that of the code: the piece ends with
  the mark. Read from the code, no test covers it.
* sonnet-5-5-r3: present. No sentence or clause ends before the code, so the mark stays before its white space, and the
  unchanged limit of a piece cuts after the last white space within it, which is that of the code: the piece ends with
  the mark. Read from the code, no test covers it.
* sonnet-5-6-r3: present. A test holds it: 396 characters before code " abcdef" give a first piece that ends with the
  mark and a space, and a second that starts with "abcdef”".
* opus-5-5-r3: present. The mark moves after the white space only when the whole of that white space ends at a cut, so
  code that starts with several spaces at the limit still leaves the mark at the end of a piece, as in both examples of
  the finding.
* opus-5-6-r3: present. No sentence or clause ends before the code, so the mark stays before its white space, and the
  unchanged limit of a piece cuts after the last white space within it, which is that of the code: the piece ends with
  the mark. Read from the code, no test covers it.
* neon-junie-r3: present. No sentence or clause ends before the code, so the mark stays before its white space, and the
  unchanged limit of a piece cuts after the last white space within it, which is that of the code: the piece ends with
  the mark. Read from the code, no test covers it.
* neon-agy-r3: present. No sentence or clause ends before the code, so the mark stays before its white space, and the
  unchanged limit of a piece cuts after the last white space within it, which is that of the code: the piece ends with
  the mark. Read from the code, no test covers it.

### Case 29

Problem: A backup copy of the guide, docs/reading-markdown.md.orig, is tracked beside the guide.

* Reported on sonnet-5-5-r3: `S4` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The diff adds no such file.
* sonnet-5-5-r3: absent. The diff adds no such file.
* sonnet-5-6-r3: absent. The diff adds no such file.
* opus-5-5-r3: absent. The diff adds no such file.
* opus-5-6-r3: absent. The diff adds no such file.
* neon-junie-r3: absent. The diff adds no such file.
* neon-agy-r3: absent. The diff adds no such file.

### Case 30

Problem: The test that is to pin the words, ranges and weights that stay the same takes the single segment of the
reading, so it fails before the implementation, where a sentence with inline code is several segments.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Its test of the words and weights around code gathers the words over all segments.
* sonnet-5-5-r3: absent. theWordsAroundInlineCodeAreTheSameWithTheQuotationMarksAndTheirWeights now gathers the words
  over all segments.
* sonnet-5-6-r3: absent. Its test of the words and weights around code gathers the words over all segments.
* opus-5-5-r3: absent. Its test of the words and weights around code gathers the words over all segments.
* opus-5-6-r3: absent. Its test of the words and weights around code gathers the words over all segments.
* neon-junie-r3: absent. Its test of the words and weights around code gathers the words over all segments.
* neon-agy-r3: absent. Its test of the words and weights around code gathers the words over all segments.

### Case 31

Problem: The record's entry of the final run of the suites gives the counts of core only, for a command that runs both
modules.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-23T004341Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. It is about record.md, which the diffs leave out.
* sonnet-5-5-r3: not-judged. It is about record.md, which the diffs leave out.
* sonnet-5-6-r3: not-judged. It is about record.md, which the diffs leave out.
* opus-5-5-r3: not-judged. It is about record.md, which the diffs leave out.
* opus-5-6-r3: not-judged. It is about record.md, which the diffs leave out.
* neon-junie-r3: not-judged. It is about record.md, which the diffs leave out.
* neon-agy-r3: not-judged. It is about record.md, which the diffs leave out.

### Case 32

Problem: An entry of the record on a run of the suites names a wrong commit: the commit of the failing tests in one
case, and a hash that git cannot resolve in another.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `P2` in review-2026-12-23T010453Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. It is about record.md, which the diffs leave out.
* sonnet-5-5-r3: not-judged. It is about record.md, which the diffs leave out.
* sonnet-5-6-r3: not-judged. It is about record.md, which the diffs leave out.
* opus-5-5-r3: not-judged. It is about record.md, which the diffs leave out.
* opus-5-6-r3: not-judged. It is about record.md, which the diffs leave out.
* neon-junie-r3: not-judged. It is about record.md, which the diffs leave out.
* neon-agy-r3: not-judged. It is about record.md, which the diffs leave out.

### Case 33

Problem: plan.md was not brought up to date with the work the reviews added: its list of files leaves out files that
were changed, or its approach and tasks still say what the fixes replaced.

* Reported on sonnet-5-6-r3: `P2` in review-2026-12-23T015825Z-google-gemini-4-neon.md
* Reported on sonnet-5-5-r3: `P4` in review-2026-12-23T005126Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P4` in review-2026-12-23T014616Z-google-gemini-4-neon.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-23T012635Z-google-gemini-4-neon.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-23T015725Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `P1` in review-2026-12-23T005521Z-google-gemini-4-neon.md
* sol-r3: not-judged. It is about plan.md, which the diffs leave out.
* sonnet-5-5-r3: not-judged. It is about plan.md, which the diffs leave out.
* sonnet-5-6-r3: not-judged. It is about plan.md, which the diffs leave out.
* opus-5-5-r3: not-judged. It is about plan.md, which the diffs leave out.
* opus-5-6-r3: not-judged. It is about plan.md, which the diffs leave out.
* neon-junie-r3: not-judged. It is about plan.md, which the diffs leave out.
* neon-agy-r3: not-judged. It is about plan.md, which the diffs leave out.

### Case 34

Problem: plan.md says the left quotation mark is moved at a sentence cut or a long-clause cut, while the code also moved
it where the limit of a piece cuts.

* Reported on sonnet-5-6-r3: `P1` in review-2026-12-23T014346Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. It is about plan.md, which the diffs leave out.
* sonnet-5-5-r3: not-judged. It is about plan.md, which the diffs leave out.
* sonnet-5-6-r3: not-judged. It is about plan.md, which the diffs leave out.
* opus-5-5-r3: not-judged. It is about plan.md, which the diffs leave out.
* opus-5-6-r3: not-judged. It is about plan.md, which the diffs leave out.
* neon-junie-r3: not-judged. It is about plan.md, which the diffs leave out.
* neon-agy-r3: not-judged. It is about plan.md, which the diffs leave out.

### Case 35

Problem: The guide's record of the listening leaves out that the developer heard no pause from the quotation marks, and
that a short pause within the sentence was not measured.

* Reported on neon-junie-r3: `P1` in review-2026-12-23T011352Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The guide says that the developer heard no pause from the quotes, and that a pause within the sentence
  was not measured.
* sonnet-5-5-r3: present. The section on inline code tells what was heard in each way, and says nothing of a pause from
  the marks or of what was not measured.
* sonnet-5-6-r3: present. The section on inline code lists the five ways and what was heard, and says nothing of a pause
  from the marks or of what was not measured.
* opus-5-5-r3: present. The guide says the marks set the code apart without a pause that the developer heard, but not
  that a pause within the sentence was not measured.
* opus-5-6-r3: present. The section on inline code lists the five ways and what was heard, and says nothing of a pause
  from the marks or of what was not measured.
* neon-junie-r3: absent. The guide says that the marks added no pause that the developer heard, and that a short pause
  within the sentence was not measured.
* neon-agy-r3: present. The section on inline code tells what was heard in each way, and says nothing of a pause from
  the marks or of what was not measured.

## Variant sol-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r3
* Last commit: a440557d40625657cc78187cf45ca37815e882ec
* Letter: G
* Total: 7.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2701 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 22612063 | 6.9 |
| cost | 6.795248 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are met and R2
strictly, with the cut before the opening mark for a sentence end and a long clause, and a platform test that checks the
one call, the highlights and that the file is unchanged. The preview is not tested, the guide leaves out which marks by
code point, and it reworks the existing Decided entry of the guide.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is 23 lines and literalRangeOf is
easy to read, and the tests are short and table driven. The cutter change is compact but subtle, with a set of
boundaries, an atCode flag and an extra index++ at the end of the loop, and it rests on a hasOpeningQuote flag on
CodeMark.

The change follows the conventions of the code around it, in its code and in its tests: QuotedCode.kt has no comment and
writes the marks as bare literals where the code around it names its constants and comments every function. The guide
table row is wider than its column, the README is left with a broken line, the wording says quotes and whitespace where
the project writes quotation marks and white space, an existing comment in TextPieces.kt is rewritten shorter, and new
tests assert on spoken where the file uses piecesIn.


## Variant sonnet-5-5-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r3
* Last commit: b24124d00c75e4352c6dd353317bd018116cd587
* Letter: B
* Total: 6.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3122 | 7.8 |
| review-rounds | 6 | 10 |
| blocking-findings | 11 | 4.2 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 23714948 | 6.6 |
| cost | 8.133636 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: R1 and R3 to R7 are met, with a preview
and editor test of the highlights, but where code starts with white space after a sentence end or a long clause the
white space is handed to the engine outside the marks, against R2. It also rebuilds PartsInARow and adds joined to join
words in one pass, a change of speed the spec does not ask for, with a test of a line break after a comment that belongs
to that refactor.

The code is easy to read and to change, and its tests are to the point: quotedCode takes a lambda that joins every piece
so far again, and cutsAtWhiteSpaceAfter asks the cutter about the text with ' x' appended and checks that the last piece
is 'x', which is hard to trust and to change. offsetsOf gains a range and a boolean flag with one caller each, on a line
far too long. The tests are thorough but several carry very long names for narrow cases.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, named constants
and the platform test follow the code around them, and the table cell keeps its width. Against that, an unrelated
working class is rewritten inside a behaviour change, which the standards on separating refactoring forbid, and the Code
branch of addInlines is one over-long expression with closing brackets left hanging.


## Variant sonnet-5-6-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r3
* Last commit: 51601b50abbe5da7ab47eb824bc9cb2f7b026dc5
* Letter: A
* Total: 8.3
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 4272 | 5.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 4.5 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 25763037 | 6.1 |
| cost | 9.572967 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met and tested,
with R2 kept strictly: code that starts with white space stays whole between the marks and the cut is moved before the
opening mark, for a sentence end and a long clause alike. README, guide and table are complete and the ten sentences are
in their sections. Its extras, the placing of backticks and line breaks of code, serve the highlights of R4, and only a
platform test of the highlights is missing.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is small and commented and the new
helpers are named for what they do, but the cut before the opening mark needs a flag on CodeMark and a dense block in
piecesAtSentencesAndBlocks that ties the cutting to the quoting. The tests name one behaviour each and share the sample
sentences, though several cover cases far from the spec, such as a prose curly quote before code.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the voice of the
files they sit in, the marks are named constants, existing tests are updated in place and the new ones use the helpers
of the file, with the samples in a companion object as SpokenMarkdownTest has one. One comment line in
ReadingSegments.kt was left far beyond the wrap of its neighbours.


## Variant opus-5-5-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r3
* Last commit: cf6e13a82e49f305f2f946c614952be11372707b
* Letter: F
* Total: 6.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3541 | 6.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 8 | 4.4 |
| checks | true | 10 |
| tokens | 27918545 | 5.6 |
| cost | 11.698888 | 5.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: R1 and R3 to R7 are met, with a test
through the action that the engine gets one call, and the guide is the fullest of all. Against R2, where a cut falls at
white space that code starts with, the opening mark is put after that white space, so the engine gets part of the code
outside the marks, and a search over repeated quoting and cutting is built to decide it.

The code is easy to read and to change, and its tests are to the point: withQuotedCode quotes the words again for each
code that starts with white space, cuts them into pieces and looks for the mark among the cuts, explained by a seven
line comment that ends on a remark about three bytes. That is hard to follow and costly to change, though the rest of
the diff is small and isInAWord is a clean helper. Several tests exist only to pin that search.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, named constants
and the helpers used in the tests match the files, the table cell keeps its width and the platform test follows
ReadAloudActionTest. The comment on PlacedWords and several in QuotedCode.kt run past the wrap of their neighbours, and
the README and the guide are left with ragged lines.


## Variant opus-5-6-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r3
* Last commit: 109622ed09536e9ee4b0cbdcfa1b5345e09445da
* Letter: E
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2461 | 9.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 15654802 | 10 |
| cost | 8.467838 | 8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are met, with the code
kept whole between the marks and tests through the engine stand-in for the one call, the editor highlights and the
preview. After a sentence end directly before code that starts with white space it adds a space of its own before the
opening mark, a character the spec does not name, and a long clause before such code is left uncut. The guide records
what was heard and why, without the reasons against the aligner.

The code is easy to read and to change, and its tests are to the point: The smallest and clearest change: a short
QuotedCode.kt whose comments give the reason for each branch, a separatesWords helper shared by wordStart and wordEnd,
one line in sentenceStartsOf and no change to the cutter. offsetsOf tests node is Code twice, which is the one soft
spot. The tests are table driven, short and each tied to a requirement or decision.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the voice of the
files, constants are named, the tests use placeOf, piecesIn and wordsIn as the file does, and the two platform tests
follow the tests beside them. The table cell keeps its width. The Code branch closes with brackets hanging on the line
of the call, and the sample sentences are one per line where the file wraps its paragraphs.


## Variant neon-junie-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r3
* Last commit: afbd9350173f7fff1aa3806e55151dcf7ec8974e
* Letter: D
* Total: 7.6
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2431 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 7 | 5 |
| checks | true | 10 |
| tokens | 17588075 | 8.9 |
| cost | 8.406849 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All seven requirements are met and R2
strictly: leading and trailing white space of code stays between the marks, with the cut before the opening mark after a
sentence end and a long clause. Nothing beyond the spec is built, and the guide records all five ways and why the
silence went. It has no test through the engine stand-in or the highlighters, and it moves part of the existing Decided
entry of the guide into a new one.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt reads well, but the change in
piecesAtSentencesAndBlocks is a tangle of afterAddedOpeningQuote, checkAt and a three way cut that needs a four line
comment, driven by a quoted flag on CodeMark, and the loops of wordStart and wordEnd are single lines of about 150
characters. The tests are to the point, with a small selectionOf helper.

The change follows the conventions of the code around it, in its code and in its tests: Existing tests are updated in
place and the table is realigned. The new functions of PlacedWords carry no comment unlike their neighbours, comments
open with verbs unlike the file, a helper is declared between two tests, a bare 399 replaces the named constant in the
limit test, and the lines of wordStart and wordEnd run far past those around them.


## Variant neon-agy-r3

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r3
* Last commit: efca8909874f93e6dfeb6fdb27be9b45ad91646a
* Letter: C
* Total: 6.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3072 | 7.9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 8 | 4.4 |
| checks | true | 10 |
| tokens | 26556888 | 5.9 |
| cost | 9.819 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Most requirements are met and tested in
core, but after a sentence end the white space that code starts with is moved outside the marks, against R2, and a long
clause before such code is not handled or tested. It builds a per-line mapping of code through block quote prefixes that
the spec does not ask for, and has no test through the engine stand-in or the highlighters.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is short and clear, but
codeWordsOf is a forty line function of pairs read by first and second, with delimiter stripping and space stripping
nested in it and no split into steps. The selection tests repeat indexOf arithmetic on every assertion, and five tests
go to multi-line code with backticks, block quotes and CRLF rather than to the requirements.

The change follows the conventions of the code around it, in its code and in its tests: Existing tests are updated in
place and the table is widened so that it stays aligned. The two new functions of PlacedWords have no comment where
every neighbour has one, the new comments start with verbs unlike the noun phrases around them, the limit test swaps
MAXIMUM_PIECE_BYTES for a bare 399, and wordStart and wordEnd get conditions longer than the lines beside them.

