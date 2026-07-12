#include "ring_buffer.hpp"
#include <cassert>
#include <string>
int main() {
    RingBuffer<int> one(1);
    for (int i = 0; i < 10000; i++) {
        assert(one.try_push(i));
        assert(one.full());
        assert(one.try_pop() == i);
        assert(one.empty());
    }
    RingBuffer<std::string> q(4);
    for (int round = 0; round < 1000; round++) {
        for (int i = 0; i < 4; i++)
            assert(q.try_push(std::to_string(round) + ":" + std::to_string(i)));
        assert(!q.try_push("overflow"));
        for (int i = 0; i < 4; i++)
            assert(q.try_pop() == std::to_string(round) + ":" + std::to_string(i));
    }
    assert(q.size() == 0);
    assert(q.capacity() == 4);
}
