package org.bhupendra.year26.scheduler;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
public class Job {
    String jobId;
    String jobName;
    JobType jobType;
    @Setter
    JobStatus jobStatus;
    @Setter
    Instant scheduledTime;
    long intervalInSeconds;

    @Setter
    int retryCount;
    int maxRetries;

    Runnable task;

    public Job(String jobId, String jobName, JobType jobType, Instant startTime, long intervalInSeconds, int maxRetries, Runnable task) {
        this.jobId = jobId;
        this.jobName = jobName;
        this.jobType = jobType;
        this.jobStatus = JobStatus.SCHEDULED;
        this.scheduledTime = startTime;
        this.intervalInSeconds = intervalInSeconds;
        this.retryCount = 0;
        this.maxRetries = maxRetries;
        this.task = task;
    }
}
