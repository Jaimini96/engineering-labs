package dev.engineeringlabs.queue;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase3")
class Phase3CloseTest {
  @Test
  void closedEmptyTakeReturnsEmpty() throws Exception {
    var q = new BoundedQueue<Integer>(1);
    q.close();
    assertTrue(q.take().isEmpty());
  }

  @Test
  void closeStillAllowsDrain() throws Exception {
    var q = new BoundedQueue<Integer>(1);
    q.put(1);
    q.close();
    assertEquals(1, q.take().orElseThrow());
    assertTrue(q.take().isEmpty());
  }

  @Test
  void offerAfterCloseFails() {
    var q = new BoundedQueue<Integer>(1);
    q.close();
    assertFalse(q.offer(1));
  }

  @Test
  void putAfterCloseFails() {
    var q = new BoundedQueue<Integer>(1);
    q.close();
    assertThrows(IllegalStateException.class, () -> q.put(1));
  }
}
