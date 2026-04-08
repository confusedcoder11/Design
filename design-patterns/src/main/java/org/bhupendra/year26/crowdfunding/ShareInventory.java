package org.bhupendra.year26.crowdfunding;

import java.util.concurrent.atomic.AtomicInteger;

public class ShareInventory {
    private final AtomicInteger remainingShares =
            new AtomicInteger(10_000_000);

    /**
     * How it exits

     The loop can exit in two ways:
     Not enough shares
         if (current < count) return false;
         → exits immediately

     CAS succeeds
         compareAndSet(current, current - count)
         → exits immediately

     So there is no logical path where it must loop forever.
     So why do people worry about infinite loops?

     Because this is a busy-wait (spin) loop.
         What can go wrong under high concurrency?
         Imagine:
         1,000 threads
         All trying to reserve shares at the same time
         Flow:
             Thread A reads current = 100
             Thread B reads current = 100
             Thread A CAS → success → value becomes 90
             Thread B CAS → fails (expected 100, found 90)
             Thread B retries
             Repeat…
     👉 CAS failure causes retries, not deadlock.
     * */

    /**
     * This is a lock-free CAS loop. It cannot deadlock or logically loop forever
     * because it exits on either insufficient shares or a successful CAS.
     * However, under heavy contention it may spin and waste CPU, so in production
     * we usually add backoff or limit retries to avoid starvation.
     *
     * | Problem                 | Happens here? | Why                      |
     * | ----------------------- | ------------- | ------------------------ |
     * | Deadlock                | ❌ No          | No locks involved        |
     * | Infinite loop (logical) | ❌ No          | Loop has exit conditions |
     * | Livelock / starvation   | ⚠️ Possible   | Heavy contention         |
     * | CPU spin                | ⚠️ Yes        | Tight loop               |
     * */

    public boolean reserveInventory(int numberOfShares){
        while(true){
            int currentShares = remainingShares.get();
            if(currentShares < numberOfShares){
                return false;
            }
            if(remainingShares.compareAndSet(currentShares, currentShares - numberOfShares)){
                return true;
            }
        }
    }

    public void rollbackInventory(int numberOfShares){
        remainingShares.addAndGet(numberOfShares);
    }

    public int remaining(){
        return remainingShares.get();
    }


}
