package org.bhupendra.lld.stackoverflow;

import lombok.Getter;

@Getter
public class Tag {
    private static int counter = 0;
    private int id;
    private String name;

    public Tag(String name) {
        this.id = counter++;
        this.name = name;
    }
}
