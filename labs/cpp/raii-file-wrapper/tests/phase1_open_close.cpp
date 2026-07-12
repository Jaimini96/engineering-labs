#include "file_handle.hpp"
#include "test_support.hpp"
#include <array>
#include <cassert>
#include <fstream>
int main() {
    auto path = test_path("file_handle_phase1.bin");
    {
        FileHandle file(path, "wb");
        assert(file.is_open() && "phase 1: a successful open must own a handle");
        std::array bytes{std::byte{'O'}, std::byte{'K'}};
        assert(file.write(bytes) == 2);
        file.flush();
    }
    std::ifstream in(path, std::ios::binary);
    std::string content((std::istreambuf_iterator<char>(in)), {});
    assert(content == "OK");
    in.close();
    std::filesystem::remove(path);
}
