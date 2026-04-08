package org.bhupendra.lld.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ExecutorService {
    private JobRepository jobRepository;
    private final ScheduledExecutorService executor = Executors.newScheduledThreadPool(5);
    private final RetryPolicy retryPolicy = new RetryPolicy(3, 2000);

    public ExecutorService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public void execute(ScheduledJob job) {
        executor.execute(() -> {
            try {
                job.getJob().execute();
                if(job.isRecurring()){
                    job.reschedule();
                    jobRepository.save(job);
                }
            }catch (Exception e) {
                if (retryPolicy.shouldRetry(job.getAttempts())) {
                    job.incrementAttempts();
                    long delay = retryPolicy.getBackOffTime(job.getAttempts());
                    executor.schedule(() -> execute(job), delay, TimeUnit.MILLISECONDS);
                } else {
                    System.err.println("Job failed after retries: " + job.getJobId());
                    if (job.isRecurring()) {
                        job.reschedule();
                        jobRepository.save(job);
                    }
                }
            }
        });
    }
}
