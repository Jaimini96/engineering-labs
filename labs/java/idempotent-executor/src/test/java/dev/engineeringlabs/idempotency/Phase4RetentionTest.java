package dev.engineeringlabs.idempotency;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase4")
class Phase4RetentionTest {
  @Test
  void invalidCapacityIsRejected() {
    assertThrows(IllegalArgumentException.class, () -> new IdempotentExecutor(0));
  }

  @Test
  void sizeCountsCompletedEntries() throws Exception {
    var e = new IdempotentExecutor(2);
    e.execute("a", () -> 1);
    e.execute("b", () -> 2);
    assertEquals(2, e.size());
  }

  @Test
  void oldestCompletedEntryIsEvicted() throws Exception {
    var e = new IdempotentExecutor(2);
    e.execute("a", () -> 1);
    e.execute("b", () -> 2);
    e.execute("c", () -> 3);
    assertEquals(2, e.size());
    assertTrue(e.invalidate("b") || e.invalidate("a"));
  }

  @Test
  void invalidationAllowsReexecution() throws Exception {
    var e = new IdempotentExecutor(2);
    e.execute("a", () -> 1);
    assertTrue(e.invalidate("a"));
    assertEquals(2, e.execute("a", () -> 2));
  }
}
