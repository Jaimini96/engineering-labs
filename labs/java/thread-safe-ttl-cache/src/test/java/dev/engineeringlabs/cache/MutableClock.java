package dev.engineeringlabs.cache;

import java.time.*;

final class MutableClock extends Clock {
  private Instant instant = Instant.parse("2026-01-01T00:00:00Z");

  void advance(Duration duration) {
    instant = instant.plus(duration);
  }

  public ZoneId getZone() {
    return ZoneOffset.UTC;
  }

  public Clock withZone(ZoneId zone) {
    return this;
  }

  public Instant instant() {
    return instant;
  }
}
