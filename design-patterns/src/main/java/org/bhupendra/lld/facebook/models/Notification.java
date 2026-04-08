package org.bhupendra.lld.facebook.models;


import lombok.Getter;

import java.sql.Timestamp;

@Getter
public class Notification {
    private String id;
    private String userId;
    private String content;
    private NotificationType notificationType;
    private Timestamp timestamp;

    public Notification(String id, String userId, String content, NotificationType notificationType) {
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.notificationType = notificationType;
        this.timestamp = new Timestamp(System.currentTimeMillis());
    }

}
