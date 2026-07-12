package dev.engineeringlabs.queue;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.*;
import org.junit.jupiter.api.*;

@Tag("phase2")
class Phase2BlockingTest {
  @Test
  void takeWaitsForProducer() throws Exception {
    var q = new BoundedQueue<Integer>(1);
    var e = Executors.newSingleThreadExecutor();
    try {
      var f = e.submit(() -> q.take());
      assertThrows(TimeoutException.class, () -> f.get(30, TimeUnit.MILLISECONDS));
      q.put(7);
      assertEquals(7, f.get(1, TimeUnit.SECONDS).orElseThrow());
    } finally {
      e.shutdownNow();
    }
  }

  @Test
  void putWaitsForSpace() throws Exception {
    var q = new BoundedQueue<Integer>(1);
    q.put(1);
    var e = Executors.newSingleThreadExecutor();
    try {
      var f =
          e.submit(
              () -> {
                q.put(2);
                return null;
              });
      assertThrows(TimeoutException.class, () -> f.get(30, TimeUnit.MILLISECONDS));
      q.take();
      f.get(1, TimeUnit.SECONDS);
      assertEquals(2, q.take().orElseThrow());
    } finally {
      e.shutdownNow();
    }
  }

  @Test
  void pollSignalsWaitingProducer() throws Exception {
    var q = new BoundedQueue<Integer>(1);
    q.put(1);
    var e = Executors.newSingleThreadExecutor();
    try {
      var f =
          e.submit(
              () -> {
                q.put(2);
                return null;
              });
      q.poll();
      f.get(1, TimeUnit.SECONDS);
      assertEquals(2, q.poll().orElseThrow());
    } finally {
      e.shutdownNow();
    }
  }

  @Test
  void offerSignalsWaitingConsumer() throws Exception {
    var q = new BoundedQueue<Integer>(1);
    var e = Executors.newSingleThreadExecutor();
    try {
      var f = e.submit(() -> q.take());
      q.offer(3);
      assertEquals(3, f.get(1, TimeUnit.SECONDS).orElseThrow());
    } finally {
      e.shutdownNow();
    }
  }
}
