package org.bhupendra.lld.facebook.services;

import org.bhupendra.lld.facebook.models.User;
import java.util.concurrent.ConcurrentHashMap;


public class AuthenticationService {
    // mailId is the key
    private ConcurrentHashMap<String, User> users = new ConcurrentHashMap<>();

    public boolean registerUser(User user) {
        if(users.containsKey(user.getEmail())) return false;
        users.put(user.getEmail(), user);
        return true;
    }

    public User login(String email, String password) {
        User user = users.get(email);
        if (user != null && user.authenticate(password)) {
            return user;
        }else{
            System.out.println("User with email " + email + " not found");
        }
        return null;
    }

    public User getUserByEmail(String email) {
        return users.get(email);
    }

}
