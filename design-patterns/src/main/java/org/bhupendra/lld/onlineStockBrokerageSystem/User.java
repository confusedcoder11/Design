package org.bhupendra.lld.onlineStockBrokerageSystem;

import lombok.Getter;

@Getter
public class User {
    private String name;
    private String id;
    private String email;

    public User(String name, String id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
    }

}
