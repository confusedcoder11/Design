package org.bhupendra.year26.bookMyShow.strategy;

import java.util.Objects;
import java.util.concurrent.*;

public class InMemoryLockProvider implements LockProvider{
    private static class Lock{
        long expiry;
        String owner;
        Lock(long e,String u){
            this.expiry=e;
            this.owner=u;
        }
    }

    ConcurrentHashMap<String,Lock> locks = new ConcurrentHashMap<>();
    ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public InMemoryLockProvider(){
        scheduler.scheduleAtFixedRate(
                this::sweeper,
                30,
                10,
                TimeUnit.SECONDS
        );
    }

    private void sweeper(){
        long now = System.currentTimeMillis();
        locks.entrySet().removeIf(entry -> entry.getValue().expiry<=now);
    }

    @Override
    public boolean tryLock(String key, String userId, long ttlMs) {
        long now = System.currentTimeMillis();
        Lock lock = new Lock(now+ttlMs,userId);
        return locks.compute(key,(k,v)-> v!=null && v.expiry>now ? v : lock)==lock;
    }

    @Override
    public void releaseLock(String key) {
        locks.remove(key);
    }

    @Override
    public boolean isLockExpired(String key) {
        Lock lock = locks.get(key);
        long now = System.currentTimeMillis();
        return lock==null || lock.expiry<= now;
    }

    @Override
    public boolean isLockedBy(String key, String userId) {
        Lock lock = locks.get(key);
        return Objects.equals(lock.owner, userId);
    }
}
