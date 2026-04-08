package org.bhupendra.lld.scheduler;

import java.time.LocalDateTime;
import java.util.Timer;
import java.util.TimerTask;

public class Dispatcher {
    private JobRepository jobRepository;
    private ExecutorService executorService;

    public Dispatcher(JobRepository jobRepository, ExecutorService executorService) {
        this.jobRepository = jobRepository;
        this.executorService = executorService;
        start();
    }

    private void start() {
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {

            @Override
            public void run() {
                for(ScheduledJob job : jobRepository.findAll()) {
                    if(job.getScheduleTime().isBefore(LocalDateTime.now())){
                        executorService.execute(job);
                        if(!job.isRecurring()){
                            jobRepository.delete(job.getJobId());
                        }
                    }
                }
            }
        },0,1000);
    }

}
