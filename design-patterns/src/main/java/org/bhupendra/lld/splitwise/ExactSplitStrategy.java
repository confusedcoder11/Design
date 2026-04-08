package org.bhupendra.lld.splitwise;

import java.util.List;

public class ExactSplitStrategy implements SplitStrategy {
    @Override
    public boolean validateSplits(Double totalAmount, List<Split> splits) {
        Double totalSplitAmount=0.0;
        for (Split split : splits) {
            totalSplitAmount += split.getAmountOrPercent();
        }
        return Math.abs(totalSplitAmount - totalAmount)<0.01;
    }
}
