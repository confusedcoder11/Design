package org.bhupendra.year26.scheduler;

import java.time.Instant;

public class SampleJobExecutor implements JobExecutor {
    @Override
    public void execute(Job job) {
        System.out.println(
                "Executing job: " + job.jobId +
                        " at " + Instant.now()
        );

        // Simulate failure
        if (Math.random() < 0.3) {
            throw new RuntimeException("Random failure");
        }

        job.task.run();
    }
}
