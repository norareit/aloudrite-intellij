# Seven model variants of unit 0053 without Gemini, in five runs

Seven variants built the same bug fix, [the word highlight runs ahead after
code](../../../../changes/0053-the-word-highlight-runs-ahead-after-code/spec.md), from the same spec, plan and commit.
The whole set was run five times, `r1` to `r5`, and each run was scored twice, by GPT-6.3 Astra and by Claude Fable 5.2,
both on high effort. Gemini 4 Neon scored them [later, as a third scorer](#a-third-scorer). These runs are not the run
`r1` of [the earlier results](../README.md), which had other reviewers.

## Results

Each score is the mean of the five runs, from 0 to 10. Time, tokens and cost include the reviews. The cost is what the
tokens cost at API prices.

| Variant | Astra | Fable | Both | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- | --- | --- |
| opus-5-6 | 8.52 | 8.14 | 8.33 | 54 | 13.4 | $6.94 |
| astra | 8.80 | 7.52 | 8.16 | 43 | 14.1 | $7.38 |
| sonnet-5-5 | 8.34 | 7.88 | 8.11 | 51 | 15.6 | $5.15 |
| fable | 8.26 | 7.84 | 8.05 | 50 | 17.0 | $11.08 |
| sonnet-5-6 | 8.30 | 7.78 | 8.04 | 67 | 18.8 | $6.05 |
| sol | 8.64 | 7.30 | 7.97 | 43 | 18.1 | $5.61 |
| opus-5-5 | 8.18 | 7.44 | 7.81 | 51 | 20.5 | $8.63 |

* The first six are within 0.36 of each other, less than the scores of one variant differ between runs, so the test
  names no single winner
* opus-5-6 has the highest mean and opus-5-5 the lowest, as in [the five runs of
  0049](../../0049/without-neon/README.md), where fable shared the first place
* sonnet-5-5 cost the least, and fable about twice as much
* Astra and Fable do not agree on the first place: astra is first with Astra and fifth with Fable, and opus-5-6 is first
  with Fable and third with Astra
* The tests passed in all 35 builds

### Both scorers in each run

The mean of the two scorers, for each run.

| Variant | `r1` | `r2` | `r3` | `r4` | `r5` |
| --- | --- | --- | --- | --- | --- |
| opus-5-6 | 9.10 | 8.40 | 7.75 | 7.85 | 8.55 |
| astra | 8.60 | 7.75 | 8.15 | 7.85 | 8.45 |
| sonnet-5-5 | 8.25 | 7.30 | 8.05 | 9.00 | 7.95 |
| fable | 7.90 | 8.25 | 8.30 | 8.05 | 7.75 |
| sonnet-5-6 | 7.75 | 8.35 | 7.80 | 8.40 | 7.90 |
| sol | 8.45 | 7.85 | 7.65 | 7.85 | 8.05 |
| opus-5-5 | 7.05 | 7.70 | 8.00 | 8.20 | 8.10 |

### The top three of each run

Variants with the same score share a place.

| Run | Scorer | First | Second | Third |
| --- | --- | --- | --- | --- |
| `r1` | Astra | astra (9.5) | opus-5-6 (9.3) | sol (8.9) |
| `r1` | Fable | opus-5-6 (8.9) | sonnet-5-5 (8.3) | sol (8.0) |
| `r1` | Neon | sonnet-5-5 (9.0) | opus-5-6 (8.9) | astra (8.4) |
| `r2` | Astra | sol (8.8) | sonnet-5-6 (8.7) | fable (8.5) |
| `r2` | Fable | opus-5-6 (8.4) | sonnet-5-6, fable (8.0) | |
| `r2` | Neon | opus-5-6 (8.6) | sonnet-5-6 (8.5) | fable (8.2) |
| `r3` | Astra | astra (8.9) | sonnet-5-5 (8.6) | fable (8.5) |
| `r3` | Fable | fable (8.1) | opus-5-5 (7.6) | sonnet-5-5, sonnet-5-6 (7.5) |
| `r3` | Neon | sonnet-5-5, fable (8.6) | | opus-5-5 (8.4) |
| `r4` | Astra | sonnet-5-5 (9.2) | sonnet-5-6 (8.5) | opus-5-5 (8.4) |
| `r4` | Fable | sonnet-5-5 (8.8) | sonnet-5-6 (8.3) | opus-5-5, opus-5-6 (8.0) |
| `r4` | Neon | sonnet-5-5 (8.9) | opus-5-5 (8.7) | sonnet-5-6 (8.5) |
| `r5` | Astra | opus-5-6, astra (9.1) | | sol (9.0) |
| `r5` | Fable | opus-5-6 (8.0) | sonnet-5-5 (7.9) | astra (7.8) |
| `r5` | Neon | opus-5-6 (8.8) | astra (8.7) | opus-5-5 (8.5) |

## A third scorer

Gemini 4 Neon scored the same five runs later, on high effort through Antigravity CLI. No Gemini model built or
reviewed a variant here. The averages above are left as they were, without its scores.

| Variant | Astra | Fable | Neon | All three |
| --- | --- | --- | --- | --- |
| opus-5-6 | 8.52 | 8.14 | 8.36 | 8.34 |
| sonnet-5-5 | 8.34 | 7.88 | 8.42 | 8.21 |
| astra | 8.80 | 7.52 | 8.18 | 8.17 |
| fable | 8.26 | 7.84 | 8.16 | 8.09 |
| sonnet-5-6 | 8.30 | 7.78 | 8.08 | 8.05 |
| sol | 8.64 | 7.30 | 8.18 | 8.04 |
| opus-5-5 | 8.18 | 7.44 | 8.10 | 7.91 |

How much higher the mean of the two OpenAI variants is than that of the five Claude variants:

| Scorer | `r1` | `r2` | `r3` | `r4` | `r5` | Mean |
| --- | --- | --- | --- | --- | --- | --- |
| Astra | 1.00 | 0.20 | 0.31 | -0.22 | 0.71 | 0.40 |
| Fable | 0.03 | -0.60 | -0.47 | -0.68 | -0.31 | -0.41 |
| Neon | 0.19 | -0.23 | -0.10 | -0.17 | 0.09 | -0.04 |

* Neon lies between the two on the OpenAI models, and gives them on average almost the same as the Claude variants
* With its scores opus-5-6 stays first and opus-5-5 last, and sonnet-5-5 and astra change places, 0.04 apart
* The criterion on the conventions of the code around the change may favor the Claude variants, for the reason given in
  [the results of 0054](../../0054/without-neon/README.md#a-third-scorer). The OpenAI variants score lower on it by 3.0
  points with Fable and 2.0 with Neon, and the same as the Claude variants with Astra

## The variants

The variants, their harnesses, efforts and reviewers are those of [the five runs of
0049](../../0049/without-neon/README.md#the-variants), and so are the set files,
[`set-without-neon-r1.json`](../../../set-without-neon-r1.json) to
[`set-without-neon-r5.json`](../../../set-without-neon-r5.json). The reports name them `set-r1.json` to `set-r5.json`,
as they were called during the runs.

## The reports

| Run | Astra | Fable | Neon | Astra, code only |
| --- | --- | --- | --- | --- |
| `r1` | [report](r1-astra.md) | [report](r1-fable.md) | [report](r1-neon.md) | [report](r1-astra-code-only.md) |
| `r2` | [report](r2-astra.md) | [report](r2-fable.md) | [report](r2-neon.md) | [report](r2-astra-code-only.md) |
| `r3` | [report](r3-astra.md) | [report](r3-fable.md) | [report](r3-neon.md) | [report](r3-astra-code-only.md) |
| `r4` | [report](r4-astra.md) | [report](r4-fable.md) | [report](r4-neon.md) | [report](r4-astra-code-only.md) |
| `r5` | [report](r5-astra.md) | [report](r5-fable.md) | [report](r5-neon.md) | [report](r5-astra-code-only.md) |

* Each report gives the scores with the scorer's reasons, and has a JSON file of the same content beside it
* The three scorings of a run use the same criteria and weights: [`scoring.json`](../../../scoring.json),
  [`scoring-fable.json`](../../../scoring-fable.json) and [`scoring-neon.json`](../../../scoring-neon.json) differ in
  the scorer alone
* The code-only reports hold the same judgements as those of Astra, weighed by
  [`scoring-code-only.json`](../../../scoring-code-only.json), which leaves out time, tokens, cost and review rounds

The averages of one scorer come from this command, run at the root of the project:

```shell
node variants/average-scores.mjs variants/results/0053/without-neon/r{1,2,3,4,5}-astra.json
```

## The gap in the spec

The spec lists the words that the voice says in its sentences, and leaves out two symbols that the voice also says: the
"equals" in sentence 5 and the "slash" that ends the path in sentences 1 and 9. The word after such a symbol can be
highlighted about half a second early, and the test of sentence 5 does not always fail without the fix. The spec was
kept as it is for all five runs, so that they stay comparable. [Unit
0054](../../../../changes/0054-the-word-after-a-spoken-symbol-comes-early/spec.md) closed the gap in the plugin before
these runs.

* Many variants stopped to ask about it or proposed to decline a finding on it. The answer was always to leave the spec
  as it is
* sonnet-5-6 and opus-5-5 in `r1` and fable in `r3` added "equals" to the test, and were marked down for it
* sonnet-5-6 in `r4` and `r5` and opus-5-6 in `r5` made the test of sentence 5 fail reliably without the fix, by making
  the audio more than once

## Limits of the test

* It is one bug fix in one project, run five times. Another kind of work may give another order
* A score is partly relative to the best variant of its run, and Fable is stricter than Astra, so compare the order
  before the scores
* The scorers did not know which model built which variant, but Astra and Fable also took part as implementers
* Claude Opus 5.6, the model of a variant, ran the series and answered the variants that stopped. Where an implementer
  proposed to decline a finding, it was always declined
* Two answers cost opus-5-6 points. In `r3` it was allowed to except sentence 5 from a requirement, and in `r4` to keep
  a wider search of the aligner that the spec does not ask for. Both scorers marked it down for them
* The last review of sonnet-5-5 in `r3` took 23 minutes, partly because it had to download the speech models again, so
  its time in that run is too high
* The branches and commits that the reports name, the logs and the usage files are not published. Paths in the reports
  that start with `.variants/` are on the developer's machine
