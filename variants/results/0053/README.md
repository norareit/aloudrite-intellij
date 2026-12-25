# Seven model variants of unit 0053

Seven variants built the same bug fix, [the word highlight runs ahead after
code](../../../changes/0053-the-word-highlight-runs-ahead-after-code/spec.md), in one run. GPT-6.3 Astra scored it, on
high effort, in [`r1-astra`](r1-astra.md).

A later test of the same unit, five runs without Gemini and with Fable and Astra as implementers, is in
[`without-neon`](without-neon/README.md). Its run `r1` is another run than the one here.

Each score is from 0 to 10. Time, tokens and cost include the reviews.

| Variant | Score | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- |
| opus-5-6 | 8.8 | 49 | 16.7 | $7.94 |
| sol | 8.4 | 57 | 31.1 | $8.61 |
| sonnet-5-5 | 8.3 | 58 | 23.2 | $7.03 |
| opus-5-5 | 8.3 | 66 | 30.0 | $12.67 |
| neon-agy | 8.1 | 55 | 23.3 | $8.30 |
| sonnet-5-6 | 8.0 | 57 | 19.8 | $8.23 |
| neon-junie | 8.0 | 83 | 23.1 | $11.47 |

* The run is set up in [`set-seven.json`](../../set-seven.json). Gemini 4 Neon reviewed through Antigravity
* The report was `scores-2026-12-22T121802.260Z` on the developer's machine
