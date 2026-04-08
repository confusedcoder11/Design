package org.bhupendra.lld.pubSubSystem;

import lombok.Getter;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;


@Getter
public class Topic {
    private String topicName;
    private Priority priority;
    private Set<Subscriber> subscribers=new CopyOnWriteArraySet<>();

    public Topic(String topicName,Priority priority) {
        this.topicName = topicName;
        this.priority = priority;
    }

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }
}
