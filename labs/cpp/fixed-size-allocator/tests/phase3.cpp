#include "fixed_pool.hpp"
#include <cassert>
#include <new>
struct Tracked {
    static inline int live = 0;
    int value;
    explicit Tracked(int v) : value(v) {
        ++live;
    }
    ~Tracked() {
        --live;
    }
};
int main() {
    FixedPool p(1, sizeof(Tracked), alignof(Tracked));
    void* slot = p.allocate();
    auto* value = new (slot) Tracked(7);
    assert(value->value == 7);
    assert(Tracked::live == 1);
    value->~Tracked();
    p.deallocate(slot);
    assert(Tracked::live == 0);
    assert(p.available() == 1);
}
