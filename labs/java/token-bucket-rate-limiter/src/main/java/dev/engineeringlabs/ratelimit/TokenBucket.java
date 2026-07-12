package dev.engineeringlabs.ratelimit;

import java.time.Clock;

public final class TokenBucket {
  // PHASE 1 TODO: model capacity and all-or-nothing permit consumption.
  // PHASE 2 TODO: retain fractional refill credit using the injected Clock.
  // PHASE 3 TODO: make refill and acquisition one atomic state transition.
  // PHASE 4 TODO: defend numeric invariants for extreme inputs and long idle time.
  public TokenBucket(long capacity, double tokensPerSecond, Clock clock) {
    throw new UnsupportedOperationException(
        "Phase 1 TODO: validate configuration and start the bucket full");
  }

  public boolean tryAcquire(long permits) {
    throw new UnsupportedOperationException("Phase 1 TODO: consume all requested permits or none");
  }

  public double availableTokens() {
    throw new UnsupportedOperationException(
        "Phase 1 TODO: report current tokens; Phase 2 refills first");
  }
}
