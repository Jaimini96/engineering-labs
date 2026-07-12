package dev.engineeringlabs.retry;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase1")
class Phase1AttemptsTest {
  private RetryPolicy policy(int n) {
    return new RetryPolicy(n, Duration.ZERO, Duration.ZERO, e -> true, d -> {}, () -> 0);
  }

  @Test
  void returnsFirstSuccess() throws Exception {
    assertEquals("ok", policy(3).execute(() -> "ok").value());
  }

  @Test
  void reportsAttemptCount() throws Exception {
    assertEquals(1, policy(3).execute(() -> "ok").attempts());
  }

  @Test
  void retriesUntilSuccess() throws Exception {
    var calls = new AtomicInteger();
    var r =
        policy(3)
            .execute(
                () -> {
                  if (calls.incrementAndGet() < 3) throw new IllegalStateException();
                  return "ok";
                });
    assertEquals(3, r.attempts());
  }

  @Test
  void stopsAtMaximum() {
    var calls = new AtomicInteger();
    assertThrows(
        IllegalStateException.class,
        () ->
            policy(2)
                .execute(
                    () -> {
                      calls.incrementAndGet();
                      throw new IllegalStateException();
                    }));
    assertEquals(2, calls.get());
  }

  @Test
  void rejectsZeroAttempts() {
    assertThrows(IllegalArgumentException.class, () -> policy(0));
  }
}
