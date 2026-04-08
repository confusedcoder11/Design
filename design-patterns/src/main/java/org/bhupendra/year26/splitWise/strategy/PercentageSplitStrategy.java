package org.bhupendra.year26.splitWise.strategy;

import org.bhupendra.year26.splitWise.Split;
import org.bhupendra.year26.splitWise.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PercentageSplitStrategy implements SplitStrategy{
    @Override
    public List<Split> split(double paidAmount,
                             List<User> participants,
                             Map<User, Double> metadata) {
        double totalPercent = metadata.values()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        if (totalPercent != 100.0)
            throw new IllegalArgumentException("Total percent should be 100");

        List<Split> splits=new ArrayList<>();
        for(User participant : participants){
            Double share = (paidAmount*metadata.getOrDefault(participant,0.0))/100.0;
            splits.add(new Split(participant,share));
        }
        return splits;
    }
}
