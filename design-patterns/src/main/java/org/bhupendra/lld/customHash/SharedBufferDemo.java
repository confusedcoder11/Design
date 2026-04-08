package org.bhupendra.lld.customHash;

public class SharedBufferDemo {
    public static void main(String[] args) {
//        The Producer-Consumer pattern is a classic concurrency problem used to
//        coordinate work between threads—one or more producers
//        that generate data and one or more consumers that process it.
//
//🎯 Objective
//        Producer: Produces data and puts it in a shared buffer.
//        Consumer: Takes data from the buffer and processes it.
//
//        We need to make sure:
    //        Producer waits if buffer is full.
    //        Consumer waits if buffer is empty.
    //        Synchronization ensures no race conditions.

//        💾 SharedBuffer Class
//        Has a bounded queue (LinkedList) to store items.
//
//        produce() adds items. If the buffer is full, it waits.
//
//                consume() removes items. If the buffer is empty, it waits.
//
//        synchronized keyword ensures mutual exclusion.
//
//        wait() and notify() handle coordination.
//
//💡 Why wait() and notify()?
//                wait() puts the thread into waiting state and releases the lock.
//
//        notify() wakes up one waiting thread.
//
//                These must be called from within a synchronized block on the same object.

        SharedBuffer sharedBuffer = new SharedBuffer();

        Thread producer = new Thread(()->{
            int val=0;
            while (true){
                try {
                    sharedBuffer.produce(val++);
                    Thread.sleep(100);
                }catch (Exception e) {}
            }
        });

        Thread consumer = new Thread(()->{
            int val=0;
            while (true){
                try {
                    sharedBuffer.consume();
                    Thread.sleep(200);
                }catch (Exception e) {}
            }
        });

        producer.start();
        consumer.start();

        //Better Version using BlockingQueue
        
    }
}
