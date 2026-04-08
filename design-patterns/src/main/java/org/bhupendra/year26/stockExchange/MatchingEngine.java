package org.bhupendra.year26.stockExchange;

import java.util.*;

public class MatchingEngine {
    private OrderBookService orderBookService;

    public MatchingEngine(OrderBookService orderBookService) {
        this.orderBookService = orderBookService;
    }


    public List<Trade> placeOrder(Order order) {
        if(order.getType() == OrderType.BUY){
            return matchBuy(order);
        }
        if(order.getType() == OrderType.SELL){
            return matchSell(order);
        }
        return Collections.emptyList();
    }


    public List<Trade> matchBuy(Order buyOrder) {
        // match to seller
        List<Trade> trades = new ArrayList<>();
        PriorityQueue<Order> sellBook = orderBookService.getSellBook();
        while (!sellBook.isEmpty()
                && buyOrder.getQuantity()>0
                && sellBook.peek().getPrice()<=buyOrder.getPrice()
        ){
            Order sellOrder = sellBook.poll();
            // take trade quantity
            int tradeQty = Math.min(buyOrder.getQuantity(), sellOrder.getQuantity());
            double tradePrice = sellOrder.getPrice();

            sellOrder.setQuantity(sellOrder.getQuantity() - tradeQty);
            buyOrder.setQuantity(buyOrder.getQuantity() - tradeQty);

            trades.add(createTrade(buyOrder,sellOrder,tradeQty, tradePrice));

            if(sellOrder.getQuantity()>0){
                sellBook.offer(sellOrder);
            }
        }

        if(buyOrder.getQuantity()>0){
            orderBookService.getBuyBook().offer(buyOrder);
        }
        return  trades;
    }


    public List<Trade> matchSell(Order sellOrder) {
        // match to buyer
        List<Trade> trades = new ArrayList<>();
        PriorityQueue<Order> buyBook = orderBookService.getBuyBook();
        while (!buyBook.isEmpty()
                && sellOrder.getQuantity()>0
                && sellOrder.getPrice()<=buyBook.peek().getPrice()
        ){
            Order buyOrder = buyBook.poll();
            // take trade quantity
            int tradeQty = Math.min(buyOrder.getQuantity(), sellOrder.getQuantity());
            double tradePrice = buyOrder.getPrice();

            sellOrder.setQuantity(sellOrder.getQuantity() - tradeQty);
            buyOrder.setQuantity(buyOrder.getQuantity() - tradeQty);

            trades.add(createTrade(buyOrder,sellOrder,tradeQty, tradePrice));

            if(buyOrder.getQuantity()>0){
                buyBook.offer(buyOrder);
            }
        }

        if(sellOrder.getQuantity()>0){
            orderBookService.getSellBook().offer(sellOrder);
        }
        return  trades;
    }

    private Trade createTrade(Order buy, Order sell, int qty, double price) {
        return new Trade(
                UUID.randomUUID().toString(),
                buy.getOrderId(),
                sell.getOrderId(),
                buy.getSymbol(),
                price,
                qty
        );
    }
}
