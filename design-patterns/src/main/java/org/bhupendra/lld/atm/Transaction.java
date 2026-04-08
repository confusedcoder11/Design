package org.bhupendra.lld.atm;

import java.util.Date;

public abstract class Transaction {
    protected String accountNumber;
    protected Double amount;
    protected Date timestamp;

    public Transaction(String accountNumber, Double amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.timestamp = new Date();
    }

    public abstract void process(BankingService bankingService);
}
