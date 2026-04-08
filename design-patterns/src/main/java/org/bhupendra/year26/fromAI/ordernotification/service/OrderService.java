package org.bhupendra.year26.fromAI.ordernotification.service;

import org.bhupendra.year26.fromAI.ordernotification.exception.OrderNotFoundException;
import org.bhupendra.year26.fromAI.ordernotification.model.Order;
import org.bhupendra.year26.fromAI.ordernotification.repository.OrderRepository;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(String orderId, String customerId, String sellerId) {
        Order order = new Order(orderId, customerId, sellerId);
        orderRepository.save(order);
        return order;
    }

    public Order getById(String orderId) {
        Order order = orderRepository.getById(orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order not found: " + orderId);
        }
        return order;
    }

    public void assignToDeliveryPartner(String orderId, String deliveryPartnerId) {
        Order order = getById(orderId);
        order.assignTODeliveryPartner(deliveryPartnerId);
    }
}
