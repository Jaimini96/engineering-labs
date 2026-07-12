#include "lru_cache.hpp"
#include <cassert>
int main() {
    LruCache<int, int> c(10);
    for (int i = 0; i < 10000; i++)
        c.put(i, i);
    assert(c.size() == 10);
    for (int i = 9990; i < 10000; i++)
        assert(*c.get(i) == i);
    for (int i = 0; i < 9990; i++)
        assert(c.get(i) == nullptr);
    for (int i = 9990; i < 10000; i++)
        assert(c.erase(i));
    assert(c.size() == 0);
}
