package org.bhupendra.lld.splitwise;

import lombok.Getter;

import java.util.Date;
import java.util.List;

public class Expense {
    private String id;
    @Getter
    private User paidBy;
    @Getter
    private List<Split> splits;
    @Getter
    private Double amount;
    private String description;
    private Date date;
    private SplitStrategy splitStrategy;

    public Expense(String id, User paidBy, Double amount, String description, List<Split> splits, SplitStrategy splitStrategy) {
        this.id = id;
        this.paidBy = paidBy;
        this.splits = splits;
        this.amount = amount;
        this.description = description;
        this.date = new Date();
        this.splitStrategy = splitStrategy;

        if (!splitStrategy.validateSplits(amount, splits)) {
            throw new IllegalArgumentException("Splits are not valid for this strategy");
        }

        if (splitStrategy instanceof PercentageSplitStrategy){
            for (Split split : splits) {
                Double percent=split.getAmountOrPercent();
                Double splitAmount=(percent*amount)/100;
                split.setAmountOrPercent(splitAmount);
            }
        }

    }

    public boolean validate() {
        return splitStrategy.validateSplits(amount,splits);
    }

}
