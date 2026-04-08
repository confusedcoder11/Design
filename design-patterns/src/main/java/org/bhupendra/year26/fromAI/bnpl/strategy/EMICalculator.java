package org.bhupendra.year26.fromAI.bnpl.strategy;

import org.bhupendra.year26.fromAI.bnpl.model.EMIPlan;

import java.math.BigDecimal;

/**
 * Strategy for EMI calculation. Different partners (e.g. Flipkart vs bank) may use
 * flat rate vs reducing balance. Pluggable for interview discussion.
 */
public interface EMICalculator {
    /**
     * @param principal order amount
     * @param plan      EMI plan (tenure, interest)
     * @return EMI amount per month
     */
    BigDecimal calculateEMI(BigDecimal principal, EMIPlan plan);
}
