package org.bhupendra.year26.fromAI.bnpl.strategy;

import org.bhupendra.year26.fromAI.bnpl.model.User;

import java.math.BigDecimal;

/**
 * Spending limit derived from credit score tiers.
 * 300-549: 10k, 550-649: 25k, 650-749: 50k, 750+: 100k.
 */
public class CreditScoreBasedLimitCalculator implements SpendingLimitCalculator {
    private static final BigDecimal LIMIT_POOR = new BigDecimal("10000");
    private static final BigDecimal LIMIT_FAIR = new BigDecimal("25000");
    private static final BigDecimal LIMIT_GOOD = new BigDecimal("50000");
    private static final BigDecimal LIMIT_EXCELLENT = new BigDecimal("100000");

    @Override
    public BigDecimal calculateLimit(User user) {
        int score = user.getCreditScore();
        if (score >= 750) return LIMIT_EXCELLENT;
        if (score >= 650) return LIMIT_GOOD;
        if (score >= 550) return LIMIT_FAIR;
        return LIMIT_POOR;
    }
}
