package dev.engineeringlabs.cache;

import java.time.Clock;
import java.time.Duration;
import java.util.Optional;

/** A cache whose expiration semantics are defined by the lab brief. */
public final class TtlCache<K, V> {
    public TtlCache(Clock clock) {
        throw new UnsupportedOperationException("Implement the cache");
    }

    public void put(K key, V value, Duration ttl) {
        throw new UnsupportedOperationException("Implement put");
    }

    public Optional<V> get(K key) {
        throw new UnsupportedOperationException("Implement get");
    }

    public boolean remove(K key) {
        throw new UnsupportedOperationException("Implement remove");
    }

    public int liveEntryCount() {
        throw new UnsupportedOperationException("Implement liveEntryCount");
    }
}
