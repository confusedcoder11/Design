package org.bhupendra.lld.FoodDeliveryApp;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;


@Getter
public class Restaurant {
    private String id;
    private String name;
    private String description;
    private String address;
    private List<MenuItem> menuItems;

    public Restaurant(String id, String name, String description, String address) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.address = address;
        menuItems = new ArrayList<MenuItem>();
    }

    public void addMenuItem(MenuItem menuItem) {
        this.menuItems.add(menuItem);
    }

    public void removeMenuItem(MenuItem menuItem) {
        this.menuItems.remove(menuItem);
    }

    public void makeMenuItemActive(MenuItem menuItem) {
        menuItem.makeActive();
    }

    public void makeMenuItemInactive(MenuItem menuItem) {
        menuItem.makeInactive();
    }


}
