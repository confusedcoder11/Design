package org.bhupendra.lld.splitwise;

import java.util.List;

public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public boolean validateSplits(Double totalAmount, List<Split> splits) {
        Double amountPerSplit=totalAmount/splits.size();
        for (Split split : splits) {
            split.setAmountOrPercent(amountPerSplit);
        }
        return true;
    }
}
