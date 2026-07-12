package dev.engineeringlabs.cache;

import java.time.Clock;
import java.time.Duration;
import java.util.Optional;

/** A cache whose expiration semantics are defined by the lab brief. */
public final class TtlCache<K, V> {
    // PHASE 1 TODO: choose storage and implement basic put/get/remove semantics.
    // PHASE 2 TODO: store a deadline with each value and use the injected Clock.
    // PHASE 3 TODO: make compound read/expire/remove operations atomic.
    // PHASE 4 TODO: remove expired state during observations without harming live entries.
    public TtlCache(Clock clock) {
        throw new UnsupportedOperationException("Phase 1 TODO: retain the injected clock and initialize cache state");
    }

    public void put(K key, V value, Duration ttl) {
        throw new UnsupportedOperationException("Phase 1 TODO: validate and store the value; Phase 2 adds its deadline");
    }

    public Optional<V> get(K key) {
        throw new UnsupportedOperationException("Phase 1 TODO: return the stored value; Phase 2 excludes expired entries");
    }

    public boolean remove(K key) {
        throw new UnsupportedOperationException("Phase 1 TODO: remove the key and report whether it existed");
    }

    public int liveEntryCount() {
        throw new UnsupportedOperationException("Phase 2 TODO: count only entries that are live at the injected time");
    }
}
