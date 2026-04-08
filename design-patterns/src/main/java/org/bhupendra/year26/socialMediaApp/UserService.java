package org.bhupendra.year26.socialMediaApp;

public class UserService {
    public User createUser(String userId,String name){
        User user = new User(userId,name);
        // persist it to db
        SocialMediaStore.saveUser(user);
        return user;
    }
}
