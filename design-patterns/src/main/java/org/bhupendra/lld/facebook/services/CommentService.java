package org.bhupendra.lld.facebook.services;

import org.bhupendra.lld.facebook.models.Comment;
import org.bhupendra.lld.facebook.models.Post;

import java.util.UUID;

public class CommentService {
    public Comment commentOnPost(Post post,String userId,String content) {
        Comment comment= new Comment(UUID.randomUUID().toString(), userId,post.getId(), content);
        post.addComment(comment);
        return comment;
    }
}
