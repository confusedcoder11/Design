package org.bhupendra.lld.customHash;

public class MyOwnThreadPoolMain {
    public static void main(String[] args) {
        MyOwnThreadPool pool = new MyOwnThreadPool(3);
        // Submit 5 sample tasks
        for (int i = 1; i <= 5; i++) {
            int taskNumber = i;
            pool.submit(() -> {
                System.out.println("Task " + taskNumber + " is running in " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Task " + taskNumber + " completed in " + Thread.currentThread().getName());
            });
        }
    }
}
