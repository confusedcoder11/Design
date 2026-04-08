package org.bhupendra.year26.scheduler;


import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryJobRepository implements JobRepository {
    private final Map<String, Job> jobs;
    public InMemoryJobRepository(){
        this.jobs = new ConcurrentHashMap<>();
    }


    @Override
    public void save(Job job){
        jobs.put(job.getJobId(), job);
    }

    @Override
    public void update(Job job) {
        jobs.put(job.getJobId(), job);
    }

    @Override
    public List<Job> fetchDueJobs(Instant now) {
        List<Job> dueJobs = new ArrayList<>();
        for(Map.Entry<String,Job> entry : jobs.entrySet()){
            Job job = entry.getValue();
            if(job.getJobStatus().equals(JobStatus.SCHEDULED)
            && job.getScheduledTime().isBefore(now)) {
                dueJobs.add(job);
            }
        }
        return dueJobs;
    }

}
