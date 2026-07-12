#include "ring_buffer.hpp"
#include <cassert>
#include <stdexcept>
#include <string>
int main() {
    bool rejected = false;
    try {
        RingBuffer<int> q(0);
    } catch (const std::invalid_argument&) {
        rejected = true;
    }
    assert(rejected && "phase 1: zero capacity must be rejected");
    RingBuffer<std::string> q(3);
    assert(q.capacity() == 3);
    assert(q.size() == 0);
    assert(q.empty());
    assert(!q.full());
    assert(q.try_push("a"));
    assert(q.try_push("b"));
    assert(q.size() == 2);
    assert(q.try_pop() == "a");
    assert(q.try_pop() == "b");
    assert(!q.try_pop());
    assert(q.try_push("a"));
    assert(q.try_push("b"));
    assert(q.try_push("c"));
    assert(q.full());
    assert(!q.try_push("d"));
}
