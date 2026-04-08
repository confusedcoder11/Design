package org.bhupendra.lld.FoodDeliveryApp;

import lombok.Getter;

import java.util.List;


@Getter
public class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItem> orderItems;
    private OrderStatus orderStatus;
    private DeliveryAgent deliveryAgent;

    public Order(String orderId, Customer customer, List<OrderItem> orderItems, OrderStatus orderStatus) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderItems = orderItems;
        this.orderStatus = OrderStatus.PENDING;
    }

    public void addOrderItem(OrderItem orderItem) {
        orderItems.add(orderItem);
    }

    public void removeOrderItem(OrderItem orderItem) {
        orderItems.remove(orderItem);
    }

    public void updateOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
        NotificationService.sendOrderStatusNotification(this);
    }

    public DeliveryAgent assignDeliveryAgent(DeliveryAgent deliveryAgent) {
        this.deliveryAgent = deliveryAgent;
        deliveryAgent.makeUnavailable();
        NotificationService.sendDeliveryAssignmentNotification(this);
        return deliveryAgent;
    }

    public double calculateTotalPrice() {
        return orderItems.stream().mapToDouble(OrderItem::getOrderPrice).sum();
    }


}
