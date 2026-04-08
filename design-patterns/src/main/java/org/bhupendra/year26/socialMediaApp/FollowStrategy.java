package org.bhupendra.year26.socialMediaApp;

import java.util.List;

//Follow Strategy (Twitter)
public class FollowStrategy implements RelationshipStrategy{
    @Override
    public void connect(User from, User to) {
        from.getFollowing().add(to.getUserId());
        to.getFollowers().add(from.getUserId());
    }

    @Override
    public void disconnect(User from, User to) {
        from.getFollowing().remove(to.getUserId());
        to.getFollowers().remove(from.getUserId());
    }

    @Override
    public List<User> getConnections(User u) {
        return u.getFollowing()
                .stream()
                .map(SocialMediaStore::findUserById)
                .toList();
    }
}
