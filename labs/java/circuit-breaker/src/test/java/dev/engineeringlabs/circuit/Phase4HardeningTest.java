package dev.engineeringlabs.circuit;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import org.junit.jupiter.api.*;

@Tag("phase4")
class Phase4HardeningTest {
  @Test
  void snapshotStartsClosed() {
    var s = new CircuitBreaker(2, Duration.ofSeconds(1), new MutableClock()).snapshot();
    assertEquals(CircuitBreaker.State.CLOSED, s.state());
    assertEquals(0, s.consecutiveFailures());
  }

  @Test
  void openSnapshotReportsFailures() {
    var b = new CircuitBreaker(1, Duration.ofSeconds(1), new MutableClock());
    b.recordFailure();
    assertEquals(CircuitBreaker.State.OPEN, b.snapshot().state());
  }

  @Test
  void durationMustBePositive() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new CircuitBreaker(1, Duration.ZERO, new MutableClock()));
  }

  @Test
  void clockIsRequired() {
    assertThrows(
        NullPointerException.class, () -> new CircuitBreaker(1, Duration.ofSeconds(1), null));
  }
}
