# Guided Implementation

Each phase is an independent CMake test executable, visible in CLion and the VS Code CMake testing view. Start in `include/ring_buffer.hpp` at the matching TODO comments.

## Phase 1 — FIFO and wraparound state

Choose fixed-capacity storage and track head plus logical size or an equivalent unambiguous state. A full push returns `false`; an empty pop returns `std::nullopt`.

Done when `phase1_basics` passes.

## Phase 2 — object lifetime

Do not require `T` to be default constructible. Construct it when pushed and destroy it immediately after pop or when the buffer is destroyed.

Done when lifetime counters return to zero and repeated wraparound remains FIFO.

## Phase 3 — ownership types

Forward values into storage, support move-only objects, delete copying, and make buffer moves `noexcept` where the representation permits it.

Done when `phase3_move_only` compiles and passes.

## Phase 4 — hardening

Exercise thousands of full/empty and wraparound cycles. Inspect indices at their boundary transitions with the debugger.

Done when all four CTest entries pass under sanitizers as an optional final check.
