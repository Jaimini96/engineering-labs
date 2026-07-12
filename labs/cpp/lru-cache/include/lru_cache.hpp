#pragma once
#include <cstddef>
#include <optional>
#include <stdexcept>
#include <utility>
template <class K, class V> class LruCache {
  public:
    // Phase 1 TODO: implement bounded lookup and insertion.
    // Phase 2 TODO: promote reads and updates to most-recent position.
    // Phase 3 TODO: support move-only values without accidental copying.
    // Phase 4 TODO: preserve list/index invariants during sustained churn.
    explicit LruCache(std::size_t) {
        throw std::logic_error("Phase 1 TODO: validate capacity and initialize state");
    }
    template <class U> void put(K, U&&) {
        throw std::logic_error("Phase 1 TODO: insert or update and evict LRU");
    }
    V* get(const K&) {
        throw std::logic_error("Phase 1 TODO: find and promote key");
    }
    bool erase(const K&) {
        throw std::logic_error("Phase 2 TODO: erase from index and recency list");
    }
    std::size_t size() const noexcept {
        return 0;
    }
};
