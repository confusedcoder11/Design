package org.bhupendra.year26.fromAI.bnpl.dto;

import java.util.List;

/**
 * Full payment schedule for a BNPL order: list of installments with due date and amount.
 */
public class PaymentSchedule {
    private final String orderId;
    private final List<PaymentScheduleEntry> entries;

    public PaymentSchedule(String orderId, List<PaymentScheduleEntry> entries) {
        this.orderId = orderId;
        this.entries = List.copyOf(entries);
    }

    public String getOrderId() { return orderId; }
    public List<PaymentScheduleEntry> getEntries() { return entries; }
}
