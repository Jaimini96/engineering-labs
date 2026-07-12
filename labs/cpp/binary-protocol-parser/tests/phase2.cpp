#include "protocol_parser.hpp"
#include <cassert>
int main() {
    ProtocolParser p;
    for (std::size_t n = 0; n < 4; n++) {
        std::vector<std::byte> b(n);
        bool failed = false;
        try {
            p.parse(b);
        } catch (const ParseError&) {
            failed = true;
        }
        assert(failed);
    }
    bool short_payload = false;
    try {
        p.parse(std::vector<std::byte>{std::byte{1}, std::byte{1}, std::byte{0}, std::byte{2},
                                       std::byte{1}});
    } catch (const ParseError&) {
        short_payload = true;
    }
    assert(short_payload);
    assert(p.parse(std::vector<std::byte>{std::byte{1}, std::byte{1}, std::byte{0}, std::byte{0}})
               .payload.empty());
}
