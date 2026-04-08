package org.bhupendra.year26.fromAI.bnpl.repository;

import org.bhupendra.year26.fromAI.bnpl.model.EMIPlan;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EMIPlanRepository {
    private final Map<String, EMIPlan> plans = new ConcurrentHashMap<>();

    public void save(EMIPlan plan) {
        plans.put(plan.getPlanId(), plan);
    }

    public EMIPlan getById(String planId) {
        return plans.get(planId);
    }

    public List<EMIPlan> getAll() {
        return List.copyOf(plans.values());
    }
}
