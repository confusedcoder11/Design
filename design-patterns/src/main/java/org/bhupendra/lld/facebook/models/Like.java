package org.bhupendra.lld.facebook.models;


import lombok.Getter;

import java.sql.Timestamp;


@Getter
public class Like {
    private String id;
    private String likedBy;
    private Timestamp createdAt;

    public Like(String id,String likedBy) {
        this.id = id;
        this.likedBy = likedBy;
        this.createdAt= new Timestamp(System.currentTimeMillis());
    }
}
