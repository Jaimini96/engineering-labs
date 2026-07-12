"""Dependency ordering with actionable cycle diagnostics."""

from collections.abc import Mapping, Sequence


class DependencyCycleError(ValueError):
    def __init__(self, cycle: Sequence[str]):
        self.cycle = tuple(cycle)
        super().__init__("dependency cycle: " + " -> ".join(self.cycle))


def resolve(graph: Mapping[str, Sequence[str]]) -> list[str]:
    """Return a deterministic dependency-first ordering for every node.

    Phase 1: order declared nodes dependency-first.
    Phase 2 TODO: normalize referenced nodes, duplicate edges, and tie-breaking.
    Phase 3 TODO: raise DependencyCycleError with a closed cycle path.
    Phase 4 TODO: replace recursion with an explicit traversal stack.
    """
    raise NotImplementedError(
        "Phase 1 TODO: build a dependency-first traversal; follow PHASES.md before continuing"
    )
