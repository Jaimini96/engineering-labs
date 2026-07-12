package dev.engineeringlabs.circuit;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import org.junit.jupiter.api.*;

@Tag("phase1")
class Phase1StateTest {
  private CircuitBreaker breaker() {
    return new CircuitBreaker(3, Duration.ofSeconds(10), new MutableClock());
  }

  @Test
  void startsClosedAndPermitsCalls() {
    assertTrue(breaker().tryAcquirePermission());
  }

  @Test
  void opensAtThreshold() {
    var b = breaker();
    b.recordFailure();
    b.recordFailure();
    b.recordFailure();
    assertFalse(b.tryAcquirePermission());
  }

  @Test
  void remainsClosedBelowThreshold() {
    var b = breaker();
    b.recordFailure();
    b.recordFailure();
    assertTrue(b.tryAcquirePermission());
  }

  @Test
  void successResetsFailureStreak() {
    var b = breaker();
    b.recordFailure();
    b.recordFailure();
    b.recordSuccess();
    b.recordFailure();
    assertTrue(b.tryAcquirePermission());
  }

  @Test
  void rejectsInvalidConfiguration() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new CircuitBreaker(0, Duration.ofSeconds(1), new MutableClock()));
  }
}
