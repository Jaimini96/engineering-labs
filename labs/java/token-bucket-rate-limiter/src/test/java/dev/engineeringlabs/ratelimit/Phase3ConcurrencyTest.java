package dev.engineeringlabs.ratelimit;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.*;

@Tag("phase3")
class Phase3ConcurrencyTest {
  @Test
  void concurrentCallersNeverOverspend() throws Exception {
    var b = new TokenBucket(100, 1, new TestClock());
    assertEquals(100, successes(b, 500, 1));
    assertEquals(0, b.availableTokens(), .0001);
  }

  @Test
  void multiPermitRequestsRemainAtomic() throws Exception {
    var b = new TokenBucket(100, 1, new TestClock());
    assertEquals(20, successes(b, 100, 5));
  }

  @Test
  void rejectedContentionLeavesNoNegativeBalance() throws Exception {
    var b = new TokenBucket(7, 1, new TestClock());
    successes(b, 200, 3);
    assertTrue(b.availableTokens() >= 0);
  }

  @Test
  void observationsAreSafeDuringAcquisition() throws Exception {
    var b = new TokenBucket(1000, 1, new TestClock());
    var e = Executors.newFixedThreadPool(8);
    try {
      var fs = new java.util.ArrayList<Future<?>>();
      for (int i = 0; i < 4; i++)
        fs.add(
            e.submit(
                () -> {
                  for (int n = 0; n < 1000; n++) b.tryAcquire(1);
                }));
      for (int i = 0; i < 4; i++)
        fs.add(
            e.submit(
                () -> {
                  for (int n = 0; n < 1000; n++) assertTrue(b.availableTokens() >= 0);
                }));
      for (var f : fs) f.get(5, TimeUnit.SECONDS);
    } finally {
      e.shutdownNow();
    }
  }

  private int successes(TokenBucket b, int calls, int permits) throws Exception {
    var ok = new AtomicInteger();
    var e = Executors.newFixedThreadPool(12);
    try {
      var fs = new java.util.ArrayList<Future<?>>();
      for (int i = 0; i < calls; i++)
        fs.add(
            e.submit(
                () -> {
                  if (b.tryAcquire(permits)) ok.incrementAndGet();
                }));
      for (var f : fs) f.get(5, TimeUnit.SECONDS);
    } finally {
      e.shutdownNow();
    }
    return ok.get();
  }
}
