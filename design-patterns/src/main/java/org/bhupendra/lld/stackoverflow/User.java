package org.bhupendra.lld.stackoverflow;


import lombok.Getter;

import java.util.List;

@Getter
public class User {
    private static int counter = 0;
    private int id;
    private String name;
    private int reputation;


    public User(String name) {
        id=counter++;
        this.name=name;
        reputation=0;
    }

    public void updateReputation(int delta) {
        this.reputation+=delta;
    }
}
