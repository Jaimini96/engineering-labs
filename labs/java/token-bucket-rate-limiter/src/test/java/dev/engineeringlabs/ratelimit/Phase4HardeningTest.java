package dev.engineeringlabs.ratelimit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase4")
class Phase4HardeningTest {
  @Test
  void rejectsNonFiniteRates() {
    assertThrows(
        IllegalArgumentException.class, () -> new TokenBucket(1, Double.NaN, new TestClock()));
    assertThrows(
        IllegalArgumentException.class,
        () -> new TokenBucket(1, Double.POSITIVE_INFINITY, new TestClock()));
  }

  @Test
  void largePermitRequestDoesNotOverflow() {
    var b = new TokenBucket(Long.MAX_VALUE, 1, new TestClock());
    assertTrue(b.tryAcquire(Long.MAX_VALUE));
    assertEquals(0, b.availableTokens(), .0001);
  }

  @Test
  void repeatedSmallRefillsDoNotLoseCredit() {
    var c = new TestClock();
    var b = new TokenBucket(2, 1, c);
    b.tryAcquire(2);
    for (int i = 0; i < 10; i++) {
      c.advance(100);
      b.availableTokens();
    }
    assertEquals(1, b.availableTokens(), .0001);
  }

  @Test
  void longIdlePeriodSaturatesPredictably() {
    var c = new TestClock();
    var b = new TokenBucket(10, 0.1, c);
    b.tryAcquire(10);
    c.advance(1_000_000);
    assertEquals(10, b.availableTokens(), .0001);
  }
}
