package org.bhupendra.year26.NotificationSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SubscriptionRepository {

    private final Map<String, Map<ChannelType,Boolean>> subscriptions
            = new ConcurrentHashMap<>();

    public void subscribe(String userId,ChannelType channel){
        subscriptions
                .computeIfAbsent(userId, k -> new ConcurrentHashMap<>())
                .put(channel,true);
    }
    public void unSubscribe(String userId,ChannelType channel){
        subscriptions
                .computeIfAbsent(userId, k -> new ConcurrentHashMap<>())
                .put(channel,false);
    }
    public boolean isSubscribedTo(String userId, ChannelType channel){
        return
                subscriptions.
                        getOrDefault(userId,new ConcurrentHashMap<>())
                        .getOrDefault(channel,false);
    }


}
