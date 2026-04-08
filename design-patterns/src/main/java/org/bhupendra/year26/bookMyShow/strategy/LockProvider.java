package org.bhupendra.year26.bookMyShow.strategy;

public interface LockProvider {
    boolean tryLock(String key,String userId,long ttlMs);
    void releaseLock(String key);
    boolean isLockExpired(String key);
    boolean isLockedBy(String key, String userId);
}
