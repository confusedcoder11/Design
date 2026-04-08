package org.bhupendra.year26.fromAI.bnpl.model;

import lombok.Getter;
import org.bhupendra.year26.fromAI.bnpl.enums.InstallmentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Instant;

@Getter
public class Installment {
    private final String installmentId;
    private final String orderId;
    private final int installmentNumber;
    private final BigDecimal amount;
    private final LocalDate dueDate;
    private InstallmentStatus status;
    private Instant paidAt;

    public Installment(String installmentId, String orderId, int installmentNumber,
                      BigDecimal amount, LocalDate dueDate) {
        this.installmentId = installmentId;
        this.orderId = orderId;
        this.installmentNumber = installmentNumber;
        this.amount = amount;
        this.dueDate = dueDate;
        this.status = InstallmentStatus.PENDING;
    }

    public void markPaid() {
        this.status = InstallmentStatus.PAID;
        this.paidAt = Instant.now();
    }

    public void markLate() {
        this.status = InstallmentStatus.LATE;
    }

    public void markOverdue() {
        this.status = InstallmentStatus.OVERDUE;
    }

    public boolean isPending() {
        return status == InstallmentStatus.PENDING || status == InstallmentStatus.LATE || status == InstallmentStatus.OVERDUE;
    }
}
