package org.bhupendra.lld.onlineActionSystem;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class AuctionSystem {
    private static AuctionSystem instance;
    private Map<Integer, Auction> auctions;
    private Map<Integer, User> users;
    private Map<Integer,Item> items;

    private final AtomicInteger userIdGen = new AtomicInteger(1);
    private final AtomicInteger itemIdGen = new AtomicInteger(1);
    private final AtomicInteger auctionIdGen = new AtomicInteger(1);
    private final AtomicInteger bidIdGen = new AtomicInteger(1);

    private AuctionSystem() {
        auctions = new HashMap<Integer, Auction>();
        users = new HashMap<>();
        items = new HashMap<>();
    }

    public static AuctionSystem getInstance() {
        if (instance == null) {
            instance = new AuctionSystem();
        }
        return instance;
    }

    public User registerUser(String name) {
        User user = new User(userIdGen.getAndIncrement(), name);
        users.put(user.getUserId(), user);
        return user;
    }

    public Item registerItem(String itemName, String description) {
        Item item = new Item(itemIdGen.getAndIncrement(), itemName, description);
        items.put(item.getItemId(), item);
        return item;
    }

    public Auction createAuction(User user, Item item, Date startDate, Date endDate, double reservePrice, Double buyNowPrice) {
        Auction auction =  new Auction(auctionIdGen.getAndIncrement(),item,user,startDate,endDate,reservePrice,buyNowPrice);
        auctions.put(auction.getAuctionId(), auction);
        return auction;
    }

    public boolean placeBid(Auction auction,User bidder, Double bidAmount) {
        if(auction.getStatus().equals(AuctionStatus.END)){
            System.out.println("Auction already ended");
            return false;
        }
        Bid bid = new Bid(bidIdGen.getAndIncrement(),bidAmount,bidder);
        return auction.addBid(bid);
    }

    public void endAuction(Auction auction) {
        auction.endAuction();
    }

    public List<Auction> getActiveAuctions() {
        List<Auction> active = new ArrayList<>();
        for (Auction a : auctions.values()) {
            if (a.getStatus() == AuctionStatus.ACTIVE) active.add(a);
        }
        return active;
    }

    public List<Auction> getEndedAuctions() {
        List<Auction> ended = new ArrayList<>();
        for (Auction a : auctions.values()) {
            if (a.getStatus() == AuctionStatus.END) ended.add(a);
        }
        return ended;
    }
}
