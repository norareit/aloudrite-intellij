# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: sonnet-5-6-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.3 | sonnet-5-6-r4 |
| 2 | 8.6 | neon-junie-r4 |
| 3 | 8.5 | opus-5-6-r4 |
| 4 | 8.4 | sol-r4, neon-agy-r4 |
| 6 | 8.2 | opus-5-5-r4 |
| 7 | 7.9 | sonnet-5-5-r4 |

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
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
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
| 1 | yes | sol-r4, sonnet-5-5-r4, neon-junie-r4, neon-agy-r4, opus-5-5-r4, sonnet-5-6-r4 | sol-r4, opus-5-6-r4 |
| 2 | yes | sol-r4, opus-5-6-r4, opus-5-5-r4 | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, neon-agy-r4 |
| 3 | yes | sonnet-5-5-r4, opus-5-5-r4 | - |
| 4 | yes | sonnet-5-5-r4, opus-5-5-r4 | - |
| 5 | yes | neon-junie-r4, sonnet-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, neon-agy-r4 |
| 6 | yes | neon-junie-r4, sonnet-5-6-r4 | - |
| 7 | yes | sol-r4, sonnet-5-5-r4, neon-junie-r4, neon-agy-r4, opus-5-6-r4, opus-5-5-r4, sonnet-5-6-r4 | sonnet-5-5-r4 |
| 8 | yes | sonnet-5-5-r4, neon-agy-r4, opus-5-5-r4 | - |
| 9 | yes | opus-5-6-r4, sonnet-5-6-r4 | - |
| 10 | yes | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, neon-junie-r4, neon-agy-r4 |
| 11 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, neon-junie-r4, neon-agy-r4 |
| 12 | yes | sonnet-5-5-r4, neon-agy-r4, opus-5-5-r4, sonnet-5-6-r4 | sol-r4, opus-5-6-r4, neon-junie-r4 |
| 13 | yes | neon-agy-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, neon-junie-r4 |
| 14 | yes | sonnet-5-5-r4 | - |
| 15 | no | sol-r4 | neon-agy-r4 |
| 16 | no | sol-r4 | - |
| 17 | yes | sonnet-5-5-r4, neon-junie-r4, opus-5-6-r4 | sol-r4, opus-5-5-r4, neon-agy-r4 |
| 18 | yes | opus-5-5-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-6-r4, neon-junie-r4, neon-agy-r4 |
| 19 | yes | neon-junie-r4 | - |
| 20 | yes | neon-junie-r4 | sonnet-5-6-r4 |
| 21 | no | neon-junie-r4 | sonnet-5-6-r4 |
| 22 | no | neon-agy-r4 | opus-5-5-r4 |
| 23 | yes | neon-agy-r4 | - |
| 24 | yes | neon-agy-r4 | opus-5-5-r4 |
| 25 | no | sonnet-5-5-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, neon-junie-r4, neon-agy-r4 |
| 26 | yes | sonnet-5-6-r4 | - |
| 27 | yes | sonnet-5-5-r4 | - |
| 28 | no | sonnet-5-5-r4, neon-agy-r4, opus-5-5-r4 | - |
| 29 | no | neon-junie-r4, sonnet-5-6-r4 | - |
| 30 | yes | sonnet-5-5-r4 | - |
| 31 | no | sonnet-5-5-r4 | - |
| 32 | no | sonnet-5-5-r4 | - |
| 33 | yes | neon-junie-r4 | - |

### Case 1

Problem: An opening quotation mark hides the usual long-clause cut when the only separating whitespace belongs to the
start of inline code, including after closing punctuation.

* Reported on sol-r4: `S1` in review-2026-12-23T031200Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S2` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S1` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* sol-r4: present. quotedAfter inserts a separator only for endsWithASentenceEnd. A long clause ending in a comma is
  followed by the opening mark rather than whitespace.
* sonnet-5-5-r4: absent. isCutAfter compares the actual piece ranges with and without the mark. Tests preserve the cut
  after both a comma and a comma followed by a closing parenthesis.
* sonnet-5-6-r4: absent. The cutter tests endsALongEnoughClause at the added opening mark and splits before it, as the
  long-clause regression test shows.
* opus-5-5-r4: absent. isCutInTheWhiteSpaceOf checks sentenceAndClauseCutsOf on the quoted prefix followed by the
  original code and preserves the long-clause cut.
* opus-5-6-r4: present. readCodeOf gets only followsASentenceEnd. After a long clause the opening mark still intervenes
  between the clause punctuation and the code space.
* neon-junie-r4: absent. cutAfterWhiteSpace tests the punctuation before the inserted mark and cuts before that mark,
  retaining the leading space inside the quotes.
* neon-agy-r4: absent. cutsAtEnd probes piecesAtSentencesAndBlocks with clause cuts enabled. The long-clause test
  expects two pieces.

### Case 2

Problem: At a sentence end immediately followed by code starting with whitespace, the preceding piece receives the
code's leading whitespace outside the quotation marks.

* Reported on sol-r4: `S3` in review-2026-12-23T040901Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S1` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* sol-r4: absent. quotedAfter adds a source-less separator before the opening mark and quotes the entire literal. Tests
  retain both one and two leading spaces.
* sonnet-5-5-r4: present. When the mark would hide a cut, quotedCodeOf emits code.slice(0, leadingWhiteSpace) first. The
  README.md example expects “Then” rather than “ Then”.
* sonnet-5-6-r4: absent. quotedCodeOf surrounds the entire code, and the special cut is before the opening mark. The
  sentence test expects “ Then”.
* opus-5-5-r4: present. quotedCode emits code.slice(0, start) outside the marks at a detected cut. The sentence test
  explicitly puts the space in the first piece.
* opus-5-6-r4: present. readCodeOf sets opening to firstRead after sentence punctuation and emits the preceding spaces
  before addedMark. Its test expects “Then”.
* neon-junie-r4: absent. quotedSpan encloses the whole literal and the cutter returns beforeQuote. The second piece
  starts with “ Then”.
* neon-agy-r4: present. quotedSpan prepends the leading slice to the quoted remainder when cutsBeforeCode succeeds. The
  test puts the space after the previous full stop.

### Case 3

Problem: Quote placement moves leading code whitespace outside the marks after a clause too short to cut, including when
quotes on earlier code change where the current piece starts.

* Reported on sonnet-5-5-r4: `S3` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on opus-5-5-r4: `S5` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S10` in review-2026-12-23T044239Z-claude-opus-5-5.md
* sol-r4: absent. quotedAfter always encloses the complete nonblank code, independent of clause length.
* sonnet-5-5-r4: absent. Both pieceRangesOf probes use the already quoted prefix. The short comma and comma-parenthesis
  tests keep the space inside.
* sonnet-5-6-r4: absent. The mark stays before the space. The cutter uses the quoted text and current piece start, and
  the short-clause test expects Yes,“ Then” go.
* opus-5-5-r4: absent. The prefix in asRead includes earlier quotes. Tests cover both a short colon clause and the
  earlier 54-byte clause brought to 60 bytes by quotation marks.
* opus-5-6-r4: absent. Only a sentence end can move the mark past the first space. A short clause ending in a colon or
  comma does not.
* neon-junie-r4: absent. The quoted span is not rearranged. endsAtPunctuation uses the actual piece start and quoted
  text.
* neon-agy-r4: absent. cutsBeforeCode joins the already quoted prefix and runs the normal clause cutter rather than
  matching punctuation alone.

### Case 4

Problem: A cut already possible at external whitespace or at the piece limit moves the code's leading whitespace outside
the quotation marks unnecessarily.

* Reported on sonnet-5-5-r4: `S6` in review-2026-12-23T033815Z-google-gemini-4-neon.md
* Reported on opus-5-5-r4: `S9` in review-2026-12-23T043107Z-google-gemini-4-neon.md
* sol-r4: absent. The opening mark always precedes the complete literal, even if a separator is added.
* sonnet-5-5-r4: absent. isCutAfter requires more pieces without the mark than with it. An existing break in both probes
  no longer moves the space.
* sonnet-5-6-r4: absent. The complete code is enclosed before cutting. No limit or whitespace probe moves its opening
  mark.
* opus-5-5-r4: absent. The check returns false after external whitespace and uses cuts before piecesWithinTheLimit.
  Tests cover spaces, a newline and a 399-character prefix.
* opus-5-6-r4: absent. The mark moves only when the prefix itself ends at sentence punctuation, not after an intervening
  space or because of the piece limit.
* neon-junie-r4: absent. quotedSpan never removes a leading slice from the code. External whitespace and the byte limit
  do not affect mark placement.
* neon-agy-r4: absent. cutsBeforeCode rejects a prefix ending in whitespace, and cutsAtEnd uses the sentence and clause
  cutter before byte-limit splitting.

### Case 5

Problem: Starting a sentence from the caret slices off leading whitespace that belongs to its first inline code span.

* Reported on neon-junie-r4: `S2` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: absent. withLeadingCodeSpace rewinds a sentence start inside a blank prefix to the code mark's start. The
  caret test retains the space before Then.
* sonnet-5-5-r4: present. Only selection word boundaries change in PartOfTheFile. The caret test expects “Then” without
  the literal space.
* sonnet-5-6-r4: absent. backToTheStartOfItsCode restores a blank code prefix. Tests retain it both next to punctuation
  and after a prose space.
* opus-5-5-r4: present. The new cut probe is used for quoting, not for caret positioning. PartOfTheFileTest expects
  “Then” with no leading space.
* opus-5-6-r4: present. The new caret guard skips source-less characters but does not restore code whitespace consumed
  by a sentence cut. The caret test omits the space.
* neon-junie-r4: absent. On unquoted input cutAfterWhiteSpace returns nonBlankCodeStart instead of consuming the leading
  space. Tests cover carets in and after the code.
* neon-agy-r4: present. cutsAtEnd affects quoting, not the unquoted caret start. The caret assertion still expects
  “Then” rather than “ Then”.

### Case 6

Problem: The cutter mistakes an authored curly opening quote for a plugin-added mark, creating a false sentence boundary
in playback or caret reading.

* Reported on neon-junie-r4: `S3` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S4` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: absent. No cutter branch recognizes a curly glyph as synthetic. quotedAfter adds a separator only after
  sentence punctuation.
* sonnet-5-5-r4: absent. The two probes insert a known mark for comparison; neither the ordinary cutter nor caret code
  reinterprets an authored glyph.
* sonnet-5-6-r4: absent. opensCodeThatStartsWithWhiteSpace requires isQuoted. The caret regression covers literal
  opening quotes both in prose and inside code.
* opus-5-5-r4: absent. sentenceAndClauseCutsOf uses the existing masked cutter without a special rule for the curly
  quote character.
* opus-5-6-r4: absent. The code changes where marks are inserted, not how the cutter interprets a curly quote in the
  source.
* neon-junie-r4: absent. The special cut requires CodeMark.quoted, set by quotedSpan, and tests distinguish a literal
  quote before blank and nonblank code.
* neon-agy-r4: absent. cutsAtEnd uses the existing masked punctuation scan, with no recognition of added marks by glyph.

### Case 7

Problem: Adding the list-item full stop trims trailing inline-code whitespace before quoting or normalization, including
whitespace-only spans and code followed by unread text.

* Reported on sol-r4: `S2` in review-2026-12-23T040901Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `S1` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S2` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The slice extends at least to the last code mark's end. Tests retain the space in foo and normalize a
  final blank span to one space.
* sonnet-5-5-r4: present. keptCode protects nonblank code even before struck-out text, but filters out blank spans. In -
  one` ` the slice ends at one, losing the required space before the generated period.
* sonnet-5-6-r4: absent. kept extends to the last code end even when that span is blank. The list regression asserts
  both forms of preservation.
* opus-5-5-r4: absent. The maximum end over all code marks bounds trimming, with tests for both Run “x ”. and Run .
* opus-5-6-r4: absent. The slice uses the greater of the trimmed length and last code end, preserving blank spans as
  well as trailing literal spaces.
* neon-junie-r4: absent. endWithoutTrailingNonCodeWhiteSpace stops at a character covered by any code mark. Tests
  preserve both a trailing space and blank code.
* neon-agy-r4: absent. trailingTrimmedLength removes only whitespace outside code marks. The tests expect Call “x ”. and
  Call . respectively.

### Case 8

Problem: A list item ending in sentence punctuation followed by whitespace-only inline code gains a second full stop
spoken as a separate piece.

* Reported on sonnet-5-5-r4: `S5` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `C4` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `S6` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The punctuation check uses trimEnd before extending the retained slice to the code end.
* sonnet-5-5-r4: absent. Blank marks do not extend the text used to check sentence punctuation. The Done. test expects
  one piece.
* sonnet-5-6-r4: absent. The early return on endsWithASentenceEnd uses the trimmed text before kept restores trailing
  code spaces.
* opus-5-5-r4: absent. The punctuation check uses trimmed, not the extended substring. The Wait! test expects only one
  piece.
* opus-5-6-r4: absent. The function tests the fully trimmed text before computing the preserved code end or constructing
  a period.
* neon-junie-r4: absent. endedAsASentence returns the original parts if the fully trimmed text already ends a sentence.
* neon-agy-r4: absent. The sentence check precedes trailingTrimmedLength and uses trimEnd. The Done. example stays a
  single piece.

### Case 9

Problem: A generated list period mapped back to the last nonblank character pulls intervening unselected code whitespace
into a selection of that character.

* Reported on opus-5-6-r4: `S3` in review-2026-12-23T042507Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S5` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The period takes offsets[end - 1] after extending end through the code spaces, not the preceding
  word's offset.
* sonnet-5-5-r4: absent. The period uses the last character of the retained text. It cannot reach back across preserved
  trailing spaces to match the selected word.
* sonnet-5-6-r4: absent. The period uses kept - 1. The last-word selection test verifies that selecting x alone does not
  include its following space.
* opus-5-5-r4: absent. The period uses text.length - 1 after the substring has been extended through the code, not the
  trimmed word end.
* opus-5-6-r4: absent. After preserved spaces the period has an empty place at the final space. Tests selecting only x
  exclude both the space and the period.
* neon-junie-r4: absent. The same end bounds the slice and chooses the preceding character for the period, so retained
  spaces separate it from the word.
* neon-agy-r4: absent. trimmedLength includes trailing code spaces and supplies both the slice end and the period
  offset.

### Case 10

Problem: Selecting only trailing inline-code whitespace in a list item can send the generated full stop to the engine.

* Reported on opus-5-6-r4: `S4` in review-2026-12-23T044211Z-google-gemini-4-neon.md
* sol-r4: present. The full stop has the nonempty range of the last retained space, so selecting those spaces also
  selects the period. There is no lone-period filter.
* sonnet-5-5-r4: present. For nonblank code ending in two spaces the period shares the final space's offset and default
  end. Selecting the spaces includes the period even though blank-only code is trimmed.
* sonnet-5-6-r4: present. Mapping the period to the last retained space prevents selecting it via the preceding word,
  but selecting the spaces themselves still hits that period.
* opus-5-5-r4: present. The period takes the offset of the last code space with no empty-range override or
  whitespace-selection cleanup.
* opus-5-6-r4: absent. withoutALoneFullStop removes the source-less period when it is the slice's first nonblank
  character. Tests cover blank code and trailing spaces in nonblank code.
* neon-junie-r4: present. The period is placed on offsets[end - 1] with a normal end, and selection slicing does not
  remove a period reached through that space.
* neon-agy-r4: present. The last preserved space and period share a source character at trimmedLength - 1. No selection
  guard drops the period.

### Case 11

Problem: Caret lookup counts a generated list full stop on trailing code whitespace as readable text, so it can restart
the item instead of advancing to the next sentence or falling back to the whole file.

* Reported on opus-5-6-r4: `C2` in review-2026-12-23T044211Z-google-gemini-4-neon.md
* sol-r4: present. The nonblank period is mapped to the last code space with the default end. The caret change rewinds
  sentence starts but does not exclude this hit.
* sonnet-5-5-r4: present. For code such as `x ` the period sits on the last space and reaches past a caret just after x.
  The caret search is unchanged.
* sonnet-5-6-r4: present. The period uses the last space's offset and default end. backToTheStartOfItsCode changes the
  start after a hit, not which character the caret finds.
* opus-5-5-r4: present. The generated period inherits the last space's nonempty range, so it remains a nonblank hit
  after a caret in the trailing spaces.
* opus-5-6-r4: absent. The period after preserved whitespace has an empty range and firstReadAtOrAfter excludes
  standsForNothing. Tests check the next item and end of file.
* neon-junie-r4: present. The period has the range of the last space. Changing where a sentence is cut does not stop the
  caret search from treating that period as readable.
* neon-agy-r4: present. The final space supplies the generated period's ordinary source range, and firstReadAtOrAfter
  has no exclusion for it.

### Case 12

Problem: Matching code against raw Markdown can map a word to delimiter backticks instead of its literal characters,
either at the opening delimiter or after a normalized line break. The wrong range also makes delimiter-only selections
read code.

* Reported on sonnet-5-5-r4: `S1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r4: `S3` in review-2026-12-23T035232Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S4` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S7` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: present. Code still uses wordsOf(inline.literal, inline) with the original whole-node search. Neither opening
  delimiters nor normalized line breaks receive special handling.
* sonnet-5-5-r4: absent. codeWordsOf bounds matching between the delimiters and matches a literal space to a newline.
  Tests exclude both opening and closing backtick selections.
* sonnet-5-6-r4: absent. offsetsOf skips the opening run and isReadFrom matches line breaks as spaces for Code. Tests
  verify the closing delimiter reads nothing and the second-line letters select the code.
* opus-5-5-r4: absent. codeContentOf removes both delimiter runs and supplies spaces between source spans. The
  literal-backtick and multiline word tests check the source text.
* opus-5-6-r4: present. The existing whole-node wordsOf matching remains in the Code branch, so it can take a literal
  backtick from the opener or skip to a later space after a newline.
* neon-junie-r4: present. The Code branch still calls the generic wordsOf on the entire node. CodeMark.quoted affects
  cutting, not the incorrect literal offsets.
* neon-agy-r4: absent. codeContentCharacters excludes both delimiters and inserts a space at each line break before
  matching. Tests check literal backticks and open followed by file name on the next line.

### Case 13

Problem: Using one contiguous source range for multiline inline code admits continuation prefixes such as blockquote
markers into code highlights and selections.

* Reported on neon-agy-r4: `S3` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S8` in review-2026-12-23T043107Z-google-gemini-4-neon.md
* sol-r4: present. The generic whole-node match still scans across continuation prefixes. It can match a literal > to
  the blockquote marker rather than the code.
* sonnet-5-5-r4: present. between removes the outer backticks but remains one SourceRange. After matching a newline the
  next > can still be the blockquote prefix.
* sonnet-5-6-r4: present. Skipping opening backticks and accepting line breaks does not skip line prefixes. The loop
  still searches up to range.end through the intervening blockquote marker.
* opus-5-5-r4: absent. codeContentOf enumerates code.sourceSpans and inserts only a normalized space between them. List
  and blockquote tests check plain and backticked words.
* opus-5-6-r4: present. The Code branch retains the contiguous literal search, which can match a continuation marker
  omitted by the parser.
* neon-junie-r4: present. The unchanged wordsOf mapping for Code has no per-line source-span boundary to exclude a
  blockquote prefix.
* neon-agy-r4: absent. codeContentCharacters enumerates each parser source span separately. The blockquote test checks
  the >file range and a marker-only selection.

### Case 14

Problem: The pause table omits part of the reading rule: inline code stays within its sentence and is enclosed in added
quotation marks.

* Reported on sonnet-5-5-r4: `S4` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S4` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The table says the code is read within its sentence in added quotes, with no silence.
* sonnet-5-5-r4: absent. The row says within its sentence between added quotation marks, and the guide qualifies the
  full-stop claim at the piece limit.
* sonnet-5-6-r4: absent. The row explains that code is read in its sentence between added quotation marks.
* opus-5-5-r4: absent. The table includes both within its sentence and between added quotation marks.
* opus-5-6-r4: absent. The table says there is no silence and the code is read in its sentence between added quotes.
* neon-junie-r4: absent. The expanded row explicitly states both within-sentence reading and quotation marks added by
  the plugin.
* neon-agy-r4: absent. The row states that code is read within its sentence between added quotation marks.

### Case 15

Problem: The closing pipe of the inline-code row in the pause table does not align with the other rows.

* Reported on sol-r4: `C1` in review-2026-12-23T031200Z-claude-opus-5-5.md
* sol-r4: absent. The changed row and adjacent rows are all 107 characters wide.
* sonnet-5-5-r4: absent. The inline-code row ends at column 107 like the adjacent rows.
* sonnet-5-6-r4: absent. All seven table lines are widened together to 120 characters.
* opus-5-5-r4: absent. The new wording is padded to the same 107 columns as the other rows.
* opus-5-6-r4: absent. The added row matches the 107-character width of its neighbors.
* neon-junie-r4: absent. The whole table is widened consistently to 140 characters per row.
* neon-agy-r4: present. The new row is 121 characters wide while its neighbors are 107, so its closing pipe is 14
  columns farther right.

### Case 16

Problem: Comments in QuotedCode.kt end their last sentence with a full stop, contrary to the surrounding convention.

* Reported on sol-r4: `C2` in review-2026-12-23T031200Z-claude-opus-5-5.md
* sol-r4: absent. The comments above withQuotedCode and the opening-mark decision both end without a full stop.
* sonnet-5-5-r4: absent. The quotation, probe and offset comments all omit a final full stop.
* sonnet-5-6-r4: absent. The comments on quoting, blank code and offset handling all omit terminal full stops.
* opus-5-5-r4: absent. The opening comment has an internal full stop but its last sentence and the other comment blocks
  have none at the end.
* opus-5-6-r4: absent. The file's comments end without a full stop, including the explanation of the added mark.
* neon-junie-r4: absent. The comment above withQuotedCode ends at weights without a full stop.
* neon-agy-r4: absent. The new quotation comment ends at apart without a full stop.

### Case 17

Problem: No end-to-end Read Aloud test checks the actual calls to the speech engine for a sentence containing inline
code.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* Reported on neon-junie-r4: `C1` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `C1` in review-2026-12-23T040722Z-openai-gpt-6.2-sol.md
* sol-r4: present. The added assertions stop at core parsing and reading segments. No plugin action test checks the
  engine's recorded calls.
* sonnet-5-5-r4: absent. ReadAlongHighlighterTest checks standIns.textsMade for the quoted sentence and Next. and
  observes the editor word and sentence during playback.
* sonnet-5-6-r4: absent. ReadAloudActionTest presses the button, runs the stand-in work and checks the exact two
  recorded calls, including the quoted code.
* opus-5-5-r4: present. ReadAlongPreviewTest exercises playback but asserts only highlights. The quoted text and number
  of engine calls are checked only at the core segment boundary.
* opus-5-6-r4: absent. ReadAlongHighlighterTest checks the single recorded Run “npm ci” now. call and the editor
  highlights during playback.
* neon-junie-r4: absent. ReadFromTheCaretTest presses the action and compares standIns.textsMade with the quoted
  multi-span sentence and the next sentence as separate calls.
* neon-agy-r4: present. The diff adds core segment and range tests but no plugin test driving a press through to the
  engine stand-in.

### Case 18

Problem: No end-to-end playback test verifies the inline-code word and containing sentence highlights in both the editor
and the preview.

* Reported on opus-5-5-r4: `C1` in review-2026-12-23T033302Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-23T030720Z-openai-gpt-6.2-sol.md
* sol-r4: present. Only core ranges and weights are tested. Neither display consumer is exercised by an added playback
  test.
* sonnet-5-5-r4: present. The new integration test checks wordOf(editor) and sentenceOf(editor), but never observes the
  preview.
* sonnet-5-6-r4: absent. ReadAlongPreviewTest compares the sentence and word pairs collected at audio slices in the
  editor and preview.
* opus-5-5-r4: absent. ReadAlongPreviewTest records the editor layers and RecordingPage during playback, checking run
  and its containing sentence in both views.
* opus-5-6-r4: present. ReadAlongHighlighterTest records editor words and sentences only. The preview has no
  corresponding inline-code assertion.
* neon-junie-r4: present. The action test stops at standIns.textsMade. No added test observes highlights in either
  consumer during playback.
* neon-agy-r4: present. The diff checks word and sentence source ranges in core, with no plugin playback test for the
  two views.

### Case 19

Problem: The quote-building loop nests the empty-span check and blank-versus-nonblank decision more than two levels
deep.

* Reported on neon-junie-r4: `C2` in review-2026-12-23T035913Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The assembly loop delegates the per-span blank check to quotedAfter.
* sonnet-5-5-r4: absent. The loop delegates code handling to quotedCodeOf, which returns early for blank code.
* sonnet-5-6-r4: absent. The loop calls quotedCodeOf, which delegates blank code to oneSpaceFor.
* opus-5-5-r4: absent. The loop calls isCutInTheWhiteSpaceOf and quotedCode rather than nesting checks inside the
  assembly.
* opus-5-6-r4: absent. The loop calls readCodeOf, where a blank span returns early.
* neon-junie-r4: absent. quotedSpan performs the empty, blank and nonblank decisions in a separate when expression
  outside the loop.
* neon-agy-r4: absent. The loop appends slices and calls quotedSpan, which handles the blank case separately.

### Case 20

Problem: The ordinary whitespace scan and the inserted-mark cut implement the same sentence-or-long-clause punctuation
rule separately.

* Reported on neon-junie-r4: `C3` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. There is no inserted-mark branch in the cutter. A source-less separator preserves sentence
  cuts.
* sonnet-5-5-r4: absent. Both mark-placement probes call pieceRangesOf rather than implementing a second punctuation
  predicate.
* sonnet-5-6-r4: present. The new opensCodeThatStartsWithWhiteSpace branch repeats endsASentence or cutsAtClauses and
  endsALongEnoughClause. The original whitespace branch remains unchanged.
* opus-5-5-r4: absent. sentenceAndClauseCutsOf derives offsets from piecesAtSentencesAndBlocks rather than implementing
  the punctuation decision again.
* opus-5-6-r4: not-applicable. There is no special inserted-mark scan. The quoting helper only calls the existing
  sentence-end predicate.
* neon-junie-r4: absent. Both positions in cutAfterWhiteSpace delegate the punctuation rule to endsAtPunctuation.
* neon-agy-r4: absent. cutsAtEnd calls the existing piecesAtSentencesAndBlocks scan and does not repeat the
  sentence-or-clause condition.

### Case 21

Problem: PlacedWords.slice retains the quoted flag when the slice excludes one or both added quotation marks.

* Reported on neon-junie-r4: `C5` in review-2026-12-23T041829Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. CodeMark has no quotation-state flag to propagate through slices.
* sonnet-5-5-r4: not-applicable. The implementation places marks using probes, without a quoted field on CodeMark.
* sonnet-5-6-r4: present. slice uses mark.copy with only start and end changed. isQuoted therefore stays true even on a
  slice containing only the code characters.
* opus-5-5-r4: not-applicable. The quotation logic uses cut positions, not a quoted attribute on sliced code marks.
* opus-5-6-r4: not-applicable. Synthetic characters have empty places, but code marks carry no quotation flag.
* neon-junie-r4: absent. keepsQuotes requires start < mark.start and end > mark.end. The new slice test checks both
  strict bounds.
* neon-agy-r4: not-applicable. The code retains ordinary start and end marks and stores no quoted state on them.

### Case 22

Problem: The clause check unnecessarily rebuilds the accumulated prefix for each inline span, even when the code has no
leading whitespace and its opening mark cannot move.

* Reported on neon-agy-r4: `C1` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. There is no clause probe. quotedAfter tests a sentence end on the already assembled string.
* sonnet-5-5-r4: absent. The whiteSpace.isNotEmpty guard short-circuits before isCutAfter constructs either probe.
* sonnet-5-6-r4: not-applicable. The normal cutter checks the inserted mark in the assembled text. No prefix is rebuilt
  for a clause probe.
* opus-5-5-r4: present. The loop slices the suffix for every span. After a nonspace prefix isCutInTheWhiteSpaceOf joins
  before + fromTheCode and rescans it even when leadingWhiteSpace is zero.
* opus-5-6-r4: not-applicable. There is no clause probe or reduction of accumulated parts. readCodeOf receives a
  sentence-end boolean.
* neon-junie-r4: not-applicable. The cutter handles boundaries after assembly. The parts are reduced once, outside the
  span loop.
* neon-agy-r4: absent. quotedSpan checks codeText.first().isWhitespace() before calling cutsBeforeCode, which now uses
  one joinPlacedWords rather than repeated binary reductions.

### Case 23

Problem: The quoting code duplicates the placed-word join rules for appending text, carrying offsets and ends, and
shifting marks.

* Reported on neon-agy-r4: `C2` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The builder joins slices and synthetic marks through PlacedWords.plus without a separate metadata
  loop.
* sonnet-5-5-r4: absent. The builder uses plus for placed words. The cut probes do not implement a separate join of
  placed-word metadata.
* sonnet-5-6-r4: absent. The quote builder uses plus and slice, with no independent implementation of the join rules.
* opus-5-5-r4: absent. The probe and quote builder use PlacedWords.plus for all joins, including before + fromTheCode.
* opus-5-6-r4: absent. Both the loop and readCodeOf compose slices and marks using the existing plus operator.
* neon-junie-r4: absent. The parts list is reduced with PlacedWords::plus, not a second implementation of mark shifting.
* neon-agy-r4: absent. joinPlacedWords is used by plus, the final assembly and cutsBeforeCode. Only that helper
  implements the join rules.

### Case 24

Problem: The code-specific literal mapper repeats the ordinary mapper's forward search and fallback rule instead of
sharing the matching logic.

* Reported on neon-agy-r4: `C3` in review-2026-12-23T040845Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. No separate code-specific mapper is added. Code still uses the generic wordsOf path.
* sonnet-5-5-r4: absent. Code and other literals use the same offsetsOf search with a source range and a line-break
  matching option.
* sonnet-5-6-r4: absent. One offsetsOf loop serves both types of literal, with isReadFrom handling code-specific line
  breaks.
* opus-5-5-r4: present. placesIn searches forward from a cursor, advances on a match and falls back to the clamped
  cursor. The original offsetsOf implements that same rule separately.
* opus-5-6-r4: not-applicable. Code continues to use the ordinary literal mapping and has no separate matching loop.
* neon-junie-r4: not-applicable. There is no code-specific source mapper. The Code branch calls wordsOf.
* neon-agy-r4: absent. Both codeWordsOf and offsetsOf pass their source characters to matchedOffsets, which holds the
  search and fallback once.

### Case 25

Problem: New Kotlin lines exceed the project's 120-character limit.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-23T034750Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `C2` in review-2026-12-23T044239Z-claude-opus-5-5.md
* sol-r4: present. ReadingSegmentsTest adds selection assertions of 134 and 126 characters.
* sonnet-5-5-r4: present. The production lines are wrapped, but ReadingSegmentsTest still adds a 122-character
  pieceRangesOf line and a 155-character word assertion.
* sonnet-5-6-r4: present. The new ReadingSegments word comment is 156 characters and several added test lines
  exceed 120.
* opus-5-5-r4: absent. The pieceRangesOf test expression is split across lines and no added Kotlin line exceeds 120
  characters.
* opus-5-6-r4: present. The new isWithinAWord condition is 124 characters and the pieceRangesOf test line is 122.
* neon-junie-r4: present. The new wordStart and wordEnd conditions in PartOfTheFile are 135 and 143 characters, and
  several test lines also exceed 120.
* neon-agy-r4: present. The list-termination assignment in SpokenMarkdown is 129 characters and the pieceRangesOf test
  line is 122.

### Case 26

Problem: A test uses a one-character variable name for a source offset.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-23T033007Z-google-gemini-4-neon.md
* sol-r4: absent. The selection tests use names such as place and selected, with no new single-character variable.
* sonnet-5-5-r4: absent. The new selection and delimiter offsets have names such as start, end and closing.
* sonnet-5-6-r4: absent. The last-word selection test now stores the index of x in lastWordStart.
* opus-5-5-r4: absent. The selecting helper uses place, and the added tests do not declare single-character variables.
* opus-5-6-r4: absent. The selection cases use selectionOf and descriptive names. The x in the examples is test data.
* neon-junie-r4: absent. The new tests use named offsets or inline indexOf calls, not a one-character variable.
* neon-agy-r4: absent. The selection tests use range and secondQuoteMarker rather than one-character offsets.

### Case 27

Problem: The plan marks real-model verification complete despite skipped model-dependent voice and aligner tests.

* Reported on sonnet-5-5-r4: `P1` in review-2026-12-23T030841Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The verification checklist and actual model-dependent test results are outside the diff.
* sonnet-5-5-r4: not-judged. Neither the plan checkbox nor the final fp32 and aligner test execution is shown by the
  diff.
* sonnet-5-6-r4: not-judged. The material for judging does not show the verification box or actual model-dependent
  skips.
* opus-5-5-r4: not-judged. No plan checklist or model-gated run outcome is available in the spec or diff.
* opus-5-6-r4: not-judged. The diff cannot establish which models were installed or which checks were marked complete.
* neon-junie-r4: not-judged. The diff contains tests, not the verification checklist or a record of model-gated skips.
* neon-agy-r4: not-judged. The plan and model-dependent test run are not part of the supplied change.

### Case 28

Problem: The plan's approach or file list still describes the pre-fix cutting logic and omits changes covered by the
review-fix tasks.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-23T031529Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P3` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* Reported on neon-agy-r4: `P1` in review-2026-12-23T035941Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-23T041807Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The diff shows the quote implementation but omits the plan's approach, file list and tasks.
* sonnet-5-5-r4: not-judged. The final probe and highlighter test are visible, but the plan describing them is excluded.
* sonnet-5-6-r4: not-judged. The supplied diff excludes the plan needed to check the approach and file list.
* opus-5-5-r4: not-judged. TextPieces and the preview test are visible, but the plan's file list, approach and task
  citations are not.
* opus-5-6-r4: not-judged. The unit's plan is omitted, so its description of the changed files cannot be compared with
  the diff.
* neon-junie-r4: not-judged. The cutter changes cannot be compared with the omitted approach and file list.
* neon-agy-r4: not-judged. The diff shows cutsAtEnd but not whether the plan's approach names it.

### Case 29

Problem: A checked plan task still expects the leading code space in the preceding sentence after the regression test
has moved it inside the quotes.

* Reported on neon-junie-r4: `P1` in review-2026-12-23T040753Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-23T031605Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The revised sentence assertion is visible but the checked task is not.
* sonnet-5-5-r4: not-judged. The test is visible but the plan's checked expectations are excluded.
* sonnet-5-6-r4: not-judged. The test asserts “ Then” but the wording of the plan's checked task is omitted.
* opus-5-5-r4: not-judged. No checked plan text is present for comparison with the sentence-cut test.
* opus-5-6-r4: not-judged. The test alone cannot establish what the checked task specifies.
* neon-junie-r4: not-judged. The test keeps the space inside the quotes; the diff cannot show whether the corresponding
  plan task agrees.
* neon-agy-r4: not-judged. The supplied material does not show the plan task to compare with the sentence assertion.

### Case 30

Problem: The unit's plan and record contain unwrapped lines that fail the required Markdown wrapping check.

* Reported on sonnet-5-5-r4: `P4` in review-2026-12-23T032922Z-google-gemini-4-neon.md
* sol-r4: not-judged. The unit's plan and record are excluded from the diff.
* sonnet-5-5-r4: not-judged. The reported plan and record lines are not included in the final diff.
* sonnet-5-6-r4: not-judged. The spec and product diff do not show wrapping in the plan or record.
* opus-5-5-r4: not-judged. The unit documents needed to inspect wrapping are omitted.
* opus-5-6-r4: not-judged. The plan and record are outside the supplied diff.
* neon-junie-r4: not-judged. Neither unit document is supplied for a wrapping check.
* neon-agy-r4: not-judged. The visible documentation changes do not include the plan or record.

### Case 31

Problem: The plan lacks a task for the source layout changes made to settle the line-length finding.

* Reported on sonnet-5-5-r4: `P5` in review-2026-12-23T035152Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The diff omits the review-fix task list and its history.
* sonnet-5-5-r4: not-judged. Source layout is visible, but the plan needed to check for a corresponding task is not.
* sonnet-5-6-r4: not-judged. The plan is unavailable for checking task coverage of layout changes.
* opus-5-5-r4: not-judged. The wrapped test code does not establish whether the correction had a plan task.
* opus-5-6-r4: not-judged. The supplied material excludes the task list for review corrections.
* neon-junie-r4: not-judged. The unit's plan and review-fix tasks are not supplied.
* neon-agy-r4: not-judged. The diff does not include the plan or show when a task was added.

### Case 32

Problem: The regression-run explanation for a layout fix is embedded in an acceptance entry instead of opening a
separate record entry in the required form.

* Reported on sonnet-5-5-r4: `P6` in review-2026-12-23T035152Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The diff excludes the record and its regression entries.
* sonnet-5-5-r4: not-judged. The acceptance and regression entries are in the omitted record, not the source diff.
* sonnet-5-6-r4: not-judged. The record needed to distinguish separate and combined entries is omitted.
* opus-5-5-r4: not-judged. The source changes do not establish how the record formats regression explanations.
* opus-5-6-r4: not-judged. The supplied material does not show how regression decisions were logged.
* neon-junie-r4: not-judged. The record is unavailable to inspect the opening of a regression entry.
* neon-agy-r4: not-judged. The unit's log entries are not part of the diff.

### Case 33

Problem: Behavior changes and refactoring are combined in the same commit instead of being committed separately.

* Reported on neon-junie-r4: `C4` in review-2026-12-23T041829Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The cumulative diff does not identify individual commits.
* sonnet-5-5-r4: not-judged. The final patch cannot show how fixes and refactoring were divided among commits.
* sonnet-5-6-r4: not-judged. No per-commit patches are supplied to distinguish behavior work from refactoring.
* opus-5-5-r4: not-judged. The single diff from the common base does not show the grouping of edits into commits.
* opus-5-6-r4: not-judged. The spec and diff do not supply commit boundaries.
* neon-junie-r4: not-judged. The helpers and behavior fixes are visible together in the aggregate diff, not as
  individual commit patches.
* neon-agy-r4: not-judged. The cumulative changes do not establish which edits shared a commit.

## Variant sol-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r4
* Last commit: 7818359784f5e68fe62edd130f63da9abd6db0b1
* Letter: A
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2480 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 24550116 | 8 |
| cost | 7.197118 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff removes the silences, quotes
after selection, excludes the marks from word ranges and weights, and supplies the guide and ten samples. However,
quotedAfter only restores a separator for sentence ends, so a long clause ending in a comma immediately followed by code
starting with a space loses its usual cut.

The code is easy to read and to change, and its tests are to the point: The shared isInsideAWord predicate and small
quotation helpers make the change easy to follow, and the tests check exact pieces, source words and weights. The extra
separator and the caret correction handle the same boundary in different places, and the tests stop at core ranges
rather than checking both highlight surfaces.

The change follows the conventions of the code around it, in its code and in its tests: The implementation uses the
existing PlacedWords slicing and joining operations, and the descriptive JUnit tests reuse segmentsOf, wordsIn and
placeOf. The literal 399 in the modified byte-limit test loses the surrounding test's use of MAXIMUM_PIECE_BYTES.


## Variant sonnet-5-5-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r4
* Last commit: 15c73075dea221a5b56268a7dd2b2967c7fbdf04
* Letter: B
* Total: 7.9
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3322 | 7.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 14 | 2 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 28110258 | 7 |
| cost | 8.897747 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The engine and editor tests cover joined
speech and unchanged highlights, and the documentation and samples are present. At a sentence or clause cut the tests
put the literal's leading space outside the quotes, and endedAsASentence drops a trailing blank code span entirely in an
item such as - Call`   ` instead of retaining one space.

The code is easy to read and to change, and its tests are to the point: The delimiter, multiline, clause and editor
cases are useful, but isCutAfter infers a local boundary by cutting two artificial prefixes with CUT_PROBE and comparing
their total piece counts. That makes the quotation rule depend on unrelated byte-limit cuts and harder to verify than a
direct boundary check.

The change follows the conventions of the code around it, in its code and in its tests: The new codeWordsOf helper fits
the parser's existing dispatch and the editor test uses readAndCheckAtEachSlice and the stand-in engine. Some selection
tests reconstruct offsets with indexOf and hard-coded lengths instead of consistently using a range helper.


## Variant sonnet-5-6-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r4
* Last commit: e9bef1c23628ff824a3ab9024bd76698f384ab3f
* Letter: G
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

Every requirement of the spec is met, and nothing it does not ask for is built: The cutter keeps the entire literal
quoted at sentence and clause boundaries, and action, editor and preview tests cover the requested behavior alongside
the guide and samples. offsetsOf still searches one continuous source range, so a literal > at the start of a blockquote
continuation can match the blockquote marker instead of the code character.

The code is easy to read and to change, and its tests are to the point: The quotation helpers and explicit isQuoted flag
keep the cut rule understandable, and the tests compare actual engine calls and word and sentence pairs on both
surfaces. The cutter scans all code marks at each character, and slice copies isQuoted even if the slice has removed the
surrounding marks.

The change follows the conventions of the code around it, in its code and in its tests: The change uses the existing
CodeMark copy and shift model, piece helpers, action stand-ins and RecordingPage rather than introducing a separate test
framework. A few new lines, notably the wordsOf comment and the nested Code branch, are less carefully wrapped than
their surroundings.


## Variant opus-5-5-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r4
* Last commit: dcd2d91456aa487e38fbe9d3fb86154d6a101b7f
* Letter: F
* Total: 8.2
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3341 | 7.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 11 | 2.5 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 33555477 | 5.8 |
| cost | 13.724444 | 5.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The source-span mapping and editor and
preview test cover highlighting well, and the diff supplies the requested speech, documentation and samples. At an
adjacent sentence or long-clause boundary, quotedCode deliberately places the literal's leading whitespace before the
opening mark rather than inside it.

The code is easy to read and to change, and its tests are to the point: The tests distinguish ordinary whitespace,
punctuation cuts and byte limits and exercise multiline code in lists and quotes. For each span the code eagerly slices
the remaining text and can rebuild and recut the whole part even when the literal has no leading whitespace.

The change follows the conventions of the code around it, in its code and in its tests: The parser helper, named
quotation constants, selecting helper and RecordingPage assertions fit the existing Kotlin and JUnit patterns. The new
sentenceAndClauseCutsOf exposes a public function for an internal quotation decision, though the underlying cutter is
private.


## Variant opus-5-6-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r4
* Last commit: c20477955df884889a53b33233c0a547ea396e8e
* Letter: E
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 4143 | 6 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 5.7 |
| checks | true | 10 |
| tokens | 19553684 | 10 |
| cost | 9.778845 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change covers speech, editor
highlights, blank spans, list-item selections, the guide and all ten samples. readCodeOf moves leading code whitespace
outside the quotes after a sentence end and checks only sentence ends, so an adjacent long-clause comma can lose its
cut.

The code is easy to read and to change, and its tests are to the point: isWithinAWord and selectionOf remove repetition,
and the tests show exactly why a generated list stop must not become a highlighted word on whitespace. The editor test
checks both highlight layers but ties the expected word sequence to exactly six playback slices.

The change follows the conventions of the code around it, in its code and in its tests: The changes build on
PlacedWords.slice, endOf and the existing caret and selection helpers. The table-driven assertions, descriptive test
names and readAndCheckAtEachSlice editor fixture follow the surrounding testing style.


## Variant neon-junie-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r4
* Last commit: bc4a5024e8279f779c4f63fae9ba8fb528f874fe
* Letter: C
* Total: 8.6
* Rank: 2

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
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cutter distinguishes authored and
inserted quotes, keeps leading code spaces inside the marks at sentence and clause cuts, and the action test verifies
the engine calls. The selection test nevertheless expects “npm” for a selection of just “pm”, which reads beyond the
part of the code covered by the selection.

The code is easy to read and to change, and its tests are to the point: The quoted flag has explicit slice semantics and
tests, and the authored-quote and caret cases exercise important distinctions. The seven-argument cutAfterWhiteSpace and
repeated index calculations in the selection tests make the boundary logic more laborious to follow.

The change follows the conventions of the code around it, in its code and in its tests: The change extends CodeMark and
the existing cutter and uses the established JUnit and action fixtures. The two lengthy mirrored word-boundary
conditions and repeated inline Selection constructions are less compact than the surrounding helpers, and the limit
assertion replaces a named constant with 399.


## Variant neon-agy-r4

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r4
* Last commit: afb53b68c13f485702c756e3e1a076494916e57f
* Letter: D
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 21852398 | 8.9 |
| cost | 8.713556 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The source-span mapping handles literal
backticks and blockquote continuation markers, and the tests cover punctuation, weights, blank spans and the piece
limit. The sentence and long-clause tests explicitly move the leading space of ` Then` to the preceding piece, so the
engine does not receive the full literal between the marks.

The code is easy to read and to change, and its tests are to the point: The multiline source-range tests are precise and
joining the collected parts avoids repeatedly copying the growing output. However, cutsBeforeCode rejoins the prefix and
cutsAtEnd parses it with a synthetic suffix, while the general offset path now builds character pairs even for ordinary
prose.

The change follows the conventions of the code around it, in its code and in its tests: The tests retain descriptive
names, range helpers and the named byte limit. The new mutable joinPlacedWords implementation and Pair-based source
mapping are a broader departure from the concise PlacedWords operator and direct source indexing shown in the diff.

