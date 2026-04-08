package org.bhupendra.year26.crowdfunding;

import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class BalanceService {
    private final ConcurrentHashMap<String, BigDecimal> balances = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, ReentrantLock> locks = new ConcurrentHashMap<>();


    public BalanceService() {
        balances.put("user1", BigDecimal.valueOf(100000.0));
        balances.put("user2", BigDecimal.valueOf(500.0));
    }

    public boolean hasSufficientBalance(String userId, BigDecimal amount) {
        return balances.getOrDefault(userId, BigDecimal.ZERO).compareTo(amount) >= 0;
    }

    public boolean debit(String userId, BigDecimal amount) {
        locks.putIfAbsent(userId, new ReentrantLock());
        ReentrantLock lock = locks.get(userId);
        lock.lock();
        try {
            BigDecimal balance = balances.get(userId);
            if(balance.compareTo(amount) <= 0){
                return false;
            }
            balances.put(userId, balance.subtract(amount));
            return true;
        }finally {
            lock.unlock();
        }
    }

}
