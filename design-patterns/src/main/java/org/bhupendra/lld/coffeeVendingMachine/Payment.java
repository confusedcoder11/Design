package org.bhupendra.lld.coffeeVendingMachine;


import lombok.Getter;
import lombok.Setter;

@Getter
public class Payment {
    String paymentType;
    Integer amount;

    public Payment(Integer amount,String paymentType) {
        this.paymentType = paymentType;
        this.amount = amount;
    }
}
