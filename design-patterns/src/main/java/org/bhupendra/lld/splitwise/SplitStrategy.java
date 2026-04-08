package org.bhupendra.lld.splitwise;

import java.util.List;

public interface SplitStrategy {
    boolean validateSplits(Double totalAmount,List<Split> splits);
}
