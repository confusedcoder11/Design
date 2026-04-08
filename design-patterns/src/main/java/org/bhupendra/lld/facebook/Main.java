package org.bhupendra.lld.facebook;

import org.bhupendra.lld.facebook.models.*;
import org.bhupendra.lld.facebook.services.SocialNetworkingService;

import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {

        // Get instance of the service
        SocialNetworkingService sns = SocialNetworkingService.getInstance();

        // ---------------------- User Registration ----------------------
        System.out.println("Registering Users...");
        User user1 = new User(UUID.randomUUID().toString(), "Alice", "alice@example.com", "password123");
        User user2 = new User(UUID.randomUUID().toString(), "Bob", "bob@example.com", "password456");

        sns.getAuthenticationService().registerUser(user1);
        sns.getAuthenticationService().registerUser(user2);

        // ---------------------- Login ----------------------
        System.out.println("\nLogging in...");
        User loggedInUser1 = sns.getAuthenticationService().login(user1.getEmail(), "password123");
        User loggedInUser2 = sns.getAuthenticationService().login(user2.getEmail(), "password456");

        if (loggedInUser1 != null) {
            System.out.println("Logged in as: " + loggedInUser1.getName());
        }
        if (loggedInUser2 != null) {
            System.out.println("Logged in as: " + loggedInUser2.getName());
        }

        // ---------------------- Send Friend Request ----------------------
        // Alice to blob
        System.out.println("\nSending Friend Request...");
        sns.getFriendService().sendFriendRequest(loggedInUser1, loggedInUser2);

        // For simplicity: Assume the request is accepted immediately.
        FriendRequest friendRequest = new FriendRequest(UUID.randomUUID().toString(), loggedInUser1.getId(), loggedInUser2.getId());
        sns.getFriendService().respondToFriendRequest(friendRequest, true, loggedInUser1, loggedInUser2);
        System.out.println(loggedInUser1.getName() + " and " + loggedInUser2.getName() + " are now friends!");

        // ---------------------- Create Post ----------------------
        System.out.println("\nCreating Posts...");
        Post post1 = sns.getPostService().createPost(loggedInUser1, "Hello World from Alice!", PostVisibility.PUBLIC);
        Post post2 = sns.getPostService().createPost(loggedInUser2, "Good Morning from Bob!", PostVisibility.FRIENDS_ONLY);

        System.out.println("Posts created!");

        // ---------------------- Like a Post ----------------------
        System.out.println("\nLiking Posts...");
        sns.getLikeService().likeThePost(post1, loggedInUser2.getId());
        sns.getLikeService().likeThePost(post2, loggedInUser1.getId());

        System.out.println("Posts liked!");

        // ---------------------- Comment on a Post ----------------------
        System.out.println("\nCommenting on Posts...");
        sns.getCommentService().commentOnPost(post1, loggedInUser2.getId(), "Nice Post Alice!");
        sns.getCommentService().commentOnPost(post2, loggedInUser1.getId(), "Good Morning Bob!");

        System.out.println("Comments added!");

        // ---------------------- NewsFeed ----------------------
        System.out.println("\nFetching Newsfeed for " + loggedInUser1.getName());
        List<Post> feed = sns.getFeedService().getFeed(loggedInUser1);

        for (Post post : feed) {
            System.out.println("Post: " + post.getUserId() + " - " + post.getLikes().size() + " Likes - " + post.getComments().size() + " Comments");
        }

        // ---------------------- Send Notifications ----------------------
        System.out.println("\nSending Notifications...");
        sns.getNotificationService().sendNotification(loggedInUser1.getId(), NotificationType.LIKE, "Bob liked your post!");
        sns.getNotificationService().sendNotification(loggedInUser2.getId(), NotificationType.COMMENTED, "Alice commented on your post!");

        // ---------------------- View Notifications ----------------------
        System.out.println("\nNotifications for Alice:");
        List<Notification> aliceNotifications = sns.getNotificationService().getUserNotifications(loggedInUser1.getId());
        for (Notification notification : aliceNotifications) {
            System.out.println(notification.getNotificationType() + ": " + notification.getContent());
        }

        System.out.println("\nNotifications for Bob:");
        List<Notification> bobNotifications = sns.getNotificationService().getUserNotifications(loggedInUser2.getId());
        for (Notification notification : bobNotifications) {
            System.out.println(notification.getNotificationType() + ": " + notification.getContent());
        }

        System.out.println("\n------ END DEMO ------");
    }
}
