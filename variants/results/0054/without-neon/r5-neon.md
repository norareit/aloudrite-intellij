# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-5-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | sonnet-5-5-r5 |
| 2 | 8.8 | fable-r5 |
| 3 | 8.4 | opus-5-6-r5 |
| 4 | 8 | sol-r5 |
| 5 | 7.6 | opus-5-5-r5 |
| 6 | 7.3 | astra-r5 |
| 7 | 7.1 | sonnet-5-6-r5 |

## Without each criterion

* Without `time`: fable-r5 (differs from the recommended)
* Without `review-rounds`: sonnet-5-5-r5
* Without `open-findings`: fable-r5 (differs from the recommended)
* Without `checks`: sonnet-5-5-r5
* Without `tokens`: sonnet-5-5-r5, fable-r5 (differs from the recommended)
* Without `cost`: fable-r5 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r5
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r5
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r5

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r5.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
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
| 1 | yes | fable-r5, sol-r5, astra-r5, opus-5-6-r5, sonnet-5-5-r5, sonnet-5-6-r5 | sonnet-5-6-r5, opus-5-5-r5, astra-r5 |
| 2 | yes | opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 3 | no | fable-r5, opus-5-5-r5, opus-5-6-r5, sonnet-5-5-r5 | - |
| 4 | yes | fable-r5, sonnet-5-6-r5 | - |
| 5 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 6 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 7 | yes | opus-5-6-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 8 | yes | opus-5-6-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 9 | no | opus-5-5-r5, sol-r5 | sol-r5, sonnet-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 10 | yes | astra-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 11 | yes | sonnet-5-6-r5 | - |
| 12 | yes | opus-5-5-r5 | - |
| 13 | no | opus-5-5-r5, sol-r5, astra-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 14 | yes | sol-r5 | sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 15 | no | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 16 | yes | opus-5-5-r5, sonnet-5-5-r5 | sol-r5, sonnet-5-6-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 17 | no | sol-r5 | opus-5-6-r5, fable-r5 |
| 18 | no | opus-5-5-r5 | - |
| 19 | yes | astra-r5 | sol-r5 |
| 20 | yes | sol-r5, astra-r5 | sonnet-5-6-r5, opus-5-6-r5, astra-r5 |
| 21 | yes | opus-5-6-r5 | - |
| 22 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 23 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | sol-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 24 | no | sonnet-5-6-r5 | sol-r5, astra-r5 |
| 25 | no | opus-5-5-r5, opus-5-6-r5, sonnet-5-5-r5, sonnet-5-6-r5 | - |
| 26 | no | opus-5-5-r5, sonnet-5-5-r5 | - |
| 27 | no | sonnet-5-5-r5 | - |
| 28 | yes | sonnet-5-5-r5 | - |

### Case 1

Problem: A silent standalone full stop at the edge of a piece, including before trailing white space left by a sentence
cut, is sent to the aligner as "dot".

* Reported on fable-r5: `S1` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S2` in review-2026-12-26T003107Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-26T012716Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S2` in review-2026-12-26T013902Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S5` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. partsOfThePiece checks end < lastNonBlankIndex as well as whitespace directly before and after the
  word, excluding standalone dots at piece edges and before trailing whitespace.
* sonnet-5-5-r5: absent. partsOfThePiece rejects leading or trailing whitespace that is all blank to the edge of the
  piece, so standalone full stops at piece edges or before trailing spaces receive no part.
* sonnet-5-6-r5: present. whiteSpaceAround treats start == 0 and end == text.length as whitespace and does not exclude
  trailing piece whitespace, so a standalone full stop at the end of a piece becomes "dot".
* opus-5-5-r5: present. partsOfThePiece maps both whitespace and piece edges to null (Neighbor.Edge), and isDotSaid
  names a standalone dot whenever both sides are Edge, so terminal full stops become "dot".
* opus-5-6-r5: absent. whiteSpaceAround requires whitespace before the word and whitespace followed by a lowercase
  letter after it, so a standalone dot at a piece edge or before trailing whitespace gets no part.
* astra-r5: present. partsOfThePiece checks text.getOrNull(start - 1)?.isWhitespace() == true &&
  text.getOrNull(end)?.isWhitespace() == true, which skips a dot at the physical end but still emits "dot" before
  trailing whitespace retained by a sentence cut.
* fable-r5: absent. partsOfThePiece requires whitespace before the word and whitespace followed by non-blank text after
  it, so a standalone dot at a piece edge or before trailing whitespace receives no part.

### Case 2

Problem: A silent standalone full stop followed by white space and a closing quotation mark inside a piece (such as in
inline code ending with " . ") is sent to the aligner as "dot".

* Reported on opus-5-6-r5: `S1` in review-2026-12-26T005854Z-openai-gpt-6.2-sol.md
* sol-r5: present. partsOfThePiece checks only that whitespace stands on both sides and non-blank text follows later in
  the piece, so a full stop before a space and closing quote still becomes "dot".
* sonnet-5-5-r5: present. partsOfThePiece checks only that non-blank text exists beyond the whitespace on each side, so
  a standalone dot before a space and closing quotation mark becomes "dot".
* sonnet-5-6-r5: present. whiteSpaceAround checks only for blank characters directly before and after the dot, so a full
  stop before a space and closing quote inside a piece becomes "dot".
* opus-5-5-r5: present. partsOfThePiece sees whitespace on both sides of the dot inside the piece and turns both into
  Neighbor.Edge, causing isDotSaid to emit "dot".
* opus-5-6-r5: absent. whiteSpaceAround requires the first non-whitespace character after the dot to be a lowercase
  letter, so a standalone dot before a closing quotation mark receives no part.
* astra-r5: present. partsOfThePiece checks only for whitespace immediately before and after the dot, so a full stop
  before a space and closing quote inside a piece becomes "dot".
* fable-r5: present. partsOfThePiece sees whitespace before the dot and whitespace followed by non-blank text (the
  closing quotation mark and following prose) after it, so it emits "dot".

### Case 3

Problem: Two review-orchestration files (variants/build-opus-sol.json and variants/build-sol-opus.json) are on the unit
branch even though they serve no requirement of the unit.

* Reported on fable-r5: `S2` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S3` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `P2` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S3` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch, so it
  cannot show whether those pre-existing orchestration files remain on the branch.
* sonnet-5-5-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch,
  so it cannot show whether those pre-existing orchestration files remain on the branch.
* sonnet-5-6-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch,
  so it cannot show whether those pre-existing orchestration files remain on the branch.
* opus-5-5-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch, so
  it cannot show whether those pre-existing orchestration files remain on the branch.
* opus-5-6-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch, so
  it cannot show whether those pre-existing orchestration files remain on the branch.
* astra-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch, so it
  cannot show whether those pre-existing orchestration files remain on the branch.
* fable-r5: not-judged. The diff is taken from the commit the variant was cut from rather than the default branch, so it
  cannot show whether those pre-existing orchestration files remain on the branch.

### Case 4

Problem: Three timing fixtures shared by units 0053 and 0054 duplicate the same sentences and hand-written references in
RealAlignerTimesTest.kt.

* Reported on fable-r5: `C1` in review-2026-12-26T015406Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: absent. SPOKEN_SYMBOL_SENTENCES reuses REFERENCED_SENTENCES[0], REFERENCED_SENTENCES[8], and
  REFERENCED_SENTENCES[4] without duplicating their definitions.
* sonnet-5-5-r5: absent. SENTENCES_WITH_SAID_SYMBOLS reuses REFERENCED_SENTENCES[0], REFERENCED_SENTENCES[8], and
  REFERENCED_SENTENCES[4] without duplicating their definitions.
* sonnet-5-6-r5: absent. RealAlignerTimesTest defines THE_PATH_IN_CODE, THE_BARE_PATH, and THE_SETTING once and reuses
  them in both sentence lists.
* opus-5-5-r5: absent. RealAlignerTimesTest defines FIRST_SENTENCE, SETTING_SENTENCE, and PATH_SENTENCE once and reuses
  them in both sentence lists.
* opus-5-6-r5: absent. RealAlignerTimesTest defines PATH_IN_CODE, PATH_IN_PROSE, and SETTING_IN_CODE once and reuses
  them in both sentence lists.
* astra-r5: absent. SYMBOL_REFERENCES reuses REFERENCED_SENTENCES[0], REFERENCED_SENTENCES[8], and
  REFERENCED_SENTENCES[4] without duplicating their definitions.
* fable-r5: absent. RealAlignerTimesTest defines THE_PATH_IN_CODE, THE_PATH_IN_PROSE, and THE_SETTING once and reuses
  them in both sentence lists.

### Case 5

Problem: The spelling probe misclassifies initialisms that begin with an abbreviation that eSpeak NG expands when dotted
(such as EGA and EGC, where E.G. is expanded to "for example").

* Reported on opus-5-5-r5: `S1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* sol-r5: present. isSpelledOut only compares "the $name is here" against the contiguous dotted form "the $letters is
  here", with no fallback when eSpeak NG expands a dotted prefix.
* sonnet-5-5-r5: present. isSpelledOut only compares "the $name is here" against "the ${lettersOf(name)} is here" with
  contiguous dots and has no fallback.
* sonnet-5-6-r5: present. isSpelledOut only compares "the $name is here" against "the $letters is here" with contiguous
  dots and has no fallback for expanded dotted prefixes.
* opus-5-5-r5: absent. isSpelledOut falls back to comparing the name's phonemes against space-separated dotted letters
  ("E. G. A."), and EspeakSpelledNamesTest covers EGA and EGC.
* opus-5-6-r5: present. isSpelledOut only compares "the $name is here" against "the $letters is here" with contiguous
  dots, so E.G.A. is expanded by eSpeak NG.
* astra-r5: present. isSpelledOut only compares the name against contiguous dotted letters in "the $text is here", with
  no fallback for dotted abbreviations like E.G.
* fable-r5: present. isSpelledOut only compares "the $name is here" against the dotted form "the $letters is here" with
  no fallback for abbreviations expanded by eSpeak NG.

### Case 6

Problem: A highlight-word boundary hides an adjacent supplementary letter or spoken symbol above U+FFFF (such as in
foo.𝐛, !𝐛, or foo.😀) from the symbol rules for dot and exclamation mark.

* Reported on opus-5-5-r5: `S2` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S2` in review-2026-12-26T013228Z-openai-gpt-6.2-sol.md
* sol-r5: present. partsOfThePiece passes only a betweenWhiteSpace boolean to partsOf, so adjacent supplementary letters
  or symbols in the next highlight word are never inspected.
* sonnet-5-5-r5: present. partsOfThePiece passes only whiteSpaceBefore and whiteSpaceAfter booleans, so adjacent
  supplementary letters or symbols in the following highlight word are hidden from the symbol rules.
* sonnet-5-6-r5: present. partsOfThePiece passes only WhiteSpaceAround booleans, so a supplementary letter or emoji in
  the adjacent highlight word is not visible to the symbol rules.
* opus-5-5-r5: absent. partsOfThePiece passes the neighboring code points via CharactersAround, classifies supplementary
  letters as Neighbor.Letters(1), and treats a following supplementary symbol as spoken for the dot rule.
* opus-5-6-r5: present. partsOfThePiece passes only WhiteSpaceAround booleans (and checks BMP Char.isLowerCase), so
  adjacent supplementary letters or symbols across highlight-word boundaries are not passed to the symbol rules.
* astra-r5: present. partsOfThePiece passes only a betweenWhiteSpace boolean to partsOf, hiding adjacent supplementary
  characters in the next highlight word from the symbol rules.
* fable-r5: present. partsOfThePiece passes only WhiteSpaceBeside booleans to partsOf, so a supplementary letter or
  emoji in the adjacent highlight word is invisible to the dot and exclamation rules.

### Case 7

Problem: The exclamation-mark rule checks only ASCII digits and omits "exclamation" before a non-ASCII BMP digit (such
as !٢ or !٣).

* Reported on opus-5-6-r5: `S2` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: present. spokenNameOfSymbol checks after in '0'..'9', which misses non-ASCII BMP digits after "!".
* sonnet-5-5-r5: present. Beside.startsWithDigit checks token?.text?.first() in '0'..'9', so non-ASCII BMP digits after
  "!" are ignored.
* sonnet-5-6-r5: present. isSymbolSaid checks isAsciiDigit(after.first()) ('0'..'9'), omitting "exclamation" before
  non-ASCII BMP digits.
* opus-5-5-r5: present. isSaid checks after == Neighbor.Number, and both RUN_OF_LETTERS_OR_NUMBER and neighborOf
  recognize only ASCII '0'..'9' as numbers.
* opus-5-6-r5: absent. isSaid uses startsWithADigit (token.first().isDigit()), which matches non-ASCII BMP digits and is
  covered by an AlignerWordsTest case for !\u0662.
* astra-r5: present. isSaid checks next in '0'..'9', so a non-ASCII BMP digit after "!" does not produce "exclamation".
* fable-r5: present. spokenWordsOfSymbol checks after is Beside.Number, and TOKEN only classifies ASCII [0-9] as Number,
  so non-ASCII BMP digits after "!" do not trigger "exclamation".

### Case 8

Problem: The exclamation-mark rule omits "exclamation" before a supplementary digit above U+FFFF (such as !𝟚), which
stands in its own highlight word and is not recognized as a digit.

* Reported on opus-5-6-r5: `S2` in review-2026-12-26T005854Z-openai-gpt-6.2-sol.md
* sol-r5: present. partsOfThePiece does not pass adjacent code points across highlight-word boundaries, and
  spokenNameOfSymbol checks only ASCII '0'..'9'.
* sonnet-5-5-r5: present. partsOfThePiece does not pass adjacent code points across highlight-word boundaries, and
  startsWithDigit checks only ASCII '0'..'9'.
* sonnet-5-6-r5: present. partsOfThePiece does not pass adjacent code points across highlight-word boundaries, and
  isSymbolSaid checks only ASCII '0'..'9'.
* opus-5-5-r5: present. Although partsOfThePiece passes the adjacent code point, neighborOf only treats ASCII '0'..'9'
  as Neighbor.Number, so a supplementary digit becomes Neighbor.Symbol and "!" is not said.
* opus-5-6-r5: present. partsOfThePiece does not pass the adjacent code point from the next highlight word, and
  startsWithADigit checks a UTF-16 Char rather than a code point.
* astra-r5: present. partsOfThePiece does not inspect adjacent code points across highlight-word boundaries, and isSaid
  checks only ASCII '0'..'9'.
* fable-r5: present. partsOfThePiece does not pass neighboring code points across highlight-word boundaries and the
  symbol rule recognizes only ASCII Number tokens.

### Case 9

Problem: A run of consecutive dots before a letter or spoken symbol gives one "dot" per dot (such as two for "../" and
three for an unspaced ellipsis like "...args" or "then...nothing"), where the voice says one or none.

* Reported on opus-5-5-r5: `S4` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sol-r5: `C2` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: present. namesOfSymbols propagates nextSymbolIsSaid right-to-left through adjacent dots, so "../" emits two
  "dot" parts and an unspaced ellipsis before letters emits three.
* sonnet-5-5-r5: present. wordsOfTokens propagates afterIsSaid right-to-left across adjacent dots, giving one "dot" for
  each dot in "../" and in unspaced ellipses before letters.
* sonnet-5-6-r5: absent. isDotSaid suppresses every dot before another dot and treats runs of three or more dots as
  silent ellipses, giving one "dot" for "../" and none for "...args" or "HEAD...main".
* opus-5-5-r5: absent. isDotSaid returns false whenever after == DOT and allows the last dot of a run only before a
  spoken symbol, giving one "dot" for "../" and none for "...args" or "foo...bar".
* opus-5-6-r5: present. namesOfTheSymbolsSaid propagates isAfterSaid right-to-left across adjacent dots, so "../" gets
  two "dot" parts and "...args" gets three.
* astra-r5: present. symbolNamesOf propagates nextIsSpoken right-to-left across adjacent dots, giving one "dot" per dot
  in "../" and in unspaced ellipses before letters.
* fable-r5: present. wordsOfTokens propagates isSymbolAfterSaid right-to-left across adjacent dots, so "../" emits two
  "dot" parts and "...args" or "then...nothing" emits three.

### Case 10

Problem: Chained parent-folder relative paths such as "../../tools/build" or "../../../bin" receive multiple "dot" parts
where the voice says only one "dot".

* Reported on astra-r5: `S3` in review-2026-12-26T012716Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: present. spokenNameOfSymbol names every dot in each ".." before a slash, producing multiple "dot" parts for
  chained parent paths.
* sonnet-5-5-r5: present. isDotSaid propagates afterIsSaid across dots with no parent-chain rule, emitting multiple
  "dot" parts for chained parent folders.
* sonnet-5-6-r5: absent. isDotSaid and followsADotAcrossSlashes emit only one "dot" for an entire chain of parent
  folders such as "../../../bin" or "a/../../b".
* opus-5-5-r5: present. isDotSaid reduces each ".." before a slash to one "dot", but still emits one "dot" per parent
  segment (for example three "dot" parts for "../../../bin").
* opus-5-6-r5: present. isDotSaid propagates isAfterSaid across dots with no parent-chain rule, emitting two "dot" parts
  per ".." segment.
* astra-r5: present. isSaid propagates nextIsSpoken across dots and has no parent-chain rule, giving four "dot" parts
  for "../../tools/build".
* fable-r5: present. isDotSaid names every dot in each ".." segment before a slash, giving four "dot" parts for "../../"
  and six for "../../../".

### Case 11

Problem: A silent ellipsis before a slash suppresses a later spoken dot in the same path (such as ".../.git/config" or
".../../../../bin").

* Reported on sonnet-5-6-r5: `S4` in review-2026-12-26T010925Z-openai-gpt-6.2-sol.md
* sol-r5: absent. spokenNameOfSymbol has no cross-slash suppression, so a later spoken dot after ".../" is still named.
* sonnet-5-5-r5: absent. isDotSaid has no cross-slash suppression, so a later spoken dot after ".../" is still named.
* sonnet-5-6-r5: absent. followsADotAcrossSlashes inspects only the nearest run of dots and returns true only for 1 or 2
  dots, so a 3-dot ellipsis no longer suppresses a later spoken dot.
* opus-5-5-r5: absent. isDotSaid checks only immediate neighbors and never suppresses a later dot across a slash, so
  ".git" in ".../.git/config" receives "dot".
* opus-5-6-r5: absent. isDotSaid has no cross-slash suppression, so the dot in ".git" after ".../" is still named.
* astra-r5: absent. isSaid has no cross-slash suppression, so a later spoken dot in paths like ".../.git/config" is
  still named.
* fable-r5: absent. isDotSaid has no cross-slash suppression, so the dot before "git" in ".../.git/config" and the dots
  in ".../../../../bin" are still named.

### Case 12

Problem: Collapsing runs of dots in the symbol rule departs from requirement 2's table without a recorded decision in
spec.md or record.md.

* Reported on opus-5-5-r5: `S6` in review-2026-12-26T015429Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. SpokenSymbols.kt follows requirement 2's table literally for runs of dots and makes no departure
  requiring a recorded decision.
* sonnet-5-5-r5: absent. SpokenSymbols.kt follows requirement 2's table literally for runs of dots and makes no
  departure requiring a recorded decision.
* sonnet-5-6-r5: not-judged. SpokenSymbols.kt departs from requirement 2's table for runs of dots and parent-folder
  chains, and the diff omits changes/ so whether spec.md or record.md records a decision cannot be seen.
* opus-5-5-r5: not-judged. SpokenSymbols.kt departs from requirement 2's table by suppressing dots in runs such as "../"
  and "...args", and the diff omits changes/ so whether spec.md or record.md records a decision cannot be seen.
* opus-5-6-r5: absent. SpokenSymbols.kt follows requirement 2's table literally for runs of dots inside words and makes
  no departure requiring a recorded decision.
* astra-r5: absent. SpokenSymbols.kt follows requirement 2's table literally for runs of dots and makes no departure
  requiring a recorded decision.
* fable-r5: absent. SpokenSymbols.kt follows requirement 2's table literally for runs of dots and makes no departure
  that would need a recorded decision.

### Case 13

Problem: The plural of a spelled name (such as APIs, URLs, IDs, CPUs, or IDEs) is given to the aligner as one word
rather than as spelled letters.

* Reported on opus-5-5-r5: `S5` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sol-r5: `S1` in review-2026-12-26T001902Z-claude-opus-5-5.md
* Reported on astra-r5: `S1` in review-2026-12-26T010130Z-claude-opus-5-5.md
* sol-r5: present. CAPITAL_OF_A_JOINED_NAME keeps the trailing plural "s" attached and isSpelledOut probes the whole
  plural against dotted letters including "S.", giving plurals as single words.
* sonnet-5-5-r5: present. CAPITAL_OF_A_JOINED_NAME keeps the trailing plural "s" attached and isSpelledOut compares the
  whole plural against dotted letters including "S.", giving plurals as single words.
* sonnet-5-6-r5: present. CAPITAL_OF_A_JOINED_NAME keeps the trailing plural "s" attached and isSpelledOut compares the
  whole plural against dotted letters including "S.", giving plurals as single words.
* opus-5-5-r5: present. CAPITAL_OF_A_JOINED_NAME keeps the trailing plural "s" attached and isSpelledOut compares the
  whole string against all letters including "S", so plurals like APIs are given as one word.
* opus-5-6-r5: present. CAPITAL_OF_A_JOINED_NAME keeps the trailing plural "s" attached and isSpelledOut compares the
  whole plural against dotted letters including "S.", giving plurals as single words.
* astra-r5: present. CAPITAL_OF_A_JOINED_NAME keeps the trailing plural "s" attached and isSpelledOut compares the whole
  plural with dotted letters including "S.", giving plurals as single words.
* fable-r5: present. CAPITAL_OF_A_JOINED_NAME keeps a trailing plural "s" attached to capitals and isSpelledOut compares
  the whole plural against dotted letters including "S.", so plurals are given as single words.

### Case 14

Problem: A fully spelled mixed-case name (such as NVMe) is split at its capitals before being checked by the spelling
probe, so it is not recognized as spelled out.

* Reported on sol-r5: `S3` in review-2026-12-26T003107Z-openai-gpt-6.2-sol.md
* sol-r5: absent. wordsOfLetterRun probes the intact letter run with lettersOfSpelledName before falling back to
  splitting at CAPITAL_OF_A_JOINED_NAME, and EspeakSpelledNamesTest covers NVMe.
* sonnet-5-5-r5: present. wordsOfLetters splits the letter run at CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut,
  so NVMe is split before being probed.
* sonnet-5-6-r5: present. wordsOfLetters splits the letter run at CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut,
  so NVMe is split before being probed.
* opus-5-5-r5: present. wordsOfRun splits the letter run at CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so
  mixed-case spelled names like NVMe are split first.
* opus-5-6-r5: present. wordsOfLetters splits the letter run at CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so
  NVMe is split before being probed.
* astra-r5: present. wordsOfLetters splits the letter run at CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so
  NVMe is split before being probed.
* fable-r5: present. wordsOfLetters splits the letter run at CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so
  NVMe is split into NV and Me before probing.

### Case 15

Problem: A failure in the spelling lookup during alignment preparation in ReadingAloud.kt is not isolated and can stop
the reading instead of preserving the estimate.

* Reported on opus-5-5-r5: `C1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* sol-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) before pieceAligning.align
  without catching exceptions.
* sonnet-5-5-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) before
  pieceAligning.align without catching exceptions.
* sonnet-5-6-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) before
  pieceAligning.align without catching exceptions.
* opus-5-5-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) before
  pieceAligning.align without catching exceptions.
* opus-5-6-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) directly before
  pieceAligning.align without catching exceptions.
* astra-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) directly before
  pieceAligning.align without catching exceptions.
* fable-r5: present. ReadingAloud.alignThePiece invokes partsOfThePiece (and thus isSpelledOut) directly before
  pieceAligning.align without catching exceptions.

### Case 16

Problem: partsOfThePiece accepts a wider ReadingSegment parameter and casts or checks piece.spoken for Words at runtime
instead of letting the compiler enforce the narrower type.

* Reported on opus-5-5-r5: `C2` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C3` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: present. partsOfThePiece accepts ReadingSegment and checks require(spoken is Words) at runtime instead of
  taking Words or its text from the already-matched caller.
* sonnet-5-5-r5: absent. partsOfThePiece takes text: String and words: List<HeardWord>, and ReadingAloud passes
  segment.text from the is Words branch.
* sonnet-5-6-r5: present. partsOfThePiece accepts ReadingSegment and performs a runtime cast (piece.spoken as
  Words).text.
* opus-5-5-r5: absent. partsOfThePiece takes piece: Words and words: List<HeardWord>, and ReadingAloud passes the
  smart-cast Words segment directly.
* opus-5-6-r5: present. partsOfThePiece accepts ReadingSegment and performs a runtime cast (piece.spoken as Words).text.
* astra-r5: present. partsOfThePiece accepts ReadingSegment and performs a runtime cast (piece.spoken as Words).text.
* fable-r5: present. partsOfThePiece accepts ReadingSegment and checks piece.spoken as? Words at runtime even though
  ReadingAloud already matched the segment as Words.

### Case 17

Problem: partsOfThePiece silently returns an empty list for a non-Words (Silence) segment instead of rejecting it.

* Reported on sol-r5: `C3` in review-2026-12-26T001902Z-claude-opus-5-5.md
* sol-r5: absent. partsOfThePiece explicitly rejects non-Words segments with require(spoken is Words), covered by
  aSilenceCannotBePassedToTheAlignmentWordSplitter.
* sonnet-5-5-r5: absent. partsOfThePiece takes text: String and words: List<HeardWord>, so a Silence segment cannot be
  passed to it.
* sonnet-5-6-r5: absent. partsOfThePiece casts piece.spoken as Words and throws ClassCastException on a Silence segment
  rather than silently returning an empty list.
* opus-5-5-r5: absent. partsOfThePiece requires a Words parameter, so a Silence segment cannot be passed to it at
  compile time.
* opus-5-6-r5: present. partsOfThePiece returns emptyList() whenever piece.words.isEmpty(), so a Silence segment (whose
  words list is empty) is silently accepted and returns an empty list.
* astra-r5: absent. partsOfThePiece casts piece.spoken as Words and throws ClassCastException on a Silence segment
  rather than silently returning an empty list.
* fable-r5: present. partsOfThePiece executes (piece.spoken as? Words)?.text ?: return emptyList(), silently returning
  an empty list for a Silence segment.

### Case 18

Problem: A blank line is missing between two top-level declarations in AlignerWords.kt.

* Reported on opus-5-5-r5: `C3` in review-2026-12-26T014316Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. All top-level declarations in AlignerWords.kt are separated by blank lines.
* sonnet-5-5-r5: absent. All top-level declarations in AlignerWords.kt are separated by blank lines.
* sonnet-5-6-r5: absent. All top-level declarations in AlignerWords.kt are separated by blank lines.
* opus-5-5-r5: absent. The blank line between spelledLettersOf and wordsOfNumber is present, and all top-level
  declarations in AlignerWords.kt are separated by blank lines.
* opus-5-6-r5: absent. All top-level declarations in AlignerWords.kt are separated by blank lines.
* astra-r5: absent. All top-level declarations in AlignerWords.kt are separated by blank lines.
* fable-r5: absent. Every top-level function and type declaration in AlignerWords.kt is separated by a blank line.

### Case 19

Problem: AlignerWords.kt and the new Kotlin files mix two comment styles, with newly added comments ending in trailing
full stops while existing comments in AlignerWords.kt do not.

* Reported on astra-r5: `C1` in review-2026-12-26T010130Z-claude-opus-5-5.md
* sol-r5: present. All newly added comments in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt end with trailing
  full stops while the untouched comments in AlignerWords.kt do not.
* sonnet-5-5-r5: absent. Added comments in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt omit trailing full
  stops, matching the existing comments.
* sonnet-5-6-r5: absent. Added comments in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt omit trailing full
  stops, matching the existing comments.
* opus-5-5-r5: absent. Added comments in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt omit trailing full
  stops, matching the existing comments.
* opus-5-6-r5: absent. Added comments in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt omit trailing full
  stops, matching the existing comments.
* astra-r5: absent. All added comments in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt omit trailing full
  stops, matching the rest of the file.
* fable-r5: absent. Added comment blocks in AlignerWords.kt, SpelledNames.kt, and SpokenSymbols.kt omit trailing full
  stops, matching the existing comments.

### Case 20

Problem: Comments in AlignerWords.kt and SpokenSymbols.kt dropped or omitted explanations of why non-obvious rules exist
(such as weight 0 in the estimate for silent punctuation, the unknown-word fallback for fractions or invisible
characters, right-to-left symbol traversal, or leaving "=" unnamed in ">=", "<=", and "!=").

* Reported on sol-r5: `C1` in review-2026-12-26T001902Z-claude-opus-5-5.md
* Reported on astra-r5: `C2` in review-2026-12-26T010130Z-claude-opus-5-5.md
* sol-r5: absent. AlignerWords.kt and SpokenSymbols.kt include explanatory prose covering weight 0 in the estimate, the
  fraction and invisible-character fallback, right-to-left symbol evaluation, and why comparison pairs omit "=".
* sonnet-5-5-r5: absent. AlignerWords.kt and SpokenSymbols.kt preserve the weight-0 estimate and
  fraction/invisible-character comments and explain both the right-to-left traversal and the ">=", "<=", "!=" pair rule.
* sonnet-5-6-r5: present. The rewritten comment on partsOf in AlignerWords.kt drops the explanation that silent
  punctuation has weight 0 in the estimate so the alignment never shows it.
* opus-5-5-r5: absent. AlignerWords.kt and SpokenSymbols.kt preserve the weight-0 estimate and
  fraction/invisible-character comments and explain both the right-to-left traversal and the ">=", "<=", "!=" pair rule.
* opus-5-6-r5: present. The rewritten comment on partsOf in AlignerWords.kt drops the explanation that a silent
  punctuation word also has weight 0 in the estimate.
* astra-r5: present. AlignerWords.kt restores the weight-0 estimate and fraction/invisible-character comments and
  SpokenSymbols.kt explains the right-to-left dot order, but SpokenSymbols.kt still has no comment explaining why "="
  after "<", ">", or "!" is excluded.
* fable-r5: absent. AlignerWords.kt and SpokenSymbols.kt preserve the weight-0 estimate and fraction/invisible-character
  comments and explain both the right-to-left traversal and the ">=", "<=", "!=" pair rule.

### Case 21

Problem: Symbol classification in SpokenSymbols.kt nests three levels deep inside the traversal.

* Reported on opus-5-6-r5: `C1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* sol-r5: absent. namesOfSymbols delegates per-token classification to spokenNameOfSymbol, keeping each function within
  two levels of nesting.
* sonnet-5-5-r5: absent. wordsOfTokens delegates symbol classification to wordsOfSymbol, isSaidBetween, and isDotSaid,
  with no three-level nesting.
* sonnet-5-6-r5: absent. wordsOfTokens delegates to isSymbolSaid and isDotSaid, keeping each function within two levels
  of nesting.
* opus-5-5-r5: absent. saidSymbolsOf delegates to isSaid and isDotSaid, keeping every function at most two levels deep.
* opus-5-6-r5: absent. namesOfTheSymbolsSaid delegates per-token classification to isSaid and isDotSaid, removing the
  three-level nesting.
* astra-r5: absent. symbolNamesOf delegates classification to isSaid, keeping each function within two levels of
  nesting.
* fable-r5: absent. spokenWordsOfSymbol and isDotSaid are separate single-level functions with no three-level nesting.

### Case 22

Problem: Hand-written references in RealAlignerTimesTest.kt use the plugin's normalization rather than the words the
voice actually says (such as omitting "colon" in sentence 6, using "fifty" or "one st" in sentence 7, or using
"thirteen" instead of "one three" for 1.13.8 in unit 0053).

* Reported on sonnet-5-5-r5: `S1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S3` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: present. Sentence 6's reference omits "colon" ("c backslash ...") and unit 0053's reference for 1.13.8 remains
  "one point thirteen point eight".
* sonnet-5-5-r5: absent. RealAlignerTimesTest uses "c colon backslash ..." for sentence 6, "dollar twelve point five
  zero" and "first" for sentence 7, and "one point one three point eight" for 1.13.8.
* sonnet-5-6-r5: present. Sentence 7 and 1.13.8 match the voice, but sentence 6's reference omits "colon" ("c backslash
  ...").
* opus-5-5-r5: present. Sentence 7 and 1.13.8 match the voice, but sentence 6's reference omits "colon" ("c backslash
  ...").
* opus-5-6-r5: present. Sentences 6 (with "colon") and 7 match the voice, but unit 0053's reference for 1.13.8 remains
  "one point thirteen point eight".
* astra-r5: present. Sentence 7 and 1.13.8 match the voice, but sentence 6's reference omits "colon" ("c backslash
  ...").
* fable-r5: present. Sentence 6's reference omits "colon" ("c backslash ...") and unit 0053's reference for 1.13.8
  remains "one point thirteen point eight".

### Case 23

Problem: What counts as white space between words is defined independently in AlignerWords.kt instead of sharing the
blank-character predicate from ReadingSegments.kt.

* Reported on sonnet-5-5-r5: `C1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C2` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: present. AlignerWords.kt checks Char.isWhitespace() via its own hasWhiteSpaceAt helper without sharing the
  blank predicate from ReadingSegments.kt.
* sonnet-5-5-r5: absent. ReadingSegments.kt exposes internal fun isBlank(codePoint: Int) and AlignerWords.kt calls it
  rather than defining a second copy.
* sonnet-5-6-r5: absent. ReadingSegments.kt exposes internal fun isBlankCharacter(codePoint: Int) and AlignerWords.kt
  calls it rather than duplicating the check.
* opus-5-5-r5: present. AlignerWords.kt defines its own private isBlank(codePoint) duplicating Character.isWhitespace(codePoint) || Character.isSpaceChar(codePoint) from ReadingSegments.kt.
* opus-5-6-r5: present. AlignerWords.kt checks Char.isWhitespace() independently in whiteSpaceAround without sharing the
  blank predicate from ReadingSegments.kt.
* astra-r5: present. AlignerWords.kt checks Char.isWhitespace() independently without sharing the blank predicate from
  ReadingSegments.kt.
* fable-r5: present. AlignerWords.kt checks Char.isWhitespace() independently without sharing a blank-character
  predicate with ReadingSegments.kt.

### Case 24

Problem: Token classification is split between AlignerWords.kt and SpokenSymbols.kt instead of keeping token predicates
next to the token pattern in AlignerWords.kt.

* Reported on sonnet-5-6-r5: `C3` in review-2026-12-26T011949Z-anthropic-claude-opus-5-5.md
* sol-r5: present. AlignerWords.kt creates raw string tokens and classifies them in wordsOfToken, while SpokenSymbols.kt
  separately classifies raw token strings as letters and digits.
* sonnet-5-5-r5: absent. AlignerWords.kt classifies every token into TokenKind (LETTERS, NUMBER, SYMBOL) next to the
  token regex, and does not depend on SpokenSymbols.kt for token classification.
* sonnet-5-6-r5: absent. isRunOfLetters was moved into AlignerWords.kt next to TOKEN and isNumber, and SpokenSymbols.kt
  calls it there.
* opus-5-5-r5: absent. AlignerWords.kt produces typed Token values and maps them to Neighbor, keeping all token
  classification in AlignerWords.kt.
* opus-5-6-r5: absent. AlignerWords.kt keeps TOKEN, isRunOfLetters, and isNumber together, and SpokenSymbols.kt calls
  them rather than holding token-classification helpers used by AlignerWords.kt.
* astra-r5: present. AlignerWords.kt produces raw string tokens and classifies them in spokenWordsOf, while
  SpokenSymbols.kt separately classifies raw token strings as letters and digits.
* fable-r5: absent. AlignerWords.kt produces typed Token values and maps them to Beside, so token classification stays
  in AlignerWords.kt.

### Case 25

Problem: Verification tasks in plan.md (such as the before-and-after HighlightFollowingMeasurement shares for the new
sample section or open real-model verification boxes) are unfinished or do not match what was actually measured.

* Reported on opus-5-5-r5: `P1` in review-2026-12-26T011205Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `P1` in review-2026-12-26T005159Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T001108Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `P1` in review-2026-12-26T012911Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-26T002647Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task state
  cannot be judged.
* sonnet-5-5-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task
  state cannot be judged.
* sonnet-5-6-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task
  state cannot be judged.
* opus-5-5-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task state
  cannot be judged.
* opus-5-6-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task state
  cannot be judged.
* astra-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task state
  cannot be judged.
* fable-r5: not-judged. plan.md and record.md under changes/ are not included in the diff, so verification task state
  cannot be judged.

### Case 26

Problem: plan.md does not accurately describe the updated algorithm, lone-dot rule, or regression tests introduced in
follow-up rounds.

* Reported on opus-5-5-r5: `P2` in review-2026-12-26T013228Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-26T010851Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.
* sonnet-5-5-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.
* sonnet-5-6-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.
* opus-5-5-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.
* opus-5-6-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.
* astra-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.
* fable-r5: not-judged. plan.md under changes/ is excluded from the diff, so plan accuracy cannot be judged.

### Case 27

Problem: The Files section of plan.md does not list every file touched by the unit.

* Reported on sonnet-5-5-r5: `P3` in review-2026-12-26T012911Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.
* sonnet-5-5-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.
* sonnet-5-6-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.
* opus-5-5-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.
* opus-5-6-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.
* astra-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.
* fable-r5: not-judged. plan.md under changes/ is excluded from the diff, so its Files section cannot be checked.

### Case 28

Problem: A single commit mixes a white-space refactoring with a behavior change.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-26T001733Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.
* sonnet-5-5-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.
* sonnet-5-6-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.
* opus-5-5-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.
* opus-5-6-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.
* astra-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.
* fable-r5: not-judged. Only the combined diff is provided, so individual commit boundaries cannot be judged.

## Variant sol-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r5
* Last commit: e41e0f75f2b145640b85d1eee2901f3541ca22ef
* Letter: C
* Total: 8
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2651 | 7.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 32665901 | 5.7 |
| cost | 7.37419 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements R1 to R11 are met
accurately, including standalone full stops before sentence cuts with trailing whitespace and mixed-case spelled names
like NVMe, with only minor edge cases where next.first().isLetter() misses a letter run starting with a combining mark
and partsOf uses a single whitespace boolean.

The code is easy to read and to change, and its tests are to the point: The production code is concise and cleanly
separated, but AlignerWordsTest reads samples/markdown-features.md from disk in a unit test, partsOfThePiece omits a
bounds check on indexOf, and RealAlignerTimesTest embeds a raw newline inside sentence 5.

The change follows the conventions of the code around it, in its code and in its tests: Comments end with periods unlike
the surrounding files, Kotlin sources use raw non-ASCII symbols mixed with \uXXXX escapes in AlignerWordsTest,
ReadingAloud omits the parameter name on its new function type, and a plain-values unit test performs filesystem I/O.


## Variant sonnet-5-5-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r5
* Last commit: 358146fae7d61879e580539b67b524c63a8a67f3
* Letter: F
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2001 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 7 | 10 |
| checks | true | 10 |
| tokens | 20404726 | 9.1 |
| cost | 6.238274 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements R1 to R11 are met with
nothing unrequested built, including accurate standalone dot checks at piece edges and sentence cuts, with only minor
issues: SpelledNames calls uppercase() without Locale.ROOT, and AlignerWordsTest omits a standalone underscore test and
flattens word lists in its sentence assertion.

The code is easy to read and to change, and its tests are to the point: Reusing isBlank from ReadingSegments and
checking start >= 0 are good choices, but AlignerWords and SpokenSymbols are bidirectionally coupled through Token and
Beside, wordsOfTokens uses arrayOfNulls with !! assertions, public isSpelledOut lacks the isAName guard, and flattening
sentence outputs hides word boundaries.

The change follows the conventions of the code around it, in its code and in its tests: Comments without trailing
periods, \uXXXX escapes, named function-type parameters, and test naming match the codebase well, but the diff
introduces !! non-null assertions, omits Locale.ROOT in SpelledNames.lettersOf, and leaves an unwrapped ~197-character
comment line in RealAlignerTimesTest.


## Variant sonnet-5-6-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r5
* Last commit: ef0e41d1e68d6e0658ead8e7401b1987a7255916
* Letter: G
* Total: 7.1
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3921 | 5.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 24635574 | 7.5 |
| cost | 7.632089 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: whiteSpaceAround treats start == 0 and
end == text.length as whitespace so standalone full stops at piece end or sentence cuts are wrongly given "dot"; in
addition, it builds and documents unrequested parent-folder chain logic (followsADotAcrossSlashes) for ../../ and .../
that also breaks ./.git by dropping the second dot.

The code is easy to read and to change, and its tests are to the point: The right-to-left token mapping and shared
isBlankCharacter helper are clean, but followsADotAcrossSlashes adds unrequested complexity and 14 chain-specific
assertions while missing tests for standalone dots at piece edges, SpokenSymbols couples back to
AlignerWords.isRunOfLetters, partsOfThePiece skips an indexOf check, and EspeakSpelledNamesTest stops on the first loop
failure.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, named
function-type parameters, and test naming match the codebase, but main sources use raw non-ASCII characters while tests
use \uXXXX escapes, and the new import in SpeechService.kt is placed out of alphabetical order.


## Variant opus-5-5-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r5
* Last commit: d4a7dc8749fa8a44b78763f3b4bf40831e4b9884
* Letter: B
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3782 | 5.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 32244142 | 5.7 |
| cost | 12.69823 | 4.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Most requirements are met (including an
eSpeak fallback for E.G.-like abbreviations), but CharactersAround treats start == 0 and end of piece as whitespace
(Neighbor.Edge), so a standalone full stop at the end of a piece or before a sentence cut is wrongly given "dot"; it
also adds unrequested multi-dot suppression rules that drop both dots in foo..bar.

The code is easy to read and to change, and its tests are to the point: The unidirectional split across AlignerWords,
SpokenSymbols, and SpelledNames with sealed Token and Neighbor types is clear and well-tested, though splitting
ReadingSegment into separate Words and words arguments forces segment.spoken as Words casts at call sites, and tests
miss standalone dots at piece edges.

The change follows the conventions of the code around it, in its code and in its tests: Comments omit trailing periods,
non-ASCII literals use \uXXXX escapes, ReadingAloud names its function-type parameter, Locale.ROOT is used consistently,
and tests follow the surrounding naming and assertion style, with only the split partsOfThePiece signature slightly out
of step with piece-level callers.


## Variant opus-5-6-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r5
* Last commit: e17aacf394f3a836b894da3844b26bc1a13f64a1
* Letter: E
* Total: 8.4
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2982 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 9 | 8 |
| checks | true | 10 |
| tokens | 19861162 | 9.3 |
| cost | 9.294208 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements R1 and R3 to R11 are
met cleanly, including standalone full stops at piece end and sentence cuts, but standalone dots between whitespace are
narrowed to require a lowercase letter behind the trailing space, so cases like red . 5 or red . Blue get no "dot"
despite the spec table rule.

The code is easy to read and to change, and its tests are to the point: The code is clear and the unit and real-aligner
tests are thorough and well-focused, though SpokenSymbols reaches back into AlignerWords for isRunOfLetters and
isNumber, public isSpelledOut omits the isNameToAskAbout guard, partsOfThePiece skips an indexOf check, and
WhiteSpaceAround is a plain class.

The change follows the conventions of the code around it, in its code and in its tests: Comments omit trailing periods
in the same prose style, non-ASCII literals use \uXXXX escapes, ReadingAloud names its function-type parameter,
Locale.ROOT and alphabetical imports are preserved, and tests match the surrounding structure and naming, with only
minor cross-file helper exposure.


## Variant astra-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r5
* Last commit: bec8802248cb05fe21441cc126792042b200efbb
* Letter: D
* Total: 7.3
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2711 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 12 | 6.2 |
| checks | true | 10 |
| tokens | 18488690 | 10 |
| cost | 8.524698 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Most requirements are covered, but
partsOfThePiece checks only text.getOrNull(end)?.isWhitespace() == true without checking that non-blank text follows, so
a standalone full stop before a sentence cut (which keeps a trailing space) is wrongly given "dot"; wordsOfLetters also
uses default-locale lowercase() instead of Locale.ROOT.

The code is easy to read and to change, and its tests are to the point: The implementation is compact and
unidirectional, but SYMBOL_NAMES packs four entries per line, RealAlignerTimesTest depends on a constant declared at the
bottom of AlignerWordsTest, partsOfThePiece skips an indexOf check, EspeakSpelledNamesTest stops on the first failing
name in a loop, and tests miss the sentence-cut full stop.

The change follows the conventions of the code around it, in its code and in its tests: AlignerWordsTest replaces
existing \u2764 with a raw heart character while keeping \uFE0F and \u2019 (mixing two styles in one file),
SpokenSymbols uses dense multi-entry map lines and raw symbols, wordsOfLetters drops Locale.ROOT on one branch,
ReadingAloud uses an unnamed function-type parameter, and a shared constant lives inside AlignerWordsTest.


## Variant fable-r5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r5
* Last commit: 041e3fc41e3a5577289b6c581bc552b06bd4fff9
* Letter: A
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2911 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 24532794 | 7.5 |
| cost | 14.515023 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All 21 symbols and their context rules
(including standalone dots with whitespace on both sides and not at piece end or sentence cut, plus >=, <=, and !=),
eSpeak NG spelled-name detection without any name list, standalone fallbacks, unit and real-aligner tests for units 0053
and 0054, README updates, and the eight sample paragraphs are all accurately implemented with nothing unrequested added.

The code is easy to read and to change, and its tests are to the point: AlignerWords, SpokenSymbols (with a clean Beside
sealed interface), and SpelledNames have clean unidirectional dependencies, safe Silence and index checks, and
deduplicated real-aligner tests with focused unit tests; the only minor blemishes are O(n^2) list prepending in
wordsOfTokens and checking length == 1 rather than letter count for single letters.

The change follows the conventions of the code around it, in its code and in its tests: The code and tests match the
surrounding codebase throughout: comments without trailing periods in the same prose style, \uXXXX escapes for non-ASCII
characters, named function-type parameters in ReadingAloud, Locale.ROOT everywhere, alphabetical imports, and pure
camel-case sentence-named tests.

