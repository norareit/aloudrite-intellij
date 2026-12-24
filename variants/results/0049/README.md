# Model variants of unit 0049, in three series

Several variants built the same bug fix, [punctuation in inline code cuts the
sentence](../../../changes/0049-punctuation-in-inline-code-cuts-the-sentence/spec.md). The three series, `r1`, `r2` and
`r3`, differ in how the variants were reviewed, so do not average them. GPT-6.3 Astra scored all of them, on high
effort.

Start with `r3-astra`: it has the most variants and the review setup that the later units use.

A later test of the same unit, five runs without Gemini and with Fable and Astra as implementers, is in
[`without-neon`](without-neon/README.md). Its runs `r1` to `r5` are other runs than the series here.

## Results of `r3`

Each score is from 0 to 10. Time, tokens and cost include the reviews.

| Variant | All criteria | Code only | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- | --- |
| sol-3 | 9.3 | 9.2 | 34 | 14.1 | $4.91 |
| sonnet-5-6 | 8.9 | 9.0 | 45 | 16.7 | $5.90 |
| opus-5-6 | 8.7 | 8.8 | 50 | 13.6 | $6.79 |
| sonnet-3 | 8.7 | 8.5 | 42 | 12.9 | $5.20 |
| neon-junie-3 | 8.5 | 8.7 | 49 | 13.9 | $7.91 |
| opus-3 | 8.5 | 8.5 | 43 | 12.6 | $8.72 |
| neon-agy-3 | 8.5 | 8.5 | 36 | 17.0 | $6.72 |

`sonnet` and `opus` without a version are Sonnet 5.5 and Opus 5.5. The work of `neon-junie-3` was merged, on the first
scoring of `r3`, before the two 5.6 variants were built.

## The series

| Series | Variants | Reviewers | Set file |
| --- | --- | --- | --- |
| `r1` | sonnet, opus, sol, neon | GPT-6.2 Sol, in up to three rounds | [`set.json`](../../set.json) |
| `r2` | the same models, with Neon through both Junie and Antigravity | GPT-6.2 Sol and Claude Opus 5.5 in each round, merged, in up to three rounds | [`set-2.json`](../../set-2.json) |
| `r3` | the five of `r2`, and later Sonnet 5.6 and Opus 5.6 | GPT-6.2 Sol, Gemini 4 Neon through Antigravity and Claude Opus 5.5 in turn, two rounds each, the one of the variant's own family last | [`set-3.json`](../../set-3.json), without the two 5.6 variants |

## The reports

| Report | What it is | First |
| --- | --- | --- |
| [`r1-astra-without-open-findings`](r1-astra-without-open-findings.md) | The first scoring of `r1`, which counted only the findings of a variant's own reviews | sol (9.2) |
| [`r1-astra`](r1-astra.md) | `r1` scored again, with every finding checked in every variant | sonnet (9.1) |
| [`r2-astra`](r2-astra.md) | The scoring of `r2` | opus-2 (8.9) |
| [`r2-astra-code-only`](r2-astra-code-only.md) | The same scoring, code only | neon-agy-2 (9.5) |
| [`r3-astra-first-five`](r3-astra-first-five.md) | The scoring of `r3` before the two 5.6 variants were added | sol-3 and neon-junie-3 (9.0) |
| [`r3-astra-first-five-code-only`](r3-astra-first-five-code-only.md) | The same scoring, code only | neon-junie-3 (9.3) |
| [`r3-astra`](r3-astra.md) | All seven variants of `r3`, scored anew | sol-3 (9.3) |
| [`r3-astra-code-only`](r3-astra-code-only.md) | The same scoring, code only | sol-3 (9.2) |

* Each report gives the scores with the scorer's reasons, and has a JSON file of the same content beside it
* A code-only report holds the judgements of the report above it, weighed without time, tokens, cost and review rounds
* `r3-astra` was calculated after the tests of opus-3, neon-junie-3 and sonnet-5-6 were run again, and passed

## Original names

The reports name each other by these names, as files on the developer's machine.

| Now | Was |
| --- | --- |
| `r1-astra-without-open-findings` | `scores-2026-12-19T132049.079Z` |
| `r1-astra` | `scores-2026-12-19T152024.927Z` |
| `r2-astra` | `scores-2026-12-19T172554.661Z` |
| `r2-astra-code-only` | `scores-2026-12-19T185812.530Z` |
| `r3-astra-first-five` | `scores-2026-12-19T220836.589Z` |
| `r3-astra-first-five-code-only` | `scores-2026-12-19T230730.521Z` |
| `r3-astra` | `scores-2026-12-22T004156.277Z` |
| `r3-astra-code-only` | `scores-2026-12-22T004156.342Z` |
