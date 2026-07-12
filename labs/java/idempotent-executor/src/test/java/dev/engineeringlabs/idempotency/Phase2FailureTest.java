package dev.engineeringlabs.idempotency;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase2")
class Phase2FailureTest {
  @Test
  void originalFailureIsPropagated() {
    var e = new IdempotentExecutor(10);
    assertThrows(
        java.io.IOException.class,
        () ->
            e.execute(
                "k",
                () -> {
                  throw new java.io.IOException("x");
                }));
  }

  @Test
  void failureIsNotCached() throws Exception {
    var calls = new AtomicInteger();
    var e = new IdempotentExecutor(10);
    assertThrows(
        Exception.class,
        () ->
            e.execute(
                "k",
                () -> {
                  calls.incrementAndGet();
                  throw new Exception();
                }));
    assertEquals(2, e.execute("k", calls::incrementAndGet));
  }

  @Test
  void failedKeyDoesNotAffectNeighbor() throws Exception {
    var e = new IdempotentExecutor(10);
    assertThrows(
        Exception.class,
        () ->
            e.execute(
                "bad",
                () -> {
                  throw new Exception();
                }));
    assertEquals("ok", e.execute("good", () -> "ok"));
  }

  @Test
  void nullResultCanBeReused() throws Exception {
    var calls = new AtomicInteger();
    var e = new IdempotentExecutor(10);
    e.execute(
        "k",
        () -> {
          calls.incrementAndGet();
          return null;
        });
    e.execute(
        "k",
        () -> {
          calls.incrementAndGet();
          return null;
        });
    assertEquals(1, calls.get());
  }
}
