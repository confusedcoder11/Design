package org.bhupendra.year26.fromAI.ordernotification.model;

import lombok.Getter;

@Getter
public class Order {
    private final String orderId;
    private final String customerId;
    private final String sellerId;
    private String deliveryPartnerId;

    public Order(String orderId, String customerId, String sellerId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.sellerId = sellerId;
    }

    public void assignTODeliveryPartner(String deliveryPartnerId) {
        this.deliveryPartnerId = deliveryPartnerId;
    }
}
