#include "protocol_parser.hpp"
#include <cassert>
int main() {
    ProtocolParser p(4);
    std::vector<std::byte> max{std::byte{1}, std::byte{1}, std::byte{0}, std::byte{4},
                               std::byte{1}, std::byte{2}, std::byte{3}, std::byte{4}};
    assert(p.parse(max).payload.size() == 4);
    bool large = false;
    try {
        p.parse(std::vector<std::byte>{std::byte{1}, std::byte{1}, std::byte{0}, std::byte{5},
                                       std::byte{1}, std::byte{2}, std::byte{3}, std::byte{4},
                                       std::byte{5}});
    } catch (const ParseError&) {
        large = true;
    }
    assert(large);
    bool limit = false;
    try {
        ProtocolParser invalid(0);
    } catch (const std::invalid_argument&) {
        limit = true;
    }
    assert(limit);
    assert(p.parse(max).type == 1);
}
