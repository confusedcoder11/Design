package org.bhupendra.year26.splitWise.service;

import org.bhupendra.year26.splitWise.BalanceSheet;
import org.bhupendra.year26.splitWise.Group;
import org.bhupendra.year26.splitWise.Split;
import org.bhupendra.year26.splitWise.User;

import java.util.List;

public class BalanceSheetService {

    public void updateBalances(User paidBy, Group group, List<Split> splits) {

        BalanceSheet paidUserSheet = group.getBalanceSheet(paidBy);

        double paidAmt = splits.stream().mapToDouble(Split::getAmount).sum();
        // update paid amt
        paidUserSheet.addTotalPaid(paidAmt);


        for(Split userSplit : splits){
            User participant = userSplit.getUser();

            BalanceSheet userSheet = group.getBalanceSheet(participant);

            // update expense amt
            userSheet.addTotalExpense(userSplit.getAmount());

            // update balances

            if (participant!= paidBy) {
                // add you owe
                userSheet.addBalance(paidBy,-userSplit.getAmount());
                // add you get
                paidUserSheet.addBalance(participant,userSplit.getAmount());
            }

        }
    }

}
