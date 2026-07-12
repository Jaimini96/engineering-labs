#include "hash_ring.hpp"
#include <cassert>
int main() {
    HashRing ring;
    assert(!ring.locate("x"));
    assert(ring.add_node("a"));
    assert(ring.locate("x") == "a");
    assert(!ring.add_node("a"));
    assert(ring.nodes().size() == 1);
}
