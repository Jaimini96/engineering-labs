package dev.engineeringlabs.metrics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase2")
class Phase2SnapshotTest {
  @Test
  void tracksMinimum() {
    var m = new MetricsAggregator();
    m.record("x", 5);
    m.record("x", -2);
    assertEquals(-2, m.snapshot("x").minimum());
  }

  @Test
  void tracksMaximum() {
    var m = new MetricsAggregator();
    m.record("x", 5);
    m.record("x", 9);
    assertEquals(9, m.snapshot("x").maximum());
  }

  @Test
  void emptyMinMaxUseZero() {
    var s = new MetricsAggregator().snapshot("x");
    assertEquals(0, s.minimum());
    assertEquals(0, s.maximum());
  }

  @Test
  void snapshotAllIsDetached() {
    var m = new MetricsAggregator();
    m.record("x", 1);
    var snapshot = m.snapshotAll();
    m.record("x", 2);
    assertEquals(1, snapshot.get("x").count());
  }
}
