package org.bhupendra.year26.scheduler;

import java.util.concurrent.BlockingQueue;

public class Worker implements Runnable {
    private final BlockingQueue<Job> queue;
    private final JobRepository jobRepository;
    private final JobExecutor jobExecutor;


    public Worker(BlockingQueue<Job> queue, JobRepository jobRepository, JobExecutor jobExecutor) {
        this.queue = queue;
        this.jobRepository = jobRepository;
        this.jobExecutor = jobExecutor;
    }


    @Override
    public void run() {
        while (true) {
            try {
                Job job = queue.take();
                process(job);
            }catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void process(Job job) {
        try {

            jobExecutor.execute(job);

            if(job.getJobType().equals(JobType.ONE_TIME)){
                job.setJobStatus(JobStatus.SUCCESS);
            }else{
                job.setJobStatus(JobStatus.SCHEDULED);
                job.setScheduledTime(
                        job.getScheduledTime().plusSeconds(
                                job.getIntervalInSeconds()
                        )
                );
            }

        }catch (Exception e) {
            if(job.getRetryCount()<job.getMaxRetries()){
                job.setRetryCount(job.getRetryCount()+1);
                job.setJobStatus(JobStatus.SCHEDULED);
                job.setScheduledTime(
                        job.getScheduledTime().plusSeconds(
                                5 // retry delay
                        )
                );
            }else{
                job.setJobStatus(JobStatus.FAILED);
            }
        }
        jobRepository.update(job);
    }
}
