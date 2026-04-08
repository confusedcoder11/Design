package org.bhupendra.year26.stockExchange;


import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

public class OrderService {
    private final MatchingEngine engine;
    private final Map<String, BlockingDeque<Order>> symbolQueus;

    public OrderService(MatchingEngine engine){
        this.engine = engine;
        this.symbolQueus = new ConcurrentHashMap<>();
    }

    public List<Trade> submitOrder(Order order){
        validateOrder(order);
        return engine.placeOrder(order);
    }

    private void validateOrder(Order order){
        if(order.getQuantity()<0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if(order.getPrice() <0){
            throw new IllegalArgumentException("Price must be greater than zero");
        }
    }

}
