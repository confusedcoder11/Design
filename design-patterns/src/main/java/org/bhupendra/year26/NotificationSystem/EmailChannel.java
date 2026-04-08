package org.bhupendra.year26.NotificationSystem;

import java.util.Random;

class EmailChannel implements NotificationChannel {
    public boolean send(Notification n) {
        System.out.println(Thread.currentThread().getName()
                + " EMAIL -> " + n.getUserId());
        return new Random().nextInt(10) > 2; // 80% success
    }
}
