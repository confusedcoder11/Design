package org.bhupendra.lld.facebook.services;


import lombok.Getter;
import org.bhupendra.lld.facebook.models.Notification;
import org.bhupendra.lld.facebook.models.NotificationType;

import java.util.*;

@Getter
public class NotificationService {
    private Map<String, List<Notification>> notifications=new HashMap<>();

    public void sendNotification(String userId, NotificationType notificationType,String content) {
        Notification notification = new Notification(UUID.randomUUID().toString(), userId, content, notificationType);
        notifications.computeIfAbsent(userId, k -> new ArrayList<>()).add(notification);
    }

    public List<Notification> getUserNotifications(String userId) {
        return notifications.get(userId);
    }

}
