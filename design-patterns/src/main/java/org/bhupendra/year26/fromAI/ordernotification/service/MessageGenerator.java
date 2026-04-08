package org.bhupendra.year26.fromAI.ordernotification.service;

import org.bhupendra.year26.fromAI.ordernotification.enums.OrderEventType;
import org.bhupendra.year26.fromAI.ordernotification.enums.StakeholderType;

public class MessageGenerator {


    public String generateMessage(OrderEventType orderEventType, StakeholderType stakeholderType, String orderId) {
        return switch (orderEventType) {
            case ORDER_PLACED -> generateOrderPlacedMessage(stakeholderType, orderId);
            case ORDER_SHIPPED -> generateOrderShippedMessage(stakeholderType, orderId);
            case ORDER_DELIVERED -> generateOrderDeliveredMessage(stakeholderType, orderId);
        };
    }
    private String generateOrderPlacedMessage(StakeholderType type, String orderId) {
        return switch (type) {
            case CUSTOMER -> "Your package with ID - " + orderId + " has been placed";
            case SELLER -> "An order with ID - " + orderId + " has been placed from your store";
            case DELIVERY_PARTNER -> "An order with ID - " + orderId + " has been placed";
        };
    }



    private String generateOrderShippedMessage(StakeholderType type, String orderId) {
        return switch (type) {
            case CUSTOMER -> "Your package with ID - " + orderId + " has been shipped";
            case SELLER -> "Order with ID - " + orderId + " has been shipped";
            case DELIVERY_PARTNER -> "An order with ID - " + orderId + " is ready for pickup";
        };
    }

    private String generateOrderDeliveredMessage(StakeholderType type, String orderId) {
        return switch (type) {
            case CUSTOMER -> "Your package with ID - " + orderId + " has been delivered";
            case SELLER -> "Order with ID - " + orderId + " has been delivered";
            case DELIVERY_PARTNER -> "Order with ID - " + orderId + " delivery completed";
        };
    }
}
