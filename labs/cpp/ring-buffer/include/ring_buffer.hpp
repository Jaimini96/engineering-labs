#pragma once
#include <cstddef>
#include <optional>
#include <stdexcept>
#include <utility>

template <typename T>
class RingBuffer {
public:
    explicit RingBuffer(std::size_t capacity) {
        if (capacity == 0) throw std::invalid_argument("capacity must be positive");
        throw std::logic_error("implement RingBuffer");
    }
    RingBuffer(const RingBuffer&) = delete;
    RingBuffer& operator=(const RingBuffer&) = delete;
    RingBuffer(RingBuffer&&) noexcept = default;
    RingBuffer& operator=(RingBuffer&&) noexcept = default;
    template <typename U> bool try_push(U&& value) { throw std::logic_error("implement try_push"); }
    std::optional<T> try_pop() { throw std::logic_error("implement try_pop"); }
    [[nodiscard]] std::size_t size() const noexcept { return 0; }
    [[nodiscard]] std::size_t capacity() const noexcept { return 0; }
    [[nodiscard]] bool empty() const noexcept { return size() == 0; }
    [[nodiscard]] bool full() const noexcept { return size() == capacity(); }
};
