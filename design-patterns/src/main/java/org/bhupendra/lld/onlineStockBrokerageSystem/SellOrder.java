package org.bhupendra.lld.onlineStockBrokerageSystem;

public class SellOrder extends Order {

    public SellOrder(String orderId, Account account, Stock stock,Integer quantity,Double price) {
        super(orderId, account, stock,quantity,price);
    }

    @Override
    public void execute() throws Exception {
        Double totalAmount= price*quantity;
        account.deposit(totalAmount);
        account.getPortfolio().unHoldStock(stock,quantity);
        status=OrderStatus.EXECUTED;
    }
}
