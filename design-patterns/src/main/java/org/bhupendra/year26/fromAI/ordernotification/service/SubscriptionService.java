package org.bhupendra.year26.fromAI.ordernotification.service;

import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;
import org.bhupendra.year26.fromAI.ordernotification.exception.SubscriptionNotFoundException;
import org.bhupendra.year26.fromAI.ordernotification.model.Subscription;
import org.bhupendra.year26.fromAI.ordernotification.repository.SubscriptionRepo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class SubscriptionService {
    private final SubscriptionRepo subscriptionRepo;
    private final StakeholderService stakeholderService;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");

    public SubscriptionService(SubscriptionRepo subscriptionRepo,
                               StakeholderService stakeholderService) {
        this.subscriptionRepo = subscriptionRepo;
        this.stakeholderService = stakeholderService;
    }

    public Subscription subscribe(String stakeholderId, Set<OrderEventType> orderEventTypes) {
        Set<ChannelType> allChannels = getDefaultChannels();
        Subscription subscription = new Subscription(stakeholderId, orderEventTypes, allChannels);
        subscriptionRepo.save(subscription);
        return subscription;
    }

    private Set<ChannelType> getDefaultChannels() {
        Set<ChannelType> channels = new HashSet<>();
        channels.add(ChannelType.EMAIL);
        channels.add(ChannelType.SMS);
        channels.add(ChannelType.APP);
        return channels;
    }

    // Get whole subscription details for a stakeholder
    public Subscription getSubscription(String stakeholderId) {
        Subscription subscription = subscriptionRepo.getByStakeholderId(stakeholderId);
        if (subscription == null) {
            throw new SubscriptionNotFoundException("Subscription not found for: " + stakeholderId);
        }
        return subscription;
    }

    public void unsubscribeFromEvent(String stakeholderId, OrderEventType orderEventType) {
        Subscription subscription = getSubscription(stakeholderId);
        subscription.removeEventType(orderEventType);

        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "][SUBSCRIPTION][" + subscription.getSubscriptionId() +
                "] - \"" + stakeholderService.getById(stakeholderId).getType() +
                " with ID " + stakeholderId + " unsubscribed from event " + orderEventType + "\"");
    }

    public void subscribeToEvent(String stakeholderId, OrderEventType orderEventType) {
        Subscription subscription = getSubscription(stakeholderId);
        subscription.addEventType(orderEventType);

        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "][SUBSCRIPTION][" + subscription.getSubscriptionId() +
                "] - \"" + stakeholderService.getById(stakeholderId).getType() +
                " with ID " + stakeholderId + " subscribed to event " + orderEventType + "\"");
    }

    public void updateChannels(String stakeholderId, Set<ChannelType> newChannels) {
        Subscription subscription = getSubscription(stakeholderId);
        subscription.updateChannels(newChannels);

        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "][SUBSCRIPTION][" + subscription.getSubscriptionId() +
                "] - \"" + stakeholderService.getById(stakeholderId).getType() +
                " with ID " + stakeholderId + " updated channel preference to - " + newChannels + "\"");
    }

    public void subscribeToChannel(String stakeholderId, ChannelType channel) {
        Subscription subscription = getSubscription(stakeholderId);
        subscription.addChannel(channel);

        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "][SUBSCRIPTION][" + subscription.getSubscriptionId() +
                "] - \"" + stakeholderService.getById(stakeholderId).getType() +
                " with ID " + stakeholderId + " added channel " + channel + 
                ", current channels: " + subscription.getOptedChannels() + "\"");
    }

    public void unsubscribeChannel(String stakeholderId, ChannelType channel) {
        Subscription subscription = getSubscription(stakeholderId);
        subscription.removeChannel(channel);

        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "][SUBSCRIPTION][" + subscription.getSubscriptionId() +
                "] - \"" + stakeholderService.getById(stakeholderId).getType() +
                " with ID " + stakeholderId + " removed channel " + channel + 
                ", current channels: " + subscription.getOptedChannels() + "\"");
    }
}
