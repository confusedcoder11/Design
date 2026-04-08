package org.bhupendra.lld.digitalWaletSystem;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;


@Getter
public class Account {
    private String accountNumber;
    private Currency currency;
    private Double balance;
    private List<Transaction> transactions;
    private ReentrantLock lock = new ReentrantLock();

    public Account(String accountNumber, Currency currency, Double balance) {
        this.accountNumber = accountNumber;
        this.currency = currency;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public boolean debit(double amount) {
        lock.lock();
        try {
            if(balance >= amount) {
                balance -= amount;
                return true;
            }
            return false;
        }finally {
            lock.unlock();
        }
    }

    public void credit(double amount) {
        lock.lock();
        try {
            balance += amount;
        }finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", currency=" + currency +
                ", balance=" + balance +
                '}';
    }

    public void addTransaction(Transaction transaction) {
        lock.lock();
        try {
            transactions.add(transaction);
        }
        finally {
            lock.unlock();
        }
    }

}
