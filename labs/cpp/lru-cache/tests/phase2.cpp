#include "lru_cache.hpp"
#include <cassert>
int main() {
    LruCache<int, int> c(2);
    c.put(1, 10);
    c.put(2, 20);
    assert(*c.get(1) == 10);
    c.put(3, 30);
    assert(c.get(2) == nullptr);
    assert(*c.get(1) == 10);
    c.put(1, 11);
    assert(*c.get(1) == 11);
    assert(c.erase(3));
    assert(!c.erase(3));
    assert(c.size() == 1);
}
