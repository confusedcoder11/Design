package org.bhupendra.lld.facebook.models;

import lombok.Getter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Post {
    private String id;
    private String content;
    private String userId;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private List<Like> likes;
    private List<Comment> comments;
    private PostVisibility postVisibility;

    public Post(String id, String userId, String content,PostVisibility postVisibility) {
        this.id = id;
        this.content = content;
        this.userId = userId;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.updatedAt = createdAt;
        this.postVisibility = postVisibility;
        this.likes = new ArrayList<>();
        this.comments = new ArrayList<>();
    }

    public void like(Like like) {
        updatelastUpdatedTimestamp();
        this.likes.add(like);
    }

    public void addComment(Comment comment) {
        updatelastUpdatedTimestamp();
        this.comments.add(comment);
    }

    public void changePostVisibility(PostVisibility postVisibility) {
        updatelastUpdatedTimestamp();
        this.postVisibility = postVisibility;
    }

    public void makePostPublic(){
        this.postVisibility = PostVisibility.PUBLIC;
    }

    public void makePostPrivate(){
        this.postVisibility = PostVisibility.PRIVATE;
    }

    private void updatelastUpdatedTimestamp() {
        this.updatedAt = new Timestamp(System.currentTimeMillis());
    }
}
