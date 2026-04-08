package org.bhupendra.year26.fromAI.ordernotification.repository;

import org.bhupendra.year26.fromAI.ordernotification.model.Subscription;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SubscriptionRepo {
    private final Map<String, Subscription> subscriptionsByStakeholder = new ConcurrentHashMap<>();

    public void save(Subscription subscription) {
        subscriptionsByStakeholder.put(subscription.getStakeholderId(), subscription);
    }

    public Subscription getByStakeholderId(String stakeholderId) {
        return subscriptionsByStakeholder.get(stakeholderId);
    }

    public void delete(String stakeholderId) {
        subscriptionsByStakeholder.remove(stakeholderId);
    }
}
