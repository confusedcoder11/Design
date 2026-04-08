package org.bhupendra.year26.stockExchange;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
public class Trade {
    private String tradeId;
    private String buyOrderId;
    private String sellOrderId;
    private String symbol;
    private double price;
    @Setter
    private int quantity;
    private Long timestamp;

    public Trade(String tradeId, String buyOrderId, String sellOrderId, String symbol, double price, int quantity) {
        this.tradeId = tradeId;
        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = System.currentTimeMillis();
    }

}
