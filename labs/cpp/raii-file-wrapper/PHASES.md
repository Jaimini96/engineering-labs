# Guided Implementation

Each phase is a separate CTest executable. Use a debugger breakpoint in `src/file_handle.cpp`, starting at the phase-labeled TODO comments.

## Phase 1 — acquire and release

Open with `std::fopen`, close in the destructor, expose ownership through `is_open`, and implement write and flush. Capture the contract before considering moves.

Done when a scoped wrapper writes `OK` and closes before the file is read.

## Phase 2 — unique ownership

Delete copying. Move construction exchanges the source handle with null; move assignment first closes the destination's current handle and then transfers ownership.

Done when both moved-from objects are observably empty.

## Phase 3 — actionable errors

Capture `errno` immediately after failure and throw `FileError` containing the failed operation and system reason. Define behavior for operations on an empty wrapper.

Done when open and moved-from write failures are distinguishable.

## Phase 4 — production pressure

Handle partial write progress and repeated acquisition/release. Keep destruction `noexcept`; document how callers can observe close-time failures.

Done when the complete suite writes a one-megabyte payload and survives repeated reopen cycles.
