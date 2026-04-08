package org.bhupendra.lld.onlineActionSystem;

import lombok.Getter;

import java.util.Date;

@Getter
public class Bid {
    private int bidId;
    private User bidder;
    private Double amount;
    private Date bidTime;

    public Bid(int bidId, Double amount, User bidder) {
        this.bidId = bidId;
        this.bidder = bidder;
        this.amount = amount;
        this.bidTime = new Date();
    }
}
