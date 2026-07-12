# Generic Ring Buffer

Implement the bounded queue at the handoff point of a telemetry pipeline. Storage is fixed after construction, ordering is FIFO, and contained objects must have correct lifetimes.

## Learning goals

- Separate allocated storage from constructed objects.
- Handle wraparound without corrupting full/empty state.
- Support move-only and non-default-constructible types.
- Provide clear failure semantics without hidden allocation.

## Phases

Follow [PHASES.md](PHASES.md) for implementation TODOs, expected failures, hints, and completion checks.

1. Capacity, size, FIFO operations, full/empty behavior, and wraparound.
2. Correct construction and destruction of elements in fixed storage.
3. Move-only values and exception-safety analysis.
4. Harden wraparound behavior through repeated full/empty cycles and larger workloads.

## Run and debug

Open this directory as a CMake project in CLion, or in VS Code with C/C++ and CMake Tools installed. Each phase is a separate test executable under `tests/`, so the IDE test view exposes four independently runnable phases. Set breakpoints in the current phase file and `include/ring_buffer.hpp`.

From a terminal, run `make doctor`, then a phased target. The compact executable covers the cumulative public contract; use the phase descriptions to constrain each implementation step.

## Debugging hints

- Head and tail being equal is ambiguous unless size or an extra state bit is tracked.
- `std::vector<T>(capacity)` constructs `capacity` objects and excludes useful types.
- Destroy an object exactly once, immediately after it leaves the occupied range.

## Design review

- Which exception guarantee can `try_push` provide when `T` construction throws?
- When would overwriting the oldest entry be preferable to returning `false`?
- What additional constraints appear in a single-producer/single-consumer lock-free design?
- How do false sharing and cache-line placement affect a concurrent version?

## Production-hardening challenge

Add iterators over the logical FIFO order and verify the implementation with AddressSanitizer and UndefinedBehaviorSanitizer.

## Self-review

- [ ] Wraparound preserves FIFO order.
- [ ] No object is leaked, double-destroyed, or accessed outside its lifetime.
- [ ] Move-only, non-default-constructible values work.
- [ ] Operations allocate no memory after construction.
- [ ] Exception guarantees are documented.
