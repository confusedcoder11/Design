package org.bhupendra.year26.foodDeliveryApp;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * “Payments and refunds are idempotent to survive retries and crashes.”
 * */
public class PaymentService {
    private final Set<String> processedPayments =
            ConcurrentHashMap.newKeySet();

    public boolean pay(String orderId, double amount) {
        if(processedPayments.contains(orderId)) {
           System.out.println("Payment already processed for orderId "+orderId);
           return false;
        }
        System.out.println("Payment for orderId "+orderId + " of amount "+amount+" processed successfully.");
        processedPayments.add(orderId);
        return true;
    }
}
