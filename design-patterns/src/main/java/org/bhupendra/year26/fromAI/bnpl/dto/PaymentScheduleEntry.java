package org.bhupendra.year26.fromAI.bnpl.dto;

import org.bhupendra.year26.fromAI.bnpl.enums.InstallmentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Single entry in a payment schedule: installment number, amount, due date, status.
 */
public class PaymentScheduleEntry {
    private final int installmentNumber;
    private final BigDecimal amount;
    private final LocalDate dueDate;
    private final InstallmentStatus status;

    public PaymentScheduleEntry(int installmentNumber, BigDecimal amount, LocalDate dueDate, InstallmentStatus status) {
        this.installmentNumber = installmentNumber;
        this.amount = amount;
        this.dueDate = dueDate;
        this.status = status;
    }

    public int getInstallmentNumber() { return installmentNumber; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
    public InstallmentStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "EMI #" + installmentNumber + " | " + amount + " due " + dueDate + " | " + status;
    }
}
