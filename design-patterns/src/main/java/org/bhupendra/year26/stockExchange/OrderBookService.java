package org.bhupendra.year26.stockExchange;

import lombok.Getter;

import java.util.PriorityQueue;

@Getter
public class OrderBookService {
//    buyBook -> max heap, time first -> because seller will match to buyer & want to get maximum
    private PriorityQueue<Order> buyBook = new PriorityQueue<>(
        (a,b) ->{
            if(a.getPrice() != b.getPrice()){
                return Double.compare(b.getPrice(), a.getPrice());
            }
            return Long.compare(a.getTimestamp(), b.getTimestamp());
        }
    );
//    sellBook -> min heap, time first -> because buyer want to match to seller & want to get minimum
    private PriorityQueue<Order> sellBook = new PriorityQueue<>(
            (a,b) ->{
                if(a.getPrice() != b.getPrice()){
                    return Double.compare(a.getPrice(), b.getPrice());
                }
                return Long.compare(a.getTimestamp(), b.getTimestamp());
            }
    );
}
