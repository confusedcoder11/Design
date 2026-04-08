package org.bhupendra.lld.onlineStockBrokerageSystem;

import lombok.Getter;

import java.util.concurrent.locks.ReentrantLock;

public class Account {
    @Getter
    private String accountId;
    @Getter
    private User user;
    private Double balance;
    private ReentrantLock lock;
    @Getter
    private Portfolio portfolio;
    public Account(String accountId, User user) {
        this.user = user;
        this.accountId = accountId;
        this.lock = new ReentrantLock();
        this.balance = 0.0;
        this.portfolio = new Portfolio();
    }

    public void deposit(double amount) {
        lock.lock();
        try {
            balance += amount;
        }finally {
            lock.unlock();
        }
    }

    public void withdraw(Double amount) throws InsufficientFundException {
        lock.lock();
        try {
            if(balance < amount) {
                throw new InsufficientFundException("Not enough funds");
            }
            balance -= amount;
        }finally {
            lock.unlock();
        }
    }

    public Double getBalance(){
        lock.lock();
        try {
            return balance;
        }finally {
            lock.unlock();
        }
    }


}
