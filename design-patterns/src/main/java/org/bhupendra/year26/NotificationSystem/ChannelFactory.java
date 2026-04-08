package org.bhupendra.year26.NotificationSystem;

public class ChannelFactory {
    public static NotificationChannel getChannel(ChannelType type) {
        return switch (type) {
            case EMAIL-> new EmailChannel();
            case SMS-> new SMSChannel();
            case APP-> new AppPushChannel();
            default-> throw new IllegalArgumentException();
        };
    }
}
