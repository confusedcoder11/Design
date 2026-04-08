package org.bhupendra.year26.foodDeliveryApp.models;

import lombok.Getter;
import lombok.Setter;
import org.bhupendra.year26.foodDeliveryApp.enums.OrderStatus;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Order controls its own state transitions
 * I’m using CAS instead of synchronized so concurrent updates don’t corrupt order state.
 * */
@Getter
public class Order {
    private final String orderId;
    private final String userId;
    private final List<OrderItem> orderItems;
    @Setter
    private double orderTotal;
    @Setter
    private DeliveryPartner deliveryPartner;

    private AtomicReference<OrderStatus> orderStatus = new AtomicReference<>(
            OrderStatus.CREATED
    );

    public Order(String orderId, String userId, List<OrderItem> orderItems) {
        this.orderId = orderId;
        this.userId = userId;
        this.orderItems = orderItems;
        this.orderTotal = orderItems.stream().mapToDouble(OrderItem::getCost).sum();
        this.deliveryPartner=null;
    }

    public boolean transition(OrderStatus expected, OrderStatus newStatus){
        return this.orderStatus.compareAndSet(expected, newStatus);
    }

}
