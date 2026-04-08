package org.bhupendra.year26.fromAI.ordernotification.model;

import lombok.Getter;
import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
public class Subscription {
    private final String subscriptionId;
    private final String stakeholderId;
    private final Set<OrderEventType> subscribedEvents;
    private final Set<ChannelType> optedChannels;

    public Subscription(String stakeholderId, Set<OrderEventType> subscribedEvents, Set<ChannelType> optedChannels) {
        this.subscriptionId = "SUB-" + UUID.randomUUID();
        this.stakeholderId = stakeholderId;
        this.subscribedEvents = new HashSet<>(subscribedEvents);
        this.optedChannels = new HashSet<>(optedChannels);
    }

    public synchronized void addEventType(OrderEventType orderEventType) {
        this.subscribedEvents.add(orderEventType);
    }

    public synchronized void removeEventType(OrderEventType orderEventType) {
        this.subscribedEvents.remove(orderEventType);
    }

    public synchronized void addChannel(ChannelType channel) {
        this.optedChannels.add(channel);
    }

    public synchronized void removeChannel(ChannelType channel) {
        this.optedChannels.remove(channel);
    }

    public synchronized void updateChannels(Set<ChannelType> newChannels) {
        this.optedChannels.clear();
        this.optedChannels.addAll(newChannels);
    }

    public synchronized boolean isSubscribedTo(OrderEventType orderEventType) {
        return subscribedEvents.contains(orderEventType);
    }
}
