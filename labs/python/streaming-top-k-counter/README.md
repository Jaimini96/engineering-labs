# Streaming Top-K Counter

An observability pipeline must continuously identify its most frequent event keys while supporting periodic aggregation across workers.

## Learning goals

- Maintain frequency state behind a small, testable API.
- Define deterministic ranking and snapshot behavior.
- Merge independently accumulated summaries safely.
- Analyze exact versus bounded-memory algorithms.

## Phases

1. Validate inputs, accumulate weighted counts, and return at most `k` results.
2. Make ties deterministic and return snapshots that do not alias internal state.
3. Merge counters and remain correct with high-cardinality input.

## Run and debug

Open this directory in VS Code or PyCharm with Python 3.11 or newer. Use the test explorer or gutter controls in `tests/test_counter.py` to run or debug a phase class or individual test.

From a terminal, run `make doctor` and progress through `make test-phase-1` to `make test-phase-3`.

## Debugging hints

- Define ranking as descending count followed by ascending item value.
- Merging is addition of source counts, not addition of source top-k views.
- Optimize only after writing down the complexity of `add` and `top`.

## Design review

- When is an exact counter operationally unsafe?
- Compare a heap, full sort, Count-Min Sketch, and Space-Saving algorithm.
- How should incompatible `k` values behave during merge?
- What changes if event keys cannot be compared directly?

## Production-hardening challenge

Implement a bounded-memory approximate variant and report a documented error bound alongside every result.

## Self-review

- [ ] Counts and argument validation have explicit semantics.
- [ ] Ranking is deterministic.
- [ ] Returned snapshots cannot mutate internal state.
- [ ] Merge does not alias the source counter.
- [ ] Complexity and memory growth are documented.
