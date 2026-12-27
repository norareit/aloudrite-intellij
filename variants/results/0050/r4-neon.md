# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sonnet-5-6-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.3 | sonnet-5-6-r4 |
| 2 | 8.6 | neon-junie-r4 |
| 3 | 8.4 | opus-5-5-r4 |
| 4 | 8.3 | neon-agy-r4 |
| 5 | 7.8 | sonnet-5-5-r4, opus-5-6-r4 |
| 7 | 7.5 | sol-r4 |

## Without each criterion

* Without `time`: sonnet-5-6-r4
* Without `review-rounds`: sonnet-5-6-r4
* Without `open-findings`: sonnet-5-6-r4
* Without `checks`: sonnet-5-6-r4
* Without `tokens`: sonnet-5-6-r4
* Without `cost`: sonnet-5-6-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r4
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r4

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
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
| 1 | yes | opus-5-5-r4, sonnet-5-6-r4, sol-r4, opus-5-6-r4, neon-junie-r4 | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, neon-agy-r4 |
| 2 | yes | opus-5-5-r4, sol-r4, sonnet-5-5-r4, neon-agy-r4 | sol-r4, opus-5-6-r4 |
| 3 | yes | opus-5-5-r4, sonnet-5-5-r4 | - |
| 4 | yes | opus-5-5-r4, sonnet-5-5-r4 | - |
| 5 | yes | opus-5-5-r4 | - |
| 6 | yes | sonnet-5-6-r4, neon-junie-r4 | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, neon-agy-r4 |
| 7 | yes | sonnet-5-6-r4, neon-junie-r4 | - |
| 8 | yes | opus-5-5-r4, sonnet-5-6-r4, sol-r4, sonnet-5-5-r4, opus-5-6-r4, neon-agy-r4, neon-junie-r4 | sonnet-5-5-r4 |
| 9 | yes | opus-5-5-r4, sonnet-5-5-r4, neon-agy-r4 | - |
| 10 | yes | sonnet-5-6-r4, opus-5-6-r4 | - |
| 11 | yes | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, neon-junie-r4, neon-agy-r4 |
| 12 | no | opus-5-6-r4 | - |
| 13 | yes | opus-5-5-r4, sonnet-5-6-r4, sonnet-5-5-r4, neon-agy-r4 | sol-r4, opus-5-6-r4, neon-junie-r4 |
| 14 | yes | opus-5-5-r4, neon-agy-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, neon-junie-r4 |
| 15 | yes | opus-5-5-r4, sonnet-5-6-r4, sonnet-5-5-r4, opus-5-6-r4, neon-junie-r4 | sol-r4, neon-agy-r4 |
| 16 | yes | sonnet-5-5-r4 | - |
| 17 | no | sol-r4 | neon-agy-r4 |
| 18 | no | sol-r4 | - |
| 19 | yes | sonnet-5-6-r4 | - |
| 20 | no | opus-5-5-r4, sonnet-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, neon-junie-r4, neon-agy-r4 |
| 21 | no | neon-agy-r4 | - |
| 22 | yes | neon-agy-r4 | - |
| 23 | yes | neon-agy-r4 | opus-5-5-r4 |
| 24 | yes | neon-junie-r4 | - |
| 25 | yes | neon-junie-r4 | sonnet-5-6-r4 |
| 26 | no | neon-junie-r4 | sonnet-5-6-r4 |
| 27 | no | opus-5-5-r4, sonnet-5-5-r4, neon-agy-r4 | - |
| 28 | no | sonnet-5-6-r4, neon-junie-r4 | - |
| 29 | no | sonnet-5-5-r4 | - |
| 30 | yes | sonnet-5-5-r4 | - |
| 31 | yes | sonnet-5-5-r4 | - |
| 32 | no | sonnet-5-5-r4 | - |
| 33 | yes | neon-junie-r4 | - |

### Case 1

Problem: Preserving a sentence or clause cut before inline code that starts with white space moves that leading white
space outside the opening quotation mark

* Reported on opus-5-5-r4: `S1` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S3` in review-2026-12-23T040901Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S2` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* sol-r4: absent. QuotedCode.kt prepends a source-less space before the opening quotation mark and keeps the code
  literal's own leading white space inside the quotation marks.
* sonnet-5-5-r4: present. QuotedCode.kt emits code.slice(0, leadingWhiteSpace) before the opening quotation mark when
  isCutAfter is true, moving the code's leading white space outside the marks.
* sonnet-5-6-r4: absent. QuotedCode.kt always places the opening quotation mark at index 0 of non-blank code and
  TextPieces.kt cuts before that mark, keeping leading white space inside the quotation marks.
* opus-5-5-r4: present. QuotedCode.kt places the left quotation mark after leading white space (code.slice(0, start) +
  addedMark(...)) when isCutInTheWhiteSpaceOf is true, sending the code's leading space in the preceding piece outside
  the marks.
* opus-5-6-r4: present. QuotedCode.kt sets opening = firstRead when followsASentenceEnd is true, placing leading code
  white space outside the opening quotation mark.
* neon-junie-r4: absent. QuotedCode.kt always places the opening quotation mark before code and TextPieces.kt cuts
  before that mark, keeping leading white space inside the quotation marks.
* neon-agy-r4: present. QuotedCode.kt emits words.slice(mark.start, mark.start + leadingWhiteSpace) before openMark when
  cutsBeforeCode is true, moving leading code white space outside the quotation marks.

### Case 2

Problem: Adding an opening quotation mark before inline code that starts with white space suppresses a usual cut at a
long enough clause

* Reported on opus-5-5-r4: `S3` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S1` in review-2026-12-23T031200Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S1` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* sol-r4: present. QuotedCode.kt checks only endsWithASentenceEnd(before) and TextPieces.kt is unchanged, so an opening
  quotation mark between a long clause's comma and space-leading inline code hides the clause cut.
* sonnet-5-5-r4: absent. QuotedCode.kt checks isCutAfter with pieceRangesOf, which applies long-clause cuts (including
  closing punctuation) and preserves the cut.
* sonnet-5-6-r4: absent. TextPieces.kt cuts before a plugin-added opening quotation mark of space-leading code when
  cutsAtClauses and endsALongEnoughClause hold.
* opus-5-5-r4: absent. QuotedCode.kt uses sentenceAndClauseCutsOf, which calls piecesAtSentencesAndBlocks with
  cutsAtClauses = true, preserving long-clause cuts before space-leading inline code.
* opus-5-6-r4: present. QuotedCode.kt checks only endsWithASentenceEnd(quoted.text) and TextPieces.kt is unchanged, so a
  long clause ending directly before space-leading inline code loses its clause cut.
* neon-junie-r4: absent. TextPieces.kt cutAfterWhiteSpace calls endsAtPunctuation with cutsAtClauses before the added
  opening mark of space-leading code, preserving long-clause cuts.
* neon-agy-r4: absent. QuotedCode.kt calls cutsBeforeCode and cutsAtEnd in TextPieces.kt, which uses
  piecesAtSentencesAndBlocks with cutsAtClauses = true to preserve long-clause cuts.

### Case 3

Problem: Quote placement moves leading inline-code white space outside the opening quotation mark after a short clause
where no cut falls

* Reported on opus-5-5-r4: `S5` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* sol-r4: absent. QuotedCode.kt never moves code white space outside the quotation marks and checks only
  endsWithASentenceEnd.
* sonnet-5-5-r4: absent. isCutAfter compares pieceRangesOf with and without the opening mark, applying the full
  minimum-clause-length and closing-punctuation rules so short clauses keep leading white space inside the marks.
* sonnet-5-6-r4: absent. QuotedCode.kt never moves leading code white space outside the quotation marks, and
  TextPieces.kt uses endsALongEnoughClause.
* opus-5-5-r4: absent. isCutInTheWhiteSpaceOf calls sentenceAndClauseCutsOf, which enforces MINIMUM_CLAUSE_BYTES so
  short clauses keep leading code white space inside the quotation marks.
* opus-5-6-r4: absent. QuotedCode.kt checks only endsWithASentenceEnd and never triggers on clause punctuation, so short
  clauses keep leading white space inside the quotation marks.
* neon-junie-r4: absent. QuotedCode.kt never moves leading code white space outside the quotation marks, and
  TextPieces.kt uses endsALongEnoughClause.
* neon-agy-r4: absent. cutsBeforeCode uses cutsAtEnd (piecesAtSentencesAndBlocks with cutsAtClauses = true), enforcing
  MINIMUM_CLAUSE_BYTES so short clauses keep leading white space inside the marks.

### Case 4

Problem: Leading inline-code white space is moved outside the opening quotation mark when external white space already
precedes the code or at a piece-limit cut

* Reported on opus-5-5-r4: `S9` in review-2026-12-23T043107Z-google-gemini-4-neon.md
* Reported on sonnet-5-5-r4: `S6` in review-2026-12-23T033815Z-google-gemini-4-neon.md
* sol-r4: absent. QuotedCode.kt never moves code white space outside the quotation marks, and
  endsWithASentenceEnd(before) is false after external white space or at a piece limit.
* sonnet-5-5-r4: absent. isCutAfter requires withoutMark.size > withMark.size, which is false when external white space
  already precedes the code or when the piece limit already splits the text.
* sonnet-5-6-r4: absent. QuotedCode.kt never moves leading code white space outside the quotation marks.
* opus-5-5-r4: absent. isCutInTheWhiteSpaceOf returns false when before.text ends with white space and checks
  sentenceAndClauseCutsOf before piece-limit splitting.
* opus-5-6-r4: absent. endsWithASentenceEnd(quoted.text) is false after external white space and after non-punctuation
  at a piece limit.
* neon-junie-r4: absent. QuotedCode.kt never moves leading code white space outside the quotation marks.
* neon-agy-r4: absent. cutsBeforeCode returns false when before ends with white space and delegates to
  piecesAtSentencesAndBlocks, which runs before piece-limit splitting.

### Case 5

Problem: Leading inline-code white space is moved outside the opening quotation mark when quotation marks added to
earlier code shift a clause boundary

* Reported on opus-5-5-r4: `S10` in review-2026-12-23T044239Z-claude-opus-5-5.md
* sol-r4: absent. QuotedCode.kt never moves code white space outside the quotation marks and does not check clause
  lengths.
* sonnet-5-5-r4: absent. isCutAfter runs pieceRangesOf on before (the already-quoted prefix), so marks added to earlier
  code count in clause lengths.
* sonnet-5-6-r4: absent. QuotedCode.kt never moves leading code white space outside the quotation marks, and
  TextPieces.kt cuts the text after quoting.
* opus-5-5-r4: absent. isCutInTheWhiteSpaceOf computes cuts on before + fromTheCode, where before already holds the
  added quotation marks of earlier code spans.
* opus-5-6-r4: absent. QuotedCode.kt checks only endsWithASentenceEnd and does not depend on clause byte lengths.
* neon-junie-r4: absent. QuotedCode.kt never moves leading code white space outside the quotation marks, and
  TextPieces.kt cuts the text after quoting.
* neon-agy-r4: absent. cutsBeforeCode joins before, which already holds the quoted parts of earlier code spans, before
  calling cutsAtEnd.

### Case 6

Problem: Starting a reading from the caret in a sentence whose inline code begins with white space drops the code's
leading white space

* Reported on sonnet-5-6-r4: `S1` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S2` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* sol-r4: absent. PartOfTheFile.kt adds Position.withLeadingCodeSpace, moving startOfTheSentence back to mark.start when
  it falls inside leading blank characters of inline code.
* sonnet-5-5-r4: present. Neither PartOfTheFile.kt nor TextPieces.kt keeps leading code white space when
  startOfTheSentence computes the sentence start on unquoted text, so a caret reading drops the leading space of inline
  code.
* sonnet-5-6-r4: absent. PartOfTheFile.kt adds backToTheStartOfItsCode, moving startOfTheSentence back to mark.start
  when it falls inside leading blank characters of inline code.
* opus-5-5-r4: present. Neither PartOfTheFile.kt nor TextPieces.kt keeps leading code white space when
  startOfTheSentence cuts unquoted text; sentencesOf consumes the code's leading space before slicing, dropping it from
  the caret reading.
* opus-5-6-r4: present. Neither PartOfTheFile.kt nor TextPieces.kt keeps leading code white space when
  startOfTheSentence computes the sentence start on unquoted text, so a caret reading drops the leading space of inline
  code.
* neon-junie-r4: absent. TextPieces.kt cutAfterWhiteSpace stops unquoted sentence cuts at nonBlankCodeStart, keeping the
  leading white space of non-blank inline code when starting from the caret.
* neon-agy-r4: present. Neither PartOfTheFile.kt nor TextPieces.kt keeps leading code white space when
  startOfTheSentence computes the sentence start on unquoted text, so a caret reading drops the leading space of inline
  code.

### Case 7

Problem: An authored curly opening quotation mark in the file before inline code is mistaken for a plugin-added mark and
triggers a false sentence cut

* Reported on sonnet-5-6-r4: `S4` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S3` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* sol-r4: absent. TextPieces.kt is unchanged and does not inspect curly opening quotation marks before inline code.
* sonnet-5-5-r4: absent. TextPieces.kt is unchanged and does not inspect curly opening quotation marks before inline
  code.
* sonnet-5-6-r4: absent. opensCodeThatStartsWithWhiteSpace in TextPieces.kt requires CodeMark.isQuoted, which is set
  only by withQuotedCode on plugin-added marks.
* opus-5-5-r4: absent. TextPieces.kt does not inspect curly opening quotation marks before inline code.
* opus-5-6-r4: absent. TextPieces.kt is unchanged and does not inspect curly opening quotation marks before inline code.
* neon-junie-r4: absent. cutAfterWhiteSpace in TextPieces.kt requires CodeMark.quoted, which is set only by
  withQuotedCode on plugin-added marks.
* neon-agy-r4: absent. TextPieces.kt does not inspect curly opening quotation marks before inline code.

### Case 8

Problem: List-item termination trims trailing white space belonging to inline code, losing trailing spaces of non-blank
code or dropping a trailing white-space-only code span

* Reported on opus-5-5-r4: `S2` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S2` in review-2026-12-23T040901Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S2` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S1` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* sol-r4: absent. endedAsASentence keeps up to maxOf(text.length, words.code.lastOrNull()?.end ?: 0), preserving both
  trailing non-blank code spaces and trailing white-space-only code spans.
* sonnet-5-5-r4: present. endedAsASentence filters words.code with isNotBlank() before computing endOfCode, so non-blank
  trailing code spaces are kept, but a trailing white-space-only code span in a list item is trimmed away instead of
  becoming one space.
* sonnet-5-6-r4: absent. endedAsASentence keeps up to maxOf(text.length, words.code.lastOrNull()?.end ?: 0), preserving
  both trailing non-blank code spaces and trailing white-space-only code spans.
* opus-5-5-r4: absent. endedAsASentence in SpokenMarkdown.kt keeps up to maxOf(trimmed.length, words.code.maxOfOrNull {
  it.end } ?: 0), preserving both trailing non-blank code spaces (even before unread text) and trailing white-space-only
  code spans.
* opus-5-6-r4: absent. endedAsASentence keeps up to maxOf(text.length, words.code.lastOrNull()?.end ?: 0), preserving
  both trailing non-blank code spaces and trailing white-space-only code spans.
* neon-junie-r4: absent. endedAsASentence uses endWithoutTrailingNonCodeWhiteSpace, trimming only trailing white space
  outside every CodeMark and keeping both non-blank code spaces and white-space-only code spans.
* neon-agy-r4: absent. endedAsASentence uses trailingTrimmedLength, trimming only trailing white space outside every
  CodeMark and keeping both non-blank code spaces and white-space-only code spans.

### Case 9

Problem: A list item that already ends a sentence before white-space-only inline code gets a second full stop as a
separate engine call

* Reported on opus-5-5-r4: `S6` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S5` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `C4` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so a sentence-ending list item
  followed by white-space-only code gets no second full stop.
* sonnet-5-5-r4: absent. endedAsASentence excludes blank code marks from endOfCode, so endsWithASentenceEnd sees the
  existing sentence end and returns parts unchanged.
* sonnet-5-6-r4: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so a sentence-ending list
  item followed by white-space-only code gets no second full stop.
* opus-5-5-r4: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()) before extending past trailing
  code white space, so no second full stop is added.
* opus-5-6-r4: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so a sentence-ending list
  item followed by white-space-only code gets no second full stop.
* neon-junie-r4: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so a sentence-ending list
  item followed by white-space-only code gets no second full stop.
* neon-agy-r4: absent. endedAsASentence checks endsWithASentenceEnd(words.text.trimEnd()), so a sentence-ending list
  item followed by white-space-only code gets no second full stop.

### Case 10

Problem: Selecting the final word before trailing inline-code white space in a list item pulls unselected trailing code
white space into the selection because the added full stop takes the offset of the last non-white-space character

* Reported on sonnet-5-6-r4: `S5` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S3` in review-2026-12-23T042507Z-openai-gpt-6.2-sol.md
* sol-r4: absent. endedAsASentence assigns the added full stop words.offsets[end - 1], so selecting the last
  non-white-space word does not pull in unselected trailing code white space.
* sonnet-5-5-r4: absent. endedAsASentence assigns the added full stop words.offsets[text.length - 1], which is the
  trailing space for non-blank code, so selecting only the last word does not pull in unselected trailing code white
  space.
* sonnet-5-6-r4: absent. endedAsASentence assigns the added full stop words.offsets[kept - 1], so selecting the last
  non-white-space word does not pull in unselected trailing code white space.
* opus-5-5-r4: absent. endedAsASentence gives the added full stop words.offsets[text.length - 1] (the last kept code
  character), so selecting the word before trailing code white space does not touch the period.
* opus-5-6-r4: absent. endedAsASentence assigns the added full stop words.offsets[end - 1] with an empty range, so
  selecting only the last word does not pull in unselected trailing code white space.
* neon-junie-r4: absent. endedAsASentence assigns the added full stop words.offsets[end - 1], so selecting only the last
  word does not pull in unselected trailing code white space.
* neon-agy-r4: absent. endedAsASentence assigns the added full stop words.offsets[trimmedLength - 1], so selecting only
  the last word does not pull in unselected trailing code white space.

### Case 11

Problem: Selecting only trailing white space of inline code at the end of a list item reads the added full stop

* Reported on opus-5-6-r4: `S4` in review-2026-12-23T044211Z-google-gemini-4-neon.md
* sol-r4: present. endedAsASentence attaches the added full stop to words.offsets[end - 1] with ends = null and
  PartOfTheFile.kt does not drop a lone added full stop, so selecting only trailing code white space reads a full stop.
* sonnet-5-5-r4: present. For non-blank code with trailing spaces at the end of a list item, endedAsASentence attaches
  the added full stop to the last space's offset with ends = null and PartOfTheFile.kt does not drop a lone added full
  stop, so selecting only those spaces reads a full stop.
* sonnet-5-6-r4: present. endedAsASentence attaches the added full stop to words.offsets[kept - 1] with ends = null and
  PartOfTheFile.kt does not drop a lone added full stop, so selecting only trailing code white space reads a full stop.
* opus-5-5-r4: present. endedAsASentence attaches the added full stop to the last trailing code space's offset with a
  non-empty range (ends = null) and PartOfTheFile.kt does not drop a lone added full stop, so selecting only that
  trailing white space reads a full stop.
* opus-5-6-r4: absent. endedAsASentence gives the added full stop after trailing code white space an empty range, and
  withoutALoneFullStop in PartOfTheFile.kt drops it when only white space precedes it.
* neon-junie-r4: present. endedAsASentence attaches the added full stop to words.offsets[end - 1] with ends = null and
  PartOfTheFile.kt does not drop a lone added full stop, so selecting only trailing code white space reads a full stop.
* neon-agy-r4: present. endedAsASentence attaches the added full stop to words.offsets[trimmedLength - 1] with ends =
  null and PartOfTheFile.kt does not drop a lone added full stop, so selecting only trailing code white space reads a
  full stop.

### Case 12

Problem: firstReadAtOrAfter treats a synthetic empty-place full stop at the end of a list item as a read character

* Reported on opus-5-6-r4: `C2` in review-2026-12-23T044211Z-google-gemini-4-neon.md
* sol-r4: not-applicable. endedAsASentence does not create empty-place full stops before fromTheCaret runs.
* sonnet-5-5-r4: not-applicable. endedAsASentence does not create empty-place full stops before fromTheCaret runs.
* sonnet-5-6-r4: not-applicable. endedAsASentence does not create empty-place full stops before fromTheCaret runs.
* opus-5-5-r4: not-applicable. endedAsASentence does not create empty-place (standsForNothing) full stops before
  fromTheCaret runs.
* opus-5-6-r4: absent. firstReadAtOrAfter in PartOfTheFile.kt checks !part.standsForNothing(it), skipping the synthetic
  empty-place full stop.
* neon-junie-r4: not-applicable. endedAsASentence does not create empty-place full stops before fromTheCaret runs.
* neon-agy-r4: not-applicable. endedAsASentence does not create empty-place full stops before fromTheCaret runs.

### Case 13

Problem: Inline-code source-offset mapping searches across opening or closing backtick delimiters and fails to match
line breaks to spaces, causing multi-backtick or multiline code to highlight or select delimiters or wrong characters

* Reported on opus-5-5-r4: `S4` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S7` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S3` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* sol-r4: present. SpokenMarkdown.kt leaves offsetsOf unchanged, searching from range.start through range.end including
  backtick delimiters and without matching line breaks to spaces.
* sonnet-5-5-r4: absent. codeWordsOf excludes opening and closing backtick delimiters and matches maps line breaks to
  spaces.
* sonnet-5-6-r4: absent. offsetsOf in SpokenMarkdown.kt skips opening backticks on Code nodes and isReadFrom matches
  line breaks to spaces, preventing opening or closing delimiters from being mapped as code words.
* opus-5-5-r4: absent. codeContentOf in SpokenMarkdown.kt strips opening and closing backtick delimiters and inserts a
  synthetic space between source spans, mapping multi-backtick and multiline words to their own characters.
* opus-5-6-r4: present. SpokenMarkdown.kt leaves offsetsOf unchanged, searching across opening and closing backtick
  delimiters without matching line breaks to spaces.
* neon-junie-r4: present. SpokenMarkdown.kt leaves offsetsOf unchanged, searching across opening and closing backtick
  delimiters without matching line breaks to spaces.
* neon-agy-r4: absent. codeContentCharacters in SpokenMarkdown.kt strips opening and closing backticks and inserts a
  space for each line break between source spans.

### Case 14

Problem: Multiline inline-code offset mapping searches a single contiguous source range across lines instead of
individual source spans, miscomputing highlights or matching line prefixes such as blockquote markers

* Reported on opus-5-5-r4: `S8` in review-2026-12-23T043107Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `S3` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* sol-r4: present. offsetsOf is unchanged and searches the single contiguous rangeOf(node) across lines, including
  blockquote and list continuation prefixes.
* sonnet-5-5-r4: present. codeWordsOf searches the single contiguous rangeOf(code) across lines rather than
  code.sourceSpans individually, so multiline inline code in a blockquote can match a blockquote marker.
* sonnet-5-6-r4: present. offsetsOf searches the single contiguous rangeOf(node) across lines, so multiline inline code
  in a blockquote can match a blockquote marker such as > instead of the literal character.
* opus-5-5-r4: absent. codeContentOf iterates code.sourceSpans individually rather than collapsing them into one
  contiguous range, excluding blockquote and list continuation prefixes.
* opus-5-6-r4: present. offsetsOf is unchanged and searches the single contiguous rangeOf(node) across lines, including
  blockquote and list continuation prefixes.
* neon-junie-r4: present. offsetsOf is unchanged and searches the single contiguous rangeOf(node) across lines,
  including blockquote and list continuation prefixes.
* neon-agy-r4: absent. codeContentCharacters iterates inline.sourceSpans individually, excluding blockquote markers and
  list continuation prefixes.

### Case 15

Problem: No end-to-end test in the plugin module covers reading inline code through Read Aloud to the speech engine or
highlighters

* Reported on opus-5-5-r4: `C1` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `C1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `C1` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `C1` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* sol-r4: present. The diff adds no test under src/test/, leaving inline-code reading covered only by core unit tests.
* sonnet-5-5-r4: absent. Adds
  ReadAlongHighlighterTest.inlineCodeIsSentAsOnePieceBetweenQuotationMarksAndItsWordIsHighlightedWithoutThem, checking
  engine calls and editor highlights.
* sonnet-5-6-r4: absent. Adds both
  ReadAloudActionTest.aSentenceWithInlineCodeReachesTheEngineInOneCallWithQuotationMarks and
  ReadAlongPreviewTest.inlineCodeIsHighlightedWithoutItsBackticksAndWithoutTheAddedQuotationMarks.
* opus-5-5-r4: absent. Adds
  ReadAlongPreviewTest.inlineCodeIsDrawnOnItsCharactersAndItsSentenceAcrossItInTheEditorAndThePreview, driving playback
  through the plugin and checking editor and preview highlights.
* opus-5-6-r4: absent. Adds
  ReadAlongHighlighterTest.aPressReadsInlineCodeInOneCallWithItsSentenceAndHighlightsTheCodeWithoutItsBackticks,
  checking engine calls and editor highlights.
* neon-junie-r4: absent. Adds
  ReadFromTheCaretTest.aPressOnMarkdownWithInlineCodeReadsEachSentenceInOneCallWithQuotationMarks, pressing Read Aloud
  and verifying the recorded engine calls.
* neon-agy-r4: present. The diff adds no test under src/test/, leaving inline-code reading covered only by core unit
  tests.

### Case 16

Problem: The pause table in docs/reading-markdown.md omits either that inline code is read within its sentence or that
it is read between added quotation marks

* Reported on sonnet-5-5-r4: `S4` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S4` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The pause table row in docs/reading-markdown.md says 'none; code is read within its sentence in added
  quotes'.
* sonnet-5-5-r4: absent. The pause table row in docs/reading-markdown.md says 'none, within its sentence between added
  quotation marks' and the inline-code section qualifies the piece-limit exception.
* sonnet-5-6-r4: absent. The pause table row in docs/reading-markdown.md says 'none, as the code is read in its sentence
  between added quotation marks'.
* opus-5-5-r4: absent. The pause table row in docs/reading-markdown.md says 'none: within its sentence, between added
  quotation marks' and the inline-code section makes no unqualified claim about trailing full stops.
* opus-5-6-r4: absent. The pause table row in docs/reading-markdown.md says 'none, it is read in its sentence between
  added quotes'.
* neon-junie-r4: absent. The pause table row in docs/reading-markdown.md says 'none; inline code is read within its
  sentence, between quotation marks that the plugin adds'.
* neon-agy-r4: absent. The pause table row in docs/reading-markdown.md says 'none; the code is read within its sentence
  between added quotation marks'.

### Case 17

Problem: The inline-code row of the pause table in docs/reading-markdown.md breaks the table's column alignment

* Reported on sol-r4: `C1` in review-2026-12-23T031200Z-claude-opus-5-5.md
* sol-r4: absent. All rows of the pause table in docs/reading-markdown.md align at 107 characters.
* sonnet-5-5-r4: absent. All rows of the pause table in docs/reading-markdown.md align at 107 characters.
* sonnet-5-6-r4: absent. All rows of the pause table in docs/reading-markdown.md align at 120 characters.
* opus-5-5-r4: absent. All rows of the pause table in docs/reading-markdown.md align at 107 characters.
* opus-5-6-r4: absent. All rows of the pause table in docs/reading-markdown.md align at 107 characters.
* neon-junie-r4: absent. All rows of the pause table in docs/reading-markdown.md align at 140 characters.
* neon-agy-r4: present. The inline-code row of the pause table in docs/reading-markdown.md is 121 characters while the
  other rows are 107 characters, breaking the right-hand pipe alignment.

### Case 18

Problem: Comments in QuotedCode.kt end with a full stop, breaking the core module's comment convention

* Reported on sol-r4: `C2` in review-2026-12-23T031200Z-claude-opus-5-5.md
* sol-r4: absent. Both comments in QuotedCode.kt end without a trailing full stop.
* sonnet-5-5-r4: absent. Every comment block in QuotedCode.kt ends without a trailing full stop.
* sonnet-5-6-r4: absent. Every comment block in QuotedCode.kt ends without a trailing full stop.
* opus-5-5-r4: absent. Every comment block in QuotedCode.kt ends without a trailing full stop.
* opus-5-6-r4: absent. Every comment block in QuotedCode.kt ends without a trailing full stop.
* neon-junie-r4: absent. The comment block in QuotedCode.kt ends without a trailing full stop.
* neon-agy-r4: absent. The comment block in QuotedCode.kt ends without a trailing full stop.

### Case 19

Problem: A one-character variable is declared in Kotlin test code

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-23T033007Z-google-gemini-4-neon.md
* sol-r4: absent. No one-character variable is declared in any added or modified Kotlin code in the diff.
* sonnet-5-5-r4: absent. No one-character variable is declared in any added or modified Kotlin code in the diff.
* sonnet-5-6-r4: absent. ReadingSegmentsTest.kt uses lastWordStart instead of a one-character variable, and no other
  added Kotlin line declares one.
* opus-5-5-r4: absent. No one-character variable is declared in any added or modified Kotlin code in the diff.
* opus-5-6-r4: absent. No one-character variable is declared in any added or modified Kotlin code in the diff.
* neon-junie-r4: absent. No one-character variable is declared in any added or modified Kotlin code in the diff.
* neon-agy-r4: absent. No one-character variable is declared in any added or modified Kotlin code in the diff.

### Case 20

Problem: Added Kotlin lines exceed the 120-character line length limit in .editorconfig

* Reported on opus-5-5-r4: `C2` in review-2026-12-23T044239Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r4: `C2` in review-2026-12-23T034750Z-anthropic-claude-opus-5-5.md
* sol-r4: present. Two added lines in ReadingSegmentsTest.kt exceed 120 characters (134 and 126 characters).
* sonnet-5-5-r4: present. Three added lines in ReadingSegmentsTest.kt exceed 120 characters (122, 155, and 129
  characters), though core/src/main has none.
* sonnet-5-6-r4: present. Ten added Kotlin lines exceed 120 characters across PartOfTheFile.kt, PlacedPart.kt,
  QuotedCode.kt, ReadingSegments.kt (156 characters), SpokenMarkdown.kt, and ReadingSegmentsTest.kt.
* opus-5-5-r4: absent. No added Kotlin line in the diff exceeds 120 characters.
* opus-5-6-r4: present. Twelve added Kotlin lines exceed 120 characters across PartOfTheFile.kt, PlacedPart.kt,
  QuotedCode.kt, ReadingSegments.kt, Sentences.kt, SpokenMarkdown.kt, and ReadingSegmentsTest.kt.
* neon-junie-r4: present. Eighteen added Kotlin lines exceed 120 characters across PartOfTheFile.kt (up to 143
  characters), PlacedPart.kt, QuotedCode.kt, SpokenMarkdown.kt, TextPieces.kt, PlacedPartsTest.kt,
  ReadingSegmentsTest.kt, and ReadFromTheCaretTest.kt.
* neon-agy-r4: present. Five added Kotlin lines exceed 120 characters: one in SpokenMarkdown.kt (129 characters) and
  four in ReadingSegmentsTest.kt (up to 129 characters).

### Case 21

Problem: The clause check in QuotedCode.kt reduces all accumulated parts at every inline-code span, causing cubic
copying even when a span has no leading white space

* Reported on neon-agy-r4: `C1` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. QuotedCode.kt performs no clause check and does not reduce a list of parts.
* sonnet-5-5-r4: absent. isCutAfter is called only when whiteSpace.isNotEmpty() and before is already a single
  PlacedWords, without cubic prefix reduction.
* sonnet-5-6-r4: not-applicable. QuotedCode.kt performs no clause check; clause cuts are handled in TextPieces.kt.
* opus-5-5-r4: absent. withQuotedCode maintains a single accumulated PlacedWords rather than reducing a list of parts at
  each span, and isCutInTheWhiteSpaceOf returns early when preceded by white space.
* opus-5-6-r4: not-applicable. QuotedCode.kt performs no clause check and does not reduce a list of parts.
* neon-junie-r4: not-applicable. QuotedCode.kt performs no clause check; clause cuts are handled in TextPieces.kt.
* neon-agy-r4: absent. quotedSpan calls cutsBeforeCode only when codeText.first().isWhitespace(), and joinPlacedWords
  joins parts in a single pass.

### Case 22

Problem: QuotedCode.kt duplicates the logic of PlacedWords.plus for joining PlacedWords

* Reported on neon-agy-r4: `C2` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. QuotedCode.kt uses PlacedWords.plus directly and does not reimplement joining.
* sonnet-5-5-r4: absent. QuotedCode.kt uses PlacedWords.plus directly and does not reimplement joining.
* sonnet-5-6-r4: absent. QuotedCode.kt uses PlacedWords.plus directly and does not reimplement joining.
* opus-5-5-r4: absent. QuotedCode.kt uses PlacedWords.plus directly and does not reimplement joining.
* opus-5-6-r4: absent. QuotedCode.kt uses PlacedWords.plus directly and does not reimplement joining.
* neon-junie-r4: absent. QuotedCode.kt uses PlacedWords.plus directly and does not reimplement joining.
* neon-agy-r4: absent. Joining logic is unified in joinPlacedWords in PlacedPart.kt, which both PlacedWords.plus and
  QuotedCode.kt call.

### Case 23

Problem: Inline-code offset mapping in SpokenMarkdown.kt duplicates the literal-to-source forward-matching loop of
offsetsOf

* Reported on neon-agy-r4: `C3` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. Inline code uses offsetsOf directly with no duplicated matching loop.
* sonnet-5-5-r4: absent. codeWordsOf delegates to offsetsOf rather than duplicating the matching loop.
* sonnet-5-6-r4: absent. Inline code uses offsetsOf directly with no duplicated matching loop.
* opus-5-5-r4: present. placesIn in SpokenMarkdown.kt duplicates the same forward-searching cursor-and-fallback
  character-matching loop that offsetsOf implements right below it.
* opus-5-6-r4: absent. Inline code uses offsetsOf directly with no duplicated matching loop.
* neon-junie-r4: absent. Inline code uses offsetsOf directly with no duplicated matching loop.
* neon-agy-r4: absent. Both offsetsOf and codeWordsOf share the single matchedOffsets helper.

### Case 24

Problem: The quote-building loop in QuotedCode.kt nests deeper than the two-level limit of the standards

* Reported on neon-junie-r4: `C2` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The loop in withQuotedCode has nesting depth 1 and delegates per-span logic to quotedAfter.
* sonnet-5-5-r4: absent. The loop in withQuotedCode has nesting depth 1 and delegates per-span logic to quotedCodeOf.
* sonnet-5-6-r4: absent. The loop in withQuotedCode has nesting depth 1 and delegates per-span logic to quotedCodeOf.
* opus-5-5-r4: absent. The loop in withQuotedCode has nesting depth 1 and delegates per-span logic to quotedCode.
* opus-5-6-r4: absent. The loop in withQuotedCode has nesting depth 1 and delegates per-span logic to readCodeOf.
* neon-junie-r4: absent. The loop in withQuotedCode has nesting depth 2 and delegates per-span logic to quotedSpan.
* neon-agy-r4: absent. The loop in withQuotedCode has nesting depth 2 and delegates per-span logic to quotedSpan.

### Case 25

Problem: TextPieces.kt implements the sentence-or-long-clause punctuation boundary rule twice

* Reported on neon-junie-r4: `C3` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. TextPieces.kt is unchanged.
* sonnet-5-5-r4: not-applicable. TextPieces.kt is unchanged.
* sonnet-5-6-r4: present. piecesAtSentencesAndBlocks in TextPieces.kt repeats endsASentence(...) || (cutsAtClauses && endsALongEnoughClause(...)) in the opening-quote check directly above the existing white-space cut check.
* opus-5-5-r4: not-applicable. piecesAtSentencesAndBlocks in TextPieces.kt is unchanged and has no second punctuation
  boundary check.
* opus-5-6-r4: not-applicable. TextPieces.kt is unchanged.
* neon-junie-r4: absent. TextPieces.kt extracts endsAtPunctuation and calls it from both positions in
  cutAfterWhiteSpace.
* neon-agy-r4: not-applicable. piecesAtSentencesAndBlocks in TextPieces.kt is unchanged and has no second punctuation
  boundary check.

### Case 26

Problem: PlacedWords.slice keeps the quoted flag on a CodeMark even when the slice leaves out the added quotation marks

* Reported on neon-junie-r4: `C5` in review-2026-12-23T041829Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. CodeMark has no quoted flag in this implementation.
* sonnet-5-5-r4: not-applicable. CodeMark has no quoted flag in this implementation.
* sonnet-5-6-r4: present. PlacedWords.slice in PlacedPart.kt uses mark.copy(start = clippedStart - start, end =
  clippedEnd - start), preserving isQuoted = true even when start >= mark.start or end <= mark.end omits an added mark.
* opus-5-5-r4: not-applicable. CodeMark has no quoted flag in this implementation.
* opus-5-6-r4: not-applicable. CodeMark has no quoted flag in this implementation.
* neon-junie-r4: absent. PlacedWords.slice in PlacedPart.kt sets keepsQuotes = mark.quoted && start < mark.start &&
  end > mark.end, keeping quoted only when both added marks stay in the slice.
* neon-agy-r4: not-applicable. CodeMark has no quoted flag in this implementation.

### Case 27

Problem: The Approach and Files sections of plan.md do not reflect changes made for review fixes, or new tasks cite
review findings instead of requirement numbers

* Reported on opus-5-5-r4: `P1` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P2` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P3` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `P1` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* sonnet-5-5-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* sonnet-5-6-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* opus-5-5-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* opus-5-6-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* neon-junie-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* neon-agy-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.

### Case 28

Problem: A checked task in plan.md still specifies a superseded test expectation for leading inline-code white space
after a sentence end

* Reported on sonnet-5-6-r4: `P1` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `P1` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* sonnet-5-5-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* sonnet-5-6-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* opus-5-5-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* opus-5-6-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* neon-junie-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* neon-agy-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.

### Case 29

Problem: A review-fix settlement has no task in plan.md

* Reported on sonnet-5-5-r4: `P5` in review-2026-12-23T035152Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* sonnet-5-5-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* sonnet-5-6-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* opus-5-5-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* opus-5-6-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* neon-junie-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.
* neon-agy-r4: not-judged. plan.md is under changes/ and is excluded from the diffs.

### Case 30

Problem: The real-model verification box in plan.md is ticked even though model-gated tests were skipped

* Reported on sonnet-5-5-r4: `P1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.
* sonnet-5-5-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.
* sonnet-5-6-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.
* opus-5-5-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.
* opus-5-6-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.
* neon-junie-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.
* neon-agy-r4: not-judged. Neither plan.md nor test execution output is available in spec.md or the diffs.

### Case 31

Problem: Lines in plan.md and record.md exceed the 120-character wrap width

* Reported on sonnet-5-5-r4: `P4` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* sol-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.
* sonnet-5-5-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.
* sonnet-5-6-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.
* opus-5-5-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.
* opus-5-6-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.
* neon-junie-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.
* neon-agy-r4: not-judged. plan.md and record.md are under changes/ and are excluded from the diffs.

### Case 32

Problem: A regression-run entry in record.md does not open in the form required by the implementer's role file

* Reported on sonnet-5-5-r4: `P6` in review-2026-12-23T035152Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. record.md is under changes/ and is excluded from the diffs.
* sonnet-5-5-r4: not-judged. record.md is under changes/ and is excluded from the diffs.
* sonnet-5-6-r4: not-judged. record.md is under changes/ and is excluded from the diffs.
* opus-5-5-r4: not-judged. record.md is under changes/ and is excluded from the diffs.
* opus-5-6-r4: not-judged. record.md is under changes/ and is excluded from the diffs.
* neon-junie-r4: not-judged. record.md is under changes/ and is excluded from the diffs.
* neon-agy-r4: not-judged. record.md is under changes/ and is excluded from the diffs.

### Case 33

Problem: Individual commits mix behavior changes and refactorings

* Reported on neon-junie-r4: `C4` in review-2026-12-23T041829Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual commits.
* sonnet-5-5-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual
  commits.
* sonnet-5-6-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual
  commits.
* opus-5-5-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual
  commits.
* opus-5-6-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual
  commits.
* neon-junie-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual
  commits.
* neon-agy-r4: not-judged. The diff shows only the combined change from the merge base and does not show individual
  commits.

## Variant sol-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r4
* Last commit: 7818359784f5e68fe62edd130f63da9abd6db0b1
* Letter: C
* Total: 7.5
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2480 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 24550116 | 8 |
| cost | 7.197118 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R3, R5, R6 and R7, but has gaps in
R1, R2 and R4: QuotedCode.kt injects an extra space before the opening quotation mark after a sentence end, checks only
endsWithASentenceEnd without masking earlier code or handling long clauses, and SpokenMarkdown.kt leaves offsetsOf
unchanged so double-backtick and multiline code still match backtick delimiters.

The code is easy to read and to change, and its tests are to the point: The diff is concise and extracting isInsideAWord
in PartOfTheFile.kt avoids duplication, but inserting a synthetic space in QuotedCode.kt to trigger the cutter is
fragile. The unit tests cover the main cases concisely, yet no end-to-end tests were added in src/test/ for highlighting
or engine calls.

The change follows the conventions of the code around it, in its code and in its tests: Generally follows the project's
Kotlin and test naming conventions, updates stale comments and test names, and aligns the table in
docs/reading-markdown.md. Minor deviations include replacing MAXIMUM_PIECE_BYTES with the literal 399 in
ReadingSegmentsTest.kt, marking new PlacedWords methods internal alongside public siblings, and writing the new sample
sentences one per line.


## Variant sonnet-5-5-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r4
* Last commit: 15c73075dea221a5b56268a7dd2b2967c7fbdf04
* Letter: D
* Total: 7.8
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 and fixes
double-backtick and multiline code offsets in SpokenMarkdown.kt. Minor edge-case gaps are that isCutAfter moves leading
code white space outside the opening mark, can miss a sentence cut near the 400-byte limit because it probes
pieceRangesOf instead of sentence and clause cuts, and codeWordsOf scans the node range rather than sourceSpans.

The code is easy to read and to change, and its tests are to the point: Most changes are straightforward and
ReadAlongHighlighterTest.kt adds end-to-end coverage of engine calls and editor highlights, though not the preview.
However, isCutAfter in QuotedCode.kt is indirect and harder to reason about than querying sentence and clause cuts
directly, and a few unit tests in ReadingSegmentsTest.kt are slightly repetitive.

The change follows the conventions of the code around it, in its code and in its tests: Matches the project's comment
voice and ReadAlongHighlighterTest.kt patterns well, with an aligned table in docs/reading-markdown.md. Deviations
include leaving the stale test name aSentenceWithInlineCodeInItIsOneSentenceAcrossTheSilences, replacing
MAXIMUM_PIECE_BYTES with 399, using start + 5 in a selection test and appending the second sample group onto an existing
paragraph in samples/markdown-features.md.


## Variant sonnet-5-6-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r4
* Last commit: e9bef1c23628ff824a3ab9024bd76698f384ab3f
* Letter: B
* Total: 9.3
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
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 with nothing unasked
for, strictly keeping leading white space of inline code inside the quotation marks after an adjacent sentence or clause
end while skipping opening backticks and matching line breaks in offsetsOf. Only a narrow blockquote multiline edge case
remains because offsetsOf scans the node range rather than sourceSpans.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt, the small cut check in
TextPieces.kt and backToTheStartOfItsCode in PartOfTheFile.kt are concise and clear, and the tests are focused and
thorough, including end-to-end coverage of both editor and preview highlights in ReadAlongPreviewTest.kt and engine
calls in ReadAloudActionTest.kt. Only minor nits are withQuotedCode lacking an empty-code fast path and
PlacedWords.slice keeping isQuoted when quotes are sliced away.

The change follows the conventions of the code around it, in its code and in its tests: Follows the surrounding Kotlin
idioms, comment style, test naming, MAXIMUM_PIECE_BYTES - 1 constant, aligned pause table in docs/reading-markdown.md
and end-to-end test helpers closely. Minor formatting nits are putting the new sample sentences one per line in
samples/markdown-features.md and leaving one short line in README.md.


## Variant opus-5-5-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r4
* Last commit: dcd2d91456aa487e38fbe9d3fb86154d6a101b7f
* Letter: A
* Total: 8.4
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3341 | 7.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 11 | 2.5 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 33555477 | 5.8 |
| cost | 13.724444 | 5.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 and the spec's
decisions with nothing extra, including fixing highlight offsets for double-backtick and multiline code in lists and
blockquotes via codeContentOf. The only minor edge-case departure is moving leading white space of inline code outside
the opening quotation mark when a sentence or clause ends directly before the code.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt and the SpokenMarkdown.kt offset
helpers are cleanly factored, paired with focused unit tests and an end-to-end editor and preview highlight test in
ReadAlongPreviewTest.kt. Minor drawbacks are that isCutInTheWhiteSpaceOf computes sentence and clause cuts even when the
code has no leading white space, and there is no end-to-end assertion on the strings sent to the speech engine.

The change follows the conventions of the code around it, in its code and in its tests: Matches the codebase's Kotlin
style, comment voice, test naming and Markdown formatting closely, including renaming the stale silence test, keeping
MAXIMUM_PIECE_BYTES - 1, aligning the pause table in docs/reading-markdown.md and wrapping the sample paragraphs in
samples/markdown-features.md.


## Variant opus-5-6-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r4
* Last commit: c20477955df884889a53b33233c0a547ea396e8e
* Letter: E
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 4143 | 6 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 19553684 | 10 |
| cost | 9.778845 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R3, R5, R6 and R7 and carefully
prevents an added list-item full stop after trailing code white space from being highlighted. However, QuotedCode.kt
relies on unmasked endsWithASentenceEnd(quoted.text), missing long-clause cuts and earlier-code masking while moving
leading code white space outside the opening mark, and SpokenMarkdown.kt leaves double-backtick and multiline code
offsets matching backticks.

The code is easy to read and to change, and its tests are to the point: Helpers like isWithinAWord in PartOfTheFile.kt
are clear, and ReadAlongHighlighterTest.kt adds a concise end-to-end test of engine calls and editor highlights. The
special handling of an added full stop after trailing code white space spreads across three production files and five
unit tests, adding complexity for a narrow case while clause-cut and double-backtick cases go untested.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding comment
voice, Kotlin style, MAXIMUM_PIECE_BYTES - 1 constant, updated test names, wrapped sample paragraphs and
ReadAlongHighlighterTest.kt idioms closely. The main minor blemish is adding a second Decided bullet in the inline-code
section of docs/reading-markdown.md alongside the existing one.


## Variant neon-junie-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r4
* Last commit: bc4a5024e8279f779c4f63fae9ba8fb528f874fe
* Letter: G
* Total: 8.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3311 | 7.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 21956822 | 8.9 |
| cost | 9.948323 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Strictly meets R1, R2, R3, R5, R6 and
R7, keeping leading code white space inside the quotation marks on adjacent sentence or clause cuts, distinguishing
authored opening quotes from added ones, and keeping caret placement consistent. However, SpokenMarkdown.kt leaves
offsetsOf unchanged, so double-backtick and multiline inline code can still map highlight offsets to backtick
delimiters.

The code is easy to read and to change, and its tests are to the point: Cleanly structured with tight invariants such as
preserving CodeMark.quoted across PlacedWords.slice, sharp unit tests across PlacedPartsTest, PartOfTheFileTest and
ReadingSegmentsTest, and an end-to-end engine-call test in ReadFromTheCaretTest.kt. Minor drawbacks are
cutAfterWhiteSpace handling both quoted and unquoted modes in one function, no end-to-end highlight test, and Unicode
escapes in test expectations.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding Kotlin
style, comment voice, aligned Markdown table in docs/reading-markdown.md, wrapped sample paragraphs and
ReadFromTheCaretTest.kt patterns well. Minor deviations are using Unicode escapes in Kotlin test strings, replacing
MAXIMUM_PIECE_BYTES with 399 and leaving aSentenceWithInlineCodeInItIsOneSentenceAcrossTheSilences unrenamed.


## Variant neon-agy-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r4
* Last commit: afb53b68c13f485702c756e3e1a076494916e57f
* Letter: F
* Total: 8.3
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 21852398 | 8.9 |
| cost | 8.713556 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R7 cleanly, including
accurate sentence and clause cut checks with code masking via cutsAtEnd and precise sourceSpans-based highlight offsets
for double-backtick, multiline and blockquote inline code. The only minor edge-case departure is placing leading code
white space outside the opening mark when an adjacent cut falls there.

The code is easy to read and to change, and its tests are to the point: The production code is well decomposed and pure,
with clear helpers in QuotedCode.kt, TextPieces.kt and SpokenMarkdown.kt, and sharp unit tests in
ReadingSegmentsTest.kt. However, no end-to-end tests were added in src/test/ to verify highlighting or engine calls, and
using Unicode escapes instead of literal quotation marks makes the test assertions harder to read.

The change follows the conventions of the code around it, in its code and in its tests: Keeps MAXIMUM_PIECE_BYTES - 1
and wraps README.md and samples/markdown-features.md cleanly, but breaks the Markdown table column alignment and uses
2-space sub-bullet indentation in docs/reading-markdown.md. It also leaves the stale test name
aSentenceWithInlineCodeInItIsOneSentenceAcrossTheSilences and uses Unicode escapes throughout Kotlin test assertions.

