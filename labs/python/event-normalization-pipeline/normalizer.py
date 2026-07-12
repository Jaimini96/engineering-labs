"""Event normalization starter."""

from dataclasses import dataclass


@dataclass(frozen=True)
class Issue:
    field: str
    message: str


class NormalizationError(ValueError):
    def __init__(self, issues: list[Issue]):
        self.issues = tuple(issues)
        super().__init__("; ".join(f"{i.field}: {i.message}" for i in issues))


class Normalizer:
    # Phase 1 TODO: produce the canonical event fields.
    # Phase 2 TODO: coerce identifiers, amounts, and timestamps safely.
    # Phase 3 TODO: accumulate all field diagnostics in one error.
    # Phase 4 TODO: isolate batch failures and preserve input order.
    def normalize(self, event: dict) -> dict:
        raise NotImplementedError(
            "Phase 1 TODO: validate required fields and create canonical output"
        )

    def normalize_batch(
        self, events: list[dict]
    ) -> tuple[list[dict], list[tuple[int, tuple[Issue, ...]]]]:
        raise NotImplementedError(
            "Phase 4 TODO: normalize valid events and report indexed failures"
        )
