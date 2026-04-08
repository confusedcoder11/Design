package org.bhupendra.year26.NotificationSystem;

import java.util.concurrent.PriorityBlockingQueue;

/**
 * Demonstrates that PriorityBlockingQueue correctly picks the highest-priority
 * notification first — by enqueuing ALL messages before any worker starts consuming.
 *
 * Uses a single worker thread so the processing order is deterministic and easy to observe.
 */
public class PriorityDemoSimulation {
    public static void main(String[] args) throws InterruptedException {

        PriorityBlockingQueue<Notification> queue = new PriorityBlockingQueue<>(100);

        queue.offer(new Notification("user1", ChannelType.SMS,   "LOW priority msg",    Priority.LOW));
        queue.offer(new Notification("user1", ChannelType.EMAIL, "MEDIUM priority msg",  Priority.MEDIUM));
        queue.offer(new Notification("user1", ChannelType.APP,   "HIGH priority msg",    Priority.HIGH));
        queue.offer(new Notification("user1", ChannelType.SMS,   "Another LOW msg",      Priority.LOW));
        queue.offer(new Notification("user1", ChannelType.EMAIL, "Another HIGH msg",     Priority.HIGH));
        queue.offer(new Notification("user1", ChannelType.APP,   "Another MEDIUM msg",   Priority.MEDIUM));

        System.out.println("=== Queue loaded with 6 notifications, draining by priority ===\n");

        int order = 1;
        while (!queue.isEmpty()) {
            Notification n = queue.poll();
            System.out.printf("#%d  [%s]  channel=%-5s  msg=\"%s\"%n",
                    order++, n.getPriority(), n.getChannelType(), n.getMsg());
        }

        System.out.println("\n=== Now running full NotificationService with 1 worker ===\n");

        SubscriptionRepository subRepo = new SubscriptionRepository();
        subRepo.subscribe("user1", ChannelType.EMAIL);
        subRepo.subscribe("user1", ChannelType.SMS);
        subRepo.subscribe("user1", ChannelType.APP);

        NotificationService service = new NotificationService(1, subRepo);

        Thread.sleep(500);

        for (int i = 0; i < 5; i++) {
            service.sendNotification(new Notification("user1", ChannelType.SMS,   "LOW #" + i,    Priority.LOW));
            service.sendNotification(new Notification("user1", ChannelType.EMAIL, "MEDIUM #" + i,  Priority.MEDIUM));
            service.sendNotification(new Notification("user1", ChannelType.APP,   "HIGH #" + i,    Priority.HIGH));
        }

        Thread.sleep(10000);
        System.exit(0);
    }
}
