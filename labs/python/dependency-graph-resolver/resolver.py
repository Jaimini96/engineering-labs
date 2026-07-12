"""Dependency ordering with actionable cycle diagnostics."""
from collections.abc import Mapping, Sequence


class DependencyCycleError(ValueError):
    def __init__(self, cycle: Sequence[str]):
        self.cycle = tuple(cycle)
        super().__init__("dependency cycle: " + " -> ".join(self.cycle))


def resolve(graph: Mapping[str, Sequence[str]]) -> list[str]:
    """Return a deterministic dependency-first ordering for every node."""
    raise NotImplementedError("Implement dependency resolution")
