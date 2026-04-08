package org.bhupendra.year26.splitWise;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;


@Getter
public class BalanceSheet {
    Double totalPaid=0.0;
    Double totalExpense=0.0;
    Map<User,Double> balances=new HashMap<>();

    public void addTotalPaid(double amount) {
        this.totalPaid += amount;
    }

    public void addTotalExpense(double amount) {
        this.totalExpense += amount;
    }

    public void addBalance(User other, double amount) {
        balances.put(other, balances.getOrDefault(other, (double) 0)+amount);
        if(Math.abs(balances.get(other))<1e-6){
            balances.remove(other);
        }
    }

    public void clearBalance(){
        balances.clear();
    }

    public void printBalanceSheet(User me){
        double owed=0.0,getBack=0.0;
        for(Double amt : balances.values()){
            if(amt<0) owed+=amt;
            else getBack+=amt;
        }
        System.out.println("💵 Balance sheet of : " + me.getName());
        System.out.println("Total You Paid : " + totalPaid);
        System.out.println("Total Expense : " + totalExpense);
        System.out.println("Total You Owe : " + owed);
        System.out.println("Total You Get Back : " + getBack);

        for(Map.Entry<User,Double> entry : balances.entrySet()){
            double amt = entry.getValue();
            User other = entry.getKey();
            if (amt > 0)
                System.out.println("You get back " + amt + " from " + other.getName());
            else if (amt < 0)
                System.out.println("You owe " + (-amt) + " to " + other.getName());
        }
    }
}
