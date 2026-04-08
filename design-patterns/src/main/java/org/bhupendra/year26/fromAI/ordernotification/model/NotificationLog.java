package org.bhupendra.year26.fromAI.ordernotification.model;

import lombok.Getter;
import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;

import java.time.LocalDateTime;

@Getter
public class NotificationLog {
    private final LocalDateTime timestamp;
    private final String orderId;
    private final OrderEventType orderEventType;
    private final String stakeholderId;
    private final ChannelType channel;
    private final String message;

    public NotificationLog(String orderId, OrderEventType orderEventType, String stakeholderId,
                           ChannelType channel, String message) {
        this.timestamp = LocalDateTime.now();
        this.orderId = orderId;
        this.orderEventType = orderEventType;
        this.stakeholderId = stakeholderId;
        this.channel = channel;
        this.message = message;
    }

    public NotificationLog(LocalDateTime timestamp, String orderId, OrderEventType orderEventType,
                          String stakeholderId, ChannelType channel, String message) {
        this.timestamp = timestamp;
        this.orderId = orderId;
        this.orderEventType = orderEventType;
        this.stakeholderId = stakeholderId;
        this.channel = channel;
        this.message = message;
    }
}
