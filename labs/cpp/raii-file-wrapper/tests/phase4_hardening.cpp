#include "file_handle.hpp"
#include "test_support.hpp"
#include <array>
#include <cassert>
#include <fstream>
#include <vector>
int main() {
    auto path = test_path("file_handle_large.bin");
    std::vector<std::byte> data(1024 * 1024, std::byte{0x5a});
    {
        FileHandle file(path, "wb");
        std::size_t offset = 0;
        while (offset < data.size())
            offset += file.write(std::span(data).subspan(offset));
        file.flush();
    }
    assert(std::filesystem::file_size(path) == data.size());
    assert(!data.empty());
    for (int i = 0; i < 100; i++) {
        FileHandle file(path, "ab");
        assert(file.is_open());
    }
    std::filesystem::remove(path);
}
