package dev.engineeringlabs.cache;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("phase1")
class Phase1BasicOperationsTest {
  private TtlCache<String, Integer> cache() {
    return new TtlCache<>(new MutableClock());
  }

  @Test
  void missingKeyReturnsEmpty() {
    assertTrue(cache().get("missing").isEmpty());
  }

  @Test
  void storesAndReadsAValue() {
    var c = cache();
    c.put("a", 1, Duration.ofMinutes(1));
    assertEquals(1, c.get("a").orElseThrow());
  }

  @Test
  void overwritesAnExistingValue() {
    var c = cache();
    c.put("a", 1, Duration.ofMinutes(1));
    c.put("a", 2, Duration.ofMinutes(1));
    assertEquals(2, c.get("a").orElseThrow());
  }

  @Test
  void removeReportsWhetherEntryExisted() {
    var c = cache();
    c.put("a", 1, Duration.ofMinutes(1));
    assertTrue(c.remove("a"));
    assertFalse(c.remove("a"));
  }

  @Test
  void validatesRequiredArguments() {
    var c = cache();
    assertThrows(NullPointerException.class, () -> c.put(null, 1, Duration.ofSeconds(1)));
    assertThrows(NullPointerException.class, () -> c.put("a", null, Duration.ofSeconds(1)));
    assertThrows(NullPointerException.class, () -> c.put("a", 1, null));
  }
}
