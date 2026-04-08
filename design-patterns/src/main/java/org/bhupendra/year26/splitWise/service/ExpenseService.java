package org.bhupendra.year26.splitWise.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.splitWise.*;
import org.bhupendra.year26.splitWise.strategy.SplitStrategy;
import org.bhupendra.year26.splitWise.strategy.SplitStrategyFactory;
import org.bhupendra.year26.splitWise.strategy.SplitType;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
public class ExpenseService {
    private final BalanceSheetService balanceService;


    public void addExpense(String desc,
                           double paidAmt,
                           User paidBy,
                           List<User> participants,
                           SplitType splitType,
                           Map<User, Double> metadata,
                           Group group) {
        // get strategy
        SplitStrategy strategy = SplitStrategyFactory.getSplitStrategy(splitType);
        // create splits
        List<Split> splits = strategy.split(paidAmt, participants, metadata);
        // create expense
        Expense expense = new Expense(desc, paidBy, paidAmt,splits, splitType);
        // add to group
        group.addExpense(expense);

        // update participants balance sheets
        balanceService.updateBalances(paidBy, group, splits);
    }


}
