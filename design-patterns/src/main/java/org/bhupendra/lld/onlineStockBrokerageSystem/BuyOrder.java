package org.bhupendra.lld.onlineStockBrokerageSystem;

public class BuyOrder extends Order {

    public BuyOrder(String orderId, Account account, Stock stock,Integer quantity,Double price) {
        super(orderId, account, stock,quantity,price);
    }

    @Override
    public void execute() throws Exception {
        Double totalAmount= price*quantity;
        account.withdraw(totalAmount);
        account.getPortfolio().addStock(stock,quantity);
        status=OrderStatus.EXECUTED;
    }
}
