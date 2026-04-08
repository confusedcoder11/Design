package org.bhupendra.lld.facebook.services;

import org.bhupendra.lld.facebook.models.Post;
import org.bhupendra.lld.facebook.models.User;

import java.util.ArrayList;
import java.util.List;

public class FeedService {
    public List<Post> getFeed(User user){
        List<Post> feed=new ArrayList<>();
        for(User friend : user.getFriends()){
            feed.addAll(friend.getPosts());
        }
        feed.addAll(user.getPosts());
        feed.sort((p1, p2) -> p2.getUpdatedAt().compareTo(p1.getUpdatedAt()));
        return feed;
    }
}
