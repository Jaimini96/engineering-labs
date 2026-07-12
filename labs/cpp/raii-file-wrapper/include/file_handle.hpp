#pragma once
#include <cstdio>
#include <filesystem>
#include <span>
#include <stdexcept>
#include <string_view>

class FileError : public std::runtime_error {
    using std::runtime_error::runtime_error;
};

class FileHandle {
  public:
    FileHandle(const std::filesystem::path& path, std::string_view mode);
    ~FileHandle() noexcept;
    FileHandle(const FileHandle&) = delete;
    FileHandle& operator=(const FileHandle&) = delete;
    FileHandle(FileHandle&& other) noexcept;
    FileHandle& operator=(FileHandle&& other) noexcept;
    std::size_t write(std::span<const std::byte> bytes);
    void flush();
    [[nodiscard]] bool is_open() const noexcept;

  private:
    [[maybe_unused]] std::FILE* file_ = nullptr;
};
