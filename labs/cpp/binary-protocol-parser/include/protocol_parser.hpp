#pragma once
#include <cstddef>
#include <cstdint>
#include <span>
#include <stdexcept>
#include <vector>
struct ParseError : std::runtime_error {
    using std::runtime_error::runtime_error;
};
struct Message {
    std::uint8_t version;
    std::uint8_t type;
    std::vector<std::byte> payload;
};
class ProtocolParser {
  public:
    // Phase 1 TODO: decode version, type, and big-endian payload length.
    // Phase 2 TODO: reject truncated, oversized, and trailing frames.
    // Phase 3 TODO: preserve unknown types while validating versions.
    // Phase 4 TODO: handle boundary-sized untrusted inputs safely.
    explicit ProtocolParser(std::size_t = 65535) {
        throw std::logic_error("Phase 1 TODO: validate payload limit");
    }
    Message parse(std::span<const std::byte>) const {
        throw std::logic_error("Phase 1 TODO: parse frame without out-of-bounds reads");
    }
};
