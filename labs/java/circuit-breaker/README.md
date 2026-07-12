# Concurrent Circuit Breaker

Protect a latency-sensitive client from repeatedly calling an unhealthy downstream service.

## Learning goals

- Define a precise behavioral contract before optimizing implementation.
- Progress from correctness through edge cases, concurrency or scale, and hardening.
- Use deterministic tests and explicit dependency injection for environmental behavior.
- Explain the production tradeoffs behind the final design.

## Phases

Follow [PHASES.md](PHASES.md) for guided TODOs, expected failures, hints, and completion checks.

1. Closed-state accounting and configuration
2. Open-state deadlines with injected time
3. Atomic half-open probe coordination
4. Contention, overflow, and operational snapshots

## Run and debug

Open this lab directory as its own project. Every phase is a separate IDE-discoverable test file or class. Start with Phase 1, use the gutter play or debug control, and advance only after the cumulative phase command passes.

From a terminal, run `make doctor`, then progress from `make test-phase-1` through `make test-phase-4`.

## Debugging hints

- Write down the state invariant before changing the data structure.
- Prefer injected clocks, schedulers, and collaborators over global environment access.
- Treat every multi-step state change as a possible atomicity boundary.

## Design review

- Which guarantee would become expensive at production scale?
- What observability would reveal incorrect behavior before customers report it?
- How should invalid input, cancellation, and partial progress be represented?
- Which alternative design would you choose under different workload assumptions?

## Production-hardening challenge

Add metrics and a benchmark or stress harness that demonstrates where the design stops scaling.

## Self-review

- [ ] Every phase passes cumulatively.
- [ ] Tests use no network access or real-time sleeping.
- [ ] Invalid inputs and boundary values have explicit behavior.
- [ ] The implementation preserves its invariant under the hardest tested workload.
- [ ] Tradeoffs and complexity are documented.
