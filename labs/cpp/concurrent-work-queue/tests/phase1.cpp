#include "work_queue.hpp"
#include <cassert>
int main() {
    bool bad = false;
    try {
        WorkQueue<int> q(0);
    } catch (const std::invalid_argument&) {
        bad = true;
    }
    assert(bad);
    WorkQueue<int> q(2);
    assert(q.size() == 0);
    assert(!q.try_pop());
    assert(q.try_push(1));
    assert(q.try_push(2));
    assert(!q.try_push(3));
    assert(q.try_pop() == 1);
    assert(q.try_pop() == 2);
}
