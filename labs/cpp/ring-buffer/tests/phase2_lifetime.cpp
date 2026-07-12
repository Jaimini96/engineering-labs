#include "ring_buffer.hpp"
#include <cassert>
struct Tracked {
    static inline int live = 0, destructed = 0;
    int value;
    explicit Tracked(int v) : value(v) {
        ++live;
    }
    Tracked(Tracked&& o) noexcept : value(o.value) {
        ++live;
    }
    Tracked(const Tracked&) = delete;
    ~Tracked() {
        --live;
        ++destructed;
    }
};
int main() {
    {
        RingBuffer<Tracked> q(2);
        assert(Tracked::live == 0);
        assert(q.try_push(Tracked{1}));
        assert(q.try_push(Tracked{2}));
        auto first = q.try_pop();
        assert(first->value == 1);
        assert(q.size() == 1);
    }
    assert(Tracked::live == 0 && "phase 2: every constructed value must be destroyed exactly once");
    RingBuffer<int> wrap(3);
    for (int round = 0; round < 100; round++) {
        assert(wrap.try_push(round));
        assert(wrap.try_pop() == round);
    }
    assert(wrap.empty());
}
