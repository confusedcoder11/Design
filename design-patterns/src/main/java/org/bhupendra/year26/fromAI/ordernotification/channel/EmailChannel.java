package org.bhupendra.year26.fromAI.ordernotification.channel;

import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.model.NotificationLog;

import java.time.format.DateTimeFormatter;

public class EmailChannel implements NotificationChannel {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");

    @Override
    public ChannelType getChannelType() {
        return ChannelType.EMAIL;
    }

    @Override
    public void send(NotificationLog notification) {
        String timestamp = notification.getTimestamp().format(FORMATTER);
        System.out.println("[" + timestamp + "][NOTIFICATION][" + notification.getOrderId() +
                "][" + notification.getOrderEventType() + "][" + notification.getStakeholderId() +
                "][EMAIL] - \"" + notification.getMessage() + "\"");
    }
}
