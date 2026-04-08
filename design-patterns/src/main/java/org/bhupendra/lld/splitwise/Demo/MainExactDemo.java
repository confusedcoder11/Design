package org.bhupendra.lld.splitwise.Demo;

import org.bhupendra.lld.splitwise.*;

import java.util.ArrayList;
import java.util.List;

public class MainExactDemo {
    public static void main(String[] args) {
        ExpanseSplitManager expenseManager = ExpanseSplitManager.getInstance();

        // Create Users
        User user1 = new User("u1", "Alice", "alice@example.com");
        User user2 = new User("u2", "Bob", "bob@example.com");
        User user3 = new User("u3", "Charlie", "charlie@example.com");

        expenseManager.addUser(user1);
        expenseManager.addUser(user2);
        expenseManager.addUser(user3);

        // Create Group
        Group rentGroup = new Group("g1", "Monthly Rent");
        rentGroup.addUser(user1);
        rentGroup.addUser(user2);
        rentGroup.addUser(user3);
        expenseManager.createGroup(rentGroup);

        // Add Expense - Exact Split
        List<Split> splits = new ArrayList<>();
        ExactSplit split1 = new ExactSplit(user1);
        split1.setAmountOrPercent(5000.0);
        // 50%
        ExactSplit split2 = new ExactSplit(user2);
        split2.setAmountOrPercent(3000.0);

        // 30%
        ExactSplit split3 = new ExactSplit(user3);
        split3.setAmountOrPercent(2000.0);

        splits.add(split1);
        splits.add(split2);
        splits.add(split3);

        Expense expense = new Expense(
                "e1",
                user2, // Bob paid total 10,000
                10000.0,
                "Flat Rent",
                splits,
                new ExactSplitStrategy()
        );

        expenseManager.addExpense("g1", expense);

        // Show Balances
        System.out.println("Balances: ");
        expenseManager.showBalances(user1);
        expenseManager.showBalances(user2);
        expenseManager.showBalances(user3);
    }
}

