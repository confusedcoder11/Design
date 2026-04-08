package org.bhupendra.year26.splitWise;

import lombok.Getter;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class Group {
    private String id;
    private String name;
    private List<User> members;
    private List<Expense> expenses;
    private Map<User, BalanceSheet> balanceSheets;

    public Group(String id,String name){
        this.id=id;
        this.name=name;
        this.members=new ArrayList<>();
        this.expenses=new ArrayList<>();
        this.balanceSheets = new HashMap<>();
    }

    public void addMember(User user){
        members.add(user);
        balanceSheets.putIfAbsent(user,new BalanceSheet());
    }

    public void addExpense(Expense expense){
        expenses.add(expense);
    }

    public BalanceSheet getBalanceSheet(User user){
        return balanceSheets.get(user);
    }

}
