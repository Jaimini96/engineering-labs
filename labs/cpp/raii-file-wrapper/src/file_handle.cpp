#include "file_handle.hpp"

// Phase 1 TODO: open and close the native handle, then implement write and flush.
// Phase 2 TODO: transfer unique ownership in both move operations.
// Phase 3 TODO: preserve errno and include operation context in FileError.
// Phase 4 TODO: handle partial writes explicitly and keep cleanup reliable.
FileHandle::FileHandle(const std::filesystem::path&, std::string_view) {
    throw std::logic_error("Phase 1 TODO: open the path and retain the native handle");
}
FileHandle::~FileHandle() noexcept = default;
FileHandle::FileHandle(FileHandle&&) noexcept = default;
FileHandle& FileHandle::operator=(FileHandle&&) noexcept = default;
std::size_t FileHandle::write(std::span<const std::byte>) {
    throw std::logic_error("Phase 1 TODO: write bytes and report progress");
}
void FileHandle::flush() {
    throw std::logic_error("Phase 1 TODO: flush or raise FileError with system context");
}
bool FileHandle::is_open() const noexcept {
    return false;
}
