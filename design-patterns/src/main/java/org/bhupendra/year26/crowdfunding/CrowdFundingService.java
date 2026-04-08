package org.bhupendra.year26.crowdfunding;

import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Why NOT Directly Debit Balance?
 (With a Real Example)
 Scenario
 Total shares left: 5
 Each share costs £10
 User A and User B both try to buy 5 shares
 Both have £100 in their Wise account
 ❌ Naive Design (Direct Debit First)
 Flow
 1. Check balance
 2. Debit balance
 3. Assign shares

 Timeline (Concurrency)
 | Time | User A                  | User B                  |
 | ---- | ----------------------- | ----------------------- |
 | T1   | Check balance (£100 OK) | Check balance (£100 OK) |
 | T2   | Debit £50               | Debit £50               |
 | T3   | Assign 5 shares         | ❌ No shares left        |

 User B lost £50
 No shares available
 Now you must:
     Refund money
     Handle partial failure
     Explain to customer
     Reconcile ledger

 👉 Money moved before resource was guaranteed
 ❌ Worse Case: System Crash
     Debit succeeds
     ↓
     System crashes before share assignment

     Now:
         Money is gone
         Shares not assigned
         Manual reconciliation required (🚨 financial incident)

 ✅ Correct Design: Reservation First
 Flow
 1. Reserve shares (fast, internal)
 2. Validate balance (read-only)
 3. Debit balance (single call)
 4. Confirm order


 | Time | User A             | User B              |
 | ---- | ------------------ | ------------------- |
 | T1   | Reserve 5 shares ✅ | ❌ Reservation fails |
 | T2   | Check balance      | —                   |
 | T3   | Debit £50          | —                   |
 | T4   | Order complete     | —                   |


 ✔ No money lost
 ✔ No refunds
 ✔ No reconciliation
 * */

public class CrowdFundingService {
    private final ShareInventory shareInventory;
    private final BalanceService balanceService;
    private ConcurrentHashMap<String ,Order> orders;

    public CrowdFundingService(ShareInventory shareInventory, BalanceService balanceService) {
        this.shareInventory = shareInventory;
        this.balanceService = balanceService;
        this.orders = new ConcurrentHashMap<>();
    }

    public Order placeOrder(String userId, int quantity) {
        Order order = new Order(userId, quantity);
        orders.put(userId, order);

        // Step 1: Reserve shares
        if(!shareInventory.reserveInventory(quantity)){
            order.setStatus(OrderStatus.FAILED);
            return order;
        }

        // Step 2: Check balance (read-only)
        // Doing balance check only after reserve, because we don't want load on
        // balance service
        if(!balanceService.hasSufficientBalance(userId,order.getAmount())){
            // rollback the shares
            shareInventory.rollbackInventory(quantity);
            order.setStatus(OrderStatus.FAILED);
            return order;
        }
        order.setStatus(OrderStatus.RESERVED);
        return order;
    }

    public boolean confirmOrder(String orderId){
        Order order = orders.get(orderId);
        if(order == null || order.getStatus() != OrderStatus.RESERVED){
            return false;
        }
        // debit
        boolean isDebited = balanceService.debit(order.getUserId(),order.getAmount());
        if(!isDebited){
            // inventory rollback
            shareInventory.rollbackInventory(order.getQuantity());
            order.setStatus(OrderStatus.FAILED);
            return false;
        }

        order.setStatus(OrderStatus.CONFIRMED);
        return true;
    }

    public void cancelOrder(String orderId){
    }
}
