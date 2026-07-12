#include "hash_ring.hpp"
#include <cassert>
#include <set>
int main() {
    HashRing a(32), b(32);
    a.add_node("n1");
    a.add_node("n2");
    b.add_node("n2");
    b.add_node("n1");
    for (int i = 0; i < 100; i++)
        assert(a.locate(std::to_string(i)) == b.locate(std::to_string(i)));
    std::set<std::string> owners;
    for (int i = 0; i < 1000; i++)
        owners.insert(*a.locate(std::to_string(i)));
    assert(owners.size() == 2);
    assert(a.nodes() == std::vector<std::string>({"n1", "n2"}));
}
