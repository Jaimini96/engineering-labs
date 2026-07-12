"""Streaming frequency counter with deterministic ranking."""

from collections.abc import Hashable, Iterable


class TopKCounter:
    # Phase 1 TODO: validate k and store exact counts.
    # Phase 2 TODO: define deterministic count/value ordering and snapshots.
    # Phase 3 TODO: merge complete source counts without aliasing.
    # Phase 4 TODO: keep operations correct for large cardinalities and weights.
    def __init__(self, k: int):
        raise NotImplementedError("Phase 1 TODO: validate k and initialize counter state")

    def add(self, item: Hashable, count: int = 1) -> None:
        raise NotImplementedError("Phase 1 TODO: validate and add the weighted count")

    def merge(self, other: "TopKCounter") -> None:
        raise NotImplementedError(
            "Phase 3 TODO: add every source count without sharing mutable state"
        )

    def top(self) -> list[tuple[Hashable, int]]:
        raise NotImplementedError(
            "Phase 1 TODO: return at most k items; Phase 2 makes ties deterministic"
        )

    @classmethod
    def from_items(cls, k: int, items: Iterable[Hashable]) -> "TopKCounter":
        counter = cls(k)
        for item in items:
            counter.add(item)
        return counter
