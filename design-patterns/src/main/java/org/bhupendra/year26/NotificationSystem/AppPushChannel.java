package org.bhupendra.year26.NotificationSystem;

import java.util.Random;

class AppPushChannel implements NotificationChannel {
    public boolean send(Notification n) {
        System.out.println(Thread.currentThread().getName()
                + " APP -> " + n.getUserId());
        return new Random().nextInt(10) > 1;
    }
}
