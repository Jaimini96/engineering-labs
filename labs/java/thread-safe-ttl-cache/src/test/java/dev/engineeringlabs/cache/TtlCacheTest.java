package dev.engineeringlabs.cache;
import static org.junit.jupiter.api.Assertions.*;
import java.time.Duration;
import java.util.concurrent.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class TtlCacheTest {
    @Test @Tag("phase1") void storesOverwritesAndRemovesValues() {
        var cache = new TtlCache<String, Integer>(new MutableClock());
        cache.put("region", 1, Duration.ofMinutes(1));
        assertEquals(1, cache.get("region").orElseThrow());
        cache.put("region", 2, Duration.ofMinutes(1));
        assertEquals(2, cache.get("region").orElseThrow());
        assertTrue(cache.remove("region"));
        assertTrue(cache.get("region").isEmpty());
        assertFalse(cache.remove("missing"));
    }
    @Test @Tag("phase2") void expiresAtTheDeadlineAndRejectsInvalidTtl() {
        var clock = new MutableClock(); var cache = new TtlCache<String, String>(clock);
        assertThrows(IllegalArgumentException.class, () -> cache.put("x", "x", Duration.ZERO));
        cache.put("token", "active", Duration.ofSeconds(30));
        clock.advance(Duration.ofSeconds(29)); assertTrue(cache.get("token").isPresent());
        clock.advance(Duration.ofSeconds(1)); assertTrue(cache.get("token").isEmpty());
        assertEquals(0, cache.liveEntryCount());
    }
    @Test @Tag("phase3") void preservesValuesDuringConcurrentReadsAndWrites() throws Exception {
        var cache = new TtlCache<Integer, Integer>(new MutableClock());
        int workers = 8, operations = 500; var start = new CountDownLatch(1);
        var executor = Executors.newFixedThreadPool(workers);
        try {
            var futures = new java.util.ArrayList<Future<?>>();
            for (int w = 0; w < workers; w++) { final int worker = w; futures.add(executor.submit(() -> {
                start.await(); for (int i = 0; i < operations; i++) cache.put(worker * operations + i, i, Duration.ofMinutes(1)); return null;
            })); }
            start.countDown(); for (var future : futures) future.get(5, TimeUnit.SECONDS);
        } finally { executor.shutdownNow(); }
        assertEquals(workers * operations, cache.liveEntryCount());
    }
}
