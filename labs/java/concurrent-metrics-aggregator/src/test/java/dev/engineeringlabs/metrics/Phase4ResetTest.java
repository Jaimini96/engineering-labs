package dev.engineeringlabs.metrics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase4")
class Phase4ResetTest {
  @Test
  void resetReturnsPriorSnapshot() {
    var m = new MetricsAggregator();
    m.record("x", 3);
    assertEquals(3, m.reset("x").total());
  }

  @Test
  void resetClearsMetric() {
    var m = new MetricsAggregator();
    m.record("x", 3);
    m.reset("x");
    assertEquals(0, m.snapshot("x").count());
  }

  @Test
  void resetMissingIsEmpty() {
    assertEquals(0, new MetricsAggregator().reset("x").count());
  }

  @Test
  void longValuesDoNotNarrow() {
    var m = new MetricsAggregator();
    m.record("x", Integer.MAX_VALUE + 1L);
    assertEquals(Integer.MAX_VALUE + 1L, m.snapshot("x").total());
  }
}
