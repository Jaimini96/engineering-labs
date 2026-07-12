package dev.engineeringlabs.circuit;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import org.junit.jupiter.api.*;

@Tag("phase2")
class Phase2TimingTest {
  private CircuitBreaker open(MutableClock c) {
    var b = new CircuitBreaker(1, Duration.ofSeconds(10), c);
    b.recordFailure();
    return b;
  }

  @Test
  void deniesBeforeDeadline() {
    var c = new MutableClock();
    var b = open(c);
    c.advance(Duration.ofSeconds(9));
    assertFalse(b.tryAcquirePermission());
  }

  @Test
  void permitsProbeAtDeadline() {
    var c = new MutableClock();
    var b = open(c);
    c.advance(Duration.ofSeconds(10));
    assertTrue(b.tryAcquirePermission());
  }

  @Test
  void probeSuccessCloses() {
    var c = new MutableClock();
    var b = open(c);
    c.advance(Duration.ofSeconds(10));
    b.tryAcquirePermission();
    b.recordSuccess();
    assertTrue(b.tryAcquirePermission());
  }

  @Test
  void probeFailureReopensForFullDuration() {
    var c = new MutableClock();
    var b = open(c);
    c.advance(Duration.ofSeconds(10));
    b.tryAcquirePermission();
    b.recordFailure();
    c.advance(Duration.ofSeconds(9));
    assertFalse(b.tryAcquirePermission());
  }
}
