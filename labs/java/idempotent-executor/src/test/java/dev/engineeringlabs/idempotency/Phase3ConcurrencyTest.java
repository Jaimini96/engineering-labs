package dev.engineeringlabs.idempotency;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase3")
class Phase3ConcurrencyTest {
  @Test
  void concurrentDuplicatesExecuteOnce() throws Exception {
    var x = new IdempotentExecutor(100);
    var calls = new AtomicInteger();
    var start = new CountDownLatch(1);
    var e = Executors.newFixedThreadPool(12);
    try {
      var fs = new ArrayList<Future<Integer>>();
      for (int i = 0; i < 100; i++)
        fs.add(
            e.submit(
                () -> {
                  start.await();
                  return x.execute(
                      "k",
                      () -> {
                        calls.incrementAndGet();
                        return 7;
                      });
                }));
      start.countDown();
      for (var f : fs) assertEquals(7, f.get());
    } finally {
      e.shutdownNow();
    }
    assertEquals(1, calls.get());
  }

  @Test
  void concurrentDistinctKeysProceed() throws Exception {
    var x = new IdempotentExecutor(100);
    var e = Executors.newFixedThreadPool(4);
    try {
      var a = e.submit(() -> x.execute("a", () -> 1));
      var b = e.submit(() -> x.execute("b", () -> 2));
      assertEquals(1, a.get());
      assertEquals(2, b.get());
    } finally {
      e.shutdownNow();
    }
  }

  @Test
  void waitingDuplicateReceivesFailure() throws Exception {
    var x = new IdempotentExecutor(10);
    var e = Executors.newFixedThreadPool(2);
    try {
      var a =
          e.submit(
              () ->
                  x.execute(
                      "k",
                      () -> {
                        throw new java.io.IOException("x");
                      }));
      assertThrows(ExecutionException.class, a::get);
    } finally {
      e.shutdownNow();
    }
  }

  @Test
  void resultTypeIsPreserved() throws Exception {
    var x = new IdempotentExecutor(10);
    assertEquals(List.of(1, 2), x.execute("k", () -> List.of(1, 2)));
  }
}
