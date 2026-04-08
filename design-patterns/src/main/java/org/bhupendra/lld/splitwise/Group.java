package org.bhupendra.lld.splitwise;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class Group {
    @Getter
    private String id;
    private String name;
    @Getter
    private List<User> users;
    @Getter
    private List<Expense> expenses;

    public Group(String id, String name) {
        this.id = id;
        this.name = name;
        this.users = new ArrayList<>();
        this.expenses = new ArrayList<>();
    }

    public void addUser(User user){
        users.add(user);
    }
    public void removeUser(User user){
        users.remove(user);
    }
    public void addExpense(Expense expense){
        this.expenses.add(expense);
    }
}
