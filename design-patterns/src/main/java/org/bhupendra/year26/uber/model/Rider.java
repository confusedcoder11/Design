package org.bhupendra.year26.uber.model;

import lombok.Getter;

@Getter
public class Rider {
    private String id;
    private String name;

    public Rider(String id, String name) {
        this.id = id;
        this.name = name;
    }
}
