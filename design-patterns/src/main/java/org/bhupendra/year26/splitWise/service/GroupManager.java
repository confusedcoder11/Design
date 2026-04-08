package org.bhupendra.year26.splitWise.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.splitWise.*;
import org.bhupendra.year26.splitWise.strategy.SplitType;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@AllArgsConstructor
public class GroupManager {
    private final GroupRepo repo;
    private final ExpenseService expenseService;
    private final DebtSimplificationService simplifier;


    public String createGroup(String name, List<User> members) {
        String groupId = UUID.randomUUID().toString();
        Group g = new Group(groupId,name);
        for(User member : members){
            g.addMember(member);
        }
        repo.save(g);
        return groupId;
    }


    public void addExpense(String groupId,
                           String desc,
                           double paidAmt,
                           User paidBy,
                           List<User> participants,
                           SplitType splitType,
                           Map<User,Double> metadata) {

        Group g = repo.findById(groupId);
        expenseService.addExpense(desc, paidAmt, paidBy, participants, splitType, metadata, g);

    }

    public void printBalances(String groupId) {
        Group g = repo.findById(groupId);
        g.getMembers().forEach(u -> {
            BalanceSheet sheet = g.getBalanceSheet(u);
            sheet.printBalanceSheet(u);
        });
    }

    public void simplifyDebts(String groupId) {
        Group g = repo.findById(groupId);
        simplifier.simplify(g);
    }
}
