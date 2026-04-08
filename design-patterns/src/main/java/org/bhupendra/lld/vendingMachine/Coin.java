package org.bhupendra.lld.vendingMachine;

import lombok.Getter;

public enum Coin {
    ONE(1.0),
    TWO(2.0),
    FIVE(5.0),
    TEN(10.0);

    @Getter
    private final double value;

    Coin(double value) {
        this.value=value;
    }
}
