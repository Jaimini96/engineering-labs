# Guided Implementation

Use the test explorer to run the current phase module. The tests name the observable behavior; the TODOs in `topk.py` identify the method to change.

## Phase 1 — exact counting

Validate `k` and weights, maintain exact counts, and return no more than `k` entries. A dictionary or `Counter` is sufficient.

Done when the six counting and validation tests pass.

## Phase 2 — ranking contract

Sort by descending count and then ascending item value. Return a new list so later updates cannot alter an earlier snapshot.

Done when ties and cutoff behavior are deterministic.

## Phase 3 — distributed aggregation

Merge every source count, not merely the source's visible top-k result. Do not share mutable state with the source; decide deliberately how self-merge behaves.

Done when all merge cases pass.

## Phase 4 — scale

Keep results exact for high cardinality, large integer weights, repeated updates, and large merges. Record the complexity of `add`, `merge`, and `top`.

Done when `make test-phase-4` passes and your complexity notes are complete.
