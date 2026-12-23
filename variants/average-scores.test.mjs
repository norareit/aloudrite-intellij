import assert from 'node:assert/strict'
import { test } from 'node:test'
import { average, spread } from './average-scores.mjs'

const variant = (name, total, time = 60) => ({ name, total, measured: { time: { value: time }, checks: { value: true } } })

test('joins the runs of a variant and averages its totals and raw values', () => {
  const rows = average([
    { variants: [variant('sol-r2', 8, 100), variant('opus-5-6-r2', 7)] },
    { variants: [variant('sol-r3', 6, 200), variant('opus-5-6-r3', 9)] },
  ])
  assert.deepEqual(rows.map((row) => row.name), ['opus-5-6', 'sol'])
  assert.deepEqual(rows[1].totals, [8, 6])
  assert.equal(rows[1].mean, 7)
  assert.deepEqual(rows[1].ranks, [1, 2])
  assert.equal(rows[1].raw.time, 150)
  assert.equal(rows[1].raw.checks, 1)
  assert.equal(rows[1].raw.cost, null)
})

test('a variant missing from a run is unranked, last, and shifts no rank', () => {
  const rows = average([
    { variants: [variant('sol-r2', 7), variant('neon-agy-r2', 10)] },
    { variants: [variant('sol-r3', 7), { name: 'neon-agy-r3', total: null }] },
  ])
  assert.deepEqual(rows.map((row) => [row.name, row.complete]), [['sol', true], ['neon-agy', false]])
  assert.deepEqual(rows[0].ranks, [1, 1])
  assert.deepEqual(rows[1].totals, [10, null])
  assert.equal(rows[1].ranks, null)
})

test('the spread is the sample standard deviation, and none for one run', () => {
  assert.equal(spread([2, 4, 6]), 2)
  assert.equal(spread([5]), null)
})
