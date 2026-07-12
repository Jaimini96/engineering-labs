package dev.engineeringlabs.retry;

import java.time.Duration;
import java.util.function.Predicate;

public final class RetryPolicy {
  @FunctionalInterface
  public interface Sleeper {
    void sleep(Duration duration) throws InterruptedException;
  }

  public record Result<T>(T value, int attempts, java.util.List<Duration> delays) {}

  // Phase 1 TODO: enforce attempt bounds and exception classification.
  // Phase 2 TODO: calculate capped exponential delays without overflow.
  // Phase 3 TODO: inject sleeping and deterministic jitter.
  // Phase 4 TODO: honor deadlines and interruption without extra attempts.
  public RetryPolicy(
      int maxAttempts,
      Duration initialDelay,
      Duration maxDelay,
      Predicate<Exception> retryable,
      Sleeper sleeper,
      java.util.function.DoubleSupplier jitter) {
    throw new UnsupportedOperationException("Phase 1 TODO: validate and retain policy");
  }

  public <T> Result<T> execute(java.util.concurrent.Callable<T> task) throws Exception {
    throw new UnsupportedOperationException(
        "Phase 1 TODO: execute until success or terminal failure");
  }
}
