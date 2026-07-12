package dev.engineeringlabs.queue;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.concurrent.*;
import org.junit.jupiter.api.*;

@Tag("phase4")
class Phase4ContentionTest {
  @Test
  void transfersEveryProducedValue() throws Exception {
    var q = new BoundedQueue<Integer>(8);
    var e = Executors.newFixedThreadPool(8);
    var seen = ConcurrentHashMap.<Integer>newKeySet();
    try {
      var fs = new ArrayList<Future<?>>();
      for (int p = 0; p < 4; p++) {
        int base = p * 250;
        fs.add(
            e.submit(
                () -> {
                  for (int i = 0; i < 250; i++) q.put(base + i);
                  return null;
                }));
      }
      for (int c = 0; c < 4; c++)
        fs.add(
            e.submit(
                () -> {
                  for (int i = 0; i < 250; i++) seen.add(q.take().orElseThrow());
                  return null;
                }));
      for (var f : fs) f.get(5, TimeUnit.SECONDS);
    } finally {
      e.shutdownNow();
    }
    assertEquals(1000, seen.size());
    assertEquals(0, q.size());
  }

  @Test
  void sizeNeverExceedsCapacity() throws Exception {
    var q = new BoundedQueue<Integer>(3);
    for (int i = 0; i < 3; i++) assertTrue(q.offer(i));
    assertFalse(q.offer(4));
    assertEquals(3, q.size());
  }

  @Test
  void repeatedWraparoundPreservesOrder() {
    var q = new BoundedQueue<Integer>(2);
    for (int i = 0; i < 1000; i++) {
      assertTrue(q.offer(i));
      assertEquals(i, q.poll().orElseThrow());
    }
  }

  @Test
  void closeIsIdempotent() {
    var q = new BoundedQueue<Integer>(1);
    q.close();
    assertDoesNotThrow(q::close);
  }
}
