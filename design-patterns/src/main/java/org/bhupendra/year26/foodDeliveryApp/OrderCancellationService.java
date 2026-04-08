package org.bhupendra.year26.foodDeliveryApp;

import org.bhupendra.year26.foodDeliveryApp.enums.CancellationStage;
import org.bhupendra.year26.foodDeliveryApp.enums.OrderStatus;
import org.bhupendra.year26.foodDeliveryApp.models.Order;

public class OrderCancellationService {
    private final RefundService refundService;

    public OrderCancellationService(RefundService refundService) {
        this.refundService = refundService;
    }

    public void cancel(Order order, CancellationStage stage) {
        // try to cancel the order
        if(!order.transition(order.getOrderStatus().get(),OrderStatus.CANCELLED)){
            System.out.println("Cancellation failed due to state conflict");
            return;
        }
        switch (stage) {
            case BEFORE_PREPARATION ->
                    refundService.refund(order.getOrderId(), order.getOrderTotal());

            case AFTER_PREPARATION ->
                    refundService.refund(order.getOrderId(), order.getOrderTotal() * 0.5);

            case OUT_FOR_DELIVERY ->
                    System.out.println("No refund applicable");
        }
    }

}
