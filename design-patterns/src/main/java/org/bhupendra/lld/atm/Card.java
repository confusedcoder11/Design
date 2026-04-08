package org.bhupendra.lld.atm;


import lombok.Getter;

@Getter
public class Card {
    private String cardNumber;
    private String pin;

    public Card(String cardNumber, String pin) {
        this.cardNumber = cardNumber;
        this.pin = pin;
    }
}
