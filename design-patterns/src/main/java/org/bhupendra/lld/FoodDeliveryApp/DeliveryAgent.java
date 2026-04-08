package org.bhupendra.lld.FoodDeliveryApp;


import lombok.Getter;

@Getter
public class DeliveryAgent {
    private String id;
    private String name;
    private String phone;
    private boolean isAvailable;

    public DeliveryAgent(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.isAvailable = false;
    }

    public void makeAvailable() {
        isAvailable=true;
    }

    public void makeUnavailable() {
        isAvailable=false;
    }
}
