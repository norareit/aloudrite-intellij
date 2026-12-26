# Seven model variants of unit 0054

Seven variants built the same bug fix, [the word after a spoken symbol comes
early](../../../changes/0054-the-word-after-a-spoken-symbol-comes-early/spec.md), in one run. GPT-6.3 Astra scored it,
on high effort, in [`r1-astra`](r1-astra.md).

A later test of the same unit, five runs without Gemini and with Fable and Astra as implementers, is in
[`without-neon`](without-neon/README.md). Its run `r1` is another run than the one here.

Each score is from 0 to 10. Time, tokens and cost include the reviews.

| Variant | Score | Minutes | Million tokens | Cost |
| --- | --- | --- | --- | --- |
| sol | 9.0 | 73 | 35.3 | $9.37 |
| opus-5-6 | 8.8 | 76 | 25.5 | $13.61 |
| sonnet-5-5 | 8.7 | 76 | 30.1 | $10.54 |
| neon-agy | 8.7 | 66 | 29.0 | $10.12 |
| sonnet-5-6 | 8.5 | 69 | 27.3 | $9.78 |
| opus-5-5 | 8.3 | 71 | 33.8 | $14.49 |
| neon-junie | 8.3 | 89 | 27.1 | $12.22 |

* The run is set up in [`set-three-lanes.json`](../../set-three-lanes.json). Gemini 4 Neon reviewed through Junie
* The report was `scores-2026-12-22T224227.106Z` on the developer's machine
