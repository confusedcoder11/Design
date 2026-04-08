package org.bhupendra.year26.stockExchange;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter

public class Order {
    private String orderId;
    private String userId;
    private String symbol;
    private OrderType type;
    private double price;
    @Setter
    private int quantity;
    private Long timestamp;

    public Order(String orderId, String userId, String symbol, OrderType type, double price, int quantity) {
        this.orderId = orderId;
        timestamp = System.currentTimeMillis();
        this.userId = userId;
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
        this.type = type;
    }
}
