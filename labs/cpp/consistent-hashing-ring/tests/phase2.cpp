#include "hash_ring.hpp"
#include <cassert>
int main() {
    HashRing ring;
    ring.add_node("a");
    ring.add_node("b");
    assert(ring.nodes().size() == 2);
    assert(ring.remove_node("a"));
    assert(ring.locate("key") == "b");
    assert(!ring.remove_node("missing"));
    assert(ring.remove_node("b"));
    assert(!ring.locate("key"));
}
