"""Append-only key-value store starter."""

from pathlib import Path


class CorruptLogError(ValueError):
    """Raised when recovery encounters invalid committed data."""


class FileStore:
    # Phase 1 TODO: implement the mapping contract in memory.
    # Phase 2 TODO: append durable JSON records and replay them on startup.
    # Phase 3 TODO: distinguish an incomplete tail from corruption.
    # Phase 4 TODO: compact through an atomic temporary-file replacement.
    def __init__(self, path: Path):
        raise NotImplementedError("Phase 1 TODO: initialize path and in-memory state")

    def put(self, key: str, value: str) -> None:
        raise NotImplementedError("Phase 1 TODO: validate and store key/value")

    def get(self, key: str) -> str | None:
        raise NotImplementedError("Phase 1 TODO: return current value or None")

    def delete(self, key: str) -> bool:
        raise NotImplementedError("Phase 1 TODO: delete and report whether key existed")

    def compact(self) -> None:
        raise NotImplementedError("Phase 4 TODO: atomically rewrite only live entries")
