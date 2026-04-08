package org.bhupendra.year26.socialMediaApp;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Comment {
    private String id;
    private String commentedBy;
    private String content;
    private long createdAt;

    public Comment(String commentId, String userId, String content) {
        this.id = commentId;
        this.commentedBy = userId;
        this.content = content;
        this.createdAt = System.currentTimeMillis();
    }
}
