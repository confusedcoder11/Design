package org.bhupendra.lld.FoodDeliveryApp;


import lombok.Getter;

@Getter
public class Customer {
    private String id;
    private String name;
    private String email;
    private String phone;

    public Customer(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}
