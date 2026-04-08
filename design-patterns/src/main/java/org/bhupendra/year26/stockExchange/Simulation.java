package org.bhupendra.year26.stockExchange;


import java.math.BigDecimal;
import java.util.List;

public class Simulation {
    public static void main(String[] args) {
        OrderBookService orderBookService = new OrderBookService();
        MatchingEngine engine = new MatchingEngine(orderBookService);

        OrderService orderService = new OrderService(engine);

        Order buy  = new Order("orderId1","userId1","symbol",OrderType.BUY, 100,10);
        Order sell  = new Order("orderId2","userId2","symbol",OrderType.SELL, 90,10);

        List<Trade> trades1 = orderService.submitOrder(buy);
        List<Trade> trades2 = orderService.submitOrder(sell);

        trades2.forEach(t ->
                System.out.println("Trade: " + t.getQuantity() + " @ " + t.getPrice())
        );
    }
}
