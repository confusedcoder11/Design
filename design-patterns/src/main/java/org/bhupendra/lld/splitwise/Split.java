package org.bhupendra.lld.splitwise;

import lombok.Getter;
import lombok.Setter;

public abstract class Split {
    @Getter
    private User user;
    @Getter
    @Setter
    private Double amountOrPercent;

    public Split(User user) {
        this.user = user;
    }
}

