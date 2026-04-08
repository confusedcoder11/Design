package org.bhupendra.lld.FoodDeliveryApp;

public class NotificationService {
    public static void sendOrderStatusNotification(Order order) {
        System.out.println("Notification: Order #" + order.getOrderId() + " is now " + order.getOrderStatus());
    }

    public static void sendDeliveryAssignmentNotification(Order order) {
        if (order.getDeliveryAgent() != null) {
            System.out.println("Notification: Delivery Agent " + order.getDeliveryAgent().getName()
                    + " assigned for Order #" + order.getOrderId());
        }
    }
}
