#include "file_handle.hpp"
#include "test_support.hpp"
#include <cassert>
#include <type_traits>
int main() {
    static_assert(!std::is_copy_constructible_v<FileHandle>);
    static_assert(!std::is_copy_assignable_v<FileHandle>);
    static_assert(std::is_nothrow_move_constructible_v<FileHandle>);
    static_assert(std::is_nothrow_move_assignable_v<FileHandle>);
    auto a = test_path("file_handle_move_a.bin"), b = test_path("file_handle_move_b.bin");
    FileHandle source(a, "wb");
    FileHandle moved(std::move(source));
    assert(!source.is_open());
    assert(moved.is_open());
    FileHandle target(b, "wb");
    target = std::move(moved);
    assert(!moved.is_open());
    assert(target.is_open());
    std::filesystem::remove(a);
    std::filesystem::remove(b);
}
