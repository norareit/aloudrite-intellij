# Seven model variants of unit 0049 without Gemini, in five runs

Seven variants built the same bug fix, [punctuation in inline code cuts the
sentence](../../../../changes/0049-punctuation-in-inline-code-cuts-the-sentence/spec.md), from the same spec, plan and
commit. The whole set was run five times, `r1` to `r5`, and each run was scored twice, by GPT-6.3 Astra and by Claude
Fable 5.2, both on high effort. Gemini 4 Neon scored them [later, as a third scorer](#a-third-scorer). These runs are
not the series `r1` to `r3` of [the earlier results](../README.md), which had other reviewers.

## Results

Each score is the mean of the five runs, from 0 to 10. Time, tokens and cost include the reviews. The cost is what the
tokens cost at API prices.

| Variant | Astra | Fable | Both | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- | --- | --- |
| opus-5-6 | 8.84 | 8.40 | 8.62 | 31 | 9.8 | $4.92 |
| fable | 8.76 | 8.48 | 8.62 | 30 | 11.8 | $7.52 |
| sol | 9.00 | 8.04 | 8.52 | 28 | 11.9 | $3.56 |
| sonnet-5-5 | 8.66 | 8.30 | 8.48 | 27 | 11.1 | $3.84 |
| sonnet-5-6 | 8.66 | 8.10 | 8.38 | 40 | 12.6 | $4.38 |
| astra | 8.78 | 7.68 | 8.23 | 28 | 10.3 | $5.23 |
| opus-5-5 | 8.38 | 7.62 | 8.00 | 39 | 13.5 | $5.95 |

* The first five are within 0.24 of each other, less than the scores of one variant differ between runs, so the test
  names no single winner
* By the mean of both scorers, opus-5-5 scored lower than opus-5-6 and sol in every run
* opus-5-6 differed the least between runs, and sol cost the least
* Astra and Fable also scored a variant built by their own model. Each placed it higher than the other scorer did: astra
  is third with Astra and sixth with Fable, and fable is first with Fable and fourth with Astra

### The top three of each run

Variants with the same score share a place.

| Run | Scorer | First | Second | Third |
| --- | --- | --- | --- | --- |
| `r1` | Astra | sol, opus-5-6, fable (9.1) | | |
| `r1` | Fable | fable (8.4) | opus-5-6 (8.0) | sol, sonnet-5-5 (7.8) |
| `r1` | Neon | opus-5-6, fable (9.1) | | sol (8.5) |
| `r2` | Astra | sonnet-5-5, astra (9.2) | | sol (8.9) |
| `r2` | Fable | fable (8.7) | sonnet-5-5 (8.6) | opus-5-6 (8.4) |
| `r2` | Neon | sol (9.2) | opus-5-6 (9.0) | sonnet-5-5, astra, fable (8.9) |
| `r3` | Astra | sonnet-5-6 (9.5) | fable (9.4) | sol, opus-5-6 (9.0) |
| `r3` | Fable | sonnet-5-6, fable (9.0) | | opus-5-6 (8.7) |
| `r3` | Neon | fable (9.6) | sonnet-5-6, opus-5-6 (9.2) | |
| `r4` | Astra | astra (9.4) | sol (9.2) | opus-5-5 (9.1) |
| `r4` | Fable | sol (8.8) | opus-5-6 (8.7) | sonnet-5-6 (8.6) |
| `r4` | Neon | sol (9.3) | sonnet-5-6, opus-5-6 (9.1) | |
| `r5` | Astra | sol, sonnet-5-5 (8.8) | | opus-5-6, astra (8.7) |
| `r5` | Fable | sonnet-5-5 (8.9) | opus-5-6, fable (8.2) | |
| `r5` | Neon | sonnet-5-5 (9.4) | opus-5-6 (8.5) | sonnet-5-6 (8.1) |

## A third scorer

Gemini 4 Neon scored the same five runs later, on high effort through Antigravity CLI. No Gemini model built or
reviewed a variant here. The averages above are left as they were, without its scores.

| Variant | Astra | Fable | Neon | All three |
| --- | --- | --- | --- | --- |
| opus-5-6 | 8.84 | 8.40 | 8.98 | 8.74 |
| fable | 8.76 | 8.48 | 8.80 | 8.68 |
| sol | 9.00 | 8.04 | 8.82 | 8.62 |
| sonnet-5-5 | 8.66 | 8.30 | 8.78 | 8.58 |
| sonnet-5-6 | 8.66 | 8.10 | 8.26 | 8.34 |
| astra | 8.78 | 7.68 | 8.28 | 8.25 |
| opus-5-5 | 8.38 | 7.62 | 7.98 | 7.99 |

How much higher the mean of the two OpenAI variants is than that of the five Claude variants:

| Scorer | `r1` | `r2` | `r3` | `r4` | `r5` | Mean |
| --- | --- | --- | --- | --- | --- | --- |
| Astra | 0.21 | 0.39 | -0.36 | 0.66 | 0.25 | 0.23 |
| Fable | -0.14 | -0.10 | -0.81 | 0.22 | -0.77 | -0.32 |
| Neon | -0.22 | 0.61 | -0.37 | 0.41 | -0.48 | -0.01 |

* Neon lies between the two on the OpenAI models, and gives them on average the same as the Claude variants
* With its scores the order stays the same, and opus-5-6 comes before fable, with which it shared the first place
* The criterion on the conventions of the code around the change may favor the Claude variants, for the reason given in
  [the results of 0054](../../0054/without-neon/README.md#a-third-scorer). The OpenAI variants score lower on it: by 1.7
  points with Fable, 1.2 with Neon and 0.1 with Astra

## The variants

Every implementer ran on medium effort.

| Variant | Implementer | Harness |
| --- | --- | --- |
| sol | GPT-6.2 Sol | OpenCode |
| astra | GPT-6.3 Astra | OpenCode |
| sonnet-5-5 | Claude Sonnet 5.5 | Claude Code |
| sonnet-5-6 | Claude Sonnet 5.6 | Claude Code |
| opus-5-5 | Claude Opus 5.5 | Claude Code |
| opus-5-6 | Claude Opus 5.6 | Claude Code |
| fable | Claude Fable 5.2 | Claude Code |

Every variant was reviewed by the same two models on high effort, in up to two rounds each: GPT-6.2 Sol through OpenCode
and Claude Opus 5.5 through Claude Code. The order differs, so that each reviews the work of its own family last. The
runs are set up in [`set-without-neon-r1.json`](../../../set-without-neon-r1.json) to
[`set-without-neon-r5.json`](../../../set-without-neon-r5.json), which differ in the names of the variants alone. The
reports name them `set-r1.json` to `set-r5.json`, as they were called during the runs.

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
node variants/average-scores.mjs variants/results/0049/without-neon/r{1,2,3,4,5}-astra.json
```

## Limits of the test

* It is one bug fix in one project, run five times. Another kind of work may give another order
* A score is partly relative to the best variant of its run, and Fable is stricter than Astra, so compare the order
  before the scores
* The scorers did not know which model built which variant, but Astra and Fable also took part as implementers
* Where an implementer proposed to decline a finding, it was always declined
* The branches and commits that the reports name, the logs and the usage files are not published. Paths in the reports
  that start with `.variants/` are on the developer's machine
