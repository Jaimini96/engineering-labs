# Guided Implementation

Each phase has one test module. Run a single test from the VS Code/PyCharm gutter, then run the cumulative Make target before advancing.

## Phase 1 — dependency-first order

Implement a traversal that appends a node only after its dependencies. Track completed nodes so shared dependencies appear once.

Done when empty, single-node, chain, transitive, and shared-dependency tests pass.

## Phase 2 — normalize input

Build an internal graph containing referenced-only nodes, deduplicated edges, and sorted traversal choices. Never mutate caller input.

Done when two equivalent inputs produce the same order.

## Phase 3 — cycle diagnostics

Distinguish nodes on the active path from completed nodes. When an active node is reached again, return only the closed cycle through `DependencyCycleError`.

Done when self, disconnected, prefixed, and multi-node cycles report useful paths.

## Phase 4 — scale without recursion

Replace recursive calls with frames on an explicit stack while preserving the same ordering and active-path semantics.

Done when deep and wide graphs pass without changing earlier results.
