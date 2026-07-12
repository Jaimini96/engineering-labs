"""Streaming frequency counter with deterministic ranking."""
from collections.abc import Hashable, Iterable


class TopKCounter:
    def __init__(self, k: int):
        raise NotImplementedError("Implement initialization")

    def add(self, item: Hashable, count: int = 1) -> None:
        raise NotImplementedError("Implement add")

    def merge(self, other: "TopKCounter") -> None:
        raise NotImplementedError("Implement merge")

    def top(self) -> list[tuple[Hashable, int]]:
        raise NotImplementedError("Implement top")

    @classmethod
    def from_items(cls, k: int, items: Iterable[Hashable]) -> "TopKCounter":
        counter = cls(k)
        for item in items:
            counter.add(item)
        return counter
