package org.bhupendra.lld.onlineStockBrokerageSystem;

public class InsufficientFundException extends Exception{
    public InsufficientFundException(String message) {
        super(message);
    }
}
