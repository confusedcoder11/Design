package org.bhupendra.year26.splitWise.strategy;

import org.bhupendra.year26.splitWise.Split;
import org.bhupendra.year26.splitWise.User;

import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    List<Split> split(double paidAmount,
                      List<User> participants,
                      Map<User,Double> metadata);
}
