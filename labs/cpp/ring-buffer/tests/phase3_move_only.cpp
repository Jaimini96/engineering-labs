#include "ring_buffer.hpp"
#include <cassert>
#include <memory>
#include <type_traits>
struct NoDefault {
    explicit NoDefault(int v) : value(v) {
    }
    int value;
};
int main() {
    static_assert(!std::is_copy_constructible_v<RingBuffer<int>>);
    static_assert(std::is_nothrow_move_constructible_v<RingBuffer<int>>);
    RingBuffer<std::unique_ptr<int>> pointers(2);
    assert(pointers.try_push(std::make_unique<int>(42)));
    auto p = pointers.try_pop();
    assert(**p == 42);
    RingBuffer<NoDefault> values(1);
    assert(values.try_push(NoDefault{7}));
    assert(values.try_pop()->value == 7);
    RingBuffer<int> source(2);
    source.try_push(9);
    RingBuffer<int> moved(std::move(source));
    assert(moved.try_pop() == 9);
}
