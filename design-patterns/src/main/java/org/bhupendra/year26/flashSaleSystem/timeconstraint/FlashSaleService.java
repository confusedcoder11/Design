package org.bhupendra.year26.flashSaleSystem.timeconstraint;


import org.bhupendra.year26.flashSaleSystem.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;


/***
 What Collections.synchronizedList() Does
     It wraps the list and adds:
     synchronized (mutex) {
        list.add(...)
     }

    So every operation becomes mutually exclusive.

 Important Interview Point
    It is coarse-grained locking (one global lock).
    If high write traffic → becomes bottleneck.

    For heavy concurrent systems, we would prefer:
        CopyOnWriteArrayList (read-heavy)
        or async queue to DB

 * */
public class FlashSaleService {
    private final FlashSale flashSale;
    private final List<Order> orderDB;

    public FlashSaleService(FlashSale flashSale) {
        this.flashSale = flashSale;
        this.orderDB = Collections.
                synchronizedList(new ArrayList<>());
    }

    public void tryPurchase(String userId,int qty){
        boolean success = flashSale.purchase(userId,qty);

        if(success){
            Order order = new Order(UUID.randomUUID().toString(),
                    userId,flashSale.getSaleId());

            orderDB.add(order);
        }


    }

    public int totalOrders() {
        return orderDB.size();
    }
}
