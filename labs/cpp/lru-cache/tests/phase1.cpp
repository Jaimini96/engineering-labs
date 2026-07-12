#include "lru_cache.hpp"
#include <cassert>
#include <string>
int main() {
    bool bad = false;
    try {
        LruCache<int, int> x(0);
    } catch (const std::invalid_argument&) {
        bad = true;
    }
    assert(bad);
    LruCache<int, std::string> c(2);
    assert(c.size() == 0);
    assert(c.get(1) == nullptr);
    c.put(1, "a");
    assert(*c.get(1) == "a");
    c.put(2, "b");
    c.put(3, "c");
    assert(c.get(1) == nullptr);
    assert(c.size() == 2);
}
