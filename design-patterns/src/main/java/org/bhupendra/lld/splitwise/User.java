package org.bhupendra.lld.splitwise;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

public class User {
    @Getter
    private String id;
    @Getter
    private String name;
    private String email;
    @Getter
    private Map<User, Double> balanceSheet;
    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.balanceSheet = new HashMap<>();
    }
}
