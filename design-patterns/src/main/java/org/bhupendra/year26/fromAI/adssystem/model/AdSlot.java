package org.bhupendra.year26.fromAI.adssystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bhupendra.year26.fromAI.adssystem.enums.SlotType;

@Getter
@AllArgsConstructor
public class AdSlot {
    private final String id;
    private final String pageId;
    private final SlotType slotType;
    private final int width;
    private final int height;
}
