package org.bhupendra.year26.foodDeliveryApp.models;


import lombok.Getter;

@Getter
public class OrderItem {
    private final Item item;
    private final int quantity;


    public OrderItem(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public double getCost(){
        return item.getPrice() * quantity;
    }
}
