package dev.engineeringlabs.retry;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase2")
class Phase2DelayTest {
  private java.util.List<Duration> run(Duration initial, Duration max, int failures)
      throws Exception {
    var slept = new ArrayList<Duration>();
    var calls = new AtomicInteger();
    new RetryPolicy(failures + 1, initial, max, e -> true, slept::add, () -> 0)
        .execute(
            () -> {
              if (calls.getAndIncrement() < failures) throw new RuntimeException();
              return "ok";
            });
    return slept;
  }

  @Test
  void firstRetryUsesInitialDelay() throws Exception {
    assertEquals(
        List.of(Duration.ofMillis(10)), run(Duration.ofMillis(10), Duration.ofSeconds(1), 1));
  }

  @Test
  void doublesEachRetry() throws Exception {
    assertEquals(
        List.of(Duration.ofMillis(10), Duration.ofMillis(20), Duration.ofMillis(40)),
        run(Duration.ofMillis(10), Duration.ofSeconds(1), 3));
  }

  @Test
  void capsAtMaximum() throws Exception {
    assertEquals(
        List.of(Duration.ofMillis(10), Duration.ofMillis(15), Duration.ofMillis(15)),
        run(Duration.ofMillis(10), Duration.ofMillis(15), 3));
  }

  @Test
  void successHasNoDelay() throws Exception {
    assertTrue(run(Duration.ofSeconds(1), Duration.ofSeconds(2), 0).isEmpty());
  }
}
