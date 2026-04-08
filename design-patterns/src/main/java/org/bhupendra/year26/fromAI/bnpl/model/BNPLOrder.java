package org.bhupendra.year26.fromAI.bnpl.model;

import lombok.Getter;
import org.bhupendra.year26.fromAI.bnpl.enums.PaymentType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
public class BNPLOrder {
    private final String orderId;
    private final String userId;
    private final BigDecimal orderAmount;
    private final PaymentType paymentType;
    private final String emiPlanId;
    private final int tenureMonths;
    private final BigDecimal emiAmount;
    private final Instant createdAt;
    private final List<Installment> installments;

    public BNPLOrder(String orderId, String userId, BigDecimal orderAmount, PaymentType paymentType,
                     String emiPlanId, int tenureMonths, BigDecimal emiAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.orderAmount = orderAmount;
        this.paymentType = paymentType;
        this.emiPlanId = emiPlanId;
        this.tenureMonths = tenureMonths;
        this.emiAmount = emiAmount;
        this.createdAt = Instant.now();
        this.installments = new ArrayList<>();
    }

    public void addInstallment(Installment installment) {
        this.installments.add(installment);
    }

    public boolean isBNPL() {
        return paymentType == PaymentType.BNPL;
    }
}
