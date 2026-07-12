#include "fixed_pool.hpp"
#include <cassert>
#include <cstdint>
int main() {
    FixedPool p(3, 32, 16);
    assert(p.available() == 3);
    auto a = p.allocate();
    auto b = p.allocate();
    auto c = p.allocate();
    assert(a && b && c);
    assert(a != b && b != c);
    assert(reinterpret_cast<std::uintptr_t>(a) % 16 == 0);
    assert(p.allocate() == nullptr);
    assert(p.available() == 0);
}
