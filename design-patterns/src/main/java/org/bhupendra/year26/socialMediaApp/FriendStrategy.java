package org.bhupendra.year26.socialMediaApp;

import java.util.List;

//Friend Strategy (Facebook)
public class FriendStrategy implements RelationshipStrategy{
    @Override
    public void connect(User from, User to) {
        from.getFriends().add(to.getUserId());
        to.getFriends().add(from.getUserId());
    }

    @Override
    public void disconnect(User from, User to) {
        from.getFriends().remove(to.getUserId());
        to.getFriends().remove(from.getUserId());
    }

    @Override
    public List<User> getConnections(User u) {
        // get all friends of user u

        return u.getFriends()
                .stream()
                .map(SocialMediaStore::findUserById)
                .toList();
    }
}
