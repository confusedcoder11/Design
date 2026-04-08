package org.bhupendra.year26.coupanManagementSystem;


import lombok.Getter;

@Getter
public class Cart {
    String userId;
    String restaurantId;
    double value;

    public Cart(String userId,String restaurantId, double value) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.value = value;
    }
}
