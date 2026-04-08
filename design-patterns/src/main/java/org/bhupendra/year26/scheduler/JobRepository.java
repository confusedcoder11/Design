package org.bhupendra.year26.scheduler;

import java.time.Instant;
import java.util.List;

public interface JobRepository {
    void save(Job job);
    void update(Job job);
    List<Job> fetchDueJobs(Instant now);
}
