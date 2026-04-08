package org.bhupendra.lld.atm;

import java.util.concurrent.locks.ReentrantLock;

public class CashDispenser {
    private Double availableBalance;
    private ReentrantLock lock = new ReentrantLock();

    public CashDispenser(Double availableBalance) {
        this.availableBalance = availableBalance;
    }

    public void withdrawCash(Double amount) {
        lock.lock();
        try {
            if (availableBalance >= amount) {
                availableBalance -= amount;
            } else {
                throw new IllegalArgumentException("Insufficient cash in ATM.");
            }
        }finally {
            lock.unlock();
        }
    }

    public void depositCash(Double amount) {
        lock.lock();
        try {
            availableBalance += amount;
        }finally {
            lock.unlock();
        }
    }

    public synchronized Double getAvailableBalance() {
        return availableBalance;
    }
}
