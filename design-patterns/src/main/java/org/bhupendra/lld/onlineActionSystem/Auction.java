package org.bhupendra.lld.onlineActionSystem;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

@Getter
public class Auction {
    private int auctionId;
    private Item item;
    private AuctionStatus status;
    private List<Bid> bids;
    private User seller;
    private  Double reservePrice;
    private  Double buyNowPrice;
    private boolean isBoughtNow;
    private User winner;
    private Date startTime;
    private Date endTime;


    private static final Comparator<Bid> BID_COMPARATOR= Comparator
            .comparingDouble(Bid::getAmount)
            .reversed()
            .thenComparing(Bid::getBidTime);

    public Auction(int auctionId, Item item, User seller, Date startTime, Date endTime,Double reservePrice, Double buyNowPrice) {
        this.auctionId = auctionId;
        this.item = item;
        this.status = AuctionStatus.ACTIVE;
        this.bids = new ArrayList<>();
        this.seller = seller;
        this.reservePrice = reservePrice;
        this.buyNowPrice = buyNowPrice;
        this.isBoughtNow = false;
        this.winner = null;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public void endAuction() {
        if (status == AuctionStatus.END) {
            return;
        }
        status=AuctionStatus.END;
        if(!bids.isEmpty()) {
            bids.sort(BID_COMPARATOR);
            Bid bid = bids.get(0);
            if(bid.getAmount() >= reservePrice){
                this.winner = bid.getBidder();
                isBoughtNow = true;
                NotificationService.sendNotification(winner,"You won the auction for item: " + item.getItemName());
            }else{
                NotificationService.sendNotification(seller,"Auction ended. No bids met the reserve price.");
            }
        }else{
            NotificationService.sendNotification(seller,"Auction ended. No bids placed.");
        }
    }

    public boolean addBid(Bid bid) {
        if(!AuctionStatus.ACTIVE.equals(status)) {
            System.out.printf("Auction %s has already been end\n", auctionId);
            return false;
        }

        Bid highestBid = getHighestBid();
        if(highestBid!=null && highestBid.getAmount() >= bid.getAmount()) {
            System.out.println("Bid amount is very low");
            return false;
        }
        bids.add(bid);
        if(highestBid!=null) {
            NotificationService.sendNotification(highestBid.getBidder(),"You have been out bid on item "+ item.getItemName());
        }

        if(buyNowPrice != null && buyNowPrice <= bid.getAmount()) {
            status = AuctionStatus.END;
            winner = bid.getBidder();
            isBoughtNow = true;
            NotificationService.sendNotification(winner, "You bought the item '" + item.getItemName() + "' using Buy Now!");
        }

        return true;
    }

    public Bid getHighestBid() {
        if(bids.isEmpty()) { return null; }
        bids.sort(BID_COMPARATOR);
        Bid bid = bids.get(0);
        return bid;
    }
}
