package org.bhupendra.lld.musicStreamingService;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class UserManager {
    private static UserManager instance;
    private Map<String,User> users;

    private UserManager() {
        users=new ConcurrentHashMap<>();
    }


    public static synchronized UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public User registerUser(String username,String password,String email) {
        String userId= UUID.randomUUID().toString();
        User user=new User(userId,username,password,email);
        users.put(username,user);
        return user;
    }


    public User loginUser(String username,String password) {
        User user=users.get(username);
        if(user!=null) {
            return user;
        }
        throw new RuntimeException("Invalid username or password");
    }
}
