package org.bhupendra.year26.fromAI.adssystem.repository;

import org.bhupendra.year26.fromAI.adssystem.model.AdSlot;

import java.util.HashMap;
import java.util.Map;

public class AdSlotRepo {
    private final Map<String, AdSlot> slots = new HashMap<>();

    public void save(AdSlot slot) {
        slots.put(slot.getId(), slot);
    }

    public AdSlot getById(String id) {
        return slots.get(id);
    }
}
