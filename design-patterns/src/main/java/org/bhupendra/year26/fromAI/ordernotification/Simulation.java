package org.bhupendra.year26.fromAI.ordernotification;

import org.bhupendra.year26.fromAI.ordernotification.channel.AppChannel;
import org.bhupendra.year26.fromAI.ordernotification.channel.EmailChannel;
import org.bhupendra.year26.fromAI.ordernotification.channel.NotificationChannel;
import org.bhupendra.year26.fromAI.ordernotification.channel.SmsChannel;
import org.bhupendra.year26.fromAI.ordernotification.enums.ChannelType;
import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;
import org.bhupendra.year26.fromAI.ordernotification.enums.StakeholderType;
import org.bhupendra.year26.fromAI.ordernotification.model.Order;
import org.bhupendra.year26.fromAI.ordernotification.model.OrderEvent;
import org.bhupendra.year26.fromAI.ordernotification.model.Stakeholder;
import org.bhupendra.year26.fromAI.ordernotification.repository.NotificationLogRepository;
import org.bhupendra.year26.fromAI.ordernotification.repository.OrderRepository;
import org.bhupendra.year26.fromAI.ordernotification.repository.StakeholderRepo;
import org.bhupendra.year26.fromAI.ordernotification.repository.SubscriptionRepo;
import org.bhupendra.year26.fromAI.ordernotification.service.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Simulation {

    public static void main(String[] args) {
        // Services to deal with stakeholders
        StakeholderRepo stakeholderRepo = new StakeholderRepo();
        StakeholderService stakeholderService = new StakeholderService(stakeholderRepo);

        // register few stakeholders
        Stakeholder customer = stakeholderService.register("Bhupendra", StakeholderType.CUSTOMER);
        Stakeholder seller = stakeholderService.register("Mani kular", StakeholderType.SELLER);
        Stakeholder deliveryPartner = stakeholderService.register("XPRESS", StakeholderType.DELIVERY_PARTNER);

        // Services to handle subscription logic
        SubscriptionRepo subscriptionRepo = new SubscriptionRepo();
        SubscriptionService subscriptionService = new SubscriptionService(subscriptionRepo, stakeholderService);

        // Customer subscribes to all events (by default all channels enabled)
        Set<OrderEventType> customerEvents = new HashSet<>();
        customerEvents.add(OrderEventType.ORDER_PLACED);
        customerEvents.add(OrderEventType.ORDER_SHIPPED);
        customerEvents.add(OrderEventType.ORDER_DELIVERED);

        subscriptionService.subscribe(customer.getId(), customerEvents);

        // Seller subscribes to ORDER_PLACED (by default all channels enabled)
        Set<OrderEventType> sellerEvents = new HashSet<>();
        sellerEvents.add(OrderEventType.ORDER_PLACED);
        subscriptionService.subscribe(seller.getId(), sellerEvents);

        // Delivery partner subscribes to ORDER_SHIPPED (by default all channels enabled)
        Set<OrderEventType> deliveryEvents = new HashSet<>();
        deliveryEvents.add(OrderEventType.ORDER_SHIPPED);
        subscriptionService.subscribe(deliveryPartner.getId(), deliveryEvents);

        // service to log everything
        NotificationLogRepository notificationLogRepository = new NotificationLogRepository();
        
        // Services to handle order operations
        OrderRepository orderRepository = new OrderRepository();
        OrderService orderService = new OrderService(orderRepository);

        List<NotificationChannel> channels = new ArrayList<>();
        channels.add(new AppChannel());
        channels.add(new EmailChannel());
        channels.add(new SmsChannel());

        MessageGenerator messageGenerator = new MessageGenerator();

        NotificationService notificationService = new NotificationService(
                stakeholderService,
                subscriptionService,
                orderService,
                messageGenerator,
                notificationLogRepository,
                channels
        );

        // Create order and assign delivery partner
        Order order = orderService.createOrder("order-1", customer.getId(), seller.getId());
        orderService.assignToDeliveryPartner(order.getOrderId(), deliveryPartner.getId());

        // 1 :  Order Placed
        System.out.println("***  Event: ORDER_PLACED ***\n ");
        OrderEvent orderPlacedEvent = new OrderEvent(OrderEventType.ORDER_PLACED, order);
        notificationService.processEvent(orderPlacedEvent);





//        // Event : Order Shipped
//        System.out.println("***  Event: ORDER_SHIPPED ***\n ");
//        OrderEvent orderShippedEvent = new OrderEvent(OrderEventType.ORDER_SHIPPED, order);
//        notificationService.processEvent(orderShippedEvent);
////
//        // Event 3: Order Delivered
//        System.out.println("***  Event: ORDER_DELIVERED ***\n ");
//        OrderEvent orderDeliveredEvent = new OrderEvent(OrderEventType.ORDER_DELIVERED, order);
//        notificationService.processEvent(orderDeliveredEvent);
//
//        // Subscription CRUD
//        System.out.println("***  Subscription Management ***\n ");
//
//        // Customer unsubscribes from ORDER_DELIVERED
//        subscriptionService.unsubscribeFromEvent(customer.getId(), OrderEventType.ORDER_DELIVERED);
//
//        // Customer removes APP channel
//        subscriptionService.unsubscribeChannel(customer.getId(), ChannelType.APP);
//
//        // Seller updates to only EMAIL channel
//        Set<ChannelType> sellerChannels = new HashSet<>();
//        sellerChannels.add(ChannelType.EMAIL);
//        subscriptionService.updateChannels(seller.getId(), sellerChannels);
//
//        // Replay with latest channel preferences
//        System.out.println("***  Replay Notification (uses LATEST channel preferences) ***\n ");
//        notificationService.replayNotification("ORDER-001", OrderEventType.ORDER_SHIPPED, customer.getId());

    }
}
