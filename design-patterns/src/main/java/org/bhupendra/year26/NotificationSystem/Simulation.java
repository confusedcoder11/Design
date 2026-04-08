package org.bhupendra.year26.NotificationSystem;

/***

 🎯 Functional Requirements
     Send notification via:
         Email
         SMS
         App (Push)
     Retry on failure
     Priority-based delivery (HIGH, MEDIUM, LOW)
     Support bulk notifications
     Track delivery status
     Idempotent processing (no duplicate sends)

 🧩 LLD Architecture (Object Design)
     Strategy Pattern → Channel sending
     Factory Pattern → Channel selection
     PriorityQueue → Priority handling
     RetryScheduler → Retry logic
     In-memory repository (interview simplification)


 * */
public class Simulation {
    public static void main(String[] args) throws InterruptedException {

        SubscriptionRepository subRepo = new SubscriptionRepository();

        subRepo.subscribe("user1",ChannelType.EMAIL);
        subRepo.subscribe("user1",ChannelType.SMS);
        subRepo.subscribe("user1",ChannelType.APP);

        NotificationService service =
                new NotificationService(3, subRepo);

        service.sendNotification(
          new Notification(
                  "user1",
                  ChannelType.EMAIL,
                  "You otp is 2345",
                    Priority.HIGH
          )
        );
        service.sendNotification(
                new Notification(
                        "user1",
                        ChannelType.APP,
                        "App & medium msg!",
                        Priority.MEDIUM
                )
        );
        service.sendNotification(
                new Notification(
                        "user1",
                        ChannelType.SMS,
                        "You are fuck off!, sms & low",
                        Priority.LOW
                )
        );



        Thread.sleep(15000); // Let workers process
        System.exit(0);
    }
}
