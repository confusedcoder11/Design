package org.bhupendra.year26.fromAI.bnpl.model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class EMIPlan {
    private final String planId;
    private final int tenureMonths;
    private final BigDecimal interestRatePercent;
    private final String description;

    public EMIPlan(String planId, int tenureMonths, BigDecimal interestRatePercent, String description) {
        this.planId = planId;
        this.tenureMonths = tenureMonths;
        this.interestRatePercent = interestRatePercent;
        this.description = description;
    }
}
