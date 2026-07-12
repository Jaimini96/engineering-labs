#include "work_queue.hpp"
#include <cassert>
#include <future>
#include <set>
#include <vector>
int main() {
    WorkQueue<int> q(8);
    std::vector<std::future<void>> producers;
    for (int p = 0; p < 4; p++)
        producers.push_back(std::async(std::launch::async, [&, p] {
            for (int i = 0; i < 250; i++)
                assert(q.push(p * 250 + i));
        }));
    std::set<int> seen;
    for (int i = 0; i < 1000; i++) {
        auto value = q.wait_pop();
        assert(value);
        seen.insert(*value);
        assert(q.size() <= 8);
    }
    for (auto& f : producers)
        f.get();
    assert(seen.size() == 1000);
    assert(q.size() == 0);
}
