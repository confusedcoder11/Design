package org.bhupendra.lld.onlineStockBrokerageSystem;

public class InsufficientStockException extends Exception{
    public InsufficientStockException(String message) {
        super(message);
    }
}
