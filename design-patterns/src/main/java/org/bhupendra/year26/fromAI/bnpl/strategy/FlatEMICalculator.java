package org.bhupendra.year26.fromAI.bnpl.strategy;

import org.bhupendra.year26.fromAI.bnpl.model.EMIPlan;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Flat rate: Total = Principal + (Principal * rate * tenure/12). EMI = Total / tenure.
 * Simple and commonly used in BNPL for 0% or low-interest offers.
 */
public class FlatEMICalculator implements EMICalculator {

    @Override
    public BigDecimal calculateEMI(BigDecimal principal, EMIPlan plan) {
        int tenure = plan.getTenureMonths();
        BigDecimal rate = plan.getInterestRatePercent().divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        // Total = P + P*R*T/12 => P * (1 + R*T/12)
        BigDecimal total = principal.multiply(
                BigDecimal.ONE.add(rate.multiply(BigDecimal.valueOf(tenure)).divide(BigDecimal.valueOf(12), 4, RoundingMode.HALF_UP))
        );
        return total.divide(BigDecimal.valueOf(tenure), 2, RoundingMode.HALF_UP);
    }
}
