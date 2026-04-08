package org.bhupendra.year26.foodDeliveryApp;

import org.bhupendra.year26.foodDeliveryApp.enums.OrderStatus;
import org.bhupendra.year26.foodDeliveryApp.models.Order;
import org.bhupendra.year26.foodDeliveryApp.models.OrderItem;

import java.util.List;
import java.util.UUID;

public class OrderService {
    private final PaymentService paymentService;
    private final DeliveryPartnerAssignmentService partnerAssignmentService;

    public OrderService(PaymentService paymentService,
                        DeliveryPartnerAssignmentService assignmentService) {
        this.paymentService = paymentService;
        this.partnerAssignmentService = assignmentService;
    }

    public Order placeOrder(String userId, List<OrderItem> orderItems) throws InterruptedException {
        String orderId = UUID.randomUUID().toString().substring(0, 5)+"-"+userId;
        Order order = new Order(orderId,userId,orderItems);

        // try to process the payment
        boolean paid = paymentService.pay(orderId, order.getOrderTotal());
        if(!paid) {
            System.out.println("Payment failed for orderId " + orderId + ", order not placed.");
            order.transition(OrderStatus.CREATED,OrderStatus.CANCELLED);
            return order;
        }
        // update status to confirmed
        if(order.transition(OrderStatus.CREATED,OrderStatus.CONFIRMED)){
            System.out.println("Order " + orderId + " confirmed by restaurant.");
        }else{
            System.out.println("Order update failed due to state conflict");
        }
        // thread.sleep for some time of preparing
        Thread.sleep(100);

        // update status to prepare
        order.transition(OrderStatus.CONFIRMED,OrderStatus.PREPARING);
        System.out.println("Order " + orderId + " being prepared by restaurant.");
        Thread.sleep(100);

        // assign delivery partner
        partnerAssignmentService.assignDriver(orderId);
        order.transition(OrderStatus.PREPARING,OrderStatus.DELIVERY_AGENT_ASSIGNED);
        System.out.println("Delivery partner assigned for Order " + orderId);
        // wait for some time
        Thread.sleep(100);

        // update status to out for delivery
        order.transition(OrderStatus.DELIVERY_AGENT_ASSIGNED,OrderStatus.OUT_FOR_DELIVERY);
        System.out.println("Order " + orderId + " is out for delivery.");
        // wait for some time
        Thread.sleep(100);

        order.transition(OrderStatus.OUT_FOR_DELIVERY,OrderStatus.REACHED_DESTINATION);
        System.out.println("Order "+orderId + " has reached destination.");

        // update status to delivered
        order.transition(OrderStatus.REACHED_DESTINATION,OrderStatus.DELIVERED);
        System.out.println("Order "+orderId + " has been delivered successfully.");

        return order;
    }
}
