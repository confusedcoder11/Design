package org.bhupendra.lld.scheduler;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        JobRepository repo = new JobRepository();
        SchedulerService schedulerService = new SchedulerService(repo);
        ExecutorService executorService = new ExecutorService(repo);
        Dispatcher dispatcher = new Dispatcher(repo, executorService);

        schedulerService.scheduleJob(
                new HttpJob("https://httpbin.org/get", "GET"),
                LocalDateTime.now().plusSeconds(10),
                true, // is recurring
                60    // interval seconds
        );
    }
}
