package org.bhupendra.lld.onlineActionSystem;

import lombok.Getter;

@Getter
public class Item {
    private int itemId;
    private String itemName;
    private String itemDescription;

    public Item(int itemId, String itemName, String itemDescription) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemDescription = itemDescription;
    }
}
