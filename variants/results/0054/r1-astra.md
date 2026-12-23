# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sol

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | sol |
| 2 | 8.8 | opus-5-6 |
| 3 | 8.7 | sonnet-5-5, neon-agy |
| 5 | 8.5 | sonnet-5-6 |
| 6 | 8.3 | opus-5-5, neon-junie |

## Without each criterion

* Without `time`: sol
* Without `review-rounds`: sol
* Without `open-findings`: sol
* Without `checks`: sol
* Without `tokens`: sol
* Without `cost`: sol, opus-5-6 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: neon-agy (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sol
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-three-lanes.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-0054.json
* The variants were cut from: aff3ce750440a45e7735148a369b01609fe52dba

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
| 1 | yes | sonnet-5-6, neon-agy, opus-5-5, opus-5-6, sonnet-5-5, neon-junie, sol | sonnet-5-5 |
| 2 | yes | neon-agy | sol, sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-junie |
| 3 | yes | neon-agy, opus-5-6 | sol, sonnet-5-6, opus-5-5 |
| 4 | yes | sonnet-5-6, opus-5-5, opus-5-6, sol | sonnet-5-5, neon-junie, neon-agy |
| 5 | yes | sonnet-5-6, opus-5-5, opus-5-6, sol | sol, sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-junie, neon-agy |
| 6 | no | neon-agy, sonnet-5-5 | sol, sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-junie, neon-agy |
| 7 | yes | sonnet-5-6, neon-agy, sonnet-5-5, neon-junie | sol, sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-agy |
| 8 | yes | neon-junie | sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-agy |
| 9 | yes | sol | sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-junie, neon-agy |
| 10 | yes | neon-agy, neon-junie | sol, sonnet-5-5, sonnet-5-6, opus-5-6 |
| 11 | yes | sol | opus-5-5, neon-junie, neon-agy |
| 12 | yes | opus-5-5, sonnet-5-5 | sonnet-5-6, neon-junie, neon-agy |
| 13 | yes | sonnet-5-5 | - |
| 14 | yes | sonnet-5-6, opus-5-5 | - |
| 15 | yes | neon-agy | sol, sonnet-5-5, sonnet-5-6, opus-5-5, opus-5-6, neon-junie |
| 16 | no | neon-agy | sonnet-5-6 |
| 17 | yes | opus-5-5 | - |
| 18 | no | opus-5-6 | sonnet-5-6 |
| 19 | yes | sonnet-5-5 | sol |
| 20 | yes | neon-junie | - |
| 21 | yes | neon-junie | - |
| 22 | yes | sonnet-5-5 | sol, sonnet-5-6, opus-5-5, opus-5-6, neon-junie, neon-agy |
| 23 | no | neon-junie | sonnet-5-5, sonnet-5-6, opus-5-6, neon-agy |
| 24 | no | sonnet-5-5 | sol, sonnet-5-6, opus-5-5, neon-junie |
| 25 | no | neon-junie | sonnet-5-5 |
| 26 | no | neon-junie | - |
| 27 | yes | sol | - |
| 28 | no | sol | opus-5-6, neon-junie |
| 29 | no | sonnet-5-5 | - |
| 30 | no | sonnet-5-6, neon-agy, opus-5-5, opus-5-6, sonnet-5-5, neon-junie | - |
| 31 | no | sonnet-5-6 | - |
| 32 | no | neon-agy, sonnet-5-5, neon-junie | - |
| 33 | no | opus-5-5 | - |
| 34 | no | opus-5-5 | - |
| 35 | yes | sonnet-5-5 | - |
| 36 | no | sonnet-5-5 | - |
| 37 | no | neon-junie | - |
| 38 | no | neon-junie | - |

### Case 1

Problem: A standalone full stop at a piece boundary is given as dot, including when a sentence cut leaves only ordinary
trailing whitespace.

* Reported on sonnet-5-6: `S1` in review-2026-12-22T165054Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `S1` in review-2026-12-22T175337Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S1` in review-2026-12-22T215158Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S2` in review-2026-12-22T191953Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `S1` in review-2026-12-22T164231Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S1` in review-2026-12-22T173016Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S1` in review-2026-12-22T174256Z-openai-gpt-6.2-sol.md
* Reported on sol: `S2` in review-2026-12-22T171357Z-openai-gpt-6.2-sol.md
* sol: absent. firstContent and lastContent exclude edge dots even when the piece retains surrounding blanks.
* sonnet-5-5: present. Missing neighbors are rejected, but in `Type . ` the two immediate spaces satisfy SpaceAround
  with nothing after the trailing space.
* sonnet-5-6: absent. isSetOffByWhiteSpace requires nonblank text beyond both spaces.
* opus-5-5: absent. WhiteSpaceAround requires nonblank text on both sides, not just a trailing space.
* opus-5-6: absent. The piece is trimmed of breaking whitespace before isBlankAt rejects missing neighbors.
* neon-junie: absent. spaceAfter requires an actual blank and hasMoreThanTrailingWhitespace rejects an ordinary space at
  the end.
* neon-agy: absent. A missing neighbor fails the check, and breaking whitespace requires a later spoken word.

### Case 2

Problem: A silent dot followed by a space and only closing quotation marks or punctuation, as in inline code ending in
`red . ` followed by a full stop, is treated as spoken.

* Reported on neon-agy: `S1` in review-2026-12-22T180152Z-openai-gpt-6.2-sol.md
* sol: present. lastContent includes the final punctuation, so the space before it qualifies.
* sonnet-5-5: present. SpaceAround checks the immediate blanks without checking whether later punctuation yields words.
* sonnet-5-6: present. The closing quote makes the suffix nonblank, so isSetOffByWhiteSpace accepts the space.
* opus-5-5: present. The punctuation after the space passes substring(from).isNotBlank().
* opus-5-6: present. Trimming the ends leaves the space before the closing quote, which isBlankAt accepts.
* neon-junie: present. hasMoreThanTrailingWhitespace accepts the closing quote as non-whitespace.
* neon-agy: absent. The reverse scan sets hasSpokenWordAfter only for nonempty parts and tests the inline-code example.

### Case 3

Problem: A spoken standalone dot is dropped when a no-break space follows it at the end of a piece or inline code.

* Reported on neon-agy: `S3` in review-2026-12-22T180152Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S3` in review-2026-12-22T192752Z-openai-gpt-6.2-sol.md
* sol: present. Kotlin isWhitespace includes no-break spaces, so lastContent can be the dot itself and afterIsBlank is
  false.
* sonnet-5-5: absent. isWhiteSpace includes Character.isSpaceChar and no later word is required.
* sonnet-5-6: present. A suffix consisting of U+00A0 alone fails after.isNotBlank(), even though a closing quote would
  keep it nonblank.
* opus-5-5: present. The after flag requires a nonblank suffix, which a final no-break space alone does not provide.
* opus-5-6: absent. The trim preserves no-break spaces and isBlankAt counts them. Tests include U+00A0, U+202F and
  U+2007.
* neon-junie: absent. isBlankSpace accepts U+00A0 and hasMoreThanTrailingWhitespace counts it as more than breaking
  whitespace.
* neon-agy: absent. A space character excluded by Character.isWhitespace qualifies even without a later spoken word.

### Case 4

Problem: The exclamation rule relies on ASCII number tokens and misses a non-ASCII decimal digit within the same word,
such as an Arabic-Indic or fullwidth digit.

* Reported on sonnet-5-6: `S2` in review-2026-12-22T165054Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S2` in review-2026-12-22T215158Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S1` in review-2026-12-22T191953Z-openai-gpt-6.2-sol.md
* Reported on sol: `S3` in review-2026-12-22T171357Z-openai-gpt-6.2-sol.md
* sol: absent. The next character is tested with isLetterOrDigit, including basic-plane non-ASCII digits.
* sonnet-5-5: present. The exclamation branch requires PartToken.Run, excluding digits outside the ASCII number pattern.
* sonnet-5-6: absent. The exclamation branch checks after.first().isDigit() independently of isNumber.
* opus-5-5: absent. The rule also accepts a Token.Symbol whose character passes Character.isDigit.
* opus-5-6: absent. The next token's first character is checked with isDigit even when its kind is SYMBOL.
* neon-junie: present. A digit outside the ASCII number pattern is a Symbol, not one of the two accepted token types.
* neon-agy: present. Only Letters or Number qualifies. A non-ASCII digit is Other, and the test explicitly specifies
  ASCII digits only.

### Case 5

Problem: Exclamation is omitted before a supplementary decimal digit because the lookahead cannot see the adjacent code
point across the word boundary.

* Reported on sonnet-5-6: `S2` in review-2026-12-22T165910Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `S2` in review-2026-12-22T220139Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `S1` in review-2026-12-22T192752Z-openai-gpt-6.2-sol.md
* Reported on sol: `S3` in review-2026-12-22T172717Z-openai-gpt-6.2-sol.md
* sol: present. wordsOfSymbol receives only neighboring token text in the part and uses after?.first(), not the adjacent
  piece code point.
* sonnet-5-5: present. The segmenter makes supplementary characters separate words and the rule needs a Run in the same
  part.
* sonnet-5-6: present. Only a whitespace flag reaches partsOf from the piece, and the digit test reads a Char from the
  same part.
* opus-5-5: present. WhiteSpaceAround carries no adjacent code point and the extra digit check is on a local Symbol
  Char.
* opus-5-6: present. areSaidByName looks only at the next local token's first Char, not the next word's code point.
* neon-junie: present. isSymbolSaidAt checks local token types only; the piece supplies no cross-word digit information.
* neon-agy: present. The reverse word scan supplies context only for dots. Exclamation still requires a following
  Letters or Number in the same part.

### Case 6

Problem: A run of dots before a letter or spoken symbol produces a spoken dot for each character, including silent dots
in ellipses and relative paths.

* Reported on neon-agy: `S4` in review-2026-12-22T181305Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5: `S4` in review-2026-12-22T182312Z-anthropic-claude-opus-5-5.md
* sol: present. containsKey(index + 1) propagates the spoken status of the last dot to the entire run.
* sonnet-5-5: present. isTheDotSaid returns nextIsSaid for every following Character, including another dot.
* sonnet-5-6: present. isDotWithinAPartSaid propagates isNextSaid backwards through every preceding dot.
* opus-5-5: present. The Token.Symbol branch returns symbolAfterIsSaid without excluding dots.
* opus-5-6: present. isAfterSaid makes each dot before a named dot spoken too.
* neon-junie: present. A following spoken Symbol suffices, so the reverse scan names all three dots in `...args`.
* neon-agy: present. isDotSaid accepts nextSymbolIsSaid even when the next symbol is another dot.

### Case 7

Problem: Comparing a name with dotted letters misclassifies spelled plurals such as APIs as single words and can mistake
an expanded abbreviation such as eg for spelled letters.

* Reported on sonnet-5-6: `S3` in review-2026-12-22T183524Z-anthropic-claude-opus-5-5.md
* Reported on neon-agy: `S5` in review-2026-12-22T181305Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5: `S5` in review-2026-12-22T182312Z-anthropic-claude-opus-5-5.md
* Reported on neon-junie: `S4` in review-2026-12-22T182341Z-anthropic-claude-opus-5-5.md
* sol: present. Unsplit plurals still use dotted-letter equality. The joined-name comparison only applies to multi-part
  names.
* sonnet-5-5: present. lettersWithFullStops includes the final S and can itself be interpreted as an abbreviation.
* sonnet-5-6: present. The capital split preserves plural s and the probe requires the pronunciation of the full dotted
  form, including S.
* opus-5-5: present. lettersOf appends a stop to every capitalized code point with no allowance for plural sounds or
  expanded abbreviations.
* opus-5-6: present. The whole plural is compared with dotted capitals, so a plural z sound cannot match the letter S.
* neon-junie: absent. The probe asks for individual letters, checks stem phonemes plus PLURAL_ENDINGS and tests both
  plurals and eg.
* neon-agy: present. lettersJoinedByFullStops includes the plural as a letter, and only stress marks are ignored.

### Case 8

Problem: Splitting at capitals before checking the intact name loses the full spelling of a mixed-case name such as
NVMe.

* Reported on neon-junie: `S2` in review-2026-12-22T173016Z-openai-gpt-6.2-sol.md
* sol: absent. wordsOfName returns lettersOf(name) when the whole multi-part name is spelled.
* sonnet-5-5: present. wordsOfRun splits the run before wordsOfName can check the intact spelling.
* sonnet-5-6: present. wordsOfToken splits the letter run before calling wordsOfName.
* opus-5-5: present. The only spelling check in wordsOfLetters is inside flatMap after the capitals split.
* opus-5-6: present. wordsOfLetters asks about NV and Me rather than NVMe.
* neon-junie: absent. spelledLettersOf(run) takes precedence over splitting, with an NVMe regression through
  partsOfThePiece.
* neon-agy: present. wordsOfLetters probes only pieces from run.split, so Me is judged separately.

### Case 9

Problem: A name read as a word, such as GHz or MHz, inherits the spelling of an isolated capital-split part even when
the voice does not read it as those parts.

* Reported on sol: `S4` in review-2026-12-22T171357Z-openai-gpt-6.2-sol.md
* sol: absent. readsAsItsParts compares joined and separated pronunciations before using spelled pieces. Real-data tests
  cover GHz and MHz.
* sonnet-5-5: present. wordsOfRun sends only split pieces to the spelling rule, even for a single spoken word.
* sonnet-5-6: present. The split feeds Hz to wordsOfName without comparing the whole pronunciation.
* opus-5-5: present. wordsOfLetters trusts the isolated spelling of Hz after the capital split.
* opus-5-6: present. The separate piece pronunciations are never checked against GHz or MHz.
* neon-junie: present. A negative whole-name spelling result still falls through to independent piece spelling without
  comparing pronunciations.
* neon-agy: present. Each piece is spelled independently, with no check that the pieces sound like the name.

### Case 10

Problem: The reported sentence 6 and 7 reference discrepancies are omission of colon after the drive letter and use of
fifty instead of five zero for the price.

* Reported on neon-agy: `S2` in review-2026-12-22T175337Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `S3` in review-2026-12-22T173016Z-openai-gpt-6.2-sol.md
* sol: present. WINDOWS_PATH_SENTENCE expressly omits colon; the price is transcribed as five zero.
* sonnet-5-5: present. The path reference omits colon, though the price now has five zero.
* sonnet-5-6: present. The path starts with c backslash, omitting colon as reported. The price uses five zero.
* opus-5-5: absent. The path includes colon and the price uses five zero.
* opus-5-6: present. The path mapping goes straight from c to backslash. The price uses five zero.
* neon-junie: absent. The maps include colon after c and five zero after point.
* neon-agy: absent. The references give c colon backslash and twelve point five zero.

### Case 11

Problem: The Windows path reference adds colon between c and backslash even though the normalized input to the speech
model omits it.

* Reported on sol: `S1` in review-2026-12-22T171357Z-openai-gpt-6.2-sol.md
* sol: absent. The mapping omits colon and a test checks both the normalized rows and the reference for its absence.
* sonnet-5-5: absent. The path map gives c immediately followed by backslash.
* sonnet-5-6: absent. The reference begins c backslash users.
* opus-5-5: present. The reference and its comment expressly include the colon before backslash.
* opus-5-6: absent. The sentence 6 mapping contains c backslash with no intervening word.
* neon-junie: present. The Windows path transcription contains c colon backslash.
* neon-agy: present. The AppData mapping explicitly starts c colon backslash.

### Case 12

Problem: Timing references retain approximations instead of spoken forms, notably thirteen for the middle digits of
1.13.8 in unit 0053, and also unsplit src or fifty for the price.

* Reported on opus-5-5: `S3` in review-2026-12-22T215158Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `S2` in review-2026-12-22T164231Z-openai-gpt-6.2-sol.md
* sol: absent. The diff replaces thirteen with one three and gives the path prefix and price as s r c and five zero.
* sonnet-5-5: absent. The references use s r c, one three and five zero rather than the production approximations.
* sonnet-5-6: present. The diff updates src and the price but leaves the common baseline's thirteen reference for 1.13.8
  unchanged.
* opus-5-5: absent. The timing references use one point one three point eight, s r c and five zero.
* opus-5-6: absent. The version map separates one and three, the path spells src and the price separates five and zero.
* neon-junie: present. The path and price use spoken forms, but the original 1.13.8 map entry is not replaced.
* neon-agy: present. The test now has s r c and five zero but no change to the original one point thirteen point eight
  reference.

### Case 13

Problem: Punctuation trimming prevents the sentence 8 reference lookup from using the hand-written words for
@Service(Service.Level.APP), including the letters of APP.

* Reported on sonnet-5-5: `S3` in review-2026-12-22T170511Z-google-gemini-4-neon.md
* sol: absent. wordsOf[bare] matches the punctuation-stripped annotation key.
* sonnet-5-5: absent. The key is the stripped text and wrongStartsOf checks for unmatched keys.
* sonnet-5-6: absent. The key Service(Service.Level.APP matches the stripped text.
* opus-5-5: absent. The mapping explicitly uses the bare text and supplies at and a p p.
* opus-5-6: absent. The sentence 8 reference is keyed without the two punctuation characters at its ends.
* neon-junie: absent. referenceWordsOf looks up word.text before the stripped fallback, so the complete annotation key
  works.
* neon-agy: absent. The reference key excludes both the at sign and closing parenthesis.

### Case 14

Problem: The new spelling import in SpeechService.kt breaks the file's lexicographic import order.

* Reported on sonnet-5-6: `C1` in review-2026-12-22T183524Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5: `C2` in review-2026-12-22T222314Z-anthropic-claude-opus-5-5.md
* sol: absent. wordsOfNameByEspeak sorts after wordDelayMilliseconds and before the java import.
* sonnet-5-5: absent. The two is-prefixed imports are sorted before minutesAndSeconds.
* sonnet-5-6: absent. isSpelledOutByEspeak follows isEngineDebugOutputOn and precedes minutesAndSeconds.
* opus-5-5: absent. isSpelledOutByEspeak is now between the engine debug and minutes imports.
* opus-5-6: absent. The new isSpelledOutByEspeak import comes before minutesAndSeconds and after isEngineDebugOutputOn.
* neon-junie: absent. The new import follows isEngineDebugOutputOn in lexicographic order.
* neon-agy: absent. The spelling import sits in sorted order between isEngineDebugOutputOn and minutesAndSeconds.

### Case 15

Problem: The spelling probe and the aligner independently split the same name into letters, so the two sequences can
diverge under case conversion or a change in letter boundaries.

* Reported on neon-agy: `C1` in review-2026-12-22T181305Z-anthropic-claude-opus-5-5.md
* sol: present. The dotted probe walks uppercase code points and lettersOf separately maps the original Chars.
* sonnet-5-5: present. lettersWithFullStops and wordsOfName each turn name.codePoints() into their own letter sequence.
* sonnet-5-6: present. The probe maps the uppercase string to dotted Chars and wordsOfName separately maps the lowercase
  string.
* opus-5-5: present. Two separate lettersOf functions enumerate the code points, one for each consumer.
* opus-5-6: present. isSpelledOut maps uppercase characters while wordsOfLetters independently splits the lowercase
  word.
* neon-junie: present. letterPhonemesOf walks uppercase code points while spelledLettersOf maps lowercase UTF-16
  characters independently.
* neon-agy: absent. Both lettersJoinedByFullStops and wordsOfLetters use spelledLettersOf for the sequence.

### Case 16

Problem: The symbol table and decision function have wider visibility than their callers require.

* Reported on neon-agy: `C2` in review-2026-12-22T181305Z-anthropic-claude-opus-5-5.md
* sol: absent. SYMBOL_NAMES is private and the internal wordsOfSymbol is called from AlignerWords.
* sonnet-5-5: absent. The symbol names are private and the internal lookup and decision functions have cross-file
  callers.
* sonnet-5-6: present. NAMES_OF_THE_SYMBOLS and isSymbolSaid are public even though their external callers in the diff
  are confined to the core module.
* opus-5-5: absent. AlignerWords directly uses both the internal map and isSaid, so neither is file-local.
* opus-5-6: absent. The map is private and AlignerWords uses the internal nameOfSymbol and areSaidByName functions.
* neon-junie: absent. AlignerWords directly calls isSymbolSaidAt and reads SPOKEN_SYMBOL_NAMES, both internal.
* neon-agy: absent. SPOKEN_SYMBOL_NAMES and isSymbolSaid are private; the cross-file operations are internal.

### Case 17

Problem: The tokenizer and phoneme probe separately encode the same minimum length and letters-only eligibility rule for
querying a name.

* Reported on opus-5-5: `C1` in review-2026-12-22T215158Z-openai-gpt-6.2-sol.md
* sol: absent. wordsOfName and isSpelledOut share the private canBeSpelledOut predicate.
* sonnet-5-5: absent. Only wordsOfName computes isAskedAbout; the phoneme probe does not repeat the rule.
* sonnet-5-6: absent. Both callers use canBeSpelled.
* opus-5-5: absent. wordsOfLetters and isSpelledOut share canBeSpelledOut.
* opus-5-6: absent. canBeSpelledOut owns both conditions for both callers.
* neon-junie: absent. Both checks delegate to isAllLettersOfAtLeastTwo.
* neon-agy: absent. Both paths call isPlainLettersOfAtLeastTwo.

### Case 18

Problem: The spelling probe admits supplementary letters but inserts full stops between UTF-16 code units, splitting
surrogate pairs in the phoneme input.

* Reported on opus-5-6: `C1` in review-2026-12-22T212412Z-google-gemini-4-neon.md
* sol: absent. The probe constructs dotted text from uppercase code points using Character.toChars.
* sonnet-5-5: absent. lettersWithFullStops iterates code points, not UTF-16 units.
* sonnet-5-6: present. canBeSpelled checks code points but isSpelledOut maps the uppercase String one Char at a time.
* opus-5-5: absent. The dotted probe uses codePoints and Character.toChars.
* opus-5-6: absent. canBeSpelledOut rejects surrogate Chars before building the dotted form.
* neon-junie: absent. letterPhonemesOf asks about complete code points and advances by their UTF-16 width.
* neon-agy: absent. spelledLettersOf advances by Character.charCount and reconstructs full code points.

### Case 19

Problem: Symbol context and number expansion independently decide whether the same token is numeric.

* Reported on sonnet-5-5: `C1` in review-2026-12-22T164231Z-openai-gpt-6.2-sol.md
* sol: present. The regex and TokenKind.NUMBER drive expansion, but wordsOfSymbol receives only text and independently
  checks ASCII digit ranges for dash context.
* sonnet-5-5: absent. wordsOfRun and the symbol helpers use the same PartToken.Run.isNumber property.
* sonnet-5-6: absent. Both wordsOfToken and the dash branch use isNumber.
* opus-5-5: absent. Both paths use the Token.Number assigned by tokensOf.
* opus-5-6: absent. TokenKind.NUMBER is assigned from the regex group and reused for dash context and expansion.
* neon-junie: absent. The tokenizer assigns Number once, and both consumers dispatch on that type.
* neon-agy: absent. tokensOf assigns PartToken.Number once for both consumers.

### Case 20

Problem: The symbol dispatcher repeats the complete membership of the unconditional symbol table in a separate set.

* Reported on neon-junie: `C1` in review-2026-12-22T173016Z-openai-gpt-6.2-sol.md
* sol: absent. The default dispatch allows lookup and SYMBOL_NAMES alone supplies the supported characters.
* sonnet-5-5: absent. Unconditional membership and lookup both use NAMES_OF_THE_SYMBOLS.
* sonnet-5-6: absent. The default branch checks membership in NAMES_OF_THE_SYMBOLS itself.
* opus-5-5: absent. isSaid consults NAMES_OF_THE_SYMBOLS for the default case.
* opus-5-6: absent. areSaidByName uses the same NAMES_OF_SYMBOLS map as nameOfSymbol.
* neon-junie: absent. isSymbolSaidAt falls back to membership in SPOKEN_SYMBOL_NAMES without a second symbol list.
* neon-agy: absent. SYMBOLS_SAID_EVERYWHERE supplies both membership and the entries of the combined map.

### Case 21

Problem: The intact-name and capital-split paths duplicate the eligibility check and lowercase letter conversion instead
of sharing the spelling rule.

* Reported on neon-junie: `C2` in review-2026-12-22T174256Z-openai-gpt-6.2-sol.md
* sol: absent. Both routes use canBeSpelledOut for eligibility and lettersOf for conversion.
* sonnet-5-5: not-applicable. wordsOfName runs only after splitting.
* sonnet-5-6: not-applicable. There is no intact-run spelling attempt before the split.
* opus-5-5: not-applicable. wordsOfLetters has only the split-piece path.
* opus-5-6: not-applicable. There is no separate whole-name classification path.
* neon-junie: absent. Both whole and split attempts use spelledLettersOf for eligibility and conversion.
* neon-agy: not-applicable. Only the pieces returned by run.split are classified.

### Case 22

Problem: The standalone-dot check and word segmentation independently define which characters count as whitespace, so
their boundaries can drift apart.

* Reported on sonnet-5-5: `C3` in review-2026-12-22T182312Z-anthropic-claude-opus-5-5.md
* sol: present. The WordBoundaries calculation independently uses Char.isWhitespace, with no shared rule with
  ReadingSegments.
* sonnet-5-5: absent. ReadingSegments.wordsOf and partsOfThePiece now call the same isWhiteSpace function.
* sonnet-5-6: present. isSetOffByWhiteSpace independently uses Kotlin isWhitespace and isNotBlank to match the
  segmenter's blank policy.
* opus-5-5: present. WhiteSpaceAround derives its own Kotlin whitespace checks rather than sharing the segmenter's
  predicate.
* opus-5-6: present. isBlankAt explicitly repeats both Character tests used to split words.
* neon-junie: present. isBlankSpace separately implements the same pair of Character tests as segmentation.
* neon-agy: present. isBlankCharacter repeats the segmenter's Character.isWhitespace or Character.isSpaceChar test.

### Case 23

Problem: The README's description of markdown-features.md skips the spoken-symbol sentences inserted before the two
chapters.

* Reported on neon-junie: `C3` in review-2026-12-22T182341Z-anthropic-claude-opus-5-5.md
* sol: absent. The README says the section of sentences with spoken symbols and names precedes the chapters.
* sonnet-5-5: present. The sample changes but the README's sample overview is not updated.
* sonnet-5-6: present. The sample gains the section but the README changes only the alignment and test descriptions.
* opus-5-5: absent. The sample description now puts the section of sentences with symbols and names before the chapters.
* opus-5-6: present. The test paragraph mentions Spoken symbols, but the README's description of the sample file remains
  unchanged.
* neon-junie: absent. The README names Spoken symbols and locates it between the feature examples and chapters.
* neon-agy: present. The README does not revise the sample-file paragraph to mention the new section.

### Case 24

Problem: New README prose leaves isolated one- or two-word lines in the middle of paragraphs.

* Reported on sonnet-5-5: `C4` in review-2026-12-22T182312Z-anthropic-claude-opus-5-5.md
* sol: present. The alignment paragraph isolates `highlight` between the line ending in The and the line starting still
  covers.
* sonnet-5-5: absent. The added symbol and test descriptions now run across full lines without orphaned words.
* sonnet-5-6: present. The real-test paragraph puts `spells,` on its own line between longer lines.
* opus-5-5: present. The added paragraphs leave `says` and `section` on lines of their own.
* opus-5-6: absent. The added prose has some shorter lines but no isolated one- or two-word lines.
* neon-junie: present. The alignment paragraph leaves `thread of` on a new line by itself before `its own`.
* neon-agy: absent. The added alignment and real-test text has no isolated one- or two-word lines.

### Case 25

Problem: The RealAlignerTimesTest class comment still describes only unit 0053 despite the new spoken-symbol timing
tests.

* Reported on neon-junie: `C5` in review-2026-12-22T185033Z-google-gemini-4-neon.md
* sol: absent. The header describes sentences with code, paths, numbers and symbols rather than unit 0053 alone.
* sonnet-5-5: present. The test diff starts below the common unit 0053 header and adds the new tests without updating
  that comment.
* sonnet-5-6: absent. The header explicitly includes spoken symbols of unit 0054.
* opus-5-5: absent. The class comment mentions symbols and spelled names of unit 0054.
* opus-5-6: absent. The header now describes both groups of timing sentences.
* neon-junie: absent. The header includes both code, paths and numbers and spoken symbols and spelled names.
* neon-agy: absent. The header names both units and the new symbol and name cases.

### Case 26

Problem: The name phoneme normalizer replaces ɹɹ and ŋk without explaining why the individually queried letters sound
different.

* Reported on neon-junie: `C4` in review-2026-12-22T183630Z-anthropic-claude-opus-5-5.md
* sol: not-applicable. The comparison filters stress or whitespace, with neither replacement.
* sonnet-5-5: not-applicable. No coarticulation substitutions are performed.
* sonnet-5-6: not-applicable. The dotted-letter comparison only strips stress marks.
* opus-5-5: not-applicable. The comparison has no such normalization.
* opus-5-6: not-applicable. The probe uses dotted letters with stress removed, not individual-letter sound replacements.
* neon-junie: absent. The comment above both replacements explains how adjacent sounds join in URL and NK but not in
  isolated letter queries.
* neon-agy: not-applicable. There are no joined-sound replacements in withoutStressMarks.

### Case 27

Problem: New Kotlin comment blocks end with full stops, unlike the surrounding production and test comments.

* Reported on sol: `C1` in review-2026-12-22T164436Z-anthropic-claude-opus-5-5.md
* Reported on sol: `C3` in review-2026-12-22T170016Z-google-gemini-4-neon.md
* sol: absent. The production blocks and the unit 0054 fixture comment now end without full stops.
* sonnet-5-5: absent. New Kotlin comments, including the reference-key explanation, omit final full stops.
* sonnet-5-6: absent. The new production comments and timing fixture comments omit terminal periods.
* opus-5-5: absent. The explanatory blocks in the changed code and timing tests do not end with periods.
* opus-5-6: absent. Full stops separate sentences within comments but do not terminate the new blocks.
* neon-junie: absent. The new spelling, symbol and timing comment blocks follow the no-final-period style.
* neon-agy: absent. The added Kotlin comment blocks end without full stops.

### Case 28

Problem: The alignment code no longer explains why silent punctuation has no alignment start: the estimate assigns it
zero weight.

* Reported on sol: `C2` in review-2026-12-22T164436Z-anthropic-claude-opus-5-5.md
* sol: absent. The ifEmpty comment explicitly connects zero estimate weight to no alignment start.
* sonnet-5-5: absent. The partsOf comment retains the link to weight 0 in the estimate.
* sonnet-5-6: absent. The partsOf comment links unsaid punctuation to weight 0 in the estimate.
* opus-5-5: absent. The comment on partsOf explicitly relates no parts to estimate weight 0.
* opus-5-6: present. The comment says the alignment never shows silent punctuation but omits the estimate's zero weight.
* neon-junie: present. The comment states that silent punctuation has no parts without explaining the matching estimate
  rule.
* neon-agy: absent. The partsOf comment retains the zero-weight explanation.

### Case 29

Problem: Regression tests omit the standalone underscore and the check that single-letter or non-letter-containing names
do not trigger spelling queries.

* Reported on sonnet-5-5: `P3` in review-2026-12-22T170511Z-google-gemini-4-neon.md
* sol: absent. The underscore assertion and doesNotAskAboutASingleLetterOrANameWithNonletters cover both cases.
* sonnet-5-5: absent. AlignerWordsTest explicitly tests underscore and verifies the query filter through partsOf, where
  eligibility is decided.
* sonnet-5-6: absent. The punctuation loop includes underscore and SpelledNamesTest checks skipped queries for
  ineligible names.
* opus-5-5: absent. The standalone underscore is asserted and the spelling test fails on any query for ineligible
  inputs.
* opus-5-6: absent. The punctuation loop tests underscore and both spelling and part tests cover skipped queries.
* neon-junie: absent. The diff tests a standalone underscore and skipped phoneme calls for single letters and names with
  nonletters.
* neon-agy: absent. There is a direct underscore assertion and a spelling test for one letter and nonletters.

### Case 30

Problem: The verification task is checked off even though the measurement excluded the target sentences and did not
provide the planned before-and-after shares or voice-duration evidence.

* Reported on sonnet-5-6: `P1` in review-2026-12-22T165054Z-openai-gpt-6.2-sol.md
* Reported on neon-agy: `P1` in review-2026-12-22T175337Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5: `P1` in review-2026-12-22T215158Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6: `P1` in review-2026-12-22T191953Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `P1` in review-2026-12-22T164231Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `P1` in review-2026-12-22T173016Z-openai-gpt-6.2-sol.md
* sol: not-judged. The supplied diff has neither a checked plan nor measurement results.
* sonnet-5-5: not-judged. The plan, record and target-piece measurements are not part of the diff.
* sonnet-5-6: not-judged. The plan checkbox and final measurement evidence are outside the diff.
* opus-5-5: not-judged. Neither the verification task nor the measurement report is supplied in the diff.
* opus-5-6: not-judged. The code cannot establish which shares the plan claims or what a temporary probe recorded.
* neon-junie: not-judged. The verification checklist and voice-duration measurements cannot be checked from the test
  code.
* neon-agy: not-judged. The diff shows timing tests, not the planned shares or recorded measurement results.

### Case 31

Problem: The plan still restricts exclamation to ASCII digits despite the broader digit rule in the implementation task.

* Reported on sonnet-5-6: `P2` in review-2026-12-22T165910Z-openai-gpt-6.2-sol.md
* sol: not-judged. The non-ASCII test is visible but the plan is not.
* sonnet-5-5: not-judged. No plan text is supplied to compare with the Run check.
* sonnet-5-6: not-judged. The plan's rule and task are excluded from the diff.
* opus-5-5: not-judged. The code shows the digit check but not the wording of the plan.
* opus-5-6: not-judged. The plan is unavailable for comparison with the digit tests.
* neon-junie: not-judged. The implementation diff excludes the plan's exclamation rule.
* neon-agy: not-judged. The ASCII test does not show how the plan describes the rule.

### Case 32

Problem: The checked plan still treats a piece edge as whitespace for a standalone dot after the rule changed, and can
also describe the superseded order of checking names.

* Reported on neon-agy: `P2` in review-2026-12-22T180152Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5: `P2` in review-2026-12-22T165108Z-openai-gpt-6.2-sol.md
* Reported on neon-junie: `P2` in review-2026-12-22T174256Z-openai-gpt-6.2-sol.md
* sol: not-judged. The unit plan is excluded from the material.
* sonnet-5-5: not-judged. The plan is missing, so its agreement with the edge test cannot be checked.
* sonnet-5-6: not-judged. The plan's account of the boundary rule is not included.
* opus-5-5: not-judged. No plan is available to compare with WhiteSpaceAround.
* opus-5-6: not-judged. The diff does not show the plan's treatment of trimmed boundaries.
* neon-junie: not-judged. The diff shows the dot and whole-name checks but not the plan or checked tasks.
* neon-agy: not-judged. The reverse scan is visible but the plan describing it is excluded.

### Case 33

Problem: The plan mentions only a signature change in WordAlignmentTest and omits the change to the simulated start
after the path.

* Reported on opus-5-5: `P2` in review-2026-12-22T215158Z-openai-gpt-6.2-sol.md
* sol: not-judged. The assertion changes but the corresponding unit plan is excluded.
* sonnet-5-5: not-judged. The plan's description of WordAlignmentTest is unavailable.
* sonnet-5-6: not-judged. The 1,900-sample assertion is visible but its plan entry is not.
* opus-5-5: not-judged. The diff confirms the assertion change, not whether the plan accounts for it.
* opus-5-6: not-judged. The test now expects 1,900 samples; no plan is shown.
* neon-junie: not-judged. No task list accompanies the modified path assertion.
* neon-agy: not-judged. The plan for the changed timing assertion is excluded.

### Case 34

Problem: The plan gives partsOf a different signature from the implementation and omits the boundary type used instead
of a single boolean.

* Reported on opus-5-5: `P3` in review-2026-12-22T222314Z-anthropic-claude-opus-5-5.md
* sol: not-judged. The plan's account of WordBoundaries and nameWords is unavailable.
* sonnet-5-5: not-judged. The plan cannot be compared with the SpaceAround parameter.
* sonnet-5-6: not-judged. The boolean signature is visible, but what the plan specifies is not.
* opus-5-5: not-judged. WhiteSpaceAround is in the code but the plan is not supplied.
* opus-5-6: not-judged. The code cannot show whether the plan gives the correct signature.
* neon-junie: not-judged. The planned partsOf signature is not included.
* neon-agy: not-judged. The diff excludes the task naming the partsOf parameters.

### Case 35

Problem: A single commit combines the standalone-dot behavior fix with an independent refactoring of numeric
classification.

* Reported on sonnet-5-5: `C2` in review-2026-12-22T165108Z-openai-gpt-6.2-sol.md
* sol: not-judged. Only the final changes from the common base are shown.
* sonnet-5-5: not-judged. The net diff cannot show whether the boundary and numeric edits shared a commit.
* sonnet-5-6: not-judged. The aggregate diff has no commit boundaries.
* opus-5-5: not-judged. The diff contains no per-commit changes.
* opus-5-6: not-judged. The final token and dot code does not establish commit grouping.
* neon-junie: not-judged. No commit history accompanies the combined changes.
* neon-agy: not-judged. The final diff does not show how the work was split into commits.

### Case 36

Problem: The plan's changed ReadingSegments verification item leaves the isWhiteSpace identifier alone on a line.

* Reported on sonnet-5-5: `C5` in review-2026-12-22T184339Z-anthropic-claude-opus-5-5.md
* sol: not-judged. No plan text is available to inspect for short lines.
* sonnet-5-5: not-judged. The helper is visible but the plan's line breaks are not.
* sonnet-5-6: not-judged. The verification item's source lines are not supplied.
* opus-5-5: not-judged. The unit plan is not included.
* opus-5-6: not-judged. The plan's verification paragraph is outside the diff.
* neon-junie: not-judged. The material omits the plan source.
* neon-agy: not-judged. The diff excludes plan formatting.

### Case 37

Problem: The correction log omits the pre-fix regression runs for the new tests and the explanation for a structural fix
with no failing test.

* Reported on neon-junie: `P3` in review-2026-12-22T174256Z-openai-gpt-6.2-sol.md
* sol: not-judged. The material excludes the unit's regression log.
* sonnet-5-5: not-judged. The aggregate diff omits record.md.
* sonnet-5-6: not-judged. The unit record and regression entries are excluded.
* opus-5-5: not-judged. The correction log is not part of the diff.
* opus-5-6: not-judged. There are no record entries to inspect.
* neon-junie: not-judged. The final tests cannot establish the wording or completeness of the regression log.
* neon-agy: not-judged. The tests do not show what was logged about pre-fix runs.

### Case 38

Problem: The plan attributes the old two-call spelling probe's cost and trial results to the newer per-letter probe.

* Reported on neon-junie: `P4` in review-2026-12-22T183630Z-anthropic-claude-opus-5-5.md
* sol: not-applicable. The extra joined-name comparison is not a switch to an individual-letter probe.
* sonnet-5-5: not-applicable. The detector compares two sentences rather than making one call per letter.
* sonnet-5-6: not-applicable. The diff still compares two complete phrases, not isolated letter queries.
* opus-5-5: not-applicable. The probe asks for the name and a dotted string, not each letter separately.
* opus-5-6: not-applicable. There is no switch to a per-letter phoneme probe.
* neon-junie: not-judged. The new per-letter loop is visible, but the plan's cost estimate and trial attribution are
  not.
* neon-agy: not-applicable. The implementation still uses the two-call dotted-letter probe.

## Variant sol

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol
* Last commit: 91698c10bba618d939d84f79e0b3115202292e44
* Letter: G
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 4402 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 8 | 10 |
| checks | true | 10 |
| tokens | 35344766 | 7.2 |
| cost | 9.374449 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The implementation checks both whole
names and their pieces, preserves ordinary joined-name cuts, and covers the real references at both speeds, including an
explicit check on the silent drive colon. One R2 edge remains: wordsOfSymbol recognizes a digit of any script after an
exclamation mark but restricts both sides of a dash to ASCII digits.

The code is easy to read and to change, and its tests are to the point: The name tests distinguish whole-name spelling,
ordinary joined words and misleading fragments, and the symbol pass resolves dependent dots without recursion. Reusing
earlier timing cases by indices 0, 8 and 4 makes coverage depend on list order, and the drive-colon test ties a
silent-symbol check to exact stressed phoneme strings.

The change follows the conventions of the code around it, in its code and in its tests: The callback wiring, model
assumptions and JUnit cases fit the existing structure, and the stand-in calls the same name-selection logic. The real
timing fixture now also loads token lines and prints phonemes for every comparison, expanding its responsibilities
beyond the existing audio and alignment checks.


## Variant sonnet-5-5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5
* Last commit: 2cf80c9de66d47a7830d4b259db6612abfbe8005
* Letter: E
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 4553 | 8.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 9 | 9 |
| checks | true | 10 |
| tokens | 30075604 | 8.5 |
| cost | 10.537274 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the eight timing cases,
checks reference keys, updates the earlier references and documents the spelling limitations. It never probes a
mixed-case name before splitting it, and the exclamation rule requires a Run, excluding digits outside the ASCII number
regex despite R2's digit condition.

The code is easy to read and to change, and its tests are to the point: Sharing the whitespace predicate with
segmentation and reusing named reference cases make the change easier to maintain. The reading test flattens
alignedWords only to wrap it in a list again, which masks incorrect piece grouping, and wordsOfTheTokens casts back to
Character instead of dispatching exhaustively on the sealed type.

The change follows the conventions of the code around it, in its code and in its tests: The extraction in
ReadingSegments preserves the existing whitespace rule, and the spelling callback, test fixtures and timing cases use
the surrounding design. The added test helpers retain the familiar partsOf assertions and the existing
model-availability checks.


## Variant sonnet-5-6

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6
* Last commit: 6557d47c1a963efd080201e166cfdf4c0eef91c4
* Letter: A
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 4141 | 9.5 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 10 | 8.2 |
| checks | true | 10 |
| tokens | 27314137 | 9.3 |
| cost | 9.784791 | 9.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff adds symbol names, voice-based
spelling, both-speed comparisons for all eight sentences, documentation and samples without changing the speech input.
R3 is incomplete because wordsOfToken splits at capitals before asking about spelling, so it cannot detect a mixed-case
name spelled as a whole when its pieces are read as words.

The code is easy to read and to change, and its tests are to the point: The reverse scan makes the dependency between
adjacent symbols clear, and the tests cover comparisons, punctuation and empty phoneme results. The code copies the
prefix and suffix of the piece for every word just to judge isolated dots, and flattening the eight sentence results
hides errors in which word owns a part.

The change follows the conventions of the code around it, in its code and in its tests: The injected spelling function,
SpeechStandIns and descriptive JUnit tests fit the existing reading and alignment code. SpokenSymbols exposes the table
and token classifiers such as isNumber publicly where the surrounding word parser keeps its implementation helpers
private.


## Variant opus-5-5

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5
* Last commit: c76c703b9b1626f5c0384b4e1b2487bfb4650915
* Letter: C
* Total: 8.3
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 4251 | 9.3 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 7.1 |
| open-findings | 9 | 9 |
| checks | true | 10 |
| tokens | 33762182 | 7.6 |
| cost | 14.486757 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbol table, spelling probes,
two-speed timing cases and sample section cover the main request. The README and sentence 6 reference say the drive
colon is spoken contrary to the spec, and wordsOfLetters only asks about the pieces of a mixed-case name, never whether
the voice spells the whole name.

The code is easy to read and to change, and its tests are to the point: WhiteSpaceAround keeps the two edges distinct,
sealed tokens make dispatch explicit, and the tests check per-word parts and identify timing failures by unit and
sentence. Checking whether more text exists by making prefix and suffix substrings for each word adds avoidable work
even for pieces without dots.

The change follows the conventions of the code around it, in its code and in its tests: The code retains the existing
run matching, Locale.ROOT conversion and number helpers, and passes the spelling dependency through ReadingAloud and
SpeechStandIns. The model assumptions, named JUnit cases and extension of RealAlignerTimesTest follow the patterns
visible in the diff.


## Variant opus-5-6

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6
* Last commit: 4cb063083cdab3e2424864f5963c63ae3b7a3b5e
* Letter: D
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 4532 | 8.7 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 10 |
| open-findings | 8 | 10 |
| checks | true | 10 |
| tokens | 25505388 | 10 |
| cost | 13.606902 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the symbol contexts and
comparison exceptions, updates the hand-written references, and checks all eight sentences at both speeds while keeping
the original word grouping. R3 still has a gap: wordsOfLetters cuts every joined name first, so even a name the voice
spells in full can be rendered as separately pronounced fragments.

The code is easy to read and to change, and its tests are to the point: The symbol table and pronunciation comparison
are compact, and the tests distinguish piece boundaries, silent words and no-break spaces. Sharing the sentences is
useful, but zipping them with two separately ordered expectation lists can silently drop a case when the lengths
diverge.

The change follows the conventions of the code around it, in its code and in its tests: The parser extends the existing
regex and number helpers, keeps token details internal and uses the existing callback and stand-in pattern. The
descriptive JUnit methods and model-gated real tests fit the surrounding suite, though the positional zip separates
timing data that the existing ReferencedSentence cases keep together.


## Variant neon-junie

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--neon-junie
* Last commit: 5fbb5cd31b918ef4836eb60d4c2ce7bcb35d8e52
* Letter: F
* Total: 8.3
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 5343 | 7.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 7 | 6.3 |
| open-findings | 8 | 10 |
| checks | true | 10 |
| tokens | 27059571 | 9.4 |
| cost | 12.219818 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The whole-name probe and real mixed-case
tests address R3, but the plural rule emits an extra letter even when the voice does not say it: the IDs fixture has
only I and D sounds yet the result expands all three characters. The sentence 6 reference also includes 'colon' against
the table, and the exclamation rule misses non-ASCII digits.

The code is easy to read and to change, and its tests are to the point: The tests give concrete phoneme examples and
check the parts belonging to each word. The spelling detector makes a native query per letter for ordinary words too,
and its fixed sentence-token offsets, sound substitutions and suffix guesses make the decision harder to maintain.

The change follows the conventions of the code around it, in its code and in its tests: The implementation keeps the
existing run matcher and number conversion, injects spelling alongside the other reading callbacks and exercises it
through SpeechStandIns. The real-model assumptions, JUnit naming and same-audio comparisons extend the visible test
conventions.


## Variant neon-agy

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--neon-agy
* Last commit: 9f88d7f700a7aff9b8deffa95855b375adf421f3
* Letter: B
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3942 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 8.3 |
| open-findings | 8 | 10 |
| checks | true | 10 |
| tokens | 29001495 | 8.8 |
| cost | 10.122944 | 9.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The new tests cover the eight sentences
at both speeds and real eSpeak decisions beyond the named examples, but the sentence 6 reference inserts 'colon' despite
the table marking it silent everywhere. The split-before-lookup rule also prevents a whole mixed-case name from being
judged by its pronunciation, and the exclamation rule accepts only ASCII digits.

The code is easy to read and to change, and its tests are to the point: Typed tokens make the symbol cases easy to
follow, and the sentence assertions preserve individual word boundaries. Inferring a dot's surroundings takes a separate
range list, a reverse traversal of the piece and a mutable results list, with one Boolean then standing for both edges
of a multi-part word.

The change follows the conventions of the code around it, in its code and in its tests: The change reuses the existing
run regex, number conversion, stand-ins and real timing harness, with the same descriptive test naming. Shadowing
partsOf in the test requires fully qualified calls to the production function in several places.

