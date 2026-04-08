package org.bhupendra.year26.fromAI.adssystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class Impression {
    private final String id;
    private final String adId;
    private final String slotId;
    private final String userId;
    private final Instant timestamp;
}
