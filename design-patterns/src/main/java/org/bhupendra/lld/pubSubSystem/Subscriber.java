package org.bhupendra.lld.pubSubSystem;

public interface Subscriber {
    void onMessage(Message message);
}
