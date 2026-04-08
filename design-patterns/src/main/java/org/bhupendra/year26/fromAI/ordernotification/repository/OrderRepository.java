package org.bhupendra.year26.fromAI.ordernotification.repository;

import org.bhupendra.year26.fromAI.ordernotification.model.Order;

import java.util.HashMap;
import java.util.Map;

public class OrderRepository {
    private final Map<String, Order> orders = new HashMap<>();

    public void save(Order order) {
        orders.put(order.getOrderId(), order);
    }

    public Order getById(String orderId) {
        return orders.get(orderId);
    }
}
