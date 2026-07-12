package dev.engineeringlabs.cache;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("phase4")
class Phase4HardeningTest {
  @Test
  void repeatedExpiredReadsRemainEmpty() {
    var clock = new MutableClock();
    var c = new TtlCache<String, String>(clock);
    c.put("a", "a", Duration.ofNanos(1));
    clock.advance(Duration.ofNanos(1));
    for (int i = 0; i < 100; i++) assertTrue(c.get("a").isEmpty());
  }

  @Test
  void cleanupDoesNotRemoveLiveNeighbors() {
    var clock = new MutableClock();
    var c = new TtlCache<Integer, Integer>(clock);
    for (int i = 0; i < 1000; i++) c.put(i, i, Duration.ofSeconds(i % 2 + 1));
    clock.advance(Duration.ofSeconds(1));
    assertEquals(500, c.liveEntryCount());
    for (int i = 1; i < 1000; i += 2) assertEquals(i, c.get(i).orElseThrow());
  }

  @Test
  void veryLargeTtlRemainsUsable() {
    var c = new TtlCache<String, String>(new MutableClock());
    c.put("a", "a", Duration.ofDays(3650));
    assertEquals("a", c.get("a").orElseThrow());
  }

  @Test
  void removingExpiredEntryReturnsFalseAfterObservation() {
    var clock = new MutableClock();
    var c = new TtlCache<String, String>(clock);
    c.put("a", "a", Duration.ofSeconds(1));
    clock.advance(Duration.ofSeconds(1));
    assertTrue(c.get("a").isEmpty());
    assertFalse(c.remove("a"));
  }
}
