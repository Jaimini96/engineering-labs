#pragma once
#include <cstddef>
#include <optional>
#include <stdexcept>
#include <utility>

template <typename T> class RingBuffer {
  public:
    // Phase 1 TODO: track capacity, logical size, head, and tail.
    // Phase 2 TODO: construct and destroy T only while its slot is occupied.
    // Phase 3 TODO: support move-only and non-default-constructible T.
    // Phase 4 TODO: preserve invariants over repeated wraparound cycles.
    explicit RingBuffer(std::size_t capacity) {
        if (capacity == 0)
            throw std::invalid_argument("capacity must be positive");
        throw std::logic_error("Phase 1 TODO: allocate fixed storage and "
                               "initialize empty-state indices");
    }
    RingBuffer(const RingBuffer&) = delete;
    RingBuffer& operator=(const RingBuffer&) = delete;
    RingBuffer(RingBuffer&&) noexcept = default;
    RingBuffer& operator=(RingBuffer&&) noexcept = default;
    template <typename U> bool try_push(U&&) {
        throw std::logic_error("Phase 1 TODO: insert at the logical tail without "
                               "overwriting a full buffer");
    }
    std::optional<T> try_pop() {
        throw std::logic_error("Phase 1 TODO: remove and return the logical head");
    }
    [[nodiscard]] std::size_t size() const noexcept {
        return 0;
    }
    [[nodiscard]] std::size_t capacity() const noexcept {
        return 0;
    }
    [[nodiscard]] bool empty() const noexcept {
        return size() == 0;
    }
    [[nodiscard]] bool full() const noexcept {
        return size() == capacity();
    }
};
