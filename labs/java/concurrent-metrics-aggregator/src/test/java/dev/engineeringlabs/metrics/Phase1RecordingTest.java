package dev.engineeringlabs.metrics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase1")
class Phase1RecordingTest {
  @Test
  void missingMetricIsEmpty() {
    var s = new MetricsAggregator().snapshot("x");
    assertEquals(0, s.count());
    assertEquals(0, s.total());
  }

  @Test
  void recordsCount() {
    var m = new MetricsAggregator();
    m.record("latency", 5);
    m.record("latency", 7);
    assertEquals(2, m.snapshot("latency").count());
  }

  @Test
  void recordsTotal() {
    var m = new MetricsAggregator();
    m.record("latency", 5);
    m.record("latency", 7);
    assertEquals(12, m.snapshot("latency").total());
  }

  @Test
  void metricsAreIndependent() {
    var m = new MetricsAggregator();
    m.record("a", 1);
    m.record("b", 2);
    assertEquals(1, m.snapshot("a").total());
    assertEquals(2, m.snapshot("b").total());
  }

  @Test
  void blankNameIsRejected() {
    assertThrows(IllegalArgumentException.class, () -> new MetricsAggregator().record("", 1));
  }
}
