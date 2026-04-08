package org.bhupendra.lld.facebook.services;

import org.bhupendra.lld.facebook.models.Post;
import org.bhupendra.lld.facebook.models.PostVisibility;
import org.bhupendra.lld.facebook.models.User;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PostService {
    public Post createPost(User user, String content, PostVisibility visibility) {
        Post post=new Post(UUID.randomUUID().toString(), user.getId(), content,visibility);
        user.addPost(post);
        return post;
    }
}
