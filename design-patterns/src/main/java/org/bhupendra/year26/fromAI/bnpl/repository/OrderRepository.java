package org.bhupendra.year26.fromAI.bnpl.repository;

import org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OrderRepository {
    private final Map<String, BNPLOrder> orders = new ConcurrentHashMap<>();

    public void save(BNPLOrder order) {
        orders.put(order.getOrderId(), order);
    }

    public BNPLOrder getById(String orderId) {
        return orders.get(orderId);
    }

    public List<BNPLOrder> getByUserId(String userId) {
        return orders.values().stream()
                .filter(o -> o.getUserId().equals(userId))
                .toList();
    }
}
