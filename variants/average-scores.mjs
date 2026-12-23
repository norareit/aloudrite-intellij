// Averages the reports of score-variants over the runs of one series.
// usage: node variants/average-scores.mjs <scores-r2.json> <scores-r3.json> ...
import { readFileSync } from 'node:fs'
import { pathToFileURL } from 'node:url'

const RAW_CRITERIA = ['time', 'tokens', 'cost', 'blocking-findings', 'open-findings', 'checks']

const mean = (values) => values.reduce((sum, value) => sum + value, 0) / values.length

export function spread(values) {
  if (values.length < 2) return null
  const average = mean(values)
  return Math.sqrt(values.reduce((sum, value) => sum + (value - average) ** 2, 0) / (values.length - 1))
}

const seriesName = (variantName) => variantName.replace(/-r\d+$/, '')

function scoredVariants(report) {
  return new Map(
    report.variants
      .filter((variant) => typeof variant.total === 'number')
      .map((variant) => [seriesName(variant.name), variant]),
  )
}

function averageRaw(entries, criterion) {
  const values = entries.map((entry) => entry.measured[criterion]?.value).filter((value) => value != null)
  return values.length === 0 ? null : mean(values.map(Number))
}

export function average(reports) {
  const runs = reports.map(scoredVariants)
  const names = [...new Set(reports.flatMap((report) => report.variants.map((variant) => seriesName(variant.name))))]
  const isComplete = (name) => runs.every((run) => run.has(name))
  const complete = names.filter(isComplete)
  // Ranks compare only the variants scored in every run, so that a variant missing from one run shifts no rank.
  const rankIn = (run, name) =>
    1 + complete.filter((other) => run.get(other).total > run.get(name).total).length

  return names
    .map((name) => {
      const entries = runs.filter((run) => run.has(name)).map((run) => run.get(name))
      const totals = entries.map((entry) => entry.total)
      return {
        name,
        complete: isComplete(name),
        totals: runs.map((run) => run.get(name)?.total ?? null),
        mean: totals.length === 0 ? null : mean(totals),
        spread: spread(totals),
        ranks: isComplete(name) ? runs.map((run) => rankIn(run, name)) : null,
        raw: Object.fromEntries(RAW_CRITERIA.map((criterion) => [criterion, averageRaw(entries, criterion)])),
      }
    })
    .sort((left, right) => Number(right.complete) - Number(left.complete) || (right.mean ?? 0) - (left.mean ?? 0))
}

const format = (value, digits) => (value == null ? '-' : value.toFixed(digits))

function table(rows) {
  const lines = [
    '| Variant | Totals per run | Mean | SD | Ranks | Minutes | M tokens | Cost | Blocking | Open | Checks |',
    '|---|---|---|---|---|---|---|---|---|---|---|',
  ]
  for (const { name, totals, mean: average, spread: deviation, ranks, raw } of rows) {
    const cells = [
      name,
      totals.map((total) => format(total, 1)).join(', '),
      format(average, 2),
      format(deviation, 2),
      ranks?.join(', ') ?? '-',
      format(raw.time == null ? null : raw.time / 60, 0),
      format(raw.tokens == null ? null : raw.tokens / 1e6, 1),
      format(raw.cost, 2),
      format(raw['blocking-findings'], 1),
      format(raw['open-findings'], 1),
      format(raw.checks, 2),
    ]
    lines.push(`| ${cells.join(' | ')} |`)
  }
  return lines.join('\n')
}

function main(paths) {
  if (paths.length === 0) {
    console.error('usage: node variants/average-scores.mjs <report.json> ...')
    process.exit(2)
  }
  const rows = average(paths.map((path) => JSON.parse(readFileSync(path, 'utf8'))))
  console.log(table(rows.filter((row) => row.complete)))
  const incomplete = rows.filter((row) => !row.complete)
  if (incomplete.length > 0) console.log(`\nNot scored in every run, so not ranked:\n\n${table(incomplete)}`)
}

if (import.meta.url === pathToFileURL(process.argv[1] ?? '').href) main(process.argv.slice(2))
