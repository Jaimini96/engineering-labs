package dev.engineeringlabs.cache;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("phase2")
class Phase2ExpirationTest {
  @Test
  void rejectsZeroAndNegativeTtl() {
    var c = new TtlCache<String, String>(new MutableClock());
    assertThrows(IllegalArgumentException.class, () -> c.put("a", "a", Duration.ZERO));
    assertThrows(IllegalArgumentException.class, () -> c.put("a", "a", Duration.ofNanos(-1)));
  }

  @Test
  void valueLivesUntilButNotAtDeadline() {
    var clock = new MutableClock();
    var c = new TtlCache<String, String>(clock);
    c.put("a", "a", Duration.ofSeconds(10));
    clock.advance(Duration.ofNanos(9_999_999_999L));
    assertTrue(c.get("a").isPresent());
    clock.advance(Duration.ofNanos(1));
    assertTrue(c.get("a").isEmpty());
  }

  @Test
  void entriesExpireIndependently() {
    var clock = new MutableClock();
    var c = new TtlCache<String, String>(clock);
    c.put("short", "s", Duration.ofSeconds(1));
    c.put("long", "l", Duration.ofSeconds(2));
    clock.advance(Duration.ofSeconds(1));
    assertTrue(c.get("short").isEmpty());
    assertEquals("l", c.get("long").orElseThrow());
  }

  @Test
  void overwriteReplacesDeadline() {
    var clock = new MutableClock();
    var c = new TtlCache<String, String>(clock);
    c.put("a", "old", Duration.ofSeconds(2));
    clock.advance(Duration.ofSeconds(1));
    c.put("a", "new", Duration.ofSeconds(2));
    clock.advance(Duration.ofSeconds(1));
    assertEquals("new", c.get("a").orElseThrow());
  }

  @Test
  void liveCountExcludesExpiredEntries() {
    var clock = new MutableClock();
    var c = new TtlCache<String, String>(clock);
    c.put("a", "a", Duration.ofSeconds(1));
    c.put("b", "b", Duration.ofSeconds(2));
    clock.advance(Duration.ofSeconds(1));
    assertEquals(1, c.liveEntryCount());
  }
}
