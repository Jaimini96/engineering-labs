package dev.engineeringlabs.ratelimit;
import static org.junit.jupiter.api.Assertions.*;
import java.time.*;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.*;
class TokenBucketTest {
 static final class TickClock extends Clock { final AtomicLong millis=new AtomicLong(); void advance(long ms){millis.addAndGet(ms);} public ZoneId getZone(){return ZoneOffset.UTC;} public Clock withZone(ZoneId z){return this;} public Instant instant(){return Instant.ofEpochMilli(millis.get());} }
 @Test @Tag("phase1") void enforcesCapacityAndAtomicRequests(){var c=new TickClock();var b=new TokenBucket(5,1,c);assertTrue(b.tryAcquire(5));assertFalse(b.tryAcquire(1));assertEquals(0,b.availableTokens(),0.0001);assertThrows(IllegalArgumentException.class,()->b.tryAcquire(0));}
 @Test @Tag("phase2") void refillsFractionallyAndNeverExceedsCapacity(){var c=new TickClock();var b=new TokenBucket(5,2,c);assertTrue(b.tryAcquire(5));c.advance(750);assertEquals(1.5,b.availableTokens(),0.0001);assertTrue(b.tryAcquire(1));assertFalse(b.tryAcquire(1));c.advance(10000);assertEquals(5,b.availableTokens(),0.0001);}
 @Test @Tag("phase3") void neverOverspendsDuringContention() throws Exception {var b=new TokenBucket(100,1,new TickClock());var ok=new AtomicLong();var e=java.util.concurrent.Executors.newFixedThreadPool(12);try{var tasks=new java.util.ArrayList<java.util.concurrent.Future<?>>();for(int i=0;i<500;i++)tasks.add(e.submit(()->{if(b.tryAcquire(1))ok.incrementAndGet();}));for(var f:tasks)f.get();}finally{e.shutdownNow();}assertEquals(100,ok.get());}
}
