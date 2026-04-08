package org.bhupendra.year26.currencyManuplation;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AccountService {
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public void createAccount(String id, String currency, BigDecimal amount) {
        Account account = new Account(id, currency, amount);
        accounts.put(id, account);
    }

    public void debit(String id, BigDecimal amount) {
        Account account = accounts.get(id);
        account.debit(amount);
    }

    public void credit(String id, BigDecimal amount) {
        Account account = accounts.get(id);
        account.credit(amount);
    }

    void printBalances() {
        accounts.values().forEach(System.out::println);
    }
}
