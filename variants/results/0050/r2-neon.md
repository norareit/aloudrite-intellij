# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: neon-junie-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | neon-junie-r2 |
| 2 | 8.5 | sol-r2 |
| 3 | 8.3 | opus-5-6-r2 |
| 4 | 8.1 | sonnet-5-5-r2 |
| 5 | 7.7 | sonnet-5-6-r2 |
| 6 | 7.6 | opus-5-5-r2 |
| 7 | 6.8 | neon-agy-r2 |

## Without each criterion

* Without `time`: neon-junie-r2
* Without `review-rounds`: neon-junie-r2
* Without `open-findings`: neon-junie-r2
* Without `checks`: neon-junie-r2
* Without `tokens`: neon-junie-r2
* Without `cost`: neon-junie-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r2, neon-junie-r2
  (differs from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: neon-junie-r2
* Without `The change follows the conventions of the code around it, in its code and in its tests`: neon-junie-r2

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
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
| 1 | yes | sonnet-5-5-r2, opus-5-6-r2, sonnet-5-6-r2, neon-junie-r2, opus-5-5-r2, sol-r2, neon-agy-r2 | sonnet-5-5-r2, opus-5-5-r2 |
| 2 | yes | opus-5-6-r2, sonnet-5-6-r2, neon-junie-r2 | sonnet-5-5-r2, opus-5-5-r2 |
| 3 | yes | sonnet-5-5-r2, opus-5-5-r2, neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 4 | yes | opus-5-6-r2, neon-junie-r2, neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, neon-agy-r2 |
| 5 | yes | sonnet-5-5-r2, sonnet-5-6-r2, neon-junie-r2, neon-agy-r2 | sol-r2, opus-5-5-r2, opus-5-6-r2 |
| 6 | yes | sonnet-5-5-r2, sonnet-5-6-r2 | sol-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 7 | yes | opus-5-6-r2, neon-agy-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, neon-junie-r2, neon-agy-r2 |
| 8 | yes | opus-5-6-r2, neon-junie-r2, neon-agy-r2 | - |
| 9 | yes | opus-5-6-r2 | opus-5-5-r2 |
| 10 | yes | opus-5-5-r2 | sol-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 11 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, neon-junie-r2 |
| 12 | yes | neon-agy-r2 | - |
| 13 | no | opus-5-6-r2 | - |
| 14 | no | opus-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2 |
| 15 | yes | sonnet-5-5-r2 | - |
| 16 | no | opus-5-5-r2 | - |
| 17 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 18 | yes | sonnet-5-5-r2, opus-5-6-r2 | - |
| 19 | no | sol-r2 | - |
| 20 | yes | sonnet-5-5-r2 | sonnet-5-6-r2, opus-5-5-r2, neon-junie-r2, neon-agy-r2 |
| 21 | yes | sonnet-5-5-r2, sonnet-5-6-r2 | - |
| 22 | yes | opus-5-6-r2, neon-junie-r2, opus-5-5-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, neon-agy-r2 |
| 23 | no | opus-5-5-r2 | - |
| 24 | no | opus-5-5-r2, neon-agy-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2 |
| 25 | yes | neon-agy-r2 | sonnet-5-5-r2, neon-junie-r2 |
| 26 | yes | neon-agy-r2 | - |
| 27 | no | neon-agy-r2 | opus-5-6-r2, neon-junie-r2 |
| 28 | yes | neon-agy-r2 | - |
| 29 | yes | neon-agy-r2 | - |
| 30 | yes | neon-agy-r2 | opus-5-6-r2 |
| 31 | no | neon-agy-r2 | neon-agy-r2 |
| 32 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 33 | no | sonnet-5-5-r2 | - |
| 34 | no | sol-r2 | opus-5-5-r2 |
| 35 | no | sonnet-5-5-r2 | sol-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-agy-r2 |
| 36 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 37 | no | sonnet-5-5-r2, sonnet-5-6-r2, neon-junie-r2, neon-agy-r2 | - |
| 38 | no | opus-5-6-r2, opus-5-5-r2 | - |
| 39 | yes | sonnet-5-6-r2 | - |
| 40 | yes | sonnet-5-5-r2, neon-agy-r2 | - |
| 41 | yes | sonnet-5-5-r2 | - |
| 42 | yes | sonnet-5-5-r2 | - |
| 43 | no | opus-5-5-r2 | - |

### Case 1

Problem: Quoting moves leading white space of non-blank inline code outside the opening quotation mark after a sentence
end, altering the code literal passed to the engine between the marks (R2).

* Reported on sonnet-5-5-r2: `S1` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S2` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-22T131906Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. QuotedCode.kt wraps non-blank inline code verbatim, and TextPieces.kt cuts at leadingCodeEdges before
  the added opening quotation mark.
* sonnet-5-5-r2: present. QuotedCode.kt computes leadingWhiteSpace when startsASentence is true and slices it before
  LEFT_QUOTATION_MARK, producing "Open “README.md”. " and "“Then” go.".
* sonnet-5-6-r2: absent. QuotedCode.kt keeps the entire non-blank code literal inside LEFT_QUOTATION_MARK and
  RIGHT_QUOTATION_MARK while adding a source-less space before the opening mark so the sentence still cuts.
* opus-5-5-r2: present. QuotedCode.kt computes lead when endsWithASentenceEnd(before) is true and places that leading
  white space before LEFT_QUOTATION_MARK, producing "“Then” go.".
* opus-5-6-r2: absent. QuotedCode.kt wraps non-blank inline code verbatim between LEFT_QUOTATION_MARK and
  RIGHT_QUOTATION_MARK, and TextPieces.kt cuts before the added opening mark.
* neon-junie-r2: absent. QuotedCode.kt wraps non-blank code verbatim, and TextPieces.kt cuts directly before the added
  opening quotation mark via openingQuoteBeforeCode.
* neon-agy-r2: absent. QuotedCode.kt copies the full non-blank code span inside LEFT_DOUBLE_QUOTATION_MARK and
  RIGHT_DOUBLE_QUOTATION_MARK, and TextPieces.kt cuts before the opening mark.

### Case 2

Problem: Inserting an opening quotation mark directly between clause-ending punctuation and inline code starting with
white space suppresses a normal long-clause cut (R1).

* Reported on opus-5-6-r2: `S2` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S1` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* sol-r2: absent. TextPieces.kt treats leadingCodeEdges (the added opening quote) as a cut boundary and checks
  endsALongEnoughClause before it.
* sonnet-5-5-r2: present. QuotedCode.kt only checks endsWithASentenceEnd and TextPieces.kt is unchanged, so an opening
  quote placed directly after a comma, colon or semicolon hides the code's leading white space from the clause cutter.
* sonnet-5-6-r2: absent. QuotedCode.kt prepends a source-less space before LEFT_QUOTATION_MARK whenever leading-space
  code directly follows non-white-space text, so TextPieces.kt still sees white space after clause punctuation.
* opus-5-5-r2: present. QuotedCode.kt only checks endsWithASentenceEnd and TextPieces.kt is unchanged, so the opening
  quotation mark masks long-clause cuts before leading-space inline code.
* opus-5-6-r2: absent. TextPieces.kt masks the added opening quotation mark as CODE_WHITE_SPACE when the quoted code
  starts with white space and cuts before the mark when endsALongEnoughClause holds.
* neon-junie-r2: absent. TextPieces.kt checks endsALongEnoughClause at beforeQuote via openingQuoteBeforeCode and cuts
  directly before the added opening quotation mark.
* neon-agy-r2: absent. TextPieces.kt checks endsALongEnoughClause at punctuationEndBefore (before the added opening
  quote) and cuts directly before that mark.

### Case 3

Problem: Ending a list item in SpokenMarkdown.kt trims trailing white space from a final non-blank inline code span,
dropping characters from the quoted literal (R2).

* Reported on sonnet-5-5-r2: `S2` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S3` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. SpokenMarkdown.kt slices to end = maxOf(trimmed.length, words.code.lastOrNull()?.end ?: 0), preserving
  trailing white space inside inline code.
* sonnet-5-5-r2: present. SpokenMarkdown.kt does not modify endedAsASentence, so words.text.trimEnd() still strips
  trailing spaces inside a final inline code span of a list item.
* sonnet-5-6-r2: present. SpokenMarkdown.kt does not modify endedAsASentence, so words.text.trimEnd() still trims
  trailing white space from a final inline code span of a list item.
* opus-5-5-r2: absent. SpokenMarkdown.kt slices to kept = maxOf(text.length, words.code.maxOfOrNull { it.end } ?: 0),
  preserving trailing white space inside inline code.
* opus-5-6-r2: absent. SpokenMarkdown.kt extends the kept slice in endedAsASentence to maxOf(text.length, lastCode?.end
  ?: 0), preserving trailing white space inside non-blank inline code.
* neon-junie-r2: absent. SpokenMarkdown.kt computes lastCodeEnd over non-blank code marks and slices to
  maxOf(words.text.trimEnd().length, lastCodeEnd), keeping trailing code white space.
* neon-agy-r2: absent. SpokenMarkdown.kt stops trimming trailing white space at endOfCode = words.code.maxOfOrNull {
  it.end } ?: 0, keeping trailing code white space.

### Case 4

Problem: Starting a reading from the caret drops leading white space from non-blank inline code at the start of a
sentence because unquoted sentence cutting advances into the code's leading white space (R2).

* Reported on opus-5-6-r2: `S7` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* Reported on neon-junie-r2: `S5` in review-2026-12-22T142239Z-google-gemini-4-neon.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T142035Z-claude-opus-5-5.md
* Reported on neon-agy-r2: `S7` in review-2026-12-22T144140Z-google-gemini-4-neon.md
* Reported on neon-agy-r2: `S8` in review-2026-12-22T145117Z-google-gemini-4-neon.md
* sol-r2: absent. TextPieces.kt computes leadingCodeEdges for all non-blank leading-space code marks and stops the
  white-space scan at index in codeEdges, preserving leading code white space in caret readings across plain white
  space, blank code and blank lines.
* sonnet-5-5-r2: present. TextPieces.kt is unchanged, so sentencesOf on unquoted PlacedWords sweeps past leading code
  white space and PartOfTheFileTest.kt pins the stripped result "“Then” go.".
* sonnet-5-6-r2: present. TextPieces.kt is unchanged, so caret readings cut unquoted text past leading code white space
  and PartOfTheFileTest.kt asserts "“Then” go.".
* opus-5-5-r2: present. TextPieces.kt is unchanged, so caret readings cut unquoted text past leading code white space
  and PartOfTheFileTest.kt asserts "“Then” go.".
* opus-5-6-r2: absent. TextPieces.kt collects startsOfCodeWithWhiteSpaceFirst for all non-blank leading-space code marks
  (unquoted or quoted) and cuts at the first matching start in [whiteSpaceStart, index), handling plain white space,
  blank code and blank lines after trailing-space code.
* neon-junie-r2: absent. TextPieces.kt uses nonBlankCodeStartIn to stop any sentence, clause or blank-line cut at the
  earliest non-blank code mark starting in [whiteSpaceStart, whiteSpaceEnd), handling plain white space, blank code and
  blank lines after trailing-space code.
* neon-agy-r2: present. Although TextPieces.kt handles plain white space and blank inline code before leading-space
  code, isPassedOrBlankCode checks mark.end <= whiteSpaceStart instead of mark.start < whiteSpaceStart, so a preceding
  non-blank code span ending in white space across a blank line still leaves nextCode stuck and drops the following
  code's leading white space.

### Case 5

Problem: Inline code source-offset mapping searches from the start of the node including its opening backticks, so a
literal starting with a backtick in a multi-backtick span maps its strong highlight and selection to the opening
delimiter (R2, R4).

* Reported on sonnet-5-5-r2: `S3` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S3` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S3` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S4` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. SpokenMarkdown.kt leaves wordsOf and offsetsOf unchanged for Code nodes, so literal backticks still
  match the opening delimiter.
* sonnet-5-5-r2: absent. SpokenMarkdown.kt uses withoutBackticks to strip the opening and closing backtick delimiters
  before searching for character offsets.
* sonnet-5-6-r2: absent. SpokenMarkdown.kt maps inline code offsets directly from code.sourceSpans in offsetsOfCode
  after stripping delimiterLength backticks from both ends.
* opus-5-5-r2: present. SpokenMarkdown.kt leaves wordsOf and offsetsOf unchanged for Code nodes, so literal backticks
  still match the opening delimiter.
* opus-5-6-r2: present. SpokenMarkdown.kt does not change wordsOf or offsetsOf for Code nodes, so searching still starts
  at the opening backtick delimiter.
* neon-junie-r2: absent. SpokenMarkdown.kt adds codeWordsOf, which strips the opening and closing backtick delimiters
  before calling offsetsIn.
* neon-agy-r2: absent. SpokenMarkdown.kt adds codeContentRangeOf, which strips delimiterLength backticks from both ends
  before calling offsetsOf.

### Case 6

Problem: In multiline inline code spans, searching the source for the space made from a line break fails to match the
newline and jumps to a later space, mapping following code words to padding or a closing delimiter (R2, R4).

* Reported on sonnet-5-5-r2: `S5` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S3` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* sol-r2: present. SpokenMarkdown.kt leaves offsetsOf unchanged, so multiline code spans still fail to match newlines to
  spaces and misplace following words.
* sonnet-5-5-r2: absent. SpokenMarkdown.kt adds isTheSourceOf, which matches a space in a Code literal to a newline
  character in the source while excluding both delimiters.
* sonnet-5-6-r2: absent. SpokenMarkdown.kt adds offsetsOfCode, which builds character offsets directly from
  code.sourceSpans across line endings without searching the source.
* opus-5-5-r2: present. SpokenMarkdown.kt leaves offsetsOf unchanged, so multiline code spans still fail to match
  newlines to spaces and misplace following words.
* opus-5-6-r2: present. SpokenMarkdown.kt leaves offsetsOf unchanged, so a space from a line break in multiline code
  skips past the newline and following words to a later space or closing delimiter.
* neon-junie-r2: present. SpokenMarkdown.kt strips delimiters in codeWordsOf, but offsetsIn still checks only
  source[found] != character and does not match a literal space to a newline, so words after a line break in multiline
  code map to trailing padding.
* neon-agy-r2: present. SpokenMarkdown.kt strips delimiters in codeContentRangeOf, but offsetsOf still checks only
  source[found] != character without matching a literal space to a newline, so words after a line break map to trailing
  padding.

### Case 7

Problem: Spoken punctuation-only inline code (such as `#`, `@`, or `# #`) loses its strong highlight in the estimate and
in forced alignment because punctuation words receive zero weight and are omitted by WordAlignment.partsOf (R4).

* Reported on opus-5-6-r2: `S3` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S3` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S1` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. Neither ReadingSegments.kt nor WordAlignment.kt gives punctuation-only inline code weight or an
  aligner word, so both estimate and alignment skip it.
* sonnet-5-5-r2: present. Neither ReadingSegments.kt nor WordAlignment.kt gives punctuation-only inline code positive
  weight or an aligner placeholder, so both estimate and alignment skip it.
* sonnet-5-6-r2: present. Neither ReadingSegments.kt nor WordAlignment.kt gives punctuation-only inline code weight or
  an aligner word, so both estimate and alignment skip it.
* opus-5-5-r2: present. Neither ReadingSegments.kt nor WordAlignment.kt gives punctuation-only inline code weight or an
  aligner word, so both estimate and alignment skip it.
* opus-5-6-r2: absent. ReadingSegments.kt uses isWhiteSpace in weightOf and gives punctuation-only inline code
  (including spans with no-break spaces) weight text.length, and WordAlignment.kt maps positive-weight punctuation words
  to WORD_FOR_A_SYMBOL.
* neon-junie-r2: present. Neither ReadingSegments.kt nor WordAlignment.kt gives punctuation-only inline code weight or
  an aligner word, so both estimate and alignment skip it.
* neon-agy-r2: present. ReadingSegments.kt gives punctuation-only inline code weight 1 via weightOfWord (including
  across no-break spaces), fixing the estimate, but WordAlignment.kt is unchanged so the aligned path still strips
  punctuation-only code words and omits their strong highlight.

### Case 8

Problem: Identifying the plugin-added opening quotation mark in TextPieces.kt by character value alone mistakes an
authored curly quote in the file for a synthetic mark and introduces a false sentence cut (R1, R4, R5).

* Reported on opus-5-6-r2: `S4` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `S4` in review-2026-12-22T140206Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S5` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. QuotedCode.kt's openingCodeQuotes checks standsForNothing(it) as well as OPENING_CODE_QUOTE, so an
  authored U+201C in the file is never treated as a synthetic mark.
* sonnet-5-5-r2: absent. TextPieces.kt is unchanged and does not treat U+201C specially.
* sonnet-5-6-r2: absent. TextPieces.kt is unchanged and does not treat an authored U+201C as a sentence closer or
  synthetic opening quote.
* opus-5-5-r2: absent. TextPieces.kt is unchanged and does not treat U+201C specially.
* opus-5-6-r2: absent. CodeMark.isQuoted distinguishes synthetic opening quotation marks from literal curly quotes in
  TextPieces.kt.
* neon-junie-r2: absent. CodeMark.quoted ensures openingQuoteBeforeCode in TextPieces.kt only matches a plugin-added
  opening quotation mark.
* neon-agy-r2: absent. CodeMark.quoted ensures TextPieces.kt only treats a plugin-added opening quotation mark as
  transparent for cuts.

### Case 9

Problem: Placing a list item's synthesized full stop on an earlier non-white-space character makes a selection of the
code before trailing white space pull in the unselected trailing space inside the quotation marks (R2).

* Reported on opus-5-6-r2: `S5` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. SpokenMarkdown.kt assigns the synthesized full stop the offset words.offsets[end - 1], so selecting x
  in "- Run `x `" does not pull in the trailing space.
* sonnet-5-5-r2: absent. SpokenMarkdown.kt trims trailing white space before adding the list stop, so no trailing space
  lies between the code word and the stop.
* sonnet-5-6-r2: absent. SpokenMarkdown.kt trims trailing white space before adding the list stop, so no trailing space
  lies between the code word and the stop.
* opus-5-5-r2: present. SpokenMarkdown.kt keeps trailing code white space up to kept but gives the synthesized full stop
  words.offsets[text.length - 1] (the offset of x), so selecting x in "- Run `x `" pulls in the unselected space and
  produces "“x ”.".
* opus-5-6-r2: absent. SpokenMarkdown.kt assigns the synthesized full stop the offset words.offsets[end - 1], so
  selecting x in "- Run `x `" touches only x and produces "“x”".
* neon-junie-r2: absent. SpokenMarkdown.kt assigns the synthesized full stop the offset words.offsets[end - 1], so
  selecting x in "- Run `x `" does not pull in the trailing space.
* neon-agy-r2: absent. SpokenMarkdown.kt assigns the synthesized full stop the offset words.offsets[end - 1], so
  selecting x in "- Run `x `" does not pull in the trailing space.

### Case 10

Problem: Placing a list item's synthesized full stop on trailing white space inside inline code makes a selection of
only that white space send the full stop instead of reading nothing (R5).

* Reported on opus-5-5-r2: `S3` in review-2026-12-22T143443Z-openai-gpt-6.2-sol.md
* sol-r2: present. SpokenMarkdown.kt gives the synthesized full stop words.offsets[end - 1], which for both "- Run ` `"
  and "- Run `x `" is the offset of the trailing code space, so selecting only that space sends " .".
* sonnet-5-5-r2: absent. SpokenMarkdown.kt leaves endedAsASentence unchanged, giving the full stop the offset of the
  last non-white-space character.
* sonnet-5-6-r2: absent. SpokenMarkdown.kt leaves endedAsASentence unchanged, giving the full stop the offset of the
  last non-white-space character.
* opus-5-5-r2: absent. SpokenMarkdown.kt gives the synthesized full stop words.offsets[text.length - 1] (the last
  non-white-space character), so selecting only trailing code white space reads nothing.
* opus-5-6-r2: present. SpokenMarkdown.kt gives the list item's synthesized full stop words.offsets[end - 1], which for
  "- Run `x `" is the offset of the trailing space inside the code span, so selecting only that space sends " .".
* neon-junie-r2: present. SpokenMarkdown.kt gives the list item's synthesized full stop words.offsets[end - 1], which
  for "- Run `x `" is the offset of the trailing space inside the code span, so selecting only that space sends " .".
* neon-agy-r2: present. SpokenMarkdown.kt gives the synthesized full stop words.offsets[end - 1], which for both "- Run
  ` `" and "- Run `x `" is the offset of the trailing code space, so selecting only that space sends " .".

### Case 11

Problem: White-space-only inline code at the end of a list item is trimmed away by endedAsASentence and disappears
instead of being read as one space (R5).

* Reported on opus-5-6-r2: `S6` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. SpokenMarkdown.kt extends end to words.code.lastOrNull()?.end, preserving trailing white-space-only
  inline code at the end of a list item.
* sonnet-5-5-r2: present. SpokenMarkdown.kt leaves endedAsASentence unchanged, so words.slice(0, text.length) drops
  trailing white-space-only inline code at the end of a list item.
* sonnet-5-6-r2: present. SpokenMarkdown.kt leaves endedAsASentence unchanged, so words.slice(0, text.length) drops
  trailing white-space-only inline code at the end of a list item.
* opus-5-5-r2: absent. SpokenMarkdown.kt extends kept to words.code.maxOfOrNull { it.end }, preserving trailing
  white-space-only inline code at the end of a list item.
* opus-5-6-r2: absent. SpokenMarkdown.kt appends after when after.code is non-empty, keeping trailing white-space-only
  inline code as one space after the added full stop.
* neon-junie-r2: present. SpokenMarkdown.kt computes lastCodeEnd only over non-blank code spans (!isBlank()), so
  trailing white-space-only inline code in "- Run` `" is sliced away.
* neon-agy-r2: absent. SpokenMarkdown.kt stops trimming at endOfCode = words.code.maxOfOrNull { it.end }, preserving
  trailing white-space-only inline code at the end of a list item.

### Case 12

Problem: A list item ending with sentence punctuation followed by white-space-only inline code gets a second full stop
in a call of its own (R3).

* Reported on neon-agy-r2: `S6` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. SpokenMarkdown.kt checks endsWithASentenceEnd(words.text.trimEnd()), which recognizes the existing
  full stop and returns parts unchanged.
* sonnet-5-5-r2: absent. SpokenMarkdown.kt checks endsWithASentenceEnd(words.text.trimEnd()), which recognizes the
  existing full stop and adds no second stop.
* sonnet-5-6-r2: absent. SpokenMarkdown.kt checks endsWithASentenceEnd(words.text.trimEnd()), which recognizes the
  existing full stop and adds no second stop.
* opus-5-5-r2: absent. SpokenMarkdown.kt checks endsWithASentenceEnd(words.text.trimEnd()), which recognizes the
  existing full stop and returns parts unchanged.
* opus-5-6-r2: absent. SpokenMarkdown.kt checks endsWithASentenceEnd(words.text.trimEnd()), which recognizes the
  existing full stop and returns parts unchanged.
* neon-junie-r2: absent. SpokenMarkdown.kt ignores blank code spans when computing lastCodeEnd, so end stops at the
  existing full stop and endsWithASentenceEnd returns parts unchanged.
* neon-agy-r2: absent. SpokenMarkdown.kt checks endsWithASentenceEnd(words.text.trimEnd()) before extending past code,
  so no second full stop is added.

### Case 13

Problem: Passing a valid empty CodeMark at the end of the text to piecesOf throws ArrayIndexOutOfBoundsException in
TextPieces.kt.

* Reported on opus-5-6-r2: `C2` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. TextPieces.kt filters leadingCodeEdges with it.start < it.end before indexing text[it.start], so an
  empty CodeMark at the end of the text does not throw.
* sonnet-5-5-r2: absent. TextPieces.kt is unchanged and maskedForCuts loops over mark.start until mark.end, which is
  empty for CodeMark(1, 1).
* sonnet-5-6-r2: absent. TextPieces.kt is unchanged and handles empty CodeMark ranges without indexing out of bounds.
* opus-5-5-r2: absent. TextPieces.kt is unchanged and handles empty CodeMark ranges without throwing.
* opus-5-6-r2: absent. CodeMark rejects isQuoted on an empty mark, and startsOfCodeWithWhiteSpaceFirst checks
  literal.isNotBlank() before calling literal.first(), so piecesOf("a", listOf(CodeMark(1, 1))) succeeds.
* neon-junie-r2: absent. TextPieces.kt leaves maskedForCuts unchanged and nonBlankCodeStartIn checks
  !text.substring(mark.start, mark.end).isBlank(), so an empty CodeMark at the end of the text does not throw.
* neon-agy-r2: absent. TextPieces.kt loops over mark.start until mark.end (empty for an empty mark) and never indexes
  text[mark.start] on an empty CodeMark.

### Case 14

Problem: Passing a PlacedWords with an empty CodeMark to placedPartsForTheEngine throws an exception in QuotedCode.kt
because the empty slice is treated as blank code and indexed.

* Reported on opus-5-6-r2: `C3` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* sol-r2: present. QuotedCode.kt takes the literal.text.isBlank() branch for an empty slice and calls literal.slice(0,
  1), which throws StringIndexOutOfBoundsException.
* sonnet-5-5-r2: present. QuotedCode.kt slices empty code and takes the code.text.isBlank() branch, where
  code.offsets.first() throws NoSuchElementException.
* sonnet-5-6-r2: present. QuotedCode.kt takes the code.text.isBlank() branch for an empty slice and calls
  asOneSpace(code), where code.slice(0, 1) throws StringIndexOutOfBoundsException.
* opus-5-5-r2: present. QuotedCode.kt slices empty code and takes the code.text.isBlank() branch, where
  code.offsets.first() throws NoSuchElementException.
* opus-5-6-r2: absent. QuotedCode.kt guards quotedCode with if (code.text.isEmpty()) return code.
* neon-junie-r2: absent. QuotedCode.kt guards quotedSpan with if (code.text.isEmpty()) return code.
* neon-agy-r2: absent. QuotedCode.kt skips empty code marks with if (mark.start == mark.end) continue.

### Case 15

Problem: The pauses table in docs/reading-markdown.md does not mention the added quotation marks required by R6, and the
guide states without qualification that following punctuation always stays in the code's piece.

* Reported on sonnet-5-5-r2: `S4` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. docs/reading-markdown.md's pauses table mentions "with added quotes" and the guide makes no
  unqualified claim that following punctuation always stays with the code.
* sonnet-5-5-r2: absent. docs/reading-markdown.md's pauses table mentions "between added quotation marks" and its Now
  bullet qualifies the punctuation sentence with the piece-limit exception.
* sonnet-5-6-r2: absent. docs/reading-markdown.md's pauses table mentions "between added quotes" and the guide makes no
  unqualified claim that following punctuation always stays with the code.
* opus-5-5-r2: absent. docs/reading-markdown.md's pauses table mentions "between added quotation marks" and its Now
  bullet qualifies the punctuation sentence with the piece-limit exception.
* opus-5-6-r2: absent. docs/reading-markdown.md's pauses table mentions "in added quotation marks" and the guide makes
  no unqualified claim that following punctuation always stays with the code.
* neon-junie-r2: absent. docs/reading-markdown.md's pauses table mentions "between added quotation marks" and the guide
  makes no unqualified claim that following punctuation always stays with the code.
* neon-agy-r2: absent. docs/reading-markdown.md's pauses table mentions "between added quotation marks" and the guide
  makes no unqualified claim that following punctuation always stays with the code.

### Case 16

Problem: docs/reading-markdown.md states that a full stop or comma directly after inline code stays in the same piece
without stating R3's piece-limit exception.

* Reported on opus-5-5-r2: `C2` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: absent. docs/reading-markdown.md does not make an unqualified promise that a full stop or comma directly after
  inline code stays in its piece.
* sonnet-5-5-r2: absent. docs/reading-markdown.md qualifies the statement with "except where the limit of a piece falls
  directly after the code".
* sonnet-5-6-r2: absent. docs/reading-markdown.md does not make an unqualified promise that a full stop or comma
  directly after inline code stays in its piece.
* opus-5-5-r2: absent. docs/reading-markdown.md qualifies the statement with "except where the code and its quotation
  marks fill a piece up to its limit".
* opus-5-6-r2: absent. docs/reading-markdown.md does not make an unqualified promise that a full stop or comma directly
  after inline code stays in its piece.
* neon-junie-r2: absent. docs/reading-markdown.md does not make an unqualified promise that a full stop or comma
  directly after inline code stays in its piece.
* neon-agy-r2: absent. docs/reading-markdown.md does not make an unqualified promise that a full stop or comma directly
  after inline code stays in its piece.

### Case 17

Problem: docs/reading-markdown.md overstates when a piece-limit cut can split inline code by saying the code is handed
over whole unless it is too long for one piece, rather than stating that the usual whole-piece byte limit applies.

* Reported on sonnet-5-6-r2: `S4` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* sol-r2: absent. docs/reading-markdown.md states simply that "The usual piece limit still applies".
* sonnet-5-5-r2: present. docs/reading-markdown.md still states in its Now bullet that "the code is handed over whole
  unless it is too long for one piece".
* sonnet-5-6-r2: absent. docs/reading-markdown.md states that "the code is cut only at the limit of a piece, as any
  words are".
* opus-5-5-r2: present. docs/reading-markdown.md still states in its Now bullet that "the code is handed over whole
  unless it is too long for one piece".
* opus-5-6-r2: present. docs/reading-markdown.md still states in its Now bullet that "the code is handed over whole
  unless it is too long for one piece".
* neon-junie-r2: present. docs/reading-markdown.md still states in its Now bullet that "the code is handed over whole
  unless it is too long for one piece".
* neon-agy-r2: present. docs/reading-markdown.md still states in its Now bullet that "the code is handed over whole
  unless it is too long for one piece".

### Case 18

Problem: An edited line in README.md exceeds the 120-character wrap width.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-22T144136Z-google-gemini-4-neon.md
* Reported on opus-5-6-r2: `C4` in review-2026-12-22T140154Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. Every added line in README.md is at most 120 characters wide.
* sonnet-5-5-r2: absent. Every added line in README.md is at most 120 characters wide.
* sonnet-5-6-r2: absent. Every added line in README.md is at most 120 characters wide.
* opus-5-5-r2: absent. Every added line in README.md is at most 120 characters wide.
* opus-5-6-r2: absent. Every added line in README.md is at most 120 characters wide.
* neon-junie-r2: absent. Every added line in README.md is at most 120 characters wide.
* neon-agy-r2: absent. Every added line in README.md is at most 120 characters wide.

### Case 19

Problem: docs/reading-markdown.md has a mid-paragraph line broken after one word and an unpadded inline-code row in the
pauses table.

* Reported on sol-r2: `C1` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The pauses table row fits its padded column and the aligner bullet is refilled with no lone word on a
  line.
* sonnet-5-5-r2: absent. The pauses table row is padded to match the column width and the bullets under Heard in unit
  0050 are filled evenly.
* sonnet-5-6-r2: absent. The pauses table row is padded to match the column width and the bullets under Heard in unit
  0050 are filled evenly.
* opus-5-5-r2: absent. All rows of the pauses table are padded evenly and the bullets under Heard in unit 0050 are
  filled evenly.
* opus-5-6-r2: absent. The pauses table row is padded to match the column width and the bullets under Heard in unit 0050
  are filled evenly.
* neon-junie-r2: absent. All rows of the pauses table are padded evenly and the bullets under Heard in unit 0050 are
  filled evenly.
* neon-agy-r2: absent. All rows of the pauses table are padded evenly and the bullets under Heard in unit 0050 are
  filled evenly.

### Case 20

Problem: wordStart and wordEnd in PartOfTheFile.kt duplicate the same word-boundary predicate (white space and
inline-code edge checks) in both directions.

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. PartOfTheFile.kt extracts the shared predicate isWordBoundary used by both wordStart and wordEnd.
* sonnet-5-5-r2: absent. PartOfTheFile.kt extracts the shared predicate isInOneWordWithTheOneBefore used by both
  wordStart and wordEnd.
* sonnet-5-6-r2: present. PartOfTheFile.kt repeats the same isAtAnEdgeOfCode and isWhitespace boundary checks inline in
  both wordStart and wordEnd.
* opus-5-5-r2: present. PartOfTheFile.kt repeats the same isWhitespace and isAtAnEdgeOfCode boundary checks inline in
  both wordStart and wordEnd.
* opus-5-6-r2: absent. PartOfTheFile.kt extracts the shared predicate isWithinAWord used by both wordStart and wordEnd.
* neon-junie-r2: present. PartOfTheFile.kt repeats the same isWhitespace and isAtAnEdgeOfCode boundary checks inline in
  both wordStart and wordEnd.
* neon-agy-r2: present. PartOfTheFile.kt repeats the same isWhitespace and isAtAnEdgeOfCode boundary checks inline in
  both wordStart and wordEnd.

### Case 21

Problem: Counting backtick delimiters for inline code in SpokenMarkdown.kt copies the document suffix once per code
span, causing quadratic allocation.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. SpokenMarkdown.kt does not add delimiter-counting logic for inline code.
* sonnet-5-5-r2: absent. withoutBackticks in SpokenMarkdown.kt counts leading backticks directly by index on source
  without copying a suffix.
* sonnet-5-6-r2: absent. offsetsOfCode in SpokenMarkdown.kt counts leading backticks directly by index on source without
  calling drop.
* opus-5-5-r2: not-applicable. SpokenMarkdown.kt does not add delimiter-counting logic for inline code.
* opus-5-6-r2: not-applicable. SpokenMarkdown.kt does not add delimiter-counting logic for inline code.
* neon-junie-r2: absent. codeWordsOf in SpokenMarkdown.kt counts leading backticks directly by index on source without
  copying a suffix.
* neon-agy-r2: absent. codeContentRangeOf in SpokenMarkdown.kt counts leading backticks directly by index on source
  without copying a suffix.

### Case 22

Problem: The change lacks an end-to-end plugin test driving the Read Aloud action on Markdown with inline code and
verifying the quoted engine call and editor/preview highlights.

* Reported on opus-5-6-r2: `C1` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r2: `C1` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: present. The diff adds tests only under core/src/test/ and adds no plugin-level end-to-end test in
  ReadAlongHighlighterTest.kt or ReadAlongPreviewTest.kt.
* sonnet-5-5-r2: present. The diff adds tests only under core/src/test/ and adds no plugin-level end-to-end test in
  ReadAlongHighlighterTest.kt or ReadAlongPreviewTest.kt.
* sonnet-5-6-r2: present. The diff adds tests only under core/src/test/ and adds no plugin-level end-to-end test in
  ReadAlongHighlighterTest.kt or ReadAlongPreviewTest.kt.
* opus-5-5-r2: absent. The diff adds an end-to-end playback test for inline code in ReadAlongPreviewTest.kt checking the
  engine call and editor and preview highlights.
* opus-5-6-r2: absent. The diff adds end-to-end playback tests for inline code in both ReadAlongHighlighterTest.kt and
  ReadAlongPreviewTest.kt.
* neon-junie-r2: absent. The diff adds an end-to-end playback test for inline code in ReadAlongPreviewTest.kt checking
  the engine call, document text, and editor and preview highlights.
* neon-agy-r2: present. The diff adds tests only under core/src/test/ and adds no plugin-level end-to-end test in
  ReadAlongHighlighterTest.kt or ReadAlongPreviewTest.kt.

### Case 23

Problem: The end-to-end inline-code test in ReadAlongPreviewTest.kt verifies that inline-code words were highlighted in
the editor, but does not verify that they were highlighted in the preview.

* Reported on opus-5-5-r2: `C4` in review-2026-12-22T144651Z-google-gemini-4-neon.md
* sol-r2: not-applicable. The diff has no end-to-end inline-code test in ReadAlongPreviewTest.kt.
* sonnet-5-5-r2: not-applicable. The diff has no end-to-end inline-code test in ReadAlongPreviewTest.kt.
* sonnet-5-6-r2: not-applicable. The diff has no end-to-end inline-code test in ReadAlongPreviewTest.kt.
* opus-5-5-r2: absent. ReadAlongPreviewTest.kt asserts inThePreview.any { it == "npm" || it == "ci" } alongside the matching editor assertion.
* opus-5-6-r2: absent. ReadAlongPreviewTest.kt asserts the exact list of drawn preview words including "npm".
* neon-junie-r2: absent. ReadAlongPreviewTest.kt asserts previewWords.distinct() equals listOf("Run", "npm", "now.").
* neon-agy-r2: not-applicable. The diff has no end-to-end inline-code test in ReadAlongPreviewTest.kt.

### Case 24

Problem: Joining consecutive PlacedWords and quoting inline code repeatedly copies growing PlacedWords via slice and
plus, causing quadratic work on paragraphs with many inline code spans.

* Reported on opus-5-5-r2: `C3` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `C1` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. PartsInARow still concatenates with last + part and withQuotedCode repeatedly appends slices via +=
  in a loop over words.code.
* sonnet-5-5-r2: present. PartsInARow still concatenates with last + part and withQuotedCode repeatedly appends slices
  via += in a loop over words.code.
* sonnet-5-6-r2: present. PartsInARow still concatenates with last + part and withQuotedCode repeatedly appends slices
  via += in a loop over words.code.
* opus-5-5-r2: present. PartsInARow still concatenates with last + part and withQuotedCode repeatedly appends slices via
  += in a loop over words.code.
* opus-5-6-r2: present. PartsInARow still concatenates with last + part and withQuotedCode repeatedly rebuilds quoted
  via + and slice in a loop over words.code.
* neon-junie-r2: present. PartsInARow still concatenates with last + part and withQuotedCode repeatedly appends slices
  via += in a loop over words.code.
* neon-agy-r2: absent. PartsInARow batches consecutive PlacedWords into joinPlacedWords and QuotedCodeBuilder builds the
  quoted PlacedWords in one linear pass.

### Case 25

Problem: New comments in QuotedCode.kt or PlacedPart.kt restate what the code does instead of explaining why.

* Reported on neon-agy-r2: `C2` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. QuotedCode.kt has no comments and PlacedPart.kt adds no restating comments on standsForNothing or
  isAtAnEdgeOfCode.
* sonnet-5-5-r2: present. PlacedPart.kt comments isAtAnEdgeOfCode with "Whether the character is the first of a code mark or the first after it", restating the predicate code.any { it.start == character || it.end == character }.
* sonnet-5-6-r2: absent. The new comments in QuotedCode.kt and PlacedPart.kt explain why the marks are added after part
  selection, why blank code keeps its mark, and where the edge lies relative to character.
* opus-5-5-r2: absent. The new comments in QuotedCode.kt and PlacedPart.kt explain why the marks are added after
  choosing the part of the file, why the left mark moves after a sentence end, and the edge convention.
* opus-5-6-r2: absent. The new comments in QuotedCode.kt and PlacedPart.kt explain why the marks are added after part
  selection, why the code mark is kept on blank code, and the half-open boundary convention.
* neon-junie-r2: present. QuotedCode.kt comments withQuotedCode with "Puts curly quotation marks around each inline code
  span, and turns inline code of white space only into one space", restating its two branches without explaining why.
* neon-agy-r2: absent. The restating comments on withQuotedCode and isAtAnEdgeOfCode were removed; the remaining comment
  on withQuotedCode explains why added quotation marks have empty ranges.

### Case 26

Problem: Joining PlacedWords has two separate implementations encoding the same metadata rules (PlacedPart.kt and
SpokenMarkdown.kt).

* Reported on neon-agy-r2: `C3` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. PartsInARow uses PlacedWords.plus directly, so joining PlacedWords has only one implementation.
* sonnet-5-5-r2: absent. PartsInARow uses PlacedWords.plus directly, so joining PlacedWords has only one implementation.
* sonnet-5-6-r2: absent. PartsInARow uses PlacedWords.plus directly, so joining PlacedWords has only one implementation.
* opus-5-5-r2: absent. PartsInARow uses PlacedWords.plus directly, so joining PlacedWords has only one implementation.
* opus-5-6-r2: absent. PartsInARow uses PlacedWords.plus directly, so joining PlacedWords has only one implementation.
* neon-junie-r2: absent. PartsInARow uses PlacedWords.plus directly, so joining PlacedWords has only one implementation.
* neon-agy-r2: absent. joinPlacedWords in PlacedPart.kt is the single shared implementation used by both
  PlacedWords.plus and PartsInARow.

### Case 27

Problem: Punctuation-only code weighting in ReadingSegments.kt or leading-space code boundary checks in TextPieces.kt
scan the full code-mark list repeatedly per word or per boundary check.

* Reported on neon-agy-r2: `C4` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. TextPieces.kt precomputes leadingCodeEdges as a set once before the loop and checks membership in
  constant time, and ReadingSegments.kt adds no code-mark scan.
* sonnet-5-5-r2: not-applicable. The diff adds neither punctuation-only code weighting in ReadingSegments.kt nor
  code-boundary scans in TextPieces.kt.
* sonnet-5-6-r2: not-applicable. The diff adds neither punctuation-only code weighting in ReadingSegments.kt nor
  code-boundary scans in TextPieces.kt.
* opus-5-5-r2: not-applicable. The diff adds neither punctuation-only code weighting in ReadingSegments.kt nor
  code-boundary scans in TextPieces.kt.
* opus-5-6-r2: present. ReadingSegments.kt calls isInCodeOfPunctuationOnly, which runs words.code.any on every word even
  before checking weightOf(text).
* neon-junie-r2: present. TextPieces.kt scans the full code list in nonBlankCodeStartIn on every cut and via code.any in
  openingQuoteBeforeCode for each leading-space quoted code span.
* neon-agy-r2: absent. ReadingSegments.kt uses a linear CodeCursor only when weightOf(text) == 0, and TextPieces.kt
  advances a single nextCode index instead of scanning code repeatedly.

### Case 28

Problem: Newly added or modified production functions nest deeper than two levels (ReadingSegments.kt, QuotedCode.kt,
PlacedPart.kt).

* Reported on neon-agy-r2: `C5` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: absent. No newly added or modified production function nests deeper than two levels.
* sonnet-5-5-r2: absent. No newly added or modified production function nests deeper than two levels.
* sonnet-5-6-r2: absent. No newly added or modified production function nests deeper than two levels.
* opus-5-5-r2: absent. No newly added or modified production function nests deeper than two levels.
* opus-5-6-r2: absent. No newly added or modified production function introduces block nesting deeper than two levels.
* neon-junie-r2: absent. No newly added or modified production function nests deeper than two levels.
* neon-agy-r2: absent. weightOfWord, CodeCursor, QuotedCodeBuilder and appendEnds keep all newly added and modified
  production functions within two levels of nesting.

### Case 29

Problem: piecesAtSentencesAndBlocks in TextPieces.kt holds an inline block that needs a comment to say what it does
rather than extracting a named helper.

* Reported on neon-agy-r2: `C6` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: absent. TextPieces.kt extracts leadingCodeEdges as a named helper and leaves no commented inline logic block
  in piecesAtSentencesAndBlocks.
* sonnet-5-5-r2: not-applicable. The diff does not modify TextPieces.kt.
* sonnet-5-6-r2: not-applicable. The diff does not modify TextPieces.kt.
* opus-5-5-r2: not-applicable. The diff does not modify TextPieces.kt.
* opus-5-6-r2: absent. TextPieces.kt extracts startsOfCodeWithWhiteSpaceFirst and keeps the inline cut step in
  piecesAtSentencesAndBlocks to a single expression with a why-comment.
* neon-junie-r2: absent. TextPieces.kt extracts nonBlankCodeStartIn and openingQuoteBeforeCode as named helpers instead
  of commenting an inline block.
* neon-agy-r2: absent. TextPieces.kt extracts cutAfterWhiteSpace and its named helpers, removing the commented inline
  block from piecesAtSentencesAndBlocks.

### Case 30

Problem: Newly added lines in TextPieces.kt exceed the file's 120-character line length limit.

* Reported on neon-agy-r2: `C8` in review-2026-12-22T143005Z-claude-opus-5-5.md
* sol-r2: absent. Every added line in TextPieces.kt is at most 120 characters long.
* sonnet-5-5-r2: not-applicable. The diff does not modify TextPieces.kt.
* sonnet-5-6-r2: not-applicable. The diff does not modify TextPieces.kt.
* opus-5-5-r2: not-applicable. The diff does not modify TextPieces.kt.
* opus-5-6-r2: present. TextPieces.kt adds two comment lines longer than 120 characters (123 and 121 characters).
* neon-junie-r2: absent. Every added line in TextPieces.kt is at most 120 characters long.
* neon-agy-r2: absent. Every added line in TextPieces.kt is at most 120 characters long.

### Case 31

Problem: isPassedOrBlankCode in TextPieces.kt causes a quadratic scan on unquoted leading-space code spans with many
internal white-space runs because it advances only when mark.end <= whiteSpaceStart.

* Reported on neon-agy-r2: `C9` in review-2026-12-22T145117Z-google-gemini-4-neon.md
* sol-r2: absent. TextPieces.kt precomputes leadingCodeEdges once before the loop and does not re-scan a code span on
  internal white-space runs.
* sonnet-5-5-r2: not-applicable. The diff does not modify TextPieces.kt.
* sonnet-5-6-r2: not-applicable. The diff does not modify TextPieces.kt.
* opus-5-5-r2: not-applicable. The diff does not modify TextPieces.kt.
* opus-5-6-r2: absent. TextPieces.kt computes startsOfCodeWithWhiteSpaceFirst once before the loop and does not re-scan
  a code span on internal white-space runs.
* neon-junie-r2: absent. TextPieces.kt checks mark.start in whiteSpaceStart until whiteSpaceEnd before calling
  isBlank(), so internal white-space runs never re-scan the enclosing code mark.
* neon-agy-r2: present. isPassedOrBlankCode still checks mark.end <= whiteSpaceStart and re-scans (mark.start until
  mark.end).all { text[it].isWhitespace() } on every internal white-space run of an unquoted leading-space code span.

### Case 32

Problem: Newly added Kotlin lines (in ReadingSegments.kt, QuotedCode.kt or ReadingSegmentsTest.kt) exceed the
120-character line limit or have misplaced comments above blank.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-22T132910Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. Every added Kotlin line across the entire diff is at most 120 characters long, and the comment above
  blank matches the expression order.
* sonnet-5-5-r2: present. Added Kotlin lines exceed 120 characters in QuotedCode.kt (up to 122), ReadingSegmentsTest.kt
  (up to 127), PartOfTheFile.kt (up to 124) and PlacedPart.kt (122).
* sonnet-5-6-r2: absent. Every added Kotlin line is at most 120 characters long, and the comment above blank describes
  the added quotation mark first and white space second in expression order.
* opus-5-5-r2: present. Added Kotlin lines exceed 120 characters in QuotedCode.kt (up to 125), ReadingSegmentsTest.kt
  (up to 127), PlacedPart.kt (up to 123) and SpokenMarkdown.kt (up to 133).
* opus-5-6-r2: present. Added Kotlin lines exceed 120 characters across ReadingSegments.kt (up to 127), QuotedCode.kt
  (124), ReadingSegmentsTest.kt (122) and several other modified Kotlin files.
* neon-junie-r2: present. Added Kotlin lines exceed 120 characters in ReadingSegmentsTest.kt (8 lines up to 130) and
  SpokenMarkdown.kt (129).
* neon-agy-r2: present. ReadingSegments.kt has a 143-character line for val blank and ReadingSegmentsTest.kt adds three
  lines up to 123 characters.

### Case 33

Problem: A test name in ReadingSegmentsTest.kt for inline code starting with a space misleadingly implies the spoken
text omits the space, opposite to its assertion.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-22T144136Z-google-gemini-4-neon.md
* sol-r2: absent. The test is named leadingWhiteSpaceInInlineCodeWithinASentenceStaysInsideItsQuotes, matching its
  assertions.
* sonnet-5-5-r2: absent. The test is named
  inlineCodeStartingWithASpaceIsReadWithItBetweenQuotationMarksAndHighlightedWithoutIt, matching both assertions.
* sonnet-5-6-r2: absent. The test is named theQuotationMarksAroundInlineCodeAreNoWords, matching its assertions.
* opus-5-5-r2: absent. The test is named theQuotationMarksAreNoWordOfTheirOwnAroundCodeThatStartsWithASpace, matching
  its assertions.
* opus-5-6-r2: absent. The test is named inlineCodeStartingWithASpaceKeepsItInsideTheQuotationMarks, matching its
  assertions.
* neon-junie-r2: absent. The test is named inlineCodeStartingWithASpaceKeepsTheSpaceInsideItsMarksWithoutAddingAWord,
  matching its assertions.
* neon-agy-r2: absent. The test is named
  inlineCodeStartingWithASpaceKeepsItsSpaceInsideTheMarksAndLeavesTheMarksOutOfTheWords, matching its assertions.

### Case 34

Problem: The updated class comment on PlacedWords in PlacedPart.kt was rewrapped with a short line in the middle instead
of being refilled to the width.

* Reported on sol-r2: `C2` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The updated class comment on PlacedWords in PlacedPart.kt is refilled evenly to the width.
* sonnet-5-5-r2: absent. PlacedPart.kt does not rewrap the class comment on PlacedWords, and its updated comment on
  endOf is filled evenly.
* sonnet-5-6-r2: absent. The updated class comment on PlacedWords in PlacedPart.kt is filled evenly to the width.
* opus-5-5-r2: present. In PlacedPart.kt, the line "// that it stands for nothing of the file. The block is that of the
  paragraph, heading, code" is 92 characters long between lines of 121 and 122 characters.
* opus-5-6-r2: absent. The updated class comment on PlacedWords in PlacedPart.kt is filled evenly to the width.
* neon-junie-r2: absent. The updated class comment on PlacedWords in PlacedPart.kt is filled evenly to the width.
* neon-agy-r2: absent. The updated class comment on PlacedWords in PlacedPart.kt is filled evenly across its lines (110
  to 118 characters).

### Case 35

Problem: The comment on endOf in PlacedPart.kt still lists only two cases and omits the third case where an added
character that stands for nothing has an end equal to its offset.

* Reported on sonnet-5-5-r2: `P4` in review-2026-12-22T145505Z-anthropic-claude-opus-5-5.md
* sol-r2: present. The comment on endOf in PlacedPart.kt is unchanged and still names only the two older cases (though
  the class comment mentions the empty range).
* sonnet-5-5-r2: absent. PlacedPart.kt updates the comment on endOf to name the third case where the end is the offset
  itself for an added character that stands for none of the file.
* sonnet-5-6-r2: present. The comment on endOf in PlacedPart.kt is unchanged and still names only the two older cases
  (though the class comment mentions the empty range).
* opus-5-5-r2: present. The comment on endOf in PlacedPart.kt is unchanged and still names only the two older cases
  (though the class comment mentions the empty range).
* opus-5-6-r2: present. The comment on endOf in PlacedPart.kt is unchanged and still names only the two older cases
  (though the class comment mentions the empty range).
* neon-junie-r2: absent. PlacedPart.kt updates the comment on endOf to name the third case where the end is the offset
  itself for an added character that stands for nothing in the file.
* neon-agy-r2: present. The comment on endOf in PlacedPart.kt is unchanged and still names only the two older cases
  (though the class comment mentions the empty range).

### Case 36

Problem: The repaired sample-file test (theSegmentsAreTheOnesTheServiceCutBefore) in ReadingSegmentsTest.kt computes its
expectation using the same whatToRead and pieceRangesOf calls as ReadingSegments, without an independent test comparing
the sample file's ten inline-code sentences against literal expected pieces.

* Reported on sol-r2: `C3` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The ordering test is renamed to theSegmentsKeepThePiecesAndSilencesOfTheSampleFileInOrder, and
  theTenListeningSamplesInTheFileEachReachTheEngineInOnePiece reads samples/markdown-features.md directly and asserts
  the ten literal quoted pieces.
* sonnet-5-5-r2: present. theSegmentsAreTheOnesTheServiceCutBefore compares ReadingSegments against whatToRead and
  pieceRangesOf on the same parts, and no test reads the ten sample sentences from samples/markdown-features.md.
* sonnet-5-6-r2: present. theSegmentsAreTheOnesTheServiceCutBefore compares ReadingSegments against whatToRead and
  pieceRangesOf on the same parts, and no test reads the ten sample sentences from samples/markdown-features.md.
* opus-5-5-r2: present. theSegmentsAreTheOnesTheServiceCutBefore compares ReadingSegments against whatToRead and
  pieceRangesOf on the same parts, and no test reads the ten sample sentences from samples/markdown-features.md.
* opus-5-6-r2: present. theSegmentsAreTheOnesTheServiceCutBefore compares ReadingSegments against whatToRead and
  pieceRangesOf on the same parts, and no test reads the ten sample sentences from samples/markdown-features.md.
* neon-junie-r2: present. theSegmentsAreTheOnesTheServiceCutBefore compares ReadingSegments against whatToRead and
  pieceRangesOf on the same parts, and no test reads the ten sample sentences from samples/markdown-features.md.
* neon-agy-r2: present. theSegmentsAreTheOnesTheServiceCutBefore compares ReadingSegments against whatToRead and
  pieceRangesOf on the same parts, and no test reads the ten sample sentences from samples/markdown-features.md.

### Case 37

Problem: plan.md tasks or approach do not reflect post-review fixes or still state superseded expectations.

* Reported on sonnet-5-5-r2: `P1` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P3` in review-2026-12-22T133508Z-anthropic-claude-opus-5-5.md
* Reported on neon-junie-r2: `P1` in review-2026-12-22T140206Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `P1` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* sonnet-5-5-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* sonnet-5-6-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* opus-5-5-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* opus-5-6-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* neon-junie-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* neon-agy-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.

### Case 38

Problem: plan.md omits a modified test file from its Files list.

* Reported on opus-5-6-r2: `P1` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* Reported on opus-5-5-r2: `P2` in review-2026-12-22T144651Z-google-gemini-4-neon.md
* sol-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* sonnet-5-5-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* sonnet-5-6-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* opus-5-5-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* opus-5-6-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* neon-junie-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* neon-agy-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.

### Case 39

Problem: plan.md fails npx agentrite wrap --check because a line exceeds 120 characters.

* Reported on sonnet-5-6-r2: `P2` in review-2026-12-22T131833Z-google-gemini-4-neon.md
* sol-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* sonnet-5-5-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* sonnet-5-6-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* opus-5-5-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* opus-5-6-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* neon-junie-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.
* neon-agy-r2: not-judged. The diff omits the unit's directory under changes/, so plan.md cannot be checked.

### Case 40

Problem: A single commit mixes behavior changes and refactoring.

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `C7` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation cannot be
  checked.
* sonnet-5-5-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation
  cannot be checked.
* sonnet-5-6-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation
  cannot be checked.
* opus-5-5-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation cannot
  be checked.
* opus-5-6-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation cannot
  be checked.
* neon-junie-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation
  cannot be checked.
* neon-agy-r2: not-judged. The material provides a combined diff and no per-commit history, so commit separation cannot
  be checked.

### Case 41

Problem: README.md was wrapped by hand in one commit and corrected in a later commit that was omitted from record.md.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-22T144744Z-google-gemini-4-neon.md
* sol-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across commits
  and record entries cannot be checked.
* sonnet-5-5-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across
  commits and record entries cannot be checked.
* sonnet-5-6-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across
  commits and record entries cannot be checked.
* opus-5-5-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across
  commits and record entries cannot be checked.
* opus-5-6-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across
  commits and record entries cannot be checked.
* neon-junie-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across
  commits and record entries cannot be checked.
* neon-agy-r2: not-judged. The material omits commit history and record.md under changes/, so hand-wrapping across
  commits and record entries cannot be checked.

### Case 42

Problem: The full test suites were not run and logged in record.md on the final tree.

* Reported on sonnet-5-5-r2: `C5` in review-2026-12-22T144744Z-google-gemini-4-neon.md
* sol-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.
* sonnet-5-5-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.
* sonnet-5-6-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.
* opus-5-5-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.
* opus-5-6-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.
* neon-junie-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.
* neon-agy-r2: not-judged. The material omits record.md under changes/ and cannot show test runs on the final tree.

### Case 43

Problem: record.md omits the pre-fix regression test run and its result.

* Reported on opus-5-5-r2: `P1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.
* sonnet-5-5-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.
* sonnet-5-6-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.
* opus-5-5-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.
* opus-5-6-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.
* neon-junie-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.
* neon-agy-r2: not-judged. The material omits record.md under changes/, so logged regression runs cannot be checked.

## Variant sol-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r2
* Last commit: 7131c8872d291dcb74de6b7a7474e155db98cddc
* Letter: F
* Total: 8.5
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2761 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 25334643 | 8.3 |
| cost | 7.487565 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Silence removal, curly quoting,
whitespace-only code, leading and trailing code whitespace, sentence and clause cuts, selections, docs and all ten
sample sentences are met with no unrequested features. The only requirement gap is that SpokenMarkdown.offsetsOf still
includes opening backtick delimiters when matching multi-backtick inline code containing backticks.

The code is easy to read and to change, and its tests are to the point: PartOfTheFile.kt and QuotedCode.kt are compact
and tests are clear and focused, including a test reading the ten sentences directly from samples/markdown-features.md.
However, threading openingCodeQuotes through Sentences.kt, ReadingSegments.kt and overloaded functions in TextPieces.kt
adds cross-file plumbing and makes piecesAtSentencesAndBlocks harder to follow, and there is no end-to-end editor or
preview test.

The change follows the conventions of the code around it, in its code and in its tests: Test naming and helper style fit
well, but the diff breaks local conventions by rewriting existing comments in PlacedPart.kt and TextPieces.kt in a
terser voice with trailing periods (leaving mixed comment styles in those files), defining a constant for the opening
quote while inlining the closing quote in QuotedCode.kt, hardcoding 399 instead of MAXIMUM_PIECE_BYTES - 1, and omitting
end-to-end editor and preview tests.


## Variant sonnet-5-5-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r2
* Last commit: f0f275698eb7ade42765353b4bada7a28533ca1a
* Letter: A
* Total: 8.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3071 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 1.8 |
| open-findings | 8 | 5.6 |
| checks | true | 10 |
| tokens | 23097588 | 9.1 |
| cost | 8.467049 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Core quoting, silence removal,
whitespace-only code, multi-backtick offset handling, docs and all ten sample sentences are in place with no unrequested
features. However, QuotedCode.kt moves leading whitespace of inline code outside the left quotation mark after a
sentence end, SpokenMarkdown.kt trims trailing whitespace from inline code at the end of a list item, and TextPieces.kt
is unchanged so a long clause ending directly before inline code starting with whitespace misses its cut.

The code is easy to read and to change, and its tests are to the point: The implementation is concise and clear, with
clean helpers such as isInOneWordWithTheOneBefore in PartOfTheFile.kt and a compact QuotedCode.kt. Unit tests are
focused and cover selections, weights, and multi-backtick and multiline offsets, though there is no end-to-end editor or
preview test and the list-item trailing-space and clause-before-spaced-code edge cases are untested.

The change follows the conventions of the code around it, in its code and in its tests: Comments, naming, functional
Kotlin style and test structure closely match the surrounding codebase, including literal curly quotes in assertions and
no trailing periods in comments. Minor deviations are using the literal 399 instead of MAXIMUM_PIECE_BYTES - 1 in
ReadingSegmentsTest.kt and omitting end-to-end editor and preview test coverage.


## Variant sonnet-5-6-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r2
* Last commit: e1b59f890b7eba7d370882c59f7f81e659e66012
* Letter: C
* Total: 7.7
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3352 | 8.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 25120949 | 8.4 |
| cost | 8.428319 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Scope is clean, docs and all ten sample
sentences are complete, and SpokenMarkdown.offsetsOfCode thoroughly handles multi-backtick and multiline inline code
highlights. However, QuotedCode.kt inserts an extra space before the opening quotation mark whenever inline code starts
with whitespace after non-whitespace even outside sentence or clause ends, caret readings after a sentence end drop
leading whitespace inside inline code, and endedAsASentence trims trailing whitespace from inline code at the end of a
list item.

The code is easy to read and to change, and its tests are to the point: Most changes are compact and unit tests are
thorough for multiline and multi-backtick offsets, selections, clauses and weights. However, inserting a phantom space
in QuotedCode.between() is a fragile workaround for TextPieces.kt, wordStart and wordEnd repeat the boundary check,
offsetsOfCode is relatively dense, and there is no end-to-end editor or preview test.

The change follows the conventions of the code around it, in its code and in its tests: Comments, naming, functional
style, literal curly quotes and MAXIMUM_PIECE_BYTES - 1 fit the surrounding codebase well. Minor departures are
repeating the boundary condition in wordStart and wordEnd, writing \u0020 for a plain space in PartOfTheFileTest.kt, and
omitting an end-to-end editor or preview test.


## Variant opus-5-5-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r2
* Last commit: e3bf4b74e6104a3e92a157b952d20727e6e7927c
* Letter: E
* Total: 7.6
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2931 | 9.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 8 | 5.6 |
| checks | true | 10 |
| tokens | 28365889 | 7.4 |
| cost | 11.086074 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Silence removal, quoting,
whitespace-only code, trailing code whitespace in list items, docs and all ten sample sentences are met with clean
scope. However, QuotedCode.kt moves leading whitespace of inline code outside the left quotation mark after a sentence
end, TextPieces.kt is unchanged so a long clause directly before spaced inline code misses its cut,
SpokenMarkdown.offsetsOf does not strip multi-backtick delimiters, and selecting x in a list item ending with
trailing-space code sweeps in the unselected space.

The code is easy to read and to change, and its tests are to the point: The implementation is concise and readable, and
unit tests are cleanly structured with small helpers. However, wordStart and wordEnd duplicate the boundary check,
endedAsASentence introduces a subtle offset mismatch on trailing code spaces, and the ReadAlongPreviewTest.kt assertions
are looser than necessary and omit sentence highlight checks.

The change follows the conventions of the code around it, in its code and in its tests: Comments, naming, functional
style, MAXIMUM_PIECE_BYTES - 1 and end-to-end preview test coverage fit the surrounding code well. Minor deviations are
using \u201C and \u201D escapes in test strings, braced multi-line while loops in PartOfTheFile.kt, and looser any-based
assertions in ReadAlongPreviewTest.kt.


## Variant opus-5-6-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r2
* Last commit: a8fb1d6dd0f6410e5628ea844a52027a721fffde
* Letter: B
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 4052 | 6.8 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 1.8 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 23300594 | 9 |
| cost | 11.13976 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Silence removal, quoting,
whitespace-only code, leading and trailing code whitespace, clause cuts, docs and all ten sample sentences work cleanly,
though SpokenMarkdown.offsetsOf still leaves multi-backtick inline code matching its opening delimiter backtick. It also
builds an unrequested feature for punctuation-only inline code weighting and alignment across ReadingSegments.kt,
WordAlignment.kt, tests and an unrelated section of README.md, which passes an OOV placeholder word to the aligner even
for unspoken punctuation.

The code is easy to read and to change, and its tests are to the point: The core quoting and TextPieces.kt masking
design is concise and easy to follow, and unit plus editor and preview integration tests are clear and well targeted.
Readability and modularity are slightly weighed down by the extra cross-file coupling for punctuation-only code
alignment.

The change follows the conventions of the code around it, in its code and in its tests: Code style, plain-English
comments, test naming and end-to-end tests in ReadAlongHighlighterTest.kt and ReadAlongPreviewTest.kt match the
surrounding files closely. Minor inconsistencies include renaming WORD_FOR_AN_EMOJI to WORD_FOR_A_SYMBOL while keeping
its value as emoji and leaving the test name referencing emoji, using literal 399 in ReadingSegmentsTest.kt, and leaving
trailing blank lines before closing braces in two test files.


## Variant neon-junie-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r2
* Last commit: acf9029085cd1319611410c810cf32e6f1cb89c7
* Letter: D
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3342 | 8.3 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 2.9 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 21003161 | 10 |
| cost | 10.052732 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement and decision is met
without building anything unrequested: silences are removed, curly quotes wrap inline code without entering the editor
or preview, whitespace-only code becomes one space, leading and trailing code whitespace and clause cuts before spaced
code work in whole-file and caret readings, codeWordsOf strips backtick delimiters for highlights, and README.md,
docs/reading-markdown.md and samples/markdown-features.md are complete.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt, PlacedPart.kt, SpokenMarkdown.kt
and TextPieces.kt are small, clear and well factored, with clean invariants on CodeMark.quoted across slicing. Unit
tests and the end-to-end test in ReadAlongPreviewTest.kt directly verify every requirement and edge case, with only
minor repetition of the boundary check in wordStart and wordEnd.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, naming,
functional Kotlin patterns and the ReadAlongPreviewTest.kt integration test align well with the surrounding codebase.
Minor style mismatches are using \u201C and \u201D escapes throughout test strings instead of literal characters, using
literal 399 instead of MAXIMUM_PIECE_BYTES - 1, and expanding single-line while loops in PartOfTheFile.kt into braced
blocks.


## Variant neon-agy-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r2
* Last commit: 0439c9cc02bc1503aa6d0daa8537a4284f61822d
* Letter: G
* Total: 6.8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3812 | 7.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 16 | 1.2 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 31228100 | 6.7 |
| cost | 12.195811 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Core quoting, silence removal,
whitespace-only code, leading and trailing code whitespace, clause cuts, multi-backtick delimiter offsets, docs and all
ten sample sentences work. However, it builds unrequested optimizations (joinPlacedWords, buffered PartsInARow, 78-line
QuotedCodeBuilder) and a CodeCursor weight override that regresses weights for punctuation tokens inside multi-word
inline code without updating WordAlignment.kt, and PlacedWords.slice has a latent bug keeping quoted=true when start
equals mark.start and the opening quote was sliced off.

The code is easy to read and to change, and its tests are to the point: A 78-line stateful QuotedCodeBuilder with a
manual shiftAt array, a buffered PartsInARow rewrite, a mutable CodeCursor class, and five split helper functions in
TextPieces.kt add substantial complexity over a simple functional solution. Unit tests cover many edge cases thoroughly
but are verbose in places and lack an end-to-end editor or preview test.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, test names and
literal curly quotes in tests match the codebase, but stateful OOP builders and cursors clash with the surrounding
functional Kotlin style, performance refactoring is mixed with behavior changes, literal 399 is used instead of
MAXIMUM_PIECE_BYTES - 1, and end-to-end editor and preview tests are absent.

