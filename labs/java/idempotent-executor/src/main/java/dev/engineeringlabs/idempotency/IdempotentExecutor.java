package dev.engineeringlabs.idempotency;

import java.util.concurrent.Callable;

public final class IdempotentExecutor {
  // Phase 1 TODO: cache successful results by idempotency key.
  // Phase 2 TODO: remove failed executions so callers can retry.
  // Phase 3 TODO: coalesce concurrent duplicates onto one in-flight result.
  // Phase 4 TODO: bound completed state and expose invalidation.
  public IdempotentExecutor(int maxEntries) {
    throw new UnsupportedOperationException("Phase 1 TODO: validate capacity and initialize state");
  }

  public <T> T execute(String key, Callable<T> operation) throws Exception {
    throw new UnsupportedOperationException("Phase 1 TODO: execute once per key");
  }

  public boolean invalidate(String key) {
    throw new UnsupportedOperationException("Phase 4 TODO: remove completed key");
  }

  public int size() {
    throw new UnsupportedOperationException("Phase 4 TODO: report retained completed entries");
  }
}
