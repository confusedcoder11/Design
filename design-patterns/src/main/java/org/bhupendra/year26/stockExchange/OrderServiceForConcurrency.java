package org.bhupendra.year26.stockExchange;

import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

public class OrderServiceForConcurrency {
    private final Map<String, BlockingQueue<Order>> symbolQueues;

    public OrderServiceForConcurrency(){
        this.symbolQueues = new ConcurrentHashMap<>();
    }

    public void submitOrder(Order order){
        validateOrder(order);

        // Route order to the queue of its symbol
        BlockingQueue<Order> queue =
                symbolQueues.computeIfAbsent(
                        order.getSymbol(),
                        this::startWorkerForSymbol
                );

        queue.offer(order);
    }

    /**
     * Creates a queue AND starts a dedicated worker thread
     * for a given stock symbol.
     */
    private BlockingQueue<Order> startWorkerForSymbol(String symbol) {

        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();

        Thread worker = new Thread(() -> {

            // Each symbol has its own order book and matching engine
            OrderBookService orderBook = new OrderBookService();
            MatchingEngine matchingEngine = new MatchingEngine(orderBook);

            while (true) {
                try {
                    // Take next order (blocks if queue is empty)
                    Order order = queue.take();

                    // Sequential processing → NO RACE CONDITIONS
                    matchingEngine.placeOrder(order);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception ex) {
                    // Important: avoid killing the worker thread
                    System.err.println(
                            "Error processing order for symbol " + symbol + ": " + ex
                    );
                }
            }
        });

        worker.setName("Matching-Worker-" + symbol);
        worker.start();

        return queue;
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
