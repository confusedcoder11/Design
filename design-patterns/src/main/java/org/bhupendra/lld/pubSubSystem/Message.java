package org.bhupendra.lld.pubSubSystem;

import lombok.Getter;

@Getter
public class Message {

    private String content;

    public Message(String content) {
        this.content = content;
    }

}
