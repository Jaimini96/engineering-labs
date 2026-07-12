#include "protocol_parser.hpp"
#include <cassert>
int main() {
    ProtocolParser p;
    std::vector<std::byte> b{std::byte{1}, std::byte{7},   std::byte{0},
                             std::byte{2}, std::byte{'O'}, std::byte{'K'}};
    auto m = p.parse(b);
    assert(m.version == 1);
    assert(m.type == 7);
    assert(m.payload.size() == 2);
    assert(m.payload[0] == std::byte{'O'});
    assert(m.payload[1] == std::byte{'K'});
}
