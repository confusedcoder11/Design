package org.bhupendra.lld.facebook.models;

import lombok.Getter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


@Getter
public class Comment {
    private String id;
    private String userId;
    private String postId;

    private String content;

    private Timestamp createdAt;
    private Timestamp updatedAt;

    private List<Like> likes;

    public Comment(String commentId, String userId,String postId, String content) {
        this.id = commentId;
        this.content = content;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.updatedAt = createdAt;
        this.userId = userId;
        this.postId = postId;
        this.likes = new ArrayList<>();
    }

    public void addLike(Like like) {
        this.updatedAt = new Timestamp(System.currentTimeMillis());
        this.likes.add(like);
    }

}
