package org.bhupendra.lld.vendingMachine;

import lombok.Getter;

@Getter
public class Product {
    private String productName;
    private Double price;

    public Product(String productName, Double price) {
        this.productName = productName;
        this.price = price;
    }
}
