package org.bhupendra.lld.pubSubSystem;

import java.util.List;

public class Publisher {
    private PubSubSystem pubSubSystem;

    public Publisher(PubSubSystem pubSubSystem) {
        this.pubSubSystem = pubSubSystem;
    }

    public void publish(String topicName, Message message) {
        pubSubSystem.publish(topicName, message);
    }

    public void publishBatch(String topicName, List<Message> messages) {
        pubSubSystem.publishBatch(topicName,messages);
    }
}
