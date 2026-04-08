package org.bhupendra.year26.urlshortner;

import java.util.concurrent.atomic.AtomicLong;

public class UniqueKeyGenerator {
    private final AtomicLong counter;

    public UniqueKeyGenerator() {
        counter = new AtomicLong(0);
    }

    public long nextId(){
        return counter.incrementAndGet();
    }
}
