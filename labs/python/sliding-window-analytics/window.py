"""Sliding-window analytics starter."""

from dataclasses import dataclass


@dataclass(frozen=True)
class Snapshot:
    count: int
    total: float
    minimum: float | None
    maximum: float | None


class SlidingWindow:
    # Phase 1 TODO: define inclusive/exclusive window boundaries.
    # Phase 2 TODO: maintain incremental aggregates during eviction.
    # Phase 3 TODO: reject or correctly order late events.
    # Phase 4 TODO: snapshot large streams with bounded retained state.
    def __init__(self, width: float):
        raise NotImplementedError("Phase 1 TODO: validate width and initialize event state")

    def add(self, timestamp: float, value: float) -> None:
        raise NotImplementedError("Phase 1 TODO: append an event and evict expired events")

    def snapshot(self, now: float) -> Snapshot:
        raise NotImplementedError("Phase 1 TODO: evict at now and return aggregate snapshot")
