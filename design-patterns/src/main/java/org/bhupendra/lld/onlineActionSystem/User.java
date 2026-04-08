package org.bhupendra.lld.onlineActionSystem;

import lombok.Getter;

@Getter
public class User {
    private int userId;
    private String name;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " (ID: " + userId + ")";
    }
}
