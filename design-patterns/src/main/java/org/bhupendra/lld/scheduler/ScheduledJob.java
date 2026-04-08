package org.bhupendra.lld.scheduler;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ScheduledJob {
    private String jobId;
    private Job job;
    private LocalDateTime scheduleTime;
    private boolean recurring;
    private int attempts;
    private long interval;

    public ScheduledJob(String jobId, Job job, LocalDateTime scheduleTime, boolean recurring, long interval) {
        this.jobId = jobId;
        this.job = job;
        this.scheduleTime = scheduleTime;
        this.recurring = recurring;
        this.attempts = 0;
        this.interval = interval;
    }

    public void incrementAttempts() {
        attempts++;
    }

    public void reschedule(){
        if (recurring) {
            scheduleTime = scheduleTime.plusSeconds(interval);
        } else {
            // Logic to handle non-recurring jobs, if needed
            System.out.println("Job " + jobId + " is not recurring, no rescheduling done.");
        }
    }
}
