#pragma once
#include <cstddef>
#include <stdexcept>
class FixedPool {
  public:
    // Phase 1 TODO: allocate aligned fixed-size slots until exhaustion.
    // Phase 2 TODO: validate deallocation and reuse released slots.
    // Phase 3 TODO: construct and destroy typed objects safely.
    // Phase 4 TODO: reject foreign/double frees and survive sustained churn.
    FixedPool(std::size_t, std::size_t, std::size_t) {
        throw std::logic_error("Phase 1 TODO: validate layout and allocate backing storage");
    }
    void* allocate() {
        throw std::logic_error("Phase 1 TODO: return a free aligned slot or null");
    }
    void deallocate(void*) {
        throw std::logic_error("Phase 2 TODO: validate and release owned slot");
    }
    bool owns(const void*) const noexcept {
        return false;
    }
    std::size_t available() const noexcept {
        return 0;
    }
};
