package org.bhupendra.lld.scheduler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class JobRepository {
    // This class will handle the storage and retrieval of jobs.
    // It can be implemented using a database, in-memory storage, or any other persistence mechanism.

    private final Map<String, ScheduledJob> jobs =  new ConcurrentHashMap<String, ScheduledJob>();

    public void save(ScheduledJob job) {
        // Logic to save the job
        jobs.put(job.getJobId(), job);
    }

    public ScheduledJob get(String jobId) {
        // Logic to retrieve the job by its ID
        return jobs.getOrDefault(jobId,null); // Placeholder return
    }

    public void delete(String jobId) {
        // Logic to delete the job by its ID
        jobs.remove(jobId);
    }

    public List<ScheduledJob> findAll() {
        return new ArrayList<ScheduledJob>(jobs.values());
    }
}
