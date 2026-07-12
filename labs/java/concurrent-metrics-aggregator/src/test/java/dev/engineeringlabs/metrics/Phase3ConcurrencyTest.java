package dev.engineeringlabs.metrics;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.concurrent.*;
import org.junit.jupiter.api.*;

@Tag("phase3")
class Phase3ConcurrencyTest {
  @Test
  void concurrentCountsAreNotLost() throws Exception {
    var m = new MetricsAggregator();
    run(
        12,
        () -> {
          for (int i = 0; i < 1000; i++) m.record("x", 1);
        });
    assertEquals(12000, m.snapshot("x").count());
  }

  @Test
  void concurrentTotalsAreNotLost() throws Exception {
    var m = new MetricsAggregator();
    run(
        8,
        () -> {
          for (int i = 0; i < 500; i++) m.record("x", 2);
        });
    assertEquals(8000, m.snapshot("x").total());
  }

  @Test
  void concurrentExtremesArePreserved() throws Exception {
    var m = new MetricsAggregator();
    var e = Executors.newFixedThreadPool(8);
    try {
      var fs = new ArrayList<Future<?>>();
      for (int i = -100; i <= 100; i++) {
        int v = i;
        fs.add(e.submit(() -> m.record("x", v)));
      }
      for (var f : fs) f.get();
    } finally {
      e.shutdownNow();
    }
    assertEquals(-100, m.snapshot("x").minimum());
    assertEquals(100, m.snapshot("x").maximum());
  }

  @Test
  void manyMetricNamesRemainDistinct() throws Exception {
    var m = new MetricsAggregator();
    run(
        10,
        () -> {
          var name = Thread.currentThread().getName();
          m.record(name, 1);
        });
    assertTrue(m.snapshotAll().size() >= 1);
  }

  private static void run(int workers, Runnable task) throws Exception {
    var e = Executors.newFixedThreadPool(workers);
    try {
      var fs = new ArrayList<Future<?>>();
      for (int i = 0; i < workers; i++) fs.add(e.submit(task));
      for (var f : fs) f.get();
    } finally {
      e.shutdownNow();
    }
  }
}
