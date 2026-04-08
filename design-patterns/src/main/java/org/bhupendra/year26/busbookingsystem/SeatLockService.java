package org.bhupendra.year26.busbookingsystem;

import java.util.concurrent.ConcurrentHashMap;

/**

 JVM behavior (no fluff)
     Every Java object has an intrinsic monitor lock
     synchronized means:
         Thread must acquire the monitor of this object
         Only ONE thread can execute any synchronized method on that object at a time
         Other threads BLOCK (not spin)

 What this guarantees

     For a single seat object:
         reserve
         Book
         Release

    👉 are mutually exclusive

     This means:
         Thread A is locking seat S1
         Thread B cannot book S1 at the same time
         Thread C cannot release S1 at the same time

     ✅ Perfect correctness

 🚦 Where synchronized starts hurting at scale
     Problem is NOT contention per seat
     Problem is thread blocking

     Let’s imagine scale:
     100,000 concurrent users
        Each request → thread
     With synchronized
         Threads that fail to acquire lock:
             Go into BLOCKED state
             Occupy memory
             Increase context switching
         JVM thread scheduling overhead explodes

 synchronized ensures correctness at object level, but it is a blocking mechanism.
 At scale, blocking threads increase context switching and memory usage.
 For hot paths like seat locking, we prefer lock-free CAS (AtomicReference) or move locking to Redis with TTLs.

 * */

/**

 Seat state protected by Seat object monitor
    Lock map thread-safe
    No global bottleneck

     That gives you:
     ✔️ Correctness
     ✔️ Parallel booking of different seats
     ✔️ No global blocking
 * */
public class SeatLockService {
    private final ConcurrentHashMap<String, SeatLock> locks = new ConcurrentHashMap<>();
    private final long LOCK_TIMEOUT_MS = 10_000; // 10 seconds


    // reserve ONE seat
    public boolean reserveSeat(Seat seat, String userId){
        releaseExpiredLock(seat);
        // try to change seat status from available to locked
        if(seat.tryReserve()){
            locks.put(
              seat.getSeatId(),
              new SeatLock(seat.getSeatId(),userId, System.currentTimeMillis() + LOCK_TIMEOUT_MS)
            );
            return true;
        }
        return false;
    }

    private void releaseExpiredLock(Seat seat) {
        SeatLock seatLock = locks.get(seat.getSeatId());
        if(seatLock != null && seatLock.isExpired()){
            seat.release();
            locks.remove(seat.getSeatId());
        }
    }



    public void releaseSeat(Seat seat) {
        seat.release();
        locks.remove(seat.getSeatId());
    }

    public boolean validateLock(Seat seat, String userId) {
        SeatLock lock = locks.get(seat.getSeatId());
        return lock!=null && !lock.isExpired() && lock.getUserId()==userId && seat.getStatus()==SeatStatus.RESERVED;
    }

    public void markBooked(Seat seat) {
        seat.book();
        locks.remove(seat.getSeatId());
    }
}
