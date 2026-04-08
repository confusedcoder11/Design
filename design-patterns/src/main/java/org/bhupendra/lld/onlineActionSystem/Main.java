package org.bhupendra.lld.onlineActionSystem;

import java.util.Date;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        AuctionSystem system = AuctionSystem.getInstance();

        User alice = system.registerUser("Alice");
        User bob = system.registerUser("Bob");
        User carol = system.registerUser("Carol");

        Item painting = system.registerItem("Painting", "Beautiful landscape painting");

        Date now = new Date();
        Date end = new Date(now.getTime() + 15000); // ends in 15s

        Auction auction = system.createAuction( alice, painting, now, end, 100.0, 200.0);

        system.placeBid(auction, bob, 90.0);   // too low
        Thread.sleep(500);
        system.placeBid(auction, carol, 120.0); // valid
        Thread.sleep(500);
        system.placeBid(auction, bob, 230.0);   // triggers buy now

        system.endAuction(auction); // safe to call; already ended by buy now

        System.out.println("Auction status: " + auction.getStatus());
        System.out.println("Winner: " + (auction.getWinner() != null ? auction.getWinner().getName() : "No winner"));
    }
}
