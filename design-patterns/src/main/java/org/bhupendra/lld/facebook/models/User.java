package org.bhupendra.lld.facebook.models;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;


@Getter
public class User {
    private String id;
    private String name;
    private String email;
    private String bio;
    private String profilePicUrl;
    private String passwordHash;
    private List<Post> posts;
    private List<User> friends;


    public User(String id, String name, String email,String passwordHash) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.posts = new ArrayList<>();
        this.friends = new ArrayList<>();
    }

    public void addPost(Post post) {
        this.posts.add(post);
    }

    public void addFriend(User friend) {
        this.friends.add(friend);
    }

    public boolean authenticate(String password) {
        return this.passwordHash.equals(password);
    }

    public void notify(Notification notification) {
        NotificationType notificationType = notification.getNotificationType();
        switch (notificationType) {
            case LIKE:
                System.out.println("User " + this.name + " received a like notification: " + notification.getContent());
                break;
            case COMMENTED:
                System.out.println("User " + this.name + " received a comment notification: " + notification.getContent());
                break;
            case MENTIONED:
                System.out.println("User " + this.name + " received a mentioned notification: " + notification.getContent());
                break;
            case FRIEND_REQUEST:
                System.out.println("User " + this.name + " received a friend request notification: " + notification.getContent());
                break;
            case FRIEND_REQUEST_ACCEPTED:
                System.out.println("User "+ this.name + " received a friend request accepted notification: " + notification.getContent());
                break;
            case FRIEND_REQUEST_DECLINED:
                System.out.println("User " + this.name + " received a friend request declined notification: " + notification.getContent());
        }
    }
}
