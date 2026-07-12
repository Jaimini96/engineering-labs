package dev.engineeringlabs.ratelimit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase1")
class Phase1CapacityTest {
  @Test
  void startsAtCapacity() {
    assertEquals(5, new TokenBucket(5, 1, new TestClock()).availableTokens(), .0001);
  }

  @Test
  void consumesRequestedPermits() {
    var b = new TokenBucket(5, 1, new TestClock());
    assertTrue(b.tryAcquire(2));
    assertEquals(3, b.availableTokens(), .0001);
  }

  @Test
  void rejectionConsumesNothing() {
    var b = new TokenBucket(3, 1, new TestClock());
    assertFalse(b.tryAcquire(4));
    assertEquals(3, b.availableTokens(), .0001);
  }

  @Test
  void validatesConstruction() {
    assertThrows(IllegalArgumentException.class, () -> new TokenBucket(0, 1, new TestClock()));
    assertThrows(IllegalArgumentException.class, () -> new TokenBucket(1, 0, new TestClock()));
    assertThrows(NullPointerException.class, () -> new TokenBucket(1, 1, null));
  }

  @Test
  void validatesPermitRequests() {
    var b = new TokenBucket(2, 1, new TestClock());
    assertThrows(IllegalArgumentException.class, () -> b.tryAcquire(0));
    assertThrows(IllegalArgumentException.class, () -> b.tryAcquire(-1));
  }
}
