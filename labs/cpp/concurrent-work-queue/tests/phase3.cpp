#include "work_queue.hpp"
#include <cassert>
#include <future>
int main() {
    WorkQueue<int> q(2);
    q.try_push(1);
    q.close();
    assert(!q.try_push(2));
    assert(!q.push(2));
    assert(q.wait_pop() == 1);
    assert(!q.wait_pop());
    q.close();
    WorkQueue<int> waiting(1);
    auto consumer = std::async(std::launch::async, [&] { return waiting.wait_pop(); });
    waiting.close();
    assert(!consumer.get());
}
