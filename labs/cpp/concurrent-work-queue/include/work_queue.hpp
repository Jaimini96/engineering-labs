#pragma once
#include <cstddef>
#include <optional>
#include <stdexcept>
template <class T> class WorkQueue {
  public:
    // Phase 1 TODO: implement bounded FIFO try-push and try-pop.
    // Phase 2 TODO: block wait-pop and push without busy waiting.
    // Phase 3 TODO: close, wake waiters, and drain queued work.
    // Phase 4 TODO: preserve capacity and uniqueness under contention.
    explicit WorkQueue(std::size_t) {
        throw std::logic_error("Phase 1 TODO: validate capacity and initialize state");
    }
    bool try_push(T) {
        throw std::logic_error("Phase 1 TODO: enqueue unless full or closed");
    }
    std::optional<T> try_pop() {
        throw std::logic_error("Phase 1 TODO: pop FIFO head or empty");
    }
    bool push(T) {
        throw std::logic_error("Phase 2 TODO: wait for capacity or closure");
    }
    std::optional<T> wait_pop() {
        throw std::logic_error("Phase 2 TODO: wait for work or closed drain");
    }
    void close() {
        throw std::logic_error("Phase 3 TODO: close and notify every waiter");
    }
    std::size_t size() const {
        return 0;
    }
};
