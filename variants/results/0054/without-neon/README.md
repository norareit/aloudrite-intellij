# Seven model variants of unit 0054 without Gemini, in five runs

Seven variants built the same bug fix, [the word after a spoken symbol comes
early](../../../../changes/0054-the-word-after-a-spoken-symbol-comes-early/spec.md), from the same spec and commit. The
whole set was run five times, `r1` to `r5`, and each run was scored twice, by GPT-6.3 Astra and by Claude Fable 5.2,
both on high effort. Gemini 4 Neon scored them [later, as a third scorer](#a-third-scorer). These runs are not the run
`r1` of [the earlier results](../README.md), which had other reviewers.

## Results

Each score is the mean of the five runs, from 0 to 10. Time, tokens and cost include the reviews. The cost is what the
tokens cost at API prices.

| Variant | Astra | Fable | Both | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- | --- | --- |
| sonnet-5-6 | 8.38 | 8.24 | 8.31 | 62 | 21.1 | $6.59 |
| opus-5-6 | 8.34 | 8.08 | 8.21 | 53 | 19.9 | $9.40 |
| fable | 8.26 | 8.14 | 8.20 | 58 | 28.2 | $16.09 |
| sonnet-5-5 | 8.16 | 7.98 | 8.07 | 52 | 24.3 | $6.96 |
| opus-5-5 | 8.06 | 8.00 | 8.03 | 65 | 33.7 | $12.84 |
| astra | 8.54 | 7.36 | 7.95 | 43 | 18.1 | $8.87 |
| sol | 8.18 | 6.96 | 7.57 | 46 | 28.0 | $6.94 |

* The first six are within 0.36 of each other, less than the scores of most variants differ between runs, so the test
  names no single winner
* sonnet-5-6 has the highest mean and also the lowest cost. It had the best score of all in `r4` and the lowest of its
  run in `r5`
* Astra and Fable do not agree on the OpenAI models: astra is first with Astra and sixth with Fable, and Astra gives
  both astra and sol 1.2 more than Fable does. For the other variants they differ by less than 0.3
* The tests passed in all 35 builds

### Both scorers in each run

The mean of the two scorers, for each run.

| Variant | `r1` | `r2` | `r3` | `r4` | `r5` |
| --- | --- | --- | --- | --- | --- |
| sonnet-5-6 | 8.35 | 8.25 | 8.55 | 8.90 | 7.50 |
| opus-5-6 | 8.05 | 7.70 | 8.50 | 8.50 | 8.30 |
| fable | 8.30 | 8.15 | 8.40 | 7.65 | 8.50 |
| sonnet-5-5 | 8.40 | 7.15 | 7.85 | 8.35 | 8.60 |
| opus-5-5 | 8.05 | 8.10 | 8.10 | 8.00 | 7.90 |
| astra | 7.80 | 8.00 | 7.75 | 8.25 | 7.95 |
| sol | 7.85 | 7.10 | 7.65 | 7.50 | 7.75 |

### The top three of each run

Variants with the same score share a place.

| Run | Scorer | First | Second | Third |
| --- | --- | --- | --- | --- |
| `r1` | Astra | sol, sonnet-5-6, fable (8.6) | | |
| `r1` | Fable | sonnet-5-5 (8.4) | sonnet-5-6 (8.1) | fable (8.0) |
| `r1` | Neon | sonnet-5-5, opus-5-5 (8.6) | | fable (8.4) |
| `r2` | Astra | astra (8.8) | sonnet-5-6 (8.3) | fable (8.0) |
| `r2` | Fable | opus-5-5, fable (8.3) | | sonnet-5-6 (8.2) |
| `r2` | Neon | fable (8.9) | opus-5-5, opus-5-6 (8.8) | |
| `r3` | Astra | opus-5-6 (8.5) | sonnet-5-6 (8.4) | astra, fable (8.3) |
| `r3` | Fable | sonnet-5-6 (8.7) | opus-5-6, fable (8.5) | |
| `r3` | Neon | sonnet-5-6, fable (8.5) | | sonnet-5-5 (8.3) |
| `r4` | Astra | sonnet-5-6, astra (8.8) | | opus-5-6 (8.5) |
| `r4` | Fable | sonnet-5-6 (9.0) | opus-5-6 (8.5) | sonnet-5-5 (8.3) |
| `r4` | Neon | sonnet-5-6 (9.5) | opus-5-6 (9.0) | sonnet-5-5 (8.3) |
| `r5` | Astra | sonnet-5-5 (8.8) | sol, opus-5-6, fable (8.5) | |
| `r5` | Fable | fable (8.5) | sonnet-5-5 (8.4) | opus-5-6 (8.1) |
| `r5` | Neon | sonnet-5-5 (8.9) | fable (8.8) | opus-5-6 (8.4) |

### Blocking findings left open

Each variant had a fixed number of review rounds, so the last review could end with a blocking finding open.

| Variant | Runs that ended with one open |
| --- | --- |
| astra | `r1`, `r2`, `r3`, `r5` |
| sol | `r1`, `r2` |
| opus-5-5 | `r1`, `r5` |
| sonnet-5-5, sonnet-5-6, opus-5-6, fable | none |

* The one of opus-5-5 in `r5` is not a fault in what the code does. It gives a run of dots as the voice says it, which
  departs from the table of the spec, and does not record that as a decision

## A third scorer

Astra and Fable are models of companies whose models are also among the variants, and they disagree on the OpenAI
models. So Gemini 4 Neon scored the same five runs afterwards, on high effort through Antigravity CLI. No Gemini model
built or reviewed a variant here. The averages above are left as they were, without its scores.

| Variant | Astra | Fable | Neon | All three |
| --- | --- | --- | --- | --- |
| sonnet-5-6 | 8.38 | 8.24 | 8.36 | 8.33 |
| fable | 8.26 | 8.14 | 8.48 | 8.29 |
| opus-5-6 | 8.34 | 8.08 | 8.42 | 8.28 |
| sonnet-5-5 | 8.16 | 7.98 | 8.30 | 8.15 |
| opus-5-5 | 8.06 | 8.00 | 8.26 | 8.11 |
| astra | 8.54 | 7.36 | 7.56 | 7.82 |
| sol | 8.18 | 6.96 | 7.64 | 7.59 |

How much higher the mean of the two OpenAI variants is than that of the five Claude variants:

| Scorer | `r1` | `r2` | `r3` | `r4` | `r5` | Mean |
| --- | --- | --- | --- | --- | --- | --- |
| Astra | 0.07 | 0.43 | -0.13 | 0.17 | 0.06 | 0.12 |
| Fable | -0.88 | -1.07 | -1.03 | -0.98 | -0.68 | -0.93 |
| Neon | -0.59 | -1.10 | -0.86 | -0.76 | -0.51 | -0.76 |

* Neon sides with Fable on the OpenAI models, in the mean of every run. That suggests that Astra was lenient on them
  here rather than that Fable was harsh, but it does not prove it, since two scorers can share a taste. In the five runs
  of [0049](../../0049/without-neon/README.md#a-third-scorer) and
  [0053](../../0053/without-neon/README.md#a-third-scorer) Neon lies between the two
* Its order of the variants was closer to that of Fable in `r1` to `r4`, and to that of Astra in `r5`
* With its scores the order stays the same but for fable and opus-5-6, which change places, 0.01 apart
* The criterion on the conventions of the code around the change may favor the Claude variants, since Claude Opus 5.5
  and Claude Sonnet 5.5 built most of the plugin. The gap is widest there: 3.6 points with Fable, 2.8 with Neon and 0.9
  with Astra. Without that criterion it is -0.56 with Fable, -0.49 with Neon and 0.25 with Astra
* The scoring of `r5` was done twice. The first stopped on a fault of the network before the findings were checked, and
  gave no report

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
node variants/average-scores.mjs variants/results/0054/without-neon/r{1,2,3,4,5}-astra.json
```

## The dots in the spec

The table of the spec says that a dot is said before a letter or a symbol that is said. Read by the letter, `../` holds
two dots that are said, where the voice says one, and `Wait...what` three, where it says none. The spec was kept as it
is for all five runs, so that they stay comparable.

* Some variants followed the table, and others gave the dots as the voice says them, such as fable in `r4` and
  sonnet-5-6 and opus-5-5 in `r5`
* sonnet-5-6 in `r5` was marked down by both scorers for rules on dots that the spec does not hold
* Where a variant proposed to decline a finding on this, or asked about it, the answer was to leave the spec as it is

## Limits of the test

* It is one bug fix in one project, run five times. Another kind of work may give another order
* A score is partly relative to the best variant of its run, and Fable is stricter than Astra, so compare the order
  before the scores
* The scorers did not know which model built which variant, but Astra and Fable also took part as implementers
* Claude Opus 5.6, the model of a variant, ran the series and answered the variants that stopped. Where an implementer
  proposed to decline a finding, it was always declined
* A finding on an unusual digit after `!`, such as `𝟏`, was declined where a variant proposed it. For sol in `r2` and
  astra in `r1` and `r2` it came up in the last review, when nothing could be declined any more, so it stayed open as
  blocking
* sonnet-5-5 in `r5` did not put the speech models in its sandbox, and used a copy that its reviewer had downloaded.
  That copy was gone after a stop, so its last fix and its last two reviews ran without the tests that use the voice
* The branches and commits that the reports name, the logs and the usage files are not published. Paths in the reports
  that start with `.variants/` are on the developer's machine
