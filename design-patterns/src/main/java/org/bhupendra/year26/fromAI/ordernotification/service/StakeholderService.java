package org.bhupendra.year26.fromAI.ordernotification.service;

import org.bhupendra.year26.fromAI.ordernotification.enums.StakeholderType;
import org.bhupendra.year26.fromAI.ordernotification.exception.StakeholderNotFoundException;
import org.bhupendra.year26.fromAI.ordernotification.model.Stakeholder;
import org.bhupendra.year26.fromAI.ordernotification.repository.StakeholderRepo;

import java.util.UUID;

public class StakeholderService {
    private final StakeholderRepo stakeholderRepo;

    public StakeholderService(StakeholderRepo stakeholderRepo) {
        this.stakeholderRepo = stakeholderRepo;
    }

    public Stakeholder register( String name, StakeholderType type) {
        String id = UUID.randomUUID().toString();
        switch(type) {
            case CUSTOMER, SELLER, DELIVERY_PARTNER -> {
               id=type.name()+"-"+id;
            }
            default -> throw new IllegalArgumentException("Invalid stakeholder type: " + type);
        }
        Stakeholder stakeholder = new Stakeholder(id,name, type);
        stakeholderRepo.save(stakeholder);
        return stakeholder;
    }

    public Stakeholder getById(String id) {
        Stakeholder stakeholder = stakeholderRepo.getById(id);
        if (stakeholder == null) {
            throw new StakeholderNotFoundException("Stakeholder not found: " + id);
        }
        return stakeholder;
    }
}
