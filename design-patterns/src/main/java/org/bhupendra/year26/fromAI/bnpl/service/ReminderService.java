package org.bhupendra.year26.fromAI.bnpl.service;

import org.bhupendra.year26.fromAI.bnpl.model.Installment;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Bonus: reminders for upcoming payments. Can be used by a scheduled job or API
 * to notify users of installments due in the next N days.
 */
public class ReminderService {
    private final RepaymentService repaymentService;

    public ReminderService(RepaymentService repaymentService) {
        this.repaymentService = repaymentService;
    }

    /** Default days ahead for reminder (e.g. 3 days before due). */
    public static final int DEFAULT_REMINDER_DAYS = 7;

    /**
     * Get installments due in the next N days for a user (for reminder notifications).
     */
    public List<Installment> getUpcomingDue(String userId, int withinDays) {
        return repaymentService.getUpcomingDueInstallments(userId, withinDays);
    }

    public List<Installment> getUpcomingDue(String userId) {
        return getUpcomingDue(userId, DEFAULT_REMINDER_DAYS);
    }

    /**
     * Format reminder message for display or notification.
     */
    public List<String> getReminderMessages(String userId, int withinDays) {
        LocalDate today = LocalDate.now();
        return repaymentService.getUpcomingDueInstallments(userId, withinDays).stream()
            .map(i -> {
                long daysUntil = ChronoUnit.DAYS.between(today, i.getDueDate());
                String when = daysUntil == 0 ? "Today" : (daysUntil == 1 ? "Tomorrow" : "In " + daysUntil + " days");
                return String.format("Reminder: EMI #%d of amount %s due %s (%s) - Order %s",
                    i.getInstallmentNumber(), i.getAmount(), i.getDueDate(), when, i.getOrderId());
            })
            .collect(Collectors.toList());
    }
}
