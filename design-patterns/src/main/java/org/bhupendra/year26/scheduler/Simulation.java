package org.bhupendra.year26.scheduler;


import java.time.Instant;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Req :
 *      one time job executed once
 *      recurring job, re-schedule itself
 *      retry on failure
 *      multiple workers are running
 2️⃣ Where BlockingQueue fits in our design
     Scheduler  --->  BlockingQueue  --->  Worker(s)
     (producer)        (buffer)          (consumers)

    Scheduler decides WHEN a job should run
    Worker decides HOW to run it
    BlockingQueue connects them safely

 3️⃣ What BlockingQueue actually does (important)

 A BlockingQueue gives you three things for free:

     ✅ 1. Thread Safety

     Multiple schedulers can put
     Multiple workers can take
     No explicit synchronized, locks, or race conditions

 ✅ 2. Blocking Behavior (this is the KEY)
     When queue is empty:
     queue.take();  // Worker waits (blocks)
     ➡ Worker does NOT busy-wait
     ➡ No CPU waste

     When queue is full:
     queue.put(job);  // Scheduler waits
     ➡ Backpressure
     ➡ Prevents memory explosion

 ✅ 3. Producer–Consumer Pattern (classic interview topic)

     Scheduler = Producer
     Worker = Consumer
     Queue = Buffer

 This is a canonical concurrency design pattern.
 * */
public class Simulation {
    public static void main(String[] args){
        // initialize job repo
        JobRepository jobRepository = new InMemoryJobRepository();

        // blocking queue
        /**
            BlockingQueue acts as a thread-safe producer-consumer buffer between the scheduler and workers.
            It decouples job scheduling from execution, provides natural backpressure, avoids busy waiting,
            and allows multiple workers to consume jobs concurrently.
            In production systems, this role is typically fulfilled by Kafka or SQS.
         * */
        BlockingQueue<Job> queue = new LinkedBlockingQueue<>();

        // create a job
        // one time
        Job oneTimeJob = new Job(
                "job-1",
                "one time job",
                JobType.ONE_TIME,
                Instant.now().plusSeconds(2),
                0,
                3,
                () -> System.out.println("One-time job executed")
        );

        // Recurring job
        Job recurringJob = new Job(
                "job-2",
                "recurring job",
                JobType.RECURRING,
                Instant.now().plusSeconds(1),
                5,
                3,
                () -> System.out.println("Recurring job executed")
        );

        jobRepository.save(oneTimeJob);
        jobRepository.save(recurringJob);

        // create instance of scheduler / Watcher
        // this just running and pulling due jobs and
        // putting to queue
        Scheduler scheduler =  new Scheduler(jobRepository,queue);

        // create workers
        //  which are executors, consuming the queue
        Worker worker1  = new Worker(queue, jobRepository,new SampleJobExecutor());
        Worker worker2  = new Worker(queue, jobRepository,new SampleJobExecutor());

        new Thread(scheduler).start();
        new Thread(worker1).start();
        new Thread(worker2).start();

    }
}
