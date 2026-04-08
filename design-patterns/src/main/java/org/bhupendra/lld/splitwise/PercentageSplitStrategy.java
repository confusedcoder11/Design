package org.bhupendra.lld.splitwise;

import java.util.List;

public class PercentageSplitStrategy implements SplitStrategy {
    @Override
    public boolean validateSplits(Double amount, List<Split> splits) {
        Double totalSplitPercentage=0.0;
        for (Split split : splits) {
            totalSplitPercentage+= split.getAmountOrPercent();
        }
        return totalSplitPercentage.equals(100.0);
    }
}
