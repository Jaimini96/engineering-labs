#include "hash_ring.hpp"
#include <cassert>
#include <map>
int main() {
    HashRing ring(64);
    for (int i = 0; i < 5; i++)
        assert(ring.add_node("n" + std::to_string(i)));
    std::map<std::string, int> counts;
    for (int i = 0; i < 10000; i++)
        counts[*ring.locate(std::to_string(i))]++;
    assert(counts.size() == 5);
    for (auto [node, count] : counts)
        assert(count > 500);
    auto before = ring.locate("stable");
    assert(!ring.add_node("n1"));
    assert(ring.locate("stable") == before);
}
