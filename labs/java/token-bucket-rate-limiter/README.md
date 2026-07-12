# Token Bucket Rate Limiter

Build the admission-control component used in front of an expensive API. It must allow short bursts, refill continuously, and make correct decisions under contention.

## Learning goals

- Model burst capacity separately from sustained rate.
- Perform fractional refill calculations without accumulating avoidable error.
- Keep admission decisions atomic under concurrency.
- Reason about local versus distributed rate limiting.

## Contract and phases

Follow [PHASES.md](PHASES.md) for implementation TODOs, expected failures, hints, and completion checks.

The bucket starts full. `tryAcquire(n)` consumes all requested permits atomically or consumes none. Capacity and refill rate must be positive, permit requests must be positive, and refill never exceeds capacity.

1. Capacity, validation, and all-or-nothing acquisition.
2. Continuous deterministic refill using the injected clock.
3. Contention safety: successful acquisitions cannot exceed available permits.
4. Numeric hardening: non-finite rates, large values, repeated fractional refills, and long idle periods.

## Run and debug

Open this directory as a Maven project in IntelliJ IDEA, then open the matching `PhaseN...Test` class. Use the gutter controls to run or debug one test at a time. Tests carry `phase1` through `phase4` JUnit tags for tag-based run configurations.

From a terminal, run `make doctor`, then progress from `make test-phase-1` through `make test-phase-4`.

## Debugging hints

- Refill immediately before every observation or mutation.
- Preserve sub-token credit; rounding each refill loses capacity over time.
- Updating the timestamp and token count is one state transition.

## Design review

- What changes when instances must share a global limit?
- Should a backward-moving clock be ignored, rejected, or compensated for?
- When is a leaky bucket or sliding window a better fit?
- Which metrics reveal an incorrectly configured limiter?

## Production-hardening challenge

Add per-tenant buckets with idle eviction and a bounded cardinality strategy.

## Self-review

- [ ] Acquisition is all-or-nothing.
- [ ] Tokens never become negative or exceed capacity.
- [ ] Time is deterministic and fractional refill is retained.
- [ ] Concurrent callers cannot overspend.
- [ ] Operational metrics and distributed limitations are documented.
