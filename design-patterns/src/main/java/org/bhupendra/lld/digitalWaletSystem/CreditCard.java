package org.bhupendra.lld.digitalWaletSystem;

import lombok.Getter;

@Getter
public class CreditCard extends PaymentMethod{
    private String cardNumber;
    public CreditCard(String id,String cardNumber) {
        this.id = id;
        this.cardNumber = cardNumber;
    }
    @Override
    public boolean process() {
        System.out.println("Processing CreditCard Payment");
        return true;
    }
}
