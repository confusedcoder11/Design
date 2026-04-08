package org.bhupendra.lld.onlineStockBrokerageSystem;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.StampedLock;

public class Portfolio {
    @Getter
    private Map<String,Integer> holdings;
    public Portfolio() {
        this.holdings = new ConcurrentHashMap<>();
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public synchronized void addStock(Stock stock,Integer quantity) {
        holdings.merge(stock.getSymbol(),quantity,Integer::sum);
    }

    public synchronized void unHoldStock(Stock stock,Integer quantity) throws InsufficientStockException {
        String symbol = stock.getSymbol();
        Integer currQty=holdings.getOrDefault(symbol,0);
        Integer remainingQty=currQty-quantity;

        if(remainingQty<0) {
            throw new InsufficientStockException("Not enough stocks to sell");
        }
        else if(remainingQty==0) {
            holdings.remove(symbol);
        }
        else{
            holdings.put(symbol,remainingQty);
        }
    }
}
