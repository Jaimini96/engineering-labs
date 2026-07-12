# Guided Implementation

Work one phase at a time. Run the named test class from IntelliJ or the cumulative Make target. Read the first failure, implement the smallest coherent behavior, and rerun before moving on.

## Phase 1 — cache operations

Implement constructor state and `put`, `get`, and `remove`. Start with a map and ignore expiration until Phase 2. The first constructor exception points at the initial TODO.

Done when `Phase1BasicOperationsTest` passes: missing lookup, store/read, overwrite, removal result, and required arguments.

## Phase 2 — time and expiration

Represent each value with an absolute deadline calculated from the injected `Clock`. An entry is expired exactly at its deadline. Update `liveEntryCount` to exclude expired state.

Done when `Phase2ExpirationTest` passes alongside Phase 1.

## Phase 3 — atomic behavior

Make each public operation safe under contention. Pay special attention to read-check-remove and same-key updates; a concurrent map alone does not make a sequence atomic.

Done when all four concurrency tests pass repeatedly without timeouts.

## Phase 4 — cleanup hardening

Ensure observation cleans expired entries without deleting live neighbors. Check behavior with large populations, repeated expired reads, and long TTLs.

Done when `make test-phase-4` passes and you can explain your cleanup cost.
