package org.bhupendra.year26.fromAI.ordernotification.model;

import org.bhupendra.year26.fromAI.ordernotification.enums.StakeholderType;

public class Stakeholder {
    private final String id;
    private final String name;
    private final StakeholderType type;

    public Stakeholder(String id, String name, StakeholderType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public StakeholderType getType() {
        return type;
    }
}
