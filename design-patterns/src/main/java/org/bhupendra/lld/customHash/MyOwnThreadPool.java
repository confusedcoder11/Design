package org.bhupendra.lld.customHash;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class MyOwnThreadPool {
    private BlockingDeque<Runnable> queue=new LinkedBlockingDeque<>();
    private List<Worker> workers = new ArrayList<>();

    class Worker extends Thread {
        public void run() {
            while (true) {
                try {
                    Runnable task = queue.take(); // Blocks until a task is available
                    task.run();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                    break; // Exit the loop if interrupted
                }
            }
        }
    }


    public void submit(Runnable task) {
        queue.offer(task);
    }

    public MyOwnThreadPool(int size) {
        for (int i = 0; i < size; i++) {
            Worker worker = new Worker();
            workers.add(worker);
            worker.start();
        }
    }
}
