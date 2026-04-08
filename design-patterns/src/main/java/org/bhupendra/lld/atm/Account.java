package org.bhupendra.lld.atm;


import lombok.Getter;

import java.util.concurrent.locks.ReentrantLock;

public class Account {
    private String accountNumber;
    private Double balance;
    private ReentrantLock lock = new ReentrantLock();

    public Account(String accountNumber, Double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        lock.lock();
        try {
            balance += amount;
        }finally {
            lock.unlock();
        }
    }

    public void withdraw(double amount) {
        lock.lock();
        try {
            if (balance >= amount) {
                balance-= amount;
            } else {
                throw new IllegalArgumentException("Insufficient cash in ATM.");
            }
        }finally {
            lock.unlock();
        }
    }

    public Double getBalance() {
        lock.lock();
        try {
            return balance;
        }finally {
            lock.unlock();
        }
    }

}
