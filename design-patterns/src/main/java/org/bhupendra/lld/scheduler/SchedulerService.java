package org.bhupendra.lld.scheduler;

import java.time.LocalDateTime;
import java.util.UUID;

public class SchedulerService {
    private final JobRepository jobRepository;

    public SchedulerService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public String scheduleJob(Job job, LocalDateTime time, boolean recurring, long intervalSeconds) {
        String jobId = UUID.randomUUID().toString();
        ScheduledJob scheduledJob = new ScheduledJob(jobId, job, time, recurring, intervalSeconds);
        jobRepository.save(scheduledJob);
        return jobId;
    }

    public void cancelJob(String jobId) {
        jobRepository.delete(jobId);
    }
}

