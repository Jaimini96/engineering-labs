#include "file_handle.hpp"
#include "test_support.hpp"
#include <array>
#include <cassert>
int main() {
    auto missing = std::filesystem::temp_directory_path() / "engineering-labs-missing" / "x";
    bool open_failed = false;
    try {
        FileHandle file(missing, "rb");
    } catch (const FileError& e) {
        open_failed = std::string(e.what()).find("open") != std::string::npos;
    }
    assert(open_failed && "phase 3: open errors need operation context");
    auto path = test_path("file_handle_errors.bin");
    FileHandle source(path, "wb");
    FileHandle moved(std::move(source));
    std::array bytes{std::byte{'x'}};
    bool write_failed = false;
    try {
        source.write(bytes);
    } catch (const FileError&) {
        write_failed = true;
    }
    assert(write_failed);
    std::filesystem::remove(path);
}
