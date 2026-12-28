# Seven model variants of unit 0050, in three runs

Seven variants built the same feature, [read inline code within its
sentence](../../../changes/0050-read-inline-code-within-its-sentence/spec.md), from the same spec, plan and commit. The
whole set was run three times, `r2`, `r3` and `r4`, and each run was scored twice, by GPT-6.3 Astra and by Claude Fable
5.2, both on high effort. Gemini 4 Neon scored them [later, as a third scorer](#a-third-scorer).

## Results

Each score is the mean of the three runs, from 0 to 10. Time, tokens and cost include the reviews. The cost is what the
tokens cost at API prices.

| Variant | Astra | Fable | Both | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- | --- | --- |
| sonnet-5-6 | 8.70 | 8.37 | 8.53 | 58 | 23.7 | $8.66 |
| sol | 8.77 | 8.13 | 8.45 | 44 | 24.2 | $7.16 |
| neon-junie | 8.57 | 8.00 | 8.28 | 50 | 20.2 | $9.47 |
| opus-5-6 | 8.77 | 7.77 | 8.27 | 59 | 19.5 | $9.80 |
| sonnet-5-5 | 7.97 | 7.37 | 7.67 | 53 | 25.0 | $8.50 |
| opus-5-5 | 7.70 | 7.33 | 7.52 | 55 | 29.9 | $12.17 |
| neon-agy | 7.97 | 6.63 | 7.30 | 53 | 26.5 | $10.24 |

* Both scorers put the same four variants on top, in a different order. The differences among those four are smaller
  than those between the runs of one variant, so the test names no single winner
* Sonnet 5.6 scored higher than Sonnet 5.5 in every run with both scorers. Opus 5.6 scored higher than Opus 5.5 on
  average with both, but not in `r2` with Fable
* Gemini 4 Neon scored higher through Junie than through Antigravity in every run with both scorers

### The top three of each run

| Run | Scorer | First | Second | Third |
| --- | --- | --- | --- | --- |
| `r2` | Astra | sol (9.2) | neon-junie (8.9) | opus-5-6 (8.7) |
| `r2` | Fable | neon-junie (8.2) | opus-5-5 (8.1) | sol (8.0) |
| `r2` | Neon | neon-junie (9.0) | sol (8.5) | opus-5-6 (8.3) |
| `r3` | Astra | opus-5-6 (9.1) | sol (8.7) | sonnet-5-6 (8.4) |
| `r3` | Fable | opus-5-6 (8.6) | sonnet-5-6 (8.3) | sol (7.8) |
| `r3` | Neon | sonnet-5-6 (9.2) | opus-5-6 (9.1) | sol (8.8) |
| `r4` | Astra | sonnet-5-6 (9.3) | neon-junie (8.6) | opus-5-6 (8.5) |
| `r4` | Fable | sonnet-5-6 (8.9) | sol (8.6) | neon-junie (8.2) |
| `r4` | Neon | sonnet-5-6 (9.3) | neon-junie (8.6) | opus-5-5 (8.4) |

## A third scorer

Gemini 4 Neon scored the same three runs later, on high effort through Antigravity CLI. It is not a neutral scorer
here: it built two of the variants, and it reviewed all seven. The averages above are left as they were, without its
scores.

| Variant | Astra | Fable | Neon | All three |
| --- | --- | --- | --- | --- |
| sonnet-5-6 | 8.70 | 8.37 | 8.73 | 8.60 |
| sol | 8.77 | 8.13 | 8.27 | 8.39 |
| neon-junie | 8.57 | 8.00 | 8.50 | 8.36 |
| opus-5-6 | 8.77 | 7.77 | 8.40 | 8.31 |
| sonnet-5-5 | 7.97 | 7.37 | 7.83 | 7.72 |
| opus-5-5 | 7.70 | 7.33 | 7.80 | 7.61 |
| neon-agy | 7.97 | 6.63 | 7.40 | 7.33 |

How much higher sol is than the mean of the four Claude variants:

| Scorer | `r2` | `r3` | `r4` | Mean |
| --- | --- | --- | --- | --- |
| Astra | 0.95 | 0.57 | -0.07 | 0.48 |
| Fable | 0.25 | 0.22 | 0.80 | 0.42 |
| Neon | 0.58 | 0.48 | -0.82 | 0.08 |

* With its scores the order stays the same
* Neon did not favor its own variants more than the others did. Compared with the mean of the four Claude variants, it
  gave the two of Neon 0.24 less, where Astra gave them 0.02 less and Fable 0.39 less

## The variants

| Variant | Implementer, on medium effort | Harness |
| --- | --- | --- |
| sol | GPT-6.2 Sol | OpenCode |
| opus-5-6 | Claude Opus 5.6 | Claude Code |
| sonnet-5-6 | Claude Sonnet 5.6 | Claude Code |
| neon-junie | Gemini 4 Neon | Junie |
| sonnet-5-5 | Claude Sonnet 5.5 | Claude Code |
| opus-5-5 | Claude Opus 5.5 | Claude Code |
| neon-agy | Gemini 4 Neon | Antigravity CLI |

Every variant was reviewed by the same three models on high effort, in up to two rounds each: GPT-6.2 Sol through
OpenCode, Claude Opus 5.5 through Claude Code and Gemini 4 Neon through Junie. The order differs, so that Sol, Opus and
Neon each review the work of their own family last. The runs are set up in [`set-r2.json`](../../set-r2.json),
[`set-r3.json`](../../set-r3.json) and [`set-r4.json`](../../set-r4.json).

## The reports

| Run | Astra | Fable | Neon | Astra, code only |
| --- | --- | --- | --- | --- |
| `r2` | [report](r2-astra.md) | [report](r2-fable.md) | [report](r2-neon.md) | [report](r2-astra-code-only.md) |
| `r3` | [report](r3-astra.md) | [report](r3-fable.md) | [report](r3-neon.md) | [report](r3-astra-code-only.md) |
| `r4` | [report](r4-astra.md) | [report](r4-fable.md) | [report](r4-neon.md) | [report](r4-astra-code-only.md) |

* Each report gives the scores with the scorer's reasons, and has a JSON file of the same content beside it
* The three scorings of a run use the same criteria and weights: [`scoring.json`](../../scoring.json),
  [`scoring-fable.json`](../../scoring-fable.json) and [`scoring-neon.json`](../../scoring-neon.json) differ in
  the scorer alone
* The code-only reports hold the same judgements as those of Astra, weighed by
  [`scoring-code-only.json`](../../scoring-code-only.json), which leaves out time, tokens, cost and review rounds

### The pilot, `r1`

`r1` was scored by Astra alone, and is not in the results above. In its reports, `sonnet` and `opus` without a version
are Sonnet 5.5 and Opus 5.5.

| Report | What it is | First |
| --- | --- | --- |
| [`r1-astra`](r1-astra.md) | All seven variants | sol and opus-5-6 (8.8) |
| [`r1-astra-code-only`](r1-astra-code-only.md) | The same scoring, code only | opus-5-6 (9.1) |
| [`r1-astra-first-five`](r1-astra-first-five.md) | An earlier scoring, before the two 5.6 variants were added | sol (9.5) |
| [`r1-astra-false-checks`](r1-astra-false-checks.md) | Not valid: the scoring of `r1-astra` before its checks were corrected. Four test runs had failed on a Gradle lock, not on the code | sonnet-5-6 (8.2) |

### Averages

The averages of one scorer come from this command, run at the root of the project:

```shell
node variants/average-scores.mjs variants/results/0050/r2-astra.json variants/results/0050/r3-astra.json variants/results/0050/r4-astra.json
```

## Limits of the test

* It is one feature in one project, run three times. Another kind of work may give another order
* A score is partly relative to the best variant of its run, and Fable is stricter than Astra, so compare the order
  before the scores
* The scorers did not know which model built which variant, but each comes from a company whose models are among the
  variants
* Where an implementer proposed to decline a finding, the human always agreed
* In `r4`, an outage of the Claude API of 13 minutes counts in the time of opus-5-6. Its total with Astra is the same
  without it
* An earlier run, `r1`, was a pilot and is not in the averages. Its Neon reviews ran through Antigravity instead of
  Junie, and its variants did not run in three lanes
* The branches and commits that the reports name, the logs and the usage files are not published. Paths in the reports
  that start with `.variants/` are on the developer's machine
