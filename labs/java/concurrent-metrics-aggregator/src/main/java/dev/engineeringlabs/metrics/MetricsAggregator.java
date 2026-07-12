package dev.engineeringlabs.metrics;

import java.util.Map;

public final class MetricsAggregator {
  public record Snapshot(long count, long total, long minimum, long maximum) {}

  // Phase 1 TODO: record count and total per metric name.
  // Phase 2 TODO: return immutable min/max snapshots.
  // Phase 3 TODO: avoid lost updates during concurrent recording.
  // Phase 4 TODO: atomically reset selected metrics and validate cardinality.
  public void record(String name, long value) {
    throw new UnsupportedOperationException("Phase 1 TODO: validate and record sample");
  }

  public Snapshot snapshot(String name) {
    throw new UnsupportedOperationException("Phase 2 TODO: return consistent snapshot");
  }

  public Map<String, Snapshot> snapshotAll() {
    throw new UnsupportedOperationException("Phase 2 TODO: copy all metric snapshots");
  }

  public Snapshot reset(String name) {
    throw new UnsupportedOperationException("Phase 4 TODO: remove and return prior snapshot");
  }
}
