# Thread-Safe TTL Cache

You maintain a service-discovery client that caches endpoint metadata. Entries must expire predictably, while many request threads read and refresh them concurrently.

## Learning goals

- Define precise expiration-boundary semantics.
- Make compound cache operations thread-safe.
- Separate time from behavior by injecting a clock.
- Compare eager and lazy expiration strategies.

## Contract

`put` stores a non-null key and value for a strictly positive TTL. An entry is live before its deadline and expired at its deadline. `get` never returns expired data. `liveEntryCount` counts only live entries. Public operations must remain safe under concurrent access.

## Phases

Follow [PHASES.md](PHASES.md) for implementation TODOs, expected failures, hints, and completion checks.

1. Implement storage, overwrite, lookup, removal, and argument validation.
2. Add deterministic expiration using the injected `Clock`; do not use wall-clock calls directly.
3. Preserve the contract under concurrent reads and writes without serializing unrelated work unnecessarily.
4. Harden cleanup behavior and validate the implementation against larger mixed-expiration populations.

## Run and debug

Open this directory as a Maven project in IntelliJ IDEA. After Maven finishes importing, open the matching `PhaseN...Test` class and use the gutter play/debug button beside an individual test. The `phase1` through `phase4` JUnit tags can also be used in IntelliJ run configurations.

Command-line alternative:

```bash
make doctor
make test-phase-1
make test-phase-2
make test-phase-3
make test-phase-4
```

## Debugging hints

- A thread-safe map does not automatically make a read-check-remove sequence atomic.
- Compute a deadline once when inserting; repeated duration arithmetic creates ambiguous semantics.
- Think about an entry expiring between two statements in `get`.

## Design review

- When would a background reaper be preferable to lazy removal?
- What guarantees would callers need before accepting stale-while-revalidate behavior?
- Compare a single lock, lock striping, and `ConcurrentHashMap` atomic operations.
- How would you cap memory without making expiration and eviction contradict each other?

## Production-hardening challenge

Add maximum capacity, observable hit/miss/expiration counters, and a benchmark that distinguishes read-heavy from write-heavy contention.

## Self-review

- [ ] Time is injected and tests never wait for real time.
- [ ] Expiration at the exact deadline is tested.
- [ ] No compound operation has a check-then-act race.
- [ ] Invalid inputs fail predictably.
- [ ] The concurrency strategy and its tradeoffs are documented.
