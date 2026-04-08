package org.bhupendra.lld.onlineStockBrokerageSystem;

public abstract class Order {
    
    protected String orderId;
    protected Account account;
    protected OrderStatus status;
    protected Integer quantity;
    protected Stock stock;
    protected Double price;

    public Order(String orderId, Account account, Stock stock,Integer quantity,Double price) {
        this.orderId = orderId;
        this.account = account;
        this.status = OrderStatus.PENDING;
        this.quantity = quantity;
        this.stock = stock;
        this.price = price;
    }

    public abstract void execute() throws Exception;

    public OrderStatus getOrderStatus() {
        return status;
    }
}
