package org.bhupendra.lld.stackoverflow;


import lombok.Getter;

import java.sql.Timestamp;

@Getter
public class Comment {
    private static int counter = 0;
    private int id;
    private String content;
    private User author;
    private Timestamp createdAt;

    public Comment(User author, String content) {
        this.id = counter++;
        this.author = author;
        this.content = content;
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }
}
