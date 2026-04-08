package org.bhupendra.lld.pubSubSystem;

public class PrintSubscriber implements Subscriber {
    private String name;
    public PrintSubscriber(String name) {
        this.name = name;
    }
    @Override
    public void onMessage(Message message) {
        System.out.println(this.name + " recieved : " + message.getContent());
    }
}
