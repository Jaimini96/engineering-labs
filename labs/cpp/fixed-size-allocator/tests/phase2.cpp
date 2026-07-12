#include "fixed_pool.hpp"
#include <cassert>
int main() {
    FixedPool p(2, 16, 8);
    auto a = p.allocate();
    auto b = p.allocate();
    p.deallocate(a);
    assert(p.available() == 1);
    auto reused = p.allocate();
    assert(reused == a);
    p.deallocate(b);
    p.deallocate(reused);
    assert(p.available() == 2);
    assert(p.owns(a));
}
