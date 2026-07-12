#include "protocol_parser.hpp"
#include <cassert>
int main() {
    ProtocolParser p;
    auto unknown =
        p.parse(std::vector<std::byte>{std::byte{1}, std::byte{255}, std::byte{0}, std::byte{0}});
    assert(unknown.type == 255);
    bool version = false;
    try {
        p.parse(std::vector<std::byte>{std::byte{2}, std::byte{1}, std::byte{0}, std::byte{0}});
    } catch (const ParseError& e) {
        version = std::string(e.what()).find("version") != std::string::npos;
    }
    assert(version);
    assert(unknown.payload.empty());
    assert(unknown.version == 1);
}
