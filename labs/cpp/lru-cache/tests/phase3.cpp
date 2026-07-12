#include "lru_cache.hpp"
#include <cassert>
#include <memory>
int main() {
    LruCache<int, std::unique_ptr<int>> c(2);
    c.put(1, std::make_unique<int>(7));
    assert(**c.get(1) == 7);
    auto value = std::make_unique<int>(9);
    c.put(2, std::move(value));
    assert(!value);
    assert(**c.get(2) == 9);
    c.put(3, std::make_unique<int>(11));
    assert(c.get(1) == nullptr);
    assert(**c.get(3) == 11);
}
