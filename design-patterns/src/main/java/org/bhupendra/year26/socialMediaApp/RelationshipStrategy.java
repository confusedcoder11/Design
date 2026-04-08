package org.bhupendra.year26.socialMediaApp;

import java.util.List;

public interface RelationshipStrategy {
    void connect(User from, User to);
    void disconnect(User from, User to);
    List<User> getConnections(User u);
}
