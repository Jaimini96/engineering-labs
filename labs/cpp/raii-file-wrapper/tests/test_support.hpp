#pragma once
#include <filesystem>
inline std::filesystem::path test_path(const char* name) {
    auto p = std::filesystem::temp_directory_path() / name;
    std::filesystem::remove(p);
    return p;
}
