package org.bhupendra.year26.flashSaleSystem;

import lombok.Getter;

@Getter
public class Order {
    private final String orderId;
    private final String userId;
    private final String saleid;

    public Order(String orderId, String userId, String saleid) {
        this.orderId = orderId;
        this.userId = userId;
        this.saleid = saleid;
    }
}
