package dev.engineeringlabs.retry;

import static org.junit.jupiter.api.Assertions.*;

import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase3")
class Phase3ClassificationTest {
  @Test
  void nonRetryableEscapesImmediately() {
    var calls = new AtomicInteger();
    var p = new RetryPolicy(3, Duration.ZERO, Duration.ZERO, e -> false, d -> {}, () -> 0);
    assertThrows(
        IllegalArgumentException.class,
        () ->
            p.execute(
                () -> {
                  calls.incrementAndGet();
                  throw new IllegalArgumentException();
                }));
    assertEquals(1, calls.get());
  }

  @Test
  void predicateReceivesFailure() {
    var seen = new ArrayList<Class<?>>();
    var p =
        new RetryPolicy(
            2,
            Duration.ZERO,
            Duration.ZERO,
            e -> {
              seen.add(e.getClass());
              return false;
            },
            d -> {},
            () -> 0);
    assertThrows(
        Exception.class,
        () ->
            p.execute(
                () -> {
                  throw new java.io.IOException();
                }));
    assertEquals(List.of(java.io.IOException.class), seen);
  }

  @Test
  void jitterAdjustsDelay() throws Exception {
    var slept = new ArrayList<Duration>();
    var calls = new AtomicInteger();
    var p =
        new RetryPolicy(
            2, Duration.ofMillis(100), Duration.ofSeconds(1), e -> true, slept::add, () -> 0.5);
    p.execute(
        () -> {
          if (calls.getAndIncrement() == 0) throw new RuntimeException();
          return "ok";
        });
    assertEquals(Duration.ofMillis(150), slept.get(0));
  }

  @Test
  void resultRecordsActualDelays() throws Exception {
    var calls = new AtomicInteger();
    var p =
        new RetryPolicy(
            2, Duration.ofMillis(10), Duration.ofSeconds(1), e -> true, d -> {}, () -> 0);
    var r =
        p.execute(
            () -> {
              if (calls.getAndIncrement() == 0) throw new RuntimeException();
              return "ok";
            });
    assertEquals(List.of(Duration.ofMillis(10)), r.delays());
  }
}
