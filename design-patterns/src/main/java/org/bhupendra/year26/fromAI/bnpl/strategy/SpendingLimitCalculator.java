package org.bhupendra.year26.fromAI.bnpl.strategy;

import org.bhupendra.year26.fromAI.bnpl.model.User;

import java.math.BigDecimal;

/**
 * Strategy for computing a user's spending limit (credit limit) based on
 * credit score and other factors. Pluggable for different risk policies.
 */
public interface SpendingLimitCalculator {
    /**
     * Compute the maximum credit limit for a user based on their credit score
     * and optionally other factors (e.g. income, existing exposure).
     *
     * @param user the user (credit score, etc.)
     * @return recommended credit limit
     */
    BigDecimal calculateLimit(User user);
}
