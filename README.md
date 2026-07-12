# Engineering Labs

Practice production engineering concepts by implementing focused systems components against an evolving test suite.

Each lab is designed to start quickly: clone the repository, open one lab in your preferred IDE, read its brief, and run a test. Tests are grouped into phases so that the feedback grows with your implementation rather than revealing the complete design at once.

## Lab catalog

| Language | Lab | Focus | Level |
| --- | --- | --- | --- |
| Java | [Thread-Safe TTL Cache](labs/java/thread-safe-ttl-cache) | concurrency, time, cache semantics | Senior |
| Java | [Token Bucket Rate Limiter](labs/java/token-bucket-rate-limiter) | admission control, deterministic time | Mid–Senior |
| Python | [Dependency Graph Resolver](labs/python/dependency-graph-resolver) | graph algorithms, diagnostics | Mid–Senior |
| Python | [Streaming Top-K Counter](labs/python/streaming-top-k-counter) | bounded-memory analytics, ordering | Mid–Senior |
| C++ | [Ring Buffer](labs/cpp/ring-buffer) | object lifetime, generic containers | Senior |
| C++ | [RAII File Wrapper](labs/cpp/raii-file-wrapper) | ownership, move semantics, error handling | Mid–Senior |

## How the labs work

1. Pick one lab and read its learning goals.
2. Open that lab directory as its own project in your IDE.
3. Run or debug the Phase 1 test from the editor gutter or test explorer.
4. Implement only enough to pass the current phase.
5. Continue through the later phases and answer the design questions.
6. Use the self-review checklist before considering the exercise complete.

Starter implementations compile but are intentionally incomplete. A failing test is the beginning of the exercise, not a repository defect.

## Requirements

- Java labs: JDK 21 and Maven 3.9+
- Python labs: Python 3.11+
- C++ labs: CMake 3.19+ and a C++20 compiler

See [IDE_SETUP.md](IDE_SETUP.md) for IntelliJ IDEA, VS Code, CLion, and PyCharm setup. Every lab also includes `make doctor` and phased command-line targets.

## Philosophy

These are implementation labs, not tutorials with the answer embedded. Each exercise emphasizes explicit contracts, deterministic tests, realistic constraints, and engineering tradeoffs. The repository deliberately avoids network services and large dependency graphs so that attention stays on the concept.
