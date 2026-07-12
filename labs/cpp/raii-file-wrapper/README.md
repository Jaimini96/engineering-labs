# RAII File Wrapper

A binary-protocol service needs a small ownership-safe wrapper around the C file API. The wrapper must close on every control path, transfer ownership explicitly, and turn operational failures into useful exceptions.

## Learning goals

- Encode resource ownership with RAII.
- Apply the rule of five to a unique resource.
- Design moved-from state and noexcept operations.
- Preserve useful operating-system error context.

## Phases

Follow [PHASES.md](PHASES.md) for implementation TODOs, expected failures, hints, and completion checks.

1. Open, write, flush, close, and report failures with `FileError`.
2. Delete copying and implement ownership-transferring move operations.
3. Analyze partial writes, destructor constraints, and exception safety.
4. Harden large writes and repeated acquisition/release cycles.

## Run and debug

Open this directory as a CMake project in CLion, or in VS Code with C/C++ and CMake Tools installed. Each phase is a separate test executable under `tests/`; run or debug it from the IDE and place breakpoints in `src/file_handle.cpp` to inspect ownership transfer and cleanup.

From a terminal, run `make doctor`, then the phased targets.

## Debugging hints

- Capture `errno` before calling any operation that might change it.
- Move assignment must release the destination's current resource first.
- A destructor cannot report close failure by throwing safely.

## Design review

- How should close or flush errors be surfaced when destruction cannot throw?
- Is returning a byte count safer than guaranteeing an all-or-error write?
- When should this wrapper expose the native handle?
- Compare a custom class with `std::unique_ptr<FILE, Deleter>`.

## Production-hardening challenge

Add explicit `close`, robust handling of partial writes, and dependency-injected C operations so error paths can be tested deterministically.

## Self-review

- [ ] Every successfully opened handle is closed exactly once.
- [ ] Copying is impossible and moving leaves an empty source.
- [ ] Move operations are `noexcept`.
- [ ] Errors include the operation and underlying system reason.
- [ ] Partial writes and close failures have documented semantics.
