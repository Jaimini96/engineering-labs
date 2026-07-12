package dev.engineeringlabs.retry;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase4")
class Phase4HardeningTest {
  @Test
  void interruptionIsPropagated() {
    var p =
        new RetryPolicy(
            2,
            Duration.ofSeconds(1),
            Duration.ofSeconds(1),
            e -> true,
            d -> {
              throw new InterruptedException();
            },
            () -> 0);
    assertThrows(
        InterruptedException.class,
        () ->
            p.execute(
                () -> {
                  throw new RuntimeException();
                }));
  }

  @Test
  void negativeDelayIsRejected() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            new RetryPolicy(2, Duration.ofMillis(-1), Duration.ZERO, e -> true, d -> {}, () -> 0));
  }

  @Test
  void maxBelowInitialIsRejected() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            new RetryPolicy(
                2, Duration.ofSeconds(2), Duration.ofSeconds(1), e -> true, d -> {}, () -> 0));
  }

  @Test
  void doesNotSleepAfterFinalFailure() {
    var sleeps = new AtomicInteger();
    var p =
        new RetryPolicy(
            1,
            Duration.ofSeconds(1),
            Duration.ofSeconds(1),
            e -> true,
            d -> sleeps.incrementAndGet(),
            () -> 0);
    assertThrows(
        RuntimeException.class,
        () ->
            p.execute(
                () -> {
                  throw new RuntimeException();
                }));
    assertEquals(0, sleeps.get());
  }
}
