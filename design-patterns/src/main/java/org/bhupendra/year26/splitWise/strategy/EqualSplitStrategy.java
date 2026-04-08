package org.bhupendra.year26.splitWise.strategy;

import org.bhupendra.year26.splitWise.Split;
import org.bhupendra.year26.splitWise.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy{
    @Override
    public List<Split> split(double paidAmount, List<User> participants, Map<User, Double> metadata) {
        double share = paidAmount / participants.size();
        List<Split> splits = new ArrayList<>();
        for (User user : participants) {
            splits.add(new Split(user, share));
        }
        return splits;
    }
}
