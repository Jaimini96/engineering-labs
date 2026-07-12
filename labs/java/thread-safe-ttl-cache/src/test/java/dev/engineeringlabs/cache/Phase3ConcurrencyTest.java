package dev.engineeringlabs.cache;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.concurrent.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("phase3")
class Phase3ConcurrencyTest {
  @Test
  void concurrentUniqueWritesAreNotLost() throws Exception {
    var c = new TtlCache<Integer, Integer>(new MutableClock());
    run(
        12,
        worker -> {
          for (int i = 0; i < 300; i++) c.put(worker * 300 + i, i, Duration.ofMinutes(1));
        });
    assertEquals(3600, c.liveEntryCount());
  }

  @Test
  void concurrentReadsObserveValidValues() throws Exception {
    var c = new TtlCache<Integer, Integer>(new MutableClock());
    for (int i = 0; i < 100; i++) c.put(i, i, Duration.ofMinutes(1));
    run(
        12,
        w -> {
          for (int i = 0; i < 2000; i++) {
            int key = i % 100;
            assertEquals(key, c.get(key).orElseThrow());
          }
        });
  }

  @Test
  void concurrentRemovalIsReportedExactlyOnce() throws Exception {
    var c = new TtlCache<String, Integer>(new MutableClock());
    c.put("a", 1, Duration.ofMinutes(1));
    var successes = new java.util.concurrent.atomic.AtomicInteger();
    run(
        20,
        w -> {
          if (c.remove("a")) successes.incrementAndGet();
        });
    assertEquals(1, successes.get());
  }

  @Test
  void sameKeyContentionDoesNotCorruptState() throws Exception {
    var c = new TtlCache<String, Integer>(new MutableClock());
    run(
        12,
        w -> {
          for (int i = 0; i < 500; i++) c.put("shared", w, Duration.ofMinutes(1));
        });
    assertTrue(c.get("shared").isPresent());
    assertEquals(1, c.liveEntryCount());
  }

  private static void run(int workers, ThrowingIntConsumer action) throws Exception {
    var start = new CountDownLatch(1);
    var e = Executors.newFixedThreadPool(workers);
    try {
      var fs = new java.util.ArrayList<Future<?>>();
      for (int w = 0; w < workers; w++) {
        int id = w;
        fs.add(
            e.submit(
                () -> {
                  start.await();
                  action.accept(id);
                  return null;
                }));
      }
      start.countDown();
      for (var f : fs) f.get(5, TimeUnit.SECONDS);
    } finally {
      e.shutdownNow();
    }
  }

  interface ThrowingIntConsumer {
    void accept(int value) throws Exception;
  }
}
