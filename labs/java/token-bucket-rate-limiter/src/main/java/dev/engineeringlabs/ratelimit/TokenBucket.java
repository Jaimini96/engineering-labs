package dev.engineeringlabs.ratelimit;
import java.time.Clock;
public final class TokenBucket {
    public TokenBucket(long capacity, double tokensPerSecond, Clock clock) { throw new UnsupportedOperationException("Implement the bucket"); }
    public boolean tryAcquire(long permits) { throw new UnsupportedOperationException("Implement tryAcquire"); }
    public double availableTokens() { throw new UnsupportedOperationException("Implement availableTokens"); }
}
