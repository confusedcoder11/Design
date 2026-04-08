package org.bhupendra.year26.foodDeliveryApp;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * “Payments and refunds are idempotent to survive retries and crashes.”
 * */
public class RefundService {
    private final Set<String> processedRefunds =
            ConcurrentHashMap.newKeySet();

    public boolean refund(String orderId, double amount) {
        if(processedRefunds.contains(orderId)) {
            System.out.println("Refund already processed for orderId "+orderId);
            return false;
        }
        System.out.println("Refund for orderId "+orderId + " of amount "+amount+" processed successfully.");
        processedRefunds.add(orderId);
        return true;
    }
}
