package dev.engineeringlabs.ratelimit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase2")
class Phase2RefillTest {
  @Test
  void refillsContinuously() {
    var c = new TestClock();
    var b = new TokenBucket(5, 2, c);
    b.tryAcquire(5);
    c.advance(750);
    assertEquals(1.5, b.availableTokens(), .0001);
  }

  @Test
  void preservesFractionalCredit() {
    var c = new TestClock();
    var b = new TokenBucket(2, 1, c);
    b.tryAcquire(2);
    c.advance(500);
    assertFalse(b.tryAcquire(1));
    c.advance(500);
    assertTrue(b.tryAcquire(1));
  }

  @Test
  void neverExceedsCapacity() {
    var c = new TestClock();
    var b = new TokenBucket(3, 100, c);
    b.tryAcquire(3);
    c.advance(10000);
    assertEquals(3, b.availableTokens(), .0001);
  }

  @Test
  void failedAcquisitionStillAdvancesRefillAccounting() {
    var c = new TestClock();
    var b = new TokenBucket(2, 1, c);
    b.tryAcquire(2);
    c.advance(500);
    assertFalse(b.tryAcquire(1));
    c.advance(500);
    assertTrue(b.tryAcquire(1));
  }

  @Test
  void exactBoundaryAllowsAcquisition() {
    var c = new TestClock();
    var b = new TokenBucket(1, 4, c);
    b.tryAcquire(1);
    c.advance(250);
    assertTrue(b.tryAcquire(1));
  }
}
