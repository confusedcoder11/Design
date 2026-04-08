package org.bhupendra.year26.splitWise;

public interface GroupRepo {
    Group findById(String groupId);
    void save(Group group);
}
