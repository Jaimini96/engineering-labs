package dev.engineeringlabs.ratelimit;

import java.time.*;
import java.util.concurrent.atomic.AtomicLong;

final class TestClock extends Clock {
  final AtomicLong millis = new AtomicLong();

  void advance(long ms) {
    millis.addAndGet(ms);
  }

  public ZoneId getZone() {
    return ZoneOffset.UTC;
  }

  public Clock withZone(ZoneId z) {
    return this;
  }

  public Instant instant() {
    return Instant.ofEpochMilli(millis.get());
  }
}
