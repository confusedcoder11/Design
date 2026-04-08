package org.bhupendra.year26.socialMediaApp;

import java.util.List;

public class Simulation {
    public static void main(String[] args){
        UserService userService = new UserService();
        PostService postService = new PostService();

        // Choose strategy
        RelationshipStrategy strategy = new FollowStrategy();
        FeedService feedService = new FeedService(strategy);

        User u1 = userService.createUser("1", "Alice");
        User u2 = userService.createUser("2", "Bob");
        User u3 = userService.createUser("3", "Charlie");


        strategy.connect(u1, u2); // Alice follows Bob
        strategy.connect(u1, u3); // Alice follows Charlie

        postService.createPost("2", "Hello from Bob!");
        postService.createPost("3", "Charlie here!");
        postService.createPost("1", "Alice post");

        List<Post> feed = feedService.getFeed("1");

        System.out.println("Alice's Feed:");
        for (Post p : feed) {
            System.out.println(p.getContent());
        }

        strategy.disconnect(u1, u3); // Alice unfollows Charlie
        feed = feedService.getFeed("1");
        System.out.println("Alice's Feed:");
        for (Post p : feed) {
            System.out.println(p.getContent());
        }
    }
}
