package org.bhupendra.lld.digitalWaletSystem;


import lombok.Getter;

import java.util.Date;

@Getter
public class Transaction {
    private String id;
    private Account fromAccount;
    private Account toAccount;
    private Double amount;
    private Currency currency;
    private Date date;
    private String status;

    public Transaction(String id, Account fromAccount, Account toAccount, Double amount, Currency currency) {
        this.id = id;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.currency = currency;
        this.status="PENDING";
        this.date = new Date();
    }

    public void markSuccess(){
        this.status="SUCCESS";
    }

    public void markFailure(){
        this.status="FAILURE";
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", fromAccount=" + fromAccount +
                ", toAccount=" + toAccount +
                ", amount=" + amount +
                ", date=" + date +
                ", status='" + status + '\'' +
                '}';
    }
}
