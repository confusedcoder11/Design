package org.bhupendra.lld.facebook.services;


import lombok.Getter;

@Getter
public class SocialNetworkingService {
    private static SocialNetworkingService instance;

    private AuthenticationService authenticationService;
    private FriendService friendService;
    private PostService postService;
    private FeedService feedService;
    private LikeService likeService;
    private CommentService commentService;
    private NotificationService notificationService;

    private SocialNetworkingService() {
        authenticationService = new AuthenticationService();
        friendService = new FriendService();
        postService = new PostService();
        feedService = new FeedService();
        likeService = new LikeService();
        commentService = new CommentService();
        notificationService = new NotificationService();
    }

    public static synchronized SocialNetworkingService getInstance() {
        if (instance == null) {
            instance = new SocialNetworkingService();
        }
        return instance;
    }
}
