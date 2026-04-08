# Online Auction System - Design Documentation

## Functional Requirements

| ID  | Requirement Description |
|-----|--------------------------|
| FR1 | User can register and log in |
| FR2 | Users can create auction listings |
| FR3 | Users can place bids on active auctions |
| FR4 | System determines winner after auction ends |
| FR5 | Users can browse/search auctions |
| FR6 | System tracks auction status (ACTIVE/ENDED) |
| FR7 | Support for concurrent access and data consistency |

## Non-Functional Requirements

| ID  | Requirement Description |
|-----|--------------------------|
| NFR1 | System should handle concurrent users |
| NFR2 | Use thread-safe data structures (e.g., ConcurrentHashMap) |
| NFR3 | Use Singleton pattern for system state |
| NFR4 | System should be extensible (e.g., buy-now, reserve price) |
| NFR5 | Response time for user actions should be < 1s |
| NFR6 | Persist data for auditing/logging |

## Entity Classes

| Class              | Attributes                                                                                           | Methods                                                                                               |
|--------------------|------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------|
| User               | `int id`, `String name`                                                                              | `getId()`, `getName()`, `toString()`                                                                  |
| Item               | `int id`, `String name`, `String description`                                                        | `getId()`, `getName()`, `getDescription()`                                                            |
| Bid                | `int id`, `User bidder`, `double amount`, `Date bidTime`                                             | `getId()`, `getBidder()`, `getAmount()`, `getBidTime()`                                               |
| Auction            | `int id`, `Item item`, `User seller`, `List<Bid> bids`, `AuctionStatus status`, `User winner`,<br>`Date startTime`, `Date endTime`, `double reservePrice`, `Double buyNowPrice`, `boolean isBoughtNow`, `NotificationService notificationService` | `addBid(Bid)`, `endAuction()`, `getHighestBid()`, `getStatus()`, `getWinner()`, `isBoughtNow()`, `getBids()` |
| AuctionSystem      | `List<User> users`, `List<Item> items`, `List<Auction> auctions`,<br>`AtomicInteger userIdGen`, `itemIdGen`, `auctionIdGen`, `bidIdGen` | `registerUser(String)`, `addItem(String, String)`, `createAuction(...)`, `placeBid(...)`, `endAuction(Auction)`, `getActiveAuctions()`, `getEndedAuctions()` |
| NotificationService| *None (stateless)*                                                                                   | `notifyUser(User, String)`                                                                            |


## Sequence Diagram

```|
|---> AuctionSystem.registerUser(user)
|       |
|       --> users.add(user)
|
|---> AuctionSystem.addItem(item)
|       |
|       --> items.add(item)
|
|---> AuctionSystem.createAuction(item, seller, startTime, endTime)
|       |
|       |---> new Auction(item, seller, startTime, endTime)
|       |
|       --> auctions.add(auction)
|
|---> AuctionSystem.placeBid(auction, bidder, amount)
|       |
|       |---> auction.getStatus()
|       |       |
|       |       --> returns ACTIVE / ENDED
|       |
|       |---> if status != ACTIVE
|       |       |
|       |       --> return "Auction not active"
|       |
|       |---> auction.getHighestBid()
|       |       |
|       |       --> returns currentHighestBid
|       |
|       |---> if amount <= currentHighestBid.amount
|       |       |
|       |       --> return "Bid too low"
|       |
|       |---> new Bid(bidder, amount, timestamp)
|       |
|       --> auction.addBid(bid)
|
|---> AuctionSystem.endAuction(auction)
|       |
|       |---> auction.endAuction()
|       |       |
|       |       |---> bids.sort(by amount descending, then timestamp ascending)
|       |       |---> determineHighestBid()
|       |       |       |
|       |       |       --> if tie on amount:
|       |       |               |
|       |       |               --> pick earliest bid (by timestamp)
|       |       |---> set winner
|       |       --> set status = ENDED
|
|---> auction.getWinner()
|       |
|       --> return User (winner) or null if no bids
```

## UML Diagram 

```+------------------+
|     User         |
+------------------+
| - id: int        |
| - name: String   |
+------------------+
| +getId()         |
| +getName()       |
+------------------+

+--------------------------+
|         Item             |
+--------------------------+
| - id: int                |
| - name: String           |
| - description: String    |
+--------------------------+
| +getId()                 |
| +getName()               |
+--------------------------+

+--------------------------+
|          Bid             |
+--------------------------+
| - id: int                |
| - bidder: User           |
| - amount: double         |
| - bidTime: Date          |
+--------------------------+
| +getAmount()             |
+--------------------------+

+------------------------------------------------+
|                   Auction                      |
+------------------------------------------------+
| - id: int                                      |
| - item: Item                                   |
| - seller: User                                 |
| - bids: List<Bid>                              |
| - status: AuctionStatus                        |
| - winner: User                                 |
| - startTime: Date                              |
| - endTime: Date                                |
+------------------------------------------------+
| +addBid(Bid)                                   |
| +endAuction()                                  |
| +getHighestBid(): Bid                          |
| +getWinner(): User                             |
+------------------------------------------------+

+----------------------------------------------------------+
|                    AuctionSystem                         |
+----------------------------------------------------------+
| - users: List<User>                                      |
| - items: List<Item>                                      |
| - auctions: List<Auction>                                |
+----------------------------------------------------------+
| +registerUser(User)                                      |
| +addItem(Item)                                           |
| +createAuction(Item, User, Date, Date): Auction          |
| +placeBid(Auction, User, double)                         |
| +endAuction(Auction)                                     |
| +getActiveAuctions(): List<Auction>                      |
| +getEndedAuctions(): List<Auction>                       |
+----------------------------------------------------------+

+---------------------+
|   AuctionStatus     |
+---------------------+
| ACTIVE              |
| ENDED               |
+---------------------+

Relationships:
- AuctionSystem "1" --> "*" User
- AuctionSystem "1" --> "*" Item
- AuctionSystem "1" --> "*" Auction
- Auction "1" --> "1" Item
- Auction "1" --> "1" User (seller)
- Auction "1" --> "*" Bid
- Bid "1" --> "1" User (bidder)
```