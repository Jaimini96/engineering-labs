#include "fixed_pool.hpp"
#include <cassert>
int main() {
    FixedPool p(8, 32, 16);
    int foreign = 0;
    bool rejected = false;
    try {
        p.deallocate(&foreign);
    } catch (const std::invalid_argument&) {
        rejected = true;
    }
    assert(rejected);
    auto slot = p.allocate();
    p.deallocate(slot);
    bool twice = false;
    try {
        p.deallocate(slot);
    } catch (const std::logic_error&) {
        twice = true;
    }
    assert(twice);
    for (int i = 0; i < 10000; i++) {
        auto x = p.allocate();
        assert(x);
        p.deallocate(x);
    }
    assert(p.available() == 8);
}
