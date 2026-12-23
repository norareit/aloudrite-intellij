# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sonnet

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.1 | sonnet |
| 2 | 8.9 | sol |
| 3 | 8.8 | opus |
| 4 | 8.4 | neon |

## Without each criterion

* Without `time`: sonnet
* Without `review-rounds`: sonnet
* Without `open-findings`: sol (differs from the recommended)
* Without `checks`: sonnet
* Without `tokens`: sonnet
* Without `cost`: sonnet, sol (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* The variants were cut from: 081d1bd42f38d7e74a944fbbc966a2aed9f61671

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
| 1 | no | opus | - |
| 2 | yes | opus, sonnet, neon | - |
| 3 | yes | opus | sonnet, neon |
| 4 | yes | sonnet | opus, sol, neon |
| 5 | yes | sonnet, neon | opus, sol |
| 6 | yes | sonnet, neon | - |
| 7 | yes | neon | - |
| 8 | no | neon | - |
| 9 | yes | neon | - |
| 10 | yes | sol | sonnet, opus, sol, neon |
| 11 | yes | sol | - |

### Case 1

Problem: The passing isReady? piece control shares a test with the sentence assertion that fails before the fix, so the
control cannot run independently.

* Reported on opus: `P1` in review-2026-12-19T125624Z-openai-gpt-6.2-sol.md
* sonnet: absent. Two independent tests call assertPieces and assertOneSentence on questionInCode at diff lines 755-763.
* opus: absent. ReadingSegmentsTest has separate @Test methods for the isReady? pieces and sentence at diff lines
  690-704.
* sol: absent. Separate @Test methods check piecesIn and sentencesIn for codeWithQuestionMark at diff lines 249-260.
* neon: absent. The piece control and sentence check each have their own @Test at diff lines 290-305.

### Case 2

Problem: PlacedWords.plus and sentenceStartsOf each implement the same translation of both code mark endpoints into
joined text.

* Reported on opus: `C1` in review-2026-12-19T125624Z-openai-gpt-6.2-sol.md
* Reported on sonnet: `C1` in review-2026-12-19T125353Z-openai-gpt-6.2-sol.md
* Reported on neon: `C1` in review-2026-12-19T125744Z-openai-gpt-6.2-sol.md
* sonnet: absent. Both joins use CodeMark.shiftedBy, passing text.length for appended words and passed for block parts.
* opus: absent. CodeMark.shiftedBy owns the endpoint arithmetic and both joins call it, as does slice.
* sol: absent. CodeMark defines one internal shiftedBy operation, used at both joining sites.
* neon: absent. The map in plus and the forEach in sentenceStartsOf both delegate translation to CodeMark.shiftedBy.

### Case 3

Problem: The closer tests do not require a closer inside inline code to be opaque: masking the sentence punctuation
alone suffices to pass them.

* Reported on opus: `C2` in review-2026-12-19T125624Z-openai-gpt-6.2-sol.md
* sonnet: present. The quoted example puts both the full stop and quote inside code, and the parenthesis example has the
  closer outside. Neither tests a code closer immediately after prose punctuation.
* opus: absent. ReadingSegmentsTest expects one sentence for Stop.`)` Continue. Only the closing parenthesis is in code,
  so skipping it would expose the prose full stop.
* sol: absent. The test aCloserInsideCodeDoesNotExposeAnEarlierFullStop expects one sentence for Say.`)` Now. The full
  stop remains visible to a scanner that skips the code closer.
* neon: present. All three cases in sentenceEndsAndClosersInAndAroundInlineCodeDoNotCutTheSentence put the sentence
  punctuation inside code. Masking that punctuation alone would suffice.

### Case 4

Problem: The caret's block walk stops at consecutive silences between adjacent inline code spans, so reading can start
at the second span instead of the beginning of the highlighted sentence.

* Reported on sonnet: `S1` in review-2026-12-19T125353Z-openai-gpt-6.2-sol.md
* sonnet: absent. nextOfTheBlock skips a run of PlacedSilence in either direction before testing block membership. The
  adjacent-span tests check both the caret start at Call and the whole sentence range.
* opus: present. SpokenMarkdown still emits a silence on each side of each span. Sentences.kt changes only
  sentenceStartsOf, leaving the common base's single-silence walk to stop before the earlier span.
* sol: present. Each code span retains both pauses and the single-silence block walk is unchanged. The new mark
  translation happens only after that walk has chosen the block parts.
* neon: present. The marked words still have both surrounding silences. The unchanged partsOfTheBlock cannot cross two
  consecutive silences, and sentenceStartsOf only scans the parts it receives.

### Case 5

Problem: Masking leading whitespace in inline code hides the separator after a prose full stop, merging the sentence
ranges and moving the caret start back into the previous sentence.

* Reported on sonnet: `S2` in review-2026-12-19T125353Z-openai-gpt-6.2-sol.md
* Reported on neon: `S1` in review-2026-12-19T125744Z-openai-gpt-6.2-sol.md
* sonnet: absent. withCodeAsOneWord skips leading whitespace before replacing characters. Sentence and caret tests cover
  a prose full stop both before code and between spans.
* opus: present. withCodeAsLetters fills the entire mark with letters. The whitespace scan of searched therefore sees no
  separator immediately after Done. when the space is inside code.
* sol: present. textWithCodeAsLetters fills the full mark with 'a', including its leading spaces. The boundaryText scan
  misses the whitespace needed to recognize the preceding prose full stop.
* neon: absent. withoutCode maps code whitespace to spaces. The sentence and caret tests cover both leading spaces
  before run and a whitespace-only span after Done.

### Case 6

Problem: The plan still describes replacing all code whitespace with letters after the implementation changed to
preserve leading whitespace for prose boundaries.

* Reported on sonnet: `P1` in review-2026-12-19T130135Z-openai-gpt-6.2-sol.md
* Reported on neon: `P1` in review-2026-12-19T130539Z-openai-gpt-6.2-sol.md
* sonnet: not-judged. The implementation preserves leading whitespace, but the final plan's description is outside the
  diff.
* opus: not-judged. The diff shows the masking implementation but excludes the unit's plan and checked tasks.
* sol: not-judged. The unit's plan is excluded, so its masking instructions cannot be compared with the code.
* neon: not-judged. The whitespace correction and regressions are visible, but neither the plan's approach nor its test
  checklist is supplied.

### Case 7

Problem: The private boundary scan silently clips out-of-range code marks to the text instead of trusting the supplied
bounds or reporting invalid input at the boundary.

* Reported on neon: `C2` in review-2026-12-19T125744Z-openai-gpt-6.2-sol.md
* sonnet: absent. withCodeAsOneWord starts at mark.start and scans up to mark.end without clamping either endpoint to
  the text.
* opus: absent. withCodeAsLetters passes it.start and it.end directly to fill. The intersection in slice is for a
  selection, not scan-time bounds repair.
* sol: absent. textWithCodeAsLetters supplies the original endpoints to fill. CodeMark.within is used for slicing, not
  for the boundary scan.
* neon: absent. withoutCode indexes the array over mark.start until mark.end. Only the selection slice computes an
  intersection.

### Case 8

Problem: The unit record lacks the required pre-fix regression run entry for the review corrections and the explanation
for fixes without a failing test.

* Reported on neon: `P2` in review-2026-12-19T130539Z-openai-gpt-6.2-sol.md
* sonnet: not-judged. The diff includes regressions but not the record of their pre-fix run.
* opus: not-judged. The unit record is excluded, and the test changes do not show what was logged.
* sol: not-judged. Neither the spec nor the diff supplies the unit's regression log.
* neon: not-judged. The record that would contain the run entry and any explanation is not in the diff.

### Case 9

Problem: A single review-fix commit combines the behavior-preserving code mark shift refactoring with a change to
sentence boundary behavior.

* Reported on neon: `C3` in review-2026-12-19T130539Z-openai-gpt-6.2-sol.md
* sonnet: not-judged. Both the shared shift and whitespace handling are visible, but the diff does not establish their
  commit boundaries.
* opus: not-judged. The aggregate diff does not show the commits that introduced the shared shift and scanner changes.
* sol: not-judged. The diff from the common base cannot distinguish an initial implementation from a later refactoring
  in a review-fix commit.
* neon: not-judged. The final diff gives no per-commit changes or record of an exception to the commit rule.

### Case 10

Problem: The numbered-item regression does not detect loss of the code mark shift in PlacedWords.plus because the
unshifted range still covers the question mark and following space.

* Reported on sol: `C1` in review-2026-12-19T134414Z-anthropic-claude-opus-5-5.md
* sonnet: present. The numbered-item test uses foo? bar, whose eight-character mark still masks '? ' after the
  three-character prefix even without shifting. No added test checks the mark's trailing extent.
* opus: present. The only numbered-code test uses foo? bar. In '1, foo? bar' the unshifted range [0,8) still covers '?'
  at index 6 and the space at 7, so both assertions miss the lost shift.
* sol: present. codeAtTheStartOfANumberedItemKeepsItsPieceAndItsSentence still uses foo? bar. The unshifted mark ends
  just after the space following '?', so neither assertion requires the shift.
* neon: present. The numbered example checks the first piece and sentence for foo? bar. The unshifted mark still masks
  the question mark at index 6, leaving only bar exposed.

### Case 11

Problem: The two public Markdown descriptions were committed without the required pre-commit npx agentrite wrap step.

* Reported on sol: `C2` in review-2026-12-19T134414Z-anthropic-claude-opus-5-5.md
* sonnet: not-judged. The wrapping changes are visible, but the diff does not show the pre-commit command or when it
  ran.
* opus: not-judged. Both documents show extensive reflow, but a cumulative diff cannot establish which command ran
  before the descriptions were committed.
* sol: not-judged. The narrow documentation edits do not establish whether the required command ran before the commit.
  The commit and check output are not part of the diff.
* neon: not-judged. The edits are local to the two descriptions. The diff supplies neither command history nor a wrap
  check at the documentation commit.

## Variant sonnet

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet
* Last commit: 9f47b2d5b004bc3fcfdcdc4fa0fd6c82818db058
* Letter: B
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1211 | 6 |
| review-rounds | 3 | 7.5 |
| blocking-findings | 3 | 7.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 7336821 | 6.5 |
| cost | 1.883153 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The shared scan hides code punctuation
and closers while retaining leading whitespace for preceding prose, and the original text still determines byte limits.
The diff covers all three examples across all three outputs, tests adjacent spans and external punctuation, and updates
both documents.

The code is easy to read and to change, and its tests are to the point: Named helpers separate the boundary scan from
byte measurement, and shared fixtures keep the regression assertions short and independent. withCodeAsOneWord still
builds and converts a StringBuilder even when there are no code marks.

The change follows the conventions of the code around it, in its code and in its tests: The mark representation, Kotlin
helpers and descriptive JUnit tests fit the surrounding code. The new block traversal switches from direct index loops
to two generated sequences, a small departure from the local scanning style.


## Variant opus

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus
* Last commit: 205e17b08da76dfefb380a565a9a0e74bb6a7951
* Letter: A
* Total: 8.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1141 | 6.4 |
| review-rounds | 2 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 4808713 | 9.9 |
| cost | 2.259003 | 8.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use code marks, the byte limit
still applies to the original text, and all nine regression checks and both documentation updates are present. However,
withCodeAsLetters masks leading spaces too, so in Done.`  run` Next. the prose full stop loses the whitespace that
previously made it a sentence boundary for highlighting and the caret.

The code is easy to read and to change, and its tests are to the point: The shared scan and separate assertions for
pieces, highlights and caret starts make the fix easy to follow. The scan copies even plain prose into a character array
and back, and the long comma fixture is repeated across tests.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open offsets, and PlacedWords carries the marks alongside the existing metadata. The tests use the surrounding
descriptive JUnit names, caretIn and heard helpers, and exact list assertions.


## Variant sol

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol
* Last commit: 9d7d7cb0f17f0a57247bf070928b3bfd21d688f0
* Letter: D
* Total: 8.9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 731 | 10 |
| review-rounds | 3 | 7.5 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 4751995 | 10 |
| cost | 3.006032 | 6.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the three examples for
pieces, highlights and caret starts, preserves the byte-limit cut and updates both documents. Filling every code
position with a letter also hides leading spaces, so in Open `README.md`.`  Next ` later. the prose full stop after the
first span no longer ends the highlighted sentence.

The code is easy to read and to change, and its tests are to the point: CodeMark.within isolates selection clipping, and
boundaryText clearly separates scanning from the original text without copying plain prose. The focused tests share
fixtures, though the byte-limit test repeats 400 and uses only ASCII, where character and byte counts coincide.

The change follows the conventions of the code around it, in its code and in its tests: The new half-open marks are
shifted in the same pass as number marks, and the parser keeps the existing Code branch and silence placement. The tests
follow the neighboring descriptive JUnit style and use the existing segment and caret helpers.


## Variant neon

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon
* Last commit: e60c7fbd7031da26c653ef159b0705e42970d695
* Letter: C
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1701 | 4.3 |
| review-rounds | 3 | 7.5 |
| blocking-findings | 5 | 5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9143011 | 5.2 |
| cost | 3.174329 | 5.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts scan masked code while
retaining spaces after prose and measuring the original text for byte limits. The tests check all nine requested
outcomes, selections, list items and surrounding punctuation, and both documents state the rule.

The code is easy to read and to change, and its tests are to the point: The clipping calculation names both endpoints,
and withoutCode explains the whitespace treatment and returns immediately for plain prose. The caret test names say the
reading starts at the sentence before the code, although their assertions correctly expect the sentence containing it.

The change follows the conventions of the code around it, in its code and in its tests: The range metadata and test
helpers follow the existing NumberMark, sentencesIn and caretIn patterns. The expanded Code branch puts a long
conditional and copy inline where neighboring parser cases delegate word construction to helpers.

