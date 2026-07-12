#include "file_handle.hpp"
#include <array>
#include <cassert>
#include <filesystem>
#include <fstream>
#include <type_traits>

int main() {
    static_assert(!std::is_copy_constructible_v<FileHandle>);
    static_assert(std::is_nothrow_move_constructible_v<FileHandle>);
    auto path=std::filesystem::temp_directory_path()/"engineering_labs_file_handle_test.bin";
    std::filesystem::remove(path);
    { FileHandle file(path,"wb"); assert(file.is_open()); std::array bytes{std::byte{'O'},std::byte{'K'}}; assert(file.write(bytes)==2); file.flush(); FileHandle moved(std::move(file)); assert(!file.is_open()); assert(moved.is_open()); }
    std::ifstream input(path,std::ios::binary); std::string content((std::istreambuf_iterator<char>(input)),{}); assert(content=="OK"); std::filesystem::remove(path);
    bool failed=false; try { FileHandle missing(path.parent_path()/"missing-dir"/"x","rb"); } catch(const FileError&) { failed=true; } assert(failed);
}
