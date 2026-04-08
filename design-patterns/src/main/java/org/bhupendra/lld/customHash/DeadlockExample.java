package org.bhupendra.lld.customHash;

public class DeadlockExample {
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1(){
        synchronized (lock1) {
            System.out.println(Thread.currentThread().getName() + "Holding the lock1");
            try {
                Thread.sleep(2000);
            }catch (Exception e) {}
            synchronized (lock2) {
                System.out.println(Thread.currentThread().getName() + "Acquired lock 2");
            }
        }
    }

    public void method2(){
        synchronized (lock2) {
            System.out.println(Thread.currentThread().getName()+ "Holding the lock2");
            try {
                Thread.sleep(2000);
            }catch (Exception e) {}
            synchronized (lock1) {
                System.out.println(Thread.currentThread().getName()+ "Acquired lock 1");
            }
        }
    }
}
