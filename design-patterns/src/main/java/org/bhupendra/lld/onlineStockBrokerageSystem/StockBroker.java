package org.bhupendra.lld.onlineStockBrokerageSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StockBroker {
    private Map<String, Stock> stocks;
    private Map<String,Account> accounts;

    private static StockBroker stockBroker;

    private StockBroker() {
        this.stocks=new ConcurrentHashMap<>();
        this.accounts=new ConcurrentHashMap<>();
    }

    public static StockBroker getInstance() {
        if (stockBroker == null) {
            synchronized (StockBroker.class) {
                if(stockBroker == null) {
                    stockBroker= new StockBroker();
                }
            }
        }
        return stockBroker;
    }

    public Account createAccount(String accountId,User user) {
        Account account = new Account(accountId,user);
        accounts.put(accountId,account);
        return account;
    }

    // To register new stock in stock market
    public void addStock(Stock stock){
        stocks.put(stock.getSymbol(),stock);
    }

    public void placeOrder(Order order) throws Exception {
        synchronized (this) {
            order.execute();
        }

    }

}
