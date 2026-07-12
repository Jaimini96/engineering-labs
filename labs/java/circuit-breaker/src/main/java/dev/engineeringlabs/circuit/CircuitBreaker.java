package dev.engineeringlabs.circuit;

import java.time.Clock;
import java.time.Duration;

public final class CircuitBreaker {
  public enum State {
    CLOSED,
    OPEN,
    HALF_OPEN
  }

  public record Snapshot(State state, int consecutiveFailures, boolean probeInFlight) {}

  // Phase 1 TODO: count consecutive failures and open at the configured threshold.
  // Phase 2 TODO: use the injected clock to transition OPEN to HALF_OPEN.
  // Phase 3 TODO: permit exactly one atomic half-open probe.
  // Phase 4 TODO: preserve invariants under contention and expose immutable snapshots.
  public CircuitBreaker(int failureThreshold, Duration openDuration, Clock clock) {
    throw new UnsupportedOperationException("Phase 1 TODO: validate and initialize closed state");
  }

  public boolean tryAcquirePermission() {
    throw new UnsupportedOperationException("Phase 1 TODO: allow calls while closed");
  }

  public void recordSuccess() {
    throw new UnsupportedOperationException("Phase 1 TODO: reset failures after success");
  }

  public void recordFailure() {
    throw new UnsupportedOperationException(
        "Phase 1 TODO: increment failures and open at threshold");
  }

  public Snapshot snapshot() {
    throw new UnsupportedOperationException("Phase 4 TODO: return a consistent immutable snapshot");
  }
}
