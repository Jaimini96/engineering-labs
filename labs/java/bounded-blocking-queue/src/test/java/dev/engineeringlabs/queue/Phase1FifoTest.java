package dev.engineeringlabs.queue;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@Tag("phase1")
class Phase1FifoTest {
  @Test
  void startsEmpty() {
    var q = new BoundedQueue<Integer>(2);
    assertEquals(0, q.size());
    assertTrue(q.poll().isEmpty());
  }

  @Test
  void preservesFifo() {
    var q = new BoundedQueue<Integer>(2);
    q.offer(1);
    q.offer(2);
    assertEquals(1, q.poll().orElseThrow());
    assertEquals(2, q.poll().orElseThrow());
  }

  @Test
  void rejectsWhenFull() {
    var q = new BoundedQueue<Integer>(1);
    assertTrue(q.offer(1));
    assertFalse(q.offer(2));
    assertEquals(1, q.size());
  }

  @Test
  void rejectsInvalidCapacity() {
    assertThrows(IllegalArgumentException.class, () -> new BoundedQueue<>(0));
  }

  @Test
  void rejectsNullValues() {
    assertThrows(NullPointerException.class, () -> new BoundedQueue<String>(1).offer(null));
  }
}
