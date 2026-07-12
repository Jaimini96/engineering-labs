#include "work_queue.hpp"
#include <cassert>
#include <future>
#include <thread>
int main() {
    WorkQueue<int> q(1);
    std::promise<void> started;
    auto ready = started.get_future();
    auto consumer = std::async(std::launch::async, [&] {
        started.set_value();
        return q.wait_pop();
    });
    ready.wait();
    assert(consumer.wait_for(std::chrono::milliseconds(0)) == std::future_status::timeout);
    assert(q.push(7));
    assert(consumer.get() == 7);
    assert(q.push(1));
    auto producer = std::async(std::launch::async, [&] { return q.push(2); });
    assert(producer.wait_for(std::chrono::milliseconds(0)) == std::future_status::timeout);
    assert(q.try_pop() == 1);
    assert(producer.get());
    assert(q.try_pop() == 2);
}
