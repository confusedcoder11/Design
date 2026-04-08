package org.bhupendra.year26.NotificationSystem;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.*;

public class NotificationService {
    private SubscriptionRepository subRepo;
    private ExecutorService executors;
    private ScheduledExecutorService retryScheduler;
    private PriorityBlockingQueue<Notification> queue;

    private static final int MAX_RETRY = 3;

    NotificationService(int workerCount,SubscriptionRepository subRepo){
        this.executors = Executors.newFixedThreadPool(workerCount);
        this.retryScheduler = Executors.newSingleThreadScheduledExecutor();
        this.subRepo=subRepo;
        this.queue=new PriorityBlockingQueue<>(1000);

        startWorkers();
    }

    public void sendNotification(Notification notification) {
        queue.offer(notification);
    }

    private void scheduleRetry(Notification notification){
        long delayMs = Duration.between(LocalDateTime.now(), notification.getNextRetryTime()).toMillis();
        if(delayMs <= 0){
            queue.offer(notification);
        } else {
            retryScheduler.schedule(
                () -> queue.offer(notification),
                delayMs,
                TimeUnit.MILLISECONDS
            );
        }
    }

    private void process(Notification notification){
        String userId = notification.getUserId();
        ChannelType channelType = notification.getChannelType();

        if(!subRepo.isSubscribedTo(userId, channelType)){
            System.out.println(userId + " not subscribed to "+channelType);
            return;
        }

        NotificationChannel channel = ChannelFactory.getChannel(channelType);

        boolean succeed =  channel.send(notification);

        if(succeed){
            System.out.println(userId + " msg sent to "+channelType+ " successfully");
            notification.markSent();
        }else{

            if(notification.getRetryCount()<=MAX_RETRY){
                notification.markFailed();
                System.out.println(userId + " msg delivery failed to "+channelType);
                System.out.println("Retrying  retry count "+notification.getRetryCount());
                notification.incrementRetry();
                scheduleRetry(notification);
            }else{
                System.out.println(userId + " msg delivery failed to "+channelType);
                System.out.println(" After retry count "+notification.getRetryCount());
            }

        }

    }
    private void startWorkers() {
        for(int i=0;i<3;i++){
            executors.submit(()->{
               while(true){
                   try{
                        Notification n = queue.take();
                        process(n);
                   }catch(InterruptedException e) {
                       Thread.currentThread().interrupt();
                   }
               }
            });
        }
    }

}
