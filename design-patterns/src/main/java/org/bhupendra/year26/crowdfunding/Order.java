package org.bhupendra.year26.crowdfunding;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class Order {
    private final String id;
    private final String userId;
    private final Integer quantity;
    private final BigDecimal amount;
    @Setter
    private OrderStatus status;

    public Order(String userId, Integer quantity) {
        this.id = UUID.randomUUID().toString();
        this.userId = userId;
        this.quantity = quantity;
        this.amount = BigDecimal.valueOf(quantity*10);
        this.status = OrderStatus.CREATED;
    }

}
