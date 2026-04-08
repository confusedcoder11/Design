package org.bhupendra.lld.facebook.services;

import org.bhupendra.lld.facebook.models.Like;
import org.bhupendra.lld.facebook.models.Post;
import org.bhupendra.lld.facebook.models.User;

import java.util.UUID;

public class LikeService {
    public Like likeThePost(Post post, String userId) {
        Like like = new Like(UUID.randomUUID().toString(), userId);
        post.like(like);
        return like;
    }
}
