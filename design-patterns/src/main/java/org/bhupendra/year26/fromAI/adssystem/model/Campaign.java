package org.bhupendra.year26.fromAI.adssystem.model;

import lombok.Getter;
import lombok.Setter;
import org.bhupendra.year26.fromAI.adssystem.enums.CampaignStatus;

@Getter
public class Campaign {
    private final String id;
    private final String advertiserId;
    private final String name;
    private final double budget;
    private final double bidPerImpression;
    private double spent;
    @Setter
    private CampaignStatus status;

    public Campaign(String id, String advertiserId, String name, double budget, double bidPerImpression) {
        this.id = id;
        this.advertiserId = advertiserId;
        this.name = name;
        this.budget = budget;
        this.bidPerImpression = bidPerImpression;
        this.spent = 0;
        this.status = CampaignStatus.ACTIVE;
    }

    public void addSpent(double amount) {
        this.spent += amount;
    }

    public boolean hasBudgetRemaining() {
        return spent < budget;
    }
}
