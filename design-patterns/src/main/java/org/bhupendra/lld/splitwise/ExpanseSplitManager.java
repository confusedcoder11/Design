package org.bhupendra.lld.splitwise;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ExpanseSplitManager {
    private static ExpanseSplitManager instance;
    private Map<String,User> users;
    private Map<String,Group> groups;

    private ExpanseSplitManager() {
        this.users = new ConcurrentHashMap<>();
        this.groups = new ConcurrentHashMap<>();
    }
    public synchronized static ExpanseSplitManager getInstance() {
        if (instance == null) {
            return new ExpanseSplitManager();
        }
        return instance;
    }

    public synchronized void addUser(User user) {
        this.users.put(user.getId(), user);
    }
    public synchronized void createGroup(Group group) {
        this.groups.put(group.getId(), group);
    }

    public void addExpense(String groupId,Expense expense) {
        synchronized(this){
            Group group = groups.get(groupId);
            if (group != null) {
                // no need to validate here because client will handle validation while creating expense only
                // if create expense not valid it will not come till here
                group.addExpense(expense);
                settleBalances(expense);
            }
        }
    }

    private void settleBalances(Expense expense) {
        User paidBy=expense.getPaidBy();
        for(Split split:expense.getSplits()) {
            User user=split.getUser();
            Double splitAmount=split.getAmountOrPercent();
            if(paidBy==user) continue;
            paidBy.getBalanceSheet().put(user,
                    splitAmount + paidBy.getBalanceSheet().getOrDefault(user,0.0));
            user.getBalanceSheet().put(paidBy, user.getBalanceSheet().getOrDefault(paidBy,0.0)
            -splitAmount);
        }
    }

    public synchronized void showBalances(User user) {
        for (Map.Entry<User, Double> entry : user.getBalanceSheet().entrySet()) {
            if (entry.getValue() != 0) {
                Double balance=entry.getValue();
                if(balance<0){
                    System.out.println("You " + user.getName() + " owes " + entry.getKey().getName() + ": " + -1.0*entry.getValue());
                }else{
                    System.out.println("User " + entry.getKey().getName() + " owes " + "You "+  user.getName() + ": " + entry.getValue());

                }

            }
        }
    }

}
