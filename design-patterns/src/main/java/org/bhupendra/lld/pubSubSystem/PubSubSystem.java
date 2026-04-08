package org.bhupendra.lld.pubSubSystem;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PubSubSystem {
    private final ConcurrentHashMap<String,Topic> topics=new ConcurrentHashMap<>();
    private final ExecutorService executor= Executors.newCachedThreadPool();
    private static final int MAX_RETRIES = 1;

    public void publish(String topicName, Message message) {
        Topic topic = topics.get(topicName);
        if (topic != null) {
            for (Subscriber subscriber : topic.getSubscribers()) {
                executor.submit(()->{
                    deliverMessageWithRetries(message, subscriber);
                });
            }
        }else{
            System.out.printf("No topic found with name %s%n", topicName);
        }
    }

    private static void deliverMessageWithRetries(Message message, Subscriber subscriber) {
        int attempts = 1;
        while (attempts <= MAX_RETRIES) {
            try {
                subscriber.onMessage(message);
                return;
            }catch (Exception e) {
                attempts++;
                if (attempts > MAX_RETRIES) {
                    System.err.println("Failed to deliver message after retries to subscriber: " + e.getMessage());
                }
            }
        }
    }

    public void publishBatch(String topicName, List<Message> messages) {
        for(Message message : messages) {
            publish(topicName, message);
        }
    }

    public void subscribe(String topicName,Subscriber subscriber) {
        Topic topic = topics.get(topicName);
        if (topic != null) {
            topic.addSubscriber(subscriber);
        }else {
            throw new IllegalArgumentException("Topic does not exist!");
        }
    }

    public void unsubscribe(String topicName,Subscriber subscriber) {
        Topic topic = topics.get(topicName);
        if (topic != null) {
            topic.removeSubscriber(subscriber);
        }else {
            throw new IllegalArgumentException("Topic does not exist!");
        }
    }

    public void createTopic(String topicName,Priority priority) {
        topics.putIfAbsent(topicName, new Topic(topicName,priority));
    }

    public void shutdown() {
        executor.shutdown();
    }

}
