package dev.engineeringlabs.idempotency;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.atomic.*;
import org.junit.jupiter.api.*;

@Tag("phase1")
class Phase1ReuseTest {
  private IdempotentExecutor e() {
    return new IdempotentExecutor(10);
  }

  @Test
  void returnsOperationValue() throws Exception {
    assertEquals("ok", e().execute("k", () -> "ok"));
  }

  @Test
  void sameKeyReusesResult() throws Exception {
    var calls = new AtomicInteger();
    var x = e();
    assertEquals(1, x.execute("k", calls::incrementAndGet));
    assertEquals(1, x.execute("k", calls::incrementAndGet));
  }

  @Test
  void differentKeysExecuteSeparately() throws Exception {
    var calls = new AtomicInteger();
    var x = e();
    x.execute("a", calls::incrementAndGet);
    x.execute("b", calls::incrementAndGet);
    assertEquals(2, calls.get());
  }

  @Test
  void blankKeyIsRejected() {
    assertThrows(IllegalArgumentException.class, () -> e().execute("", () -> 1));
  }

  @Test
  void nullOperationIsRejected() {
    assertThrows(NullPointerException.class, () -> e().execute("k", null));
  }
}
