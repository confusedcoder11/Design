package org.bhupendra.year26.fromAI.ordernotification.service;

import org.bhupendra.year26.fromAI.ordernotification.channel.NotificationChannel;
import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;
import org.bhupendra.year26.fromAI.ordernotification.model.*;
import org.bhupendra.year26.fromAI.ordernotification.repository.NotificationLogRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NotificationService {
    private final StakeholderService stakeholderService;

    private final SubscriptionService subscriptionService;

    private final OrderService orderService;
    private final MessageGenerator messageGenerator;
    private final NotificationLogRepository notificationLogRepository;

    private final Map<ChannelType, NotificationChannel> channelMap;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");

    private ExecutorService executorService;

    public NotificationService(
                               StakeholderService stakeholderService,
                               SubscriptionService subscriptionService,
                               OrderService orderService,
                               MessageGenerator messageGenerator,
                               NotificationLogRepository notificationLogRepository,
                               List<NotificationChannel> channels) {
        this.stakeholderService = stakeholderService;

        this.subscriptionService = subscriptionService;
        this.orderService = orderService;
        this.messageGenerator = messageGenerator;
        this.notificationLogRepository = notificationLogRepository;

        this.channelMap = new HashMap<>();

        for (NotificationChannel channel : channels) {
            channelMap.put(channel.getChannelType(), channel);
        }

        this.executorService = Executors.newFixedThreadPool(channels.size());

    }

    public void processEventAsync(OrderEvent orderEvent) {
        executorService.submit(() -> {
            processEvent(orderEvent);
        });
    }

    public void processEvent(OrderEvent event) {
        Order order = orderService.getById(event.getOrderId());

        notifyIfSubscribed(event, order.getCustomerId());
        notifyIfSubscribed(event, order.getSellerId());

        if (order.getDeliveryPartnerId() != null) {
            notifyIfSubscribed(event, order.getDeliveryPartnerId());
        }

    }

    private void notifyIfSubscribed(OrderEvent event, String stakeholderId) {
        Subscription subscription = null;
        try {
            subscription = subscriptionService.getSubscription(stakeholderId);
        } catch (Exception e) {
            return;
        }

        if (!subscription.isSubscribedTo(event.getOrderEventType())) {
            return;
        }

        Stakeholder stakeholder = stakeholderService.getById(stakeholderId);
        String message = messageGenerator.generateMessage(
                event.getOrderEventType(), stakeholder.getType(), event.getOrderId());

        Set<ChannelType> subscribedChannels = subscription.getOptedChannels();
        for (ChannelType channelType : subscribedChannels) {
            NotificationLog log = new NotificationLog(
                    event.getOrderId(),
                    event.getOrderEventType(),
                    stakeholderId,
                    channelType,
                    message
            );

            notificationLogRepository.save(log);
            channelMap.get(channelType).send(log);
        }
    }

    public void replayNotification(String orderId, OrderEventType orderEventType, String stakeholderId) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        Stakeholder stakeholder = stakeholderService.getById(stakeholderId);

        boolean hasNotification = notificationLogRepository.hasNotification(orderId, orderEventType, stakeholderId);
        if (!hasNotification) {
            System.out.println("[" + timestamp + "][SYSTEM] - \"No notification found for Order - " + 
                    orderId + ", Event - " + orderEventType + ", Stakeholder - " + stakeholderId + "\"");
            return;
        }

        System.out.println("[" + timestamp + "][SYSTEM] - \"Replaying " + orderEventType +
                " Message for Order - " + orderId + " for " + stakeholder.getType() + "\"");

        Subscription subscription = subscriptionService.getSubscription(stakeholderId);
        Set<ChannelType> latestChannels = subscription.getOptedChannels();

        if (latestChannels.isEmpty()) {
            System.out.println("[" + timestamp + "][SYSTEM] - \"No channels configured for stakeholder\"");
            return;
        }

        String message = messageGenerator.generateMessage(orderEventType, stakeholder.getType(), orderId);

        for (ChannelType channelType : latestChannels) {
            NotificationLog replayedLog = new NotificationLog(
                    LocalDateTime.now(),
                    orderId,
                    orderEventType,
                    stakeholderId,
                    channelType,
                    message
            );
            channelMap.get(channelType).send(replayedLog);
        }
    }
}
