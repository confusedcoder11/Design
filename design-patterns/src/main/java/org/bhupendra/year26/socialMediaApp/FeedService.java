package org.bhupendra.year26.socialMediaApp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// pull based feed service
public class FeedService {
    RelationshipStrategy strategy;

    public FeedService(RelationshipStrategy strategy) {
        this.strategy=strategy;
    }

    List<Post> getFeed(String userId){
        User u = SocialMediaStore.findUserById(userId);
        List<User> connections = strategy.getConnections(u);

        // get all posts by these users
        List<Post> feed= new ArrayList<>();

        for(User user : connections){
            feed.addAll(feed.size(),
                    SocialMediaStore.findPostsByUserId(user.getUserId()));
        }

        // sort then by decreasing order creation time
        return feed
                .stream()
                .sorted(
                        Comparator
                                .comparing(Post::getCreatedAt)
                                .reversed()
                )
                .toList();
    }

}
