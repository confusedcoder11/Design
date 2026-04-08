package org.bhupendra.year26.catalogSystemSwiggy;

import lombok.Getter;

@Getter
public class MenuItem {
    private final String itemId;
    private String itemName;
    private int price;

    private boolean available;

    public MenuItem(String itemId, String itemName, int price) {
        this.itemId=itemId;
        this.itemName=itemName;
        this.price=price;
        this.available = true;
    }

    public void markUnAvailable(){
        this.available=false;
    }

    public void markAvailable(){
        this.available=true;
    }

    @Override
    public String toString() {
        return itemName + " | ₹" + price + " | Available=" + available;
    }
}
