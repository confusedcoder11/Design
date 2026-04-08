package org.bhupendra.year26.foodDeliveryApp;



import org.bhupendra.year26.foodDeliveryApp.enums.CancellationStage;
import org.bhupendra.year26.foodDeliveryApp.models.DeliveryPartner;
import org.bhupendra.year26.foodDeliveryApp.models.Item;
import org.bhupendra.year26.foodDeliveryApp.models.Order;
import org.bhupendra.year26.foodDeliveryApp.models.OrderItem;

import java.util.List;

public class Simulation {
    public static void main(String[] args) throws InterruptedException {
        // list the delivery partners
        List<DeliveryPartner> partners = List.of(
          new DeliveryPartner("DP1"),new DeliveryPartner("DP2")
        );

        // select partner assignment strategy
        PartnerMatchingStrategy strategy = new NearestAvailablePartnerStrategy(partners);
        // payment service
        PaymentService paymentService = new PaymentService();
        // refund service for cancelled order
        RefundService refundService = new RefundService();
        // delivery assignment service with given strategy
        DeliveryPartnerAssignmentService deliveryService = new DeliveryPartnerAssignmentService(strategy);
        // initialize order service
        OrderService orderService = new OrderService(paymentService,deliveryService);

        // place order
        Order order = orderService.placeOrder(
                "USER1",
                List.of(
                        new OrderItem(new Item("Burger",200),2),
                        new OrderItem(new Item("Fries",150),1)
                )
        );

        // initialize cancellation service
        OrderCancellationService cancellationService = new OrderCancellationService(refundService);
        // cancel order
        cancellationService.cancel(order, CancellationStage.BEFORE_PREPARATION);
    }
}
