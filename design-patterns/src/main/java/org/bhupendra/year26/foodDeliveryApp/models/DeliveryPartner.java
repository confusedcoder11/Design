package org.bhupendra.year26.foodDeliveryApp.models;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
public class DeliveryPartner {
    private final String name;

    private final AtomicBoolean isAvailable =
            new AtomicBoolean(true);

    public DeliveryPartner(String name) {
        this.name = name;
    }

    // To handle multiple restaurant trying to
    // reserve same delivery partner
    // handle concurrent updates
    public boolean tryReserving(){
        return isAvailable.compareAndSet(true,false);
    }
}
