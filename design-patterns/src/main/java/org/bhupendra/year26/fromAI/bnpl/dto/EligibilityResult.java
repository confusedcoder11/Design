package org.bhupendra.year26.fromAI.bnpl.dto;

import java.math.BigDecimal;

/**
 * Result of BNPL eligibility check: eligible or not, reason, and relevant limits.
 */
public class EligibilityResult {
    private final boolean eligible;
    private final String reason;
    private final BigDecimal requestedAmount;
    private final BigDecimal availableCredit;
    private final BigDecimal spendingLimit;
    private final int creditScore;

    public EligibilityResult(boolean eligible, String reason, BigDecimal requestedAmount,
                             BigDecimal availableCredit, BigDecimal spendingLimit, int creditScore) {
        this.eligible = eligible;
        this.reason = reason;
        this.requestedAmount = requestedAmount;
        this.availableCredit = availableCredit;
        this.spendingLimit = spendingLimit;
        this.creditScore = creditScore;
    }

    public boolean isEligible() { return eligible; }
    public String getReason() { return reason; }
    public BigDecimal getRequestedAmount() { return requestedAmount; }
    public BigDecimal getAvailableCredit() { return availableCredit; }
    public BigDecimal getSpendingLimit() { return spendingLimit; }
    public int getCreditScore() { return creditScore; }

    @Override
    public String toString() {
        return "EligibilityResult{eligible=" + eligible + ", reason='" + reason + "', " +
               "requested=" + requestedAmount + ", available=" + availableCredit + ", " +
               "limit=" + spendingLimit + ", score=" + creditScore + "}";
    }
}
