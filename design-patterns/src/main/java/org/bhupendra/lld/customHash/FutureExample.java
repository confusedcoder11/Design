package org.bhupendra.lld.customHash;


import java.util.concurrent.*;

public class FutureExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor =  Executors.newFixedThreadPool(2);

        Callable<String> task = ()->{
            Thread.sleep(1000);
            return "Task to callble";
        };

        Future<String> future = executor.submit(task);

        System.out.println("Task submitted...");

        String result = future.get();
        System.out.println("Result: " + result);

        executor.shutdown();
    }

}
