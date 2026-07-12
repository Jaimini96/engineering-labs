#pragma once
#include <cstddef>
#include <optional>
#include <stdexcept>
#include <string>
#include <vector>
class HashRing {
  public:
    // Phase 1 TODO: keep tokens sorted and locate clockwise owners.
    // Phase 2 TODO: add and remove every token for a node.
    // Phase 3 TODO: create deterministic virtual nodes.
    // Phase 4 TODO: resolve collisions and expose topology snapshots.
    explicit HashRing(std::size_t = 1) {
        throw std::logic_error("Phase 1 TODO: validate virtual node count");
    }
    bool add_node(std::string) {
        throw std::logic_error("Phase 1 TODO: add sorted node tokens");
    }
    bool remove_node(const std::string&) {
        throw std::logic_error("Phase 2 TODO: remove every node token");
    }
    std::optional<std::string> locate(const std::string&) const {
        throw std::logic_error("Phase 1 TODO: locate clockwise owner with wraparound");
    }
    std::vector<std::string> nodes() const {
        throw std::logic_error("Phase 4 TODO: return unique sorted nodes");
    }
};
