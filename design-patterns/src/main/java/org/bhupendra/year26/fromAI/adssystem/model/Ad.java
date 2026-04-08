package org.bhupendra.year26.fromAI.adssystem.model;

import lombok.Getter;
import lombok.Setter;
import org.bhupendra.year26.fromAI.adssystem.enums.AdStatus;
import org.bhupendra.year26.fromAI.adssystem.enums.AdType;

@Getter
public class Ad {
    private final String id;
    private final String campaignId;
    private final String creativeContent;
    private final AdType adType;
    @Setter
    private AdStatus status;

    public Ad(String id, String campaignId, String creativeContent, AdType adType) {
        this.id = id;
        this.campaignId = campaignId;
        this.creativeContent = creativeContent;
        this.adType = adType;
        this.status = AdStatus.ACTIVE;
    }
}
