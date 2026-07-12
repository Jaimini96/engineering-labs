# Dependency Graph Resolver

A deployment controller needs a safe, reproducible order for starting services. Invalid configuration must fail with a diagnostic that helps an operator find the cycle.

## Learning goals

- Produce a topological ordering from imperfect input.
- Separate traversal state from output state.
- Return deterministic results when many orders are valid.
- Report actionable cycle paths and handle deep graphs.

## Phases

Follow [PHASES.md](PHASES.md) for implementation TODOs, expected failures, hints, and completion checks.

1. Order declared nodes after their dependencies and deduplicate shared dependencies.
2. Include referenced-only nodes, preserve the input, and make tie-breaking lexicographic.
3. Detect cycles with a closed path and avoid recursion limits on deep graphs.
4. Preserve correctness and determinism across deep, wide, and high-fan-in graphs.

## Run and debug

Open this directory in VS Code or PyCharm with Python 3.11 or newer. Each phase has its own file under `tests/`; use the play/debug control beside a phase class or individual test.

From a terminal, run `make doctor`, followed by each `make test-phase-N` target.

## Debugging hints

- “Seen” alone cannot distinguish completed nodes from nodes on the active path.
- Normalize the graph before traversing it.
- An explicit stack can hold both a node and its next unexplored edge.

## Design review

- How would incremental graph updates change the data structure?
- Is lexicographic stability worth its cost for very large graphs?
- What diagnostic should be returned if several cycles exist?
- How would you parallelize execution after producing the dependency model?

## Production-hardening challenge

Return execution waves: groups of nodes that can safely start concurrently, while preserving deterministic ordering inside each wave.

## Self-review

- [ ] Every dependency precedes its dependant.
- [ ] Inputs are not mutated and referenced-only nodes are retained.
- [ ] Ordering is deterministic.
- [ ] Cycle diagnostics form a valid closed path.
- [ ] Deep valid graphs do not depend on interpreter recursion depth.
