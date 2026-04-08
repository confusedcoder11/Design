package org.bhupendra.lld.pubSubSystem;

import java.util.Arrays;

public class Main {
        public static void main(String[] args) {
            PubSubSystem pubSubSystem = new PubSubSystem();

            // Create topics with priorities
            pubSubSystem.createTopic("Sports", Priority.HIGH);
            pubSubSystem.createTopic("Tech", Priority.MEDIUM);

            Publisher publisher = new Publisher(pubSubSystem);

            Subscriber subscriber1 = new PrintSubscriber("Subscriber1");
            Subscriber subscriber2 = new PrintSubscriber("Subscriber2");

            pubSubSystem.subscribe("Sports", subscriber1);
            pubSubSystem.subscribe("Sports", subscriber2);
            pubSubSystem.subscribe("Tech", subscriber1);

            // Single publish
            publisher.publish("Sports", new Message("India wins the match!"));

            // Batch publish
            publisher.publishBatch("Tech", Arrays.asList(
                    new Message("New AI model released!"),
                    new Message("Java 21 is now available!")
            ));

            pubSubSystem.shutdown();
        }
}
