package dev.engineeringlabs.circuit;

import java.time.*;

final class MutableClock extends Clock {
  private Instant instant = Instant.EPOCH;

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
