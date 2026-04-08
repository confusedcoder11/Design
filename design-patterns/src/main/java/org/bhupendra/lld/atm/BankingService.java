package org.bhupendra.lld.atm;

import java.util.HashMap;
import java.util.Map;

public class BankingService {
    private Map<String, Account> accounts;

    public BankingService() {
        this.accounts = new HashMap<>();
    }

    public Account getAccount(String accountNumber) {
        return this.accounts.get(accountNumber);
    }

    public Account createAccount(String accountNumber, Double balance) {
        Account account = new Account(accountNumber, balance);
        this.accounts.put(accountNumber, account);
        return account;
    }

    public void processTransaction(Transaction transaction) {
        transaction.process(this);
    }

}
