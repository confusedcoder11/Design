package org.bhupendra.year26.socialMediaApp;

import lombok.Getter;
import lombok.ToString;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@ToString
public class User {
    private String userId;
    private String name;

    private final Set<String> friends = ConcurrentHashMap.newKeySet();
    private final Set<String> followers = ConcurrentHashMap.newKeySet();
    private final Set<String> following = ConcurrentHashMap.newKeySet();


    User(String id,String name){
        this.userId=id;
        this.name=name;
    }
}