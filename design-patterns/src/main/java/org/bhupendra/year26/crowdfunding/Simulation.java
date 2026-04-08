package org.bhupendra.year26.crowdfunding;

import java.math.BigDecimal;

public class Simulation {
    public static void main(String[] args) {
        // provide api to reserve inventory
        ShareInventory shareInventory = new ShareInventory();
        // provide api to debit balance
        BalanceService balanceService = new BalanceService();

        CrowdFundingService crowdFundingService = new CrowdFundingService(shareInventory,balanceService);

        Order order;
        order = crowdFundingService.placeOrder("user1", 100);
        System.out.println("Order status after reserve: " + order.getStatus());

        boolean success = crowdFundingService.confirmOrder(order.getId());

        System.out.println("Final status: " + order.getStatus());
        System.out.println("Shares left: " + shareInventory.remaining());


    }
}
