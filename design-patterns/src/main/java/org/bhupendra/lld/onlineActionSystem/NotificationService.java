package org.bhupendra.lld.onlineActionSystem;


public class NotificationService {
    public static void sendNotification(User user, String message) {
        System.out.println("[ Notification to User " + user + " ] " + message);
    }
}
