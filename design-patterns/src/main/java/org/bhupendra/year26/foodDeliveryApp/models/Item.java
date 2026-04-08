package org.bhupendra.year26.foodDeliveryApp.models;

import lombok.Getter;

@Getter
public class Item {
    private final String name;
    private final double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }


}
