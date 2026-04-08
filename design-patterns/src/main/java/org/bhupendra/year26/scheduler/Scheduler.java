package org.bhupendra.year26.scheduler;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.BlockingQueue;

public class Scheduler implements Runnable {
    private final JobRepository jobRepository;
    private final BlockingQueue<Job> queue;

    public Scheduler(JobRepository jobRepository, BlockingQueue<Job> queue) {
        this.jobRepository = jobRepository;
        this.queue = queue;
    }


    @Override
    public void run() {
        while (true) {

            try {
                // fetching all due jobs in time interval of now to now+1s
                List<Job> dueJobs = jobRepository.fetchDueJobs(Instant.now().plusSeconds(1));
                for (Job job : dueJobs) {
                    job.setJobStatus(JobStatus.RUNNING);
                    jobRepository.update(job);
                    queue.put(job);
                }
                // stop the scheduler for some time
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}
