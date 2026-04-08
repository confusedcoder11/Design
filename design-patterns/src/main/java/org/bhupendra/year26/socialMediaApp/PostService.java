package org.bhupendra.year26.socialMediaApp;

import java.util.UUID;

public class PostService {

    public void createPost(String userId, String postContent){
        Post p = new Post(userId,postContent);
        // persist it to db
        SocialMediaStore.savePost(p);
    }

    public void likePost(String postId, String userId) {
        Post p = SocialMediaStore.findPostById(postId);
        // update it
        p.like(userId);
        // save again
        SocialMediaStore.savePost(p);
    }

    public void commentOnPost(String postId, String userId, String content){
        Post p = SocialMediaStore.findPostById(postId);
        Comment comment = new Comment(UUID.randomUUID().toString(), userId, content);
        // update it
        p.comment(comment);
        // save again
        SocialMediaStore.savePost(p);
    }
}
