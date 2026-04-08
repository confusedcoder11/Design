package org.bhupendra.year26.NotificationSystem;

import java.util.Random;

class SMSChannel implements NotificationChannel {
    public boolean send(Notification n) {
        System.out.println(Thread.currentThread().getName()
                + " SMS -> " + n.getUserId());
        return new Random().nextInt(10) > 3;
    }
}
