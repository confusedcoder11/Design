package org.bhupendra.year26.currencyManuplation;


import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Account {
    private String id;
    private BigDecimal balance;
    private String currency;

    Account(String id, String currency, BigDecimal balance) {
        this.id = id;
        this.currency = currency;
        this.balance = balance;
    }

    public String toString() {
        return id + " | " + currency + " | Balance: " + balance;
    }

    public void debit(BigDecimal amount) {
        synchronized (this) {
            if (balance.compareTo(amount) < 0) {
                System.err.println("Insufficient funds to debit " + amount);
                return;
            }
            balance = balance.subtract(amount);
        }
    }

    public void credit(BigDecimal amount) {
        synchronized (this) {
            balance = balance.add(amount);
        }
    }

}
