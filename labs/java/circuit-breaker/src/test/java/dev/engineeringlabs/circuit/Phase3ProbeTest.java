package dev.engineeringlabs.circuit;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase3")
class Phase3ProbeTest {
  @Test
  void onlyOneHalfOpenProbeWins() throws Exception {
    var c = new MutableClock();
    var b = new CircuitBreaker(1, Duration.ofSeconds(1), c);
    b.recordFailure();
    c.advance(Duration.ofSeconds(1));
    var wins = new AtomicInteger();
    var e = Executors.newFixedThreadPool(12);
    try {
      var fs = new java.util.ArrayList<Future<?>>();
      for (int i = 0; i < 100; i++)
        fs.add(
            e.submit(
                () -> {
                  if (b.tryAcquirePermission()) wins.incrementAndGet();
                }));
      for (var f : fs) f.get();
    } finally {
      e.shutdownNow();
    }
    assertEquals(1, wins.get());
  }

  @Test
  void extraProbeIsDenied() {
    var c = new MutableClock();
    var b = new CircuitBreaker(1, Duration.ofSeconds(1), c);
    b.recordFailure();
    c.advance(Duration.ofSeconds(1));
    assertTrue(b.tryAcquirePermission());
    assertFalse(b.tryAcquirePermission());
  }

  @Test
  void probeSuccessClearsOwnership() {
    var c = new MutableClock();
    var b = new CircuitBreaker(1, Duration.ofSeconds(1), c);
    b.recordFailure();
    c.advance(Duration.ofSeconds(1));
    b.tryAcquirePermission();
    b.recordSuccess();
    assertTrue(b.tryAcquirePermission());
  }

  @Test
  void probeFailureClearsOwnership() {
    var c = new MutableClock();
    var b = new CircuitBreaker(1, Duration.ofSeconds(1), c);
    b.recordFailure();
    c.advance(Duration.ofSeconds(1));
    b.tryAcquirePermission();
    b.recordFailure();
    assertFalse(b.tryAcquirePermission());
  }
}
