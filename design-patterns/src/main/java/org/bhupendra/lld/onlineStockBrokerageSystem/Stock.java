package org.bhupendra.lld.onlineStockBrokerageSystem;

import lombok.Getter;

public class Stock {
    @Getter
    private String symbol;
    @Getter
    private String companyName;
    @Getter
    private Double currentPrice;

    public Stock(String symbol, String companyName, Double currentPrice) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.currentPrice = currentPrice;
    }

    public void updatePrice(Double updatedPrice) {
        this.currentPrice = updatedPrice;
    }
}
