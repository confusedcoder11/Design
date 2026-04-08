package org.bhupendra.lld.vendingMachine;

import lombok.Getter;

public enum Note {
    TEN(10.0),
    TWENTY(20.0),
    FIFTY(50.0),
    HUNDRED(100.0);

    @Getter
    private final double value;

    Note(double value) {
        this.value=value;
    }
}
