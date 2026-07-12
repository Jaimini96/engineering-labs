package dev.engineeringlabs.queue;

import java.util.Optional;

public final class BoundedQueue<T> {
  // Phase 1 TODO: implement bounded FIFO offer/poll operations.
  // Phase 2 TODO: block put/take without busy waiting.
  // Phase 3 TODO: define close and interruption semantics.
  // Phase 4 TODO: preserve FIFO and capacity under producer/consumer contention.
  public BoundedQueue(int capacity) {
    throw new UnsupportedOperationException("Phase 1 TODO: validate capacity and initialize state");
  }

  public boolean offer(T value) {
    throw new UnsupportedOperationException("Phase 1 TODO: enqueue unless full");
  }

  public Optional<T> poll() {
    throw new UnsupportedOperationException("Phase 1 TODO: return FIFO head or empty");
  }

  public void put(T value) throws InterruptedException {
    throw new UnsupportedOperationException("Phase 2 TODO: wait for capacity");
  }

  public Optional<T> take() throws InterruptedException {
    throw new UnsupportedOperationException("Phase 2 TODO: wait for data or closure");
  }

  public void close() {
    throw new UnsupportedOperationException("Phase 3 TODO: close and wake all waiters");
  }

  public int size() {
    throw new UnsupportedOperationException("Phase 1 TODO: report a consistent size");
  }
}
