package org.bhupendra.year26.socialMediaApp;

import lombok.Getter;
import lombok.ToString;

import java.util.*;

@Getter
@ToString
public class Post {
    private String postId;
    private String content;
    private String createdBy;
    private long createdAt;

    private final Set<String> likes = new HashSet<>();
    private final Map<String, Comment> comments = new HashMap<>();


    public Post(String userId,String content){
        this.postId= UUID.randomUUID().toString();
        this.content=content;
        this.createdBy=userId;
        this.createdAt=System.currentTimeMillis();
    }

    public void like(String userId) {
        likes.add(userId);
    }

    public void comment(Comment c){
        comments.put(c.getId(),c);
    }
}
