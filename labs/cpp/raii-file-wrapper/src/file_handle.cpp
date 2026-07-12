#include "file_handle.hpp"

FileHandle::FileHandle(const std::filesystem::path&, std::string_view) { throw std::logic_error("implement FileHandle"); }
FileHandle::~FileHandle() noexcept = default;
FileHandle::FileHandle(FileHandle&&) noexcept = default;
FileHandle& FileHandle::operator=(FileHandle&&) noexcept = default;
std::size_t FileHandle::write(std::span<const std::byte>) { throw std::logic_error("implement write"); }
void FileHandle::flush() { throw std::logic_error("implement flush"); }
bool FileHandle::is_open() const noexcept { return false; }
