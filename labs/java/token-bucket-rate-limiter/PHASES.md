# Guided Implementation

Run each JUnit phase class from IntelliJ or use the cumulative Make targets. Keep capacity, current tokens, refill rate, clock, and last-refill time as explicit state.

## Phase 1 — admission contract

Validate construction, start full, and make a permit request all-or-nothing. Reject non-positive requests without mutating state.

Done when `Phase1CapacityTest` passes.

## Phase 2 — deterministic refill

Before every observation or acquisition, convert elapsed injected time into fractional tokens and cap the result at capacity. Do not round away partial credit.

Done when Phases 1–2 pass, including exact-boundary acquisition.

## Phase 3 — contention

Treat refill, availability check, and deduction as one atomic transition. Run the concurrency class repeatedly from IntelliJ to look for intermittent failures.

Done when no caller combination can overspend or expose a negative balance.

## Phase 4 — numeric hardening

Reject non-finite rates and preserve invariants for large permits, repeated tiny refills, and long idle intervals.

Done when `make test-phase-4` passes and you can state the numeric precision limits.
