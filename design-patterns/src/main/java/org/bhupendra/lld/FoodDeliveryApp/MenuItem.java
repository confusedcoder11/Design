package org.bhupendra.lld.FoodDeliveryApp;


import lombok.Getter;
import lombok.Setter;

@Getter
public class MenuItem {
    private String id;
    private String name;
    private String description;
    private Double price;
    private boolean isActive;

    public MenuItem(String id, String name, String description, Double price, boolean isActive) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.isActive = isActive;
    }

    public void makeActive() {
        isActive=true;
    }

    public void makeInactive() {
        isActive=false;
    }

    public void updatePrice(Double price) {
        this.price = price;
    }

}
