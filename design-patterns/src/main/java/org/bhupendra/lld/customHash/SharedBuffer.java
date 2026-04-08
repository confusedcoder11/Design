package org.bhupendra.lld.customHash;

import org.bhupendra.lld.stackoverflow.Question;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class SharedBuffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity=5;

    public synchronized void produce(int val) throws InterruptedException {
        if(queue.size() == capacity) {
            wait();
        }
        queue.offer(val);
        System.out.println(Thread.currentThread().getName()+" produced "+val);
        notify();
    }

    public synchronized void consume() throws InterruptedException {
        if(queue.isEmpty()) {
            wait();
        }
        int val = queue.poll();
        System.out.println(Thread.currentThread().getName()+" consumed "+val);
        notify();
    }
}
