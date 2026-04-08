package org.bhupendra.lld.FoodDeliveryApp;


import lombok.Getter;

@Getter
public class OrderItem {
    private MenuItem menuItem;
    private Integer quantity;

    public OrderItem(MenuItem menuItem, Integer quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public Double getOrderPrice() {
        return menuItem.getPrice()*quantity;
    }
}
