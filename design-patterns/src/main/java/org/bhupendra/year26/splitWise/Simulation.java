package org.bhupendra.year26.splitWise;


import org.bhupendra.year26.splitWise.service.BalanceSheetService;
import org.bhupendra.year26.splitWise.service.DebtSimplificationService;
import org.bhupendra.year26.splitWise.service.ExpenseService;
import org.bhupendra.year26.splitWise.service.GroupManager;
import org.bhupendra.year26.splitWise.strategy.SplitType;

import java.util.List;

public class Simulation {
    public static void main(String[] args){
        // users
        User shubh = new User("u1", "Shubh");
        User bob   = new User("u2", "Bob");
        User tom   = new User("u3", "Tom");
        User jake  = new User("u4", "Jake");

        // group repo
        GroupRepo groupRepo =  new InMemoryGroupRepo();
        BalanceSheetService balanceService = new BalanceSheetService();
        ExpenseService expenseService = new ExpenseService(balanceService);
        DebtSimplificationService simplifier = new DebtSimplificationService();

        GroupManager groupManager = new GroupManager(groupRepo, expenseService,simplifier);


        /* ---------- create groups ---------- */
        String goaGroupId = groupManager.createGroup("Goa Trip", List.of(shubh, bob, tom));
        String miscGroup  = groupManager.createGroup("Non-Group Expenses", List.of(shubh, bob, tom, jake));

        /* ---------- add expenses ---------- */
        groupManager.addExpense(
                goaGroupId,
                "Lunch Day - 1",
                100,
                shubh,
                List.of(shubh,bob),
                SplitType.EQUAL,
                null // metadata -> % share in case of % split type
        );

        groupManager.addExpense(
                goaGroupId,
                "Lunch Day-2",
                100,
                bob,
                List.of(bob, tom),
                SplitType.EQUAL,
                null);

        /* ---------- simplify & print ---------- */
        groupManager.simplifyDebts(goaGroupId);
        groupManager.printBalances(goaGroupId);

    }
}
