package org.bhupendra.year26.fromAI.ordernotification.repository;

import org.bhupendra.year26.fromAI.ordernotification.model.Stakeholder;

import java.util.HashMap;
import java.util.Map;

public class StakeholderRepo {
    private final Map<String, Stakeholder> stakeholders = new HashMap<>();

    public void save(Stakeholder stakeholder) {
        stakeholders.put(stakeholder.getId(), stakeholder);
    }

    public Stakeholder getById(String id) {
        return stakeholders.get(id);
    }
}
