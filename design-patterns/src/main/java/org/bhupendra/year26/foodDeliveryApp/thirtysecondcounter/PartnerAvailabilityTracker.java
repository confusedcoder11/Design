package org.bhupendra.year26.foodDeliveryApp.thirtysecondcounter;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class PartnerAvailabilityTracker {

    private final Set<String> blockedPartners =
            ConcurrentHashMap.newKeySet();

    public boolean isAvailable(String partnerId) {
        return !blockedPartners.contains(partnerId);
    }

    public void block(String partnerId) {
        blockedPartners.add(partnerId);
        System.out.println("⛔ Partner temporarily blocked: " + partnerId);
    }
}

