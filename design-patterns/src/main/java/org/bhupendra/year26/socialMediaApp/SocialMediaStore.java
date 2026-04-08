package org.bhupendra.year26.socialMediaApp;

import java.util.HashMap;
import java.util.List;

public class SocialMediaStore {
    private static final HashMap<String ,User> userDB=new HashMap<>();
    private static final HashMap<String ,Post> postDB=new HashMap<>();

    public static void saveUser(User u){
        userDB.put(u.getUserId(),u);
    }
    public static User findUserById(String userId){
        return userDB.get(userId);
    }


    public static void savePost(Post p){
        postDB.put(p.getPostId(),p);
    }
    public static Post findPostById(String postId){
        return postDB.get(postId);
    }

    public static List<Post> findPostsByUserId(String userId){
        return postDB
                .values()
                .stream()
                .filter(post -> post.getCreatedBy().equals(userId))
                .toList();
    }


}
