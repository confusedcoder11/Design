package org.bhupendra.year26.NotificationSystem;


import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.bhupendra.year26.NotificationSystem.NotificationStatus.PENDING;


@Getter
public class Notification implements Comparable<Notification> {
    private String id;
    private String userId;
    private String msg;
    private ChannelType channelType;
    private Priority priority;
    private NotificationStatus status;

    private int retryCount;
    private LocalDateTime nextRetryTime;

    public Notification(String userId, ChannelType channelType, String msg, Priority priority) {
        this.id = UUID.randomUUID().toString();
        this.userId=userId;
        this.msg=msg;
        this.channelType=channelType;
        this.priority=priority;
        status=PENDING;
        this.retryCount=0;
        this.nextRetryTime=LocalDateTime.now();
    }

    public synchronized void markSent() {
        this.status = NotificationStatus.SENT;
    }

    public synchronized void markFailed() {
        this.status = NotificationStatus.FAILED;
    }

    public synchronized void incrementRetry() {
        retryCount++;
        nextRetryTime = LocalDateTime.now().plusSeconds((long) Math.pow(2 , retryCount));
    }

    @Override
    public int compareTo(Notification other) {
        return Integer.compare(
                this.priority.getValue(),other.priority.getValue()
        );
    }
}
