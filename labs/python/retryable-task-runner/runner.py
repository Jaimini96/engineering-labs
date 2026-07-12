"""Deterministic retry runner starter."""

from collections.abc import Callable
from dataclasses import dataclass


@dataclass(frozen=True)
class RunResult:
    value: object
    attempts: int
    delays: tuple[float, ...]


class RetryExhaustedError(RuntimeError):
    def __init__(self, attempts, last_error):
        self.attempts = attempts
        self.last_error = last_error
        super().__init__(f"failed after {attempts} attempts")


class TaskRunner:
    # Phase 1 TODO: execute with a bounded attempt count.
    # Phase 2 TODO: classify retryable exceptions.
    # Phase 3 TODO: inject backoff sleeping and cancellation.
    # Phase 4 TODO: enforce a monotonic deadline and return history.
    def __init__(
        self,
        max_attempts,
        retry_if=lambda exc: True,
        delay_for=lambda retry: 0,
        sleep=lambda delay: None,
        clock=lambda: 0,
    ):
        raise NotImplementedError("Phase 1 TODO: validate and retain retry policy")

    def run(self, task: Callable[[], object], cancelled=lambda: False, deadline=None) -> RunResult:
        raise NotImplementedError("Phase 1 TODO: execute task until success or exhaustion")
