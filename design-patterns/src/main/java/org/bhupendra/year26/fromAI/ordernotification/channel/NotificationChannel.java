package org.bhupendra.year26.fromAI.ordernotification.channel;

import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.model.NotificationLog;

public interface NotificationChannel {
    ChannelType getChannelType();
    void send(NotificationLog notification);
}
