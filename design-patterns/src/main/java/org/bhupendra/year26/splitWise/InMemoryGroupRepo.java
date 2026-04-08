package org.bhupendra.year26.splitWise;

import java.util.HashMap;
import java.util.Map;

public class InMemoryGroupRepo implements GroupRepo{
    private final Map<String, Group> groups
            = new HashMap<>();
    @Override
    public Group findById(String groupId) {
        return groups.get(groupId);
    }

    @Override
    public void save(Group group) {
        groups.put(group.getId(),group);
    }
}
