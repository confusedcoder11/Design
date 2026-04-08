package org.bhupendra.year26.fromAI.ordernotification.model;

import lombok.Getter;
import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;

import java.time.LocalDateTime;


@Getter
public class OrderEvent {
    private final OrderEventType orderEventType;
    private final String orderId;
    private final String customerId;
    private final String sellerId;
    private final String deliveryPartnerId;
    private final LocalDateTime timestamp;

    public OrderEvent(OrderEventType orderEventType, Order order) {
        this.orderEventType = orderEventType;
        this.orderId = order.getOrderId();
        this.customerId = order.getCustomerId();
        this.sellerId = order.getSellerId();
        this.deliveryPartnerId = order.getDeliveryPartnerId();
        this.timestamp = LocalDateTime.now();
    }

}
