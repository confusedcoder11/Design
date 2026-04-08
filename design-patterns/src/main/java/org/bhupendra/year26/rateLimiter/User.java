package org.bhupendra.year26.rateLimiter;


import lombok.Getter;

@Getter
public class User {
    String userId;
    UserTier userTier;

    public User(String userId, UserTier userTier) {
        this.userId = userId;
        this.userTier = userTier;
    }
}
