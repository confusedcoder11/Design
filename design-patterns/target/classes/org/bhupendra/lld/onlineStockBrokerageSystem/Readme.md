# 📜 Online Stock Brokerage System Design

## 1. Requirements

### Functional Requirements
- **Account Management:** Users can create/manage trading accounts (deposit, withdraw).
- **Buy/Sell Stocks:** Users can place buy and sell orders.
- **Portfolio Management:** Users can view owned stocks and transaction history.
- **Real-Time Market Data:** Stock prices update live.
- **Order Handling:** Orders are placed, executed, validated (funds, stocks), and settled.

### Non-Functional Requirements
- **Concurrency Management:** Handle multiple users placing orders simultaneously and safely.
- **Scalability:** Support thousands/millions of users and transactions.
- **Security:** Secure handling of user data and financial transactions.

---

## 2. Design Patterns Used

| Pattern            | Purpose |
|--------------------|---------|
| Singleton          | Ensure one instance of StockBroker system. |
| Factory Method     | Creation of different Order types (BuyOrder, SellOrder). |
| Strategy (optional) | (Future enhancement) Different execution strategies for orders. |
| Observer (optional) | (Future enhancement) Notify users on stock price changes. |
| Exception Handling | Custom exceptions for business rule violations (funds, stock). |

---

## 3. Classes, Interfaces, and Entities

| # | Name | Description |
|:-|:-----|:------------|
| 1 | **User** | Represents a user of the stock brokerage system, with properties such as user ID, name, and email. |
| 2 | **Account** | Represents a user's trading account, with properties like account ID, associated user, and balance. It provides methods for depositing and withdrawing funds. |
| 3 | **Stock** | Represents a stock that can be traded, with properties such as symbol, name, and price. It provides a method for updating the stock price. |
| 4 | **Order** | Abstract base class representing an order placed by a user. Contains properties such as order ID, associated account, stock, quantity, price, and order status. The `execute()` method is declared as abstract to be implemented by concrete order classes. |
| 5 | **BuyOrder** and **SellOrder** | Concrete implementations of the Order class, representing buy and sell orders respectively. They provide the implementation for the `execute()` method specific to each order type. |
| 6 | **OrderStatus** | Enum representing the possible statuses of an order, such as **PENDING**, **EXECUTED**, or **REJECTED**. |
| 7 | **Portfolio** | Represents a user's portfolio, holding the stocks owned by the user. It provides methods for adding and removing stocks from the portfolio. |
| 8 | **StockBroker** | Central component of the stock brokerage system. Follows the Singleton pattern to ensure a single instance. Manages user accounts, stocks, and order processing. Provides methods for creating accounts, adding stocks, placing orders, and processing orders. |
| 9 | **InsufficientFundsException** and **InsufficientStockException** | Custom exceptions used to handle insufficient funds and insufficient stock scenarios respectively. |
| 10 | **StockBrokerageSystem** | Serves as the entry point of the application and demonstrates


---

## 4.🛡 How we'll make it thread-safe:

| Class        | Problem                                       | Solution                                        |
|--------------|-----------------------------------------------|-------------------------------------------------|
| **Account**  | Multiple threads modifying balance           | Use synchronized methods or a Lock             |
| **Portfolio**| Multiple threads adding/removing stocks      | Use ConcurrentHashMap and synchronization      |
| **StockBroker**| Multiple threads placing orders            | Synchronize critical sections                  |

---

## UML Diagram
```+-----------------+
+-------------------------------------------------+
|                  StockBroker (Singleton)        |
|-------------------------------------------------|
| - accounts: Map<String, Account>                |
| - stocks: Map<String, Stock>                    |
| - portfolios: Map<String, Portfolio>            |
|-------------------------------------------------|
| + createAccount(user: User): Account            |
| + addStock(stock: Stock): void                  |
| + placeOrder(order: Order): void                |
| + getPortfolio(userId: String): Portfolio       |
| + updateStockPrice(symbol: String, price: Double) |
+-------------------------------------------------+
        ↑
        |
        | uses
        |
+---------+       +----------+      +-------------+
|  User   |<----->|  Account  |<---->|  Portfolio  |
+---------+       +----------+      +-------------+
| - userId        | - balance        | - ownedStocks (Map<String, Integer>) |
| - name          | - accountId      | + addStock(Stock,Quantity)                        |
| - email         |                  | + unholdStock(Stock,Quantity)                     |
+---------+       +----------+      +-------------+

+------------------------------------------------+
|                    Stock                      |
+------------------------------------------------+
| - symbol                                       |
| - name                                         |
| - currentPrice                                 |
| + updatePrice(price: Double)                   |
+------------------------------------------------+

+-------------------------------------------+
|                Order (Abstract)           |
+-------------------------------------------+
| - orderId                                 |
| - account: Account                        |
| - stock: Stock                            |
| - quantity: int                           |
| - price: double                           |
| - status: OrderStatus                     |
| + execute(): void (abstract)              |
+-------------------------------------------+
         /\
         |
 +----------------+    +----------------+
 |    BuyOrder    |    |   SellOrder     |
 +----------------+    +----------------+
 | + execute()    |    | + execute()     |
 +----------------+    +----------------+

+-------------------------------+
|        Enums & Exceptions      |
+-------------------------------+
| OrderStatus {PENDING, EXECUTED, REJECTED} |
| InsufficientFundsException               |
| InsufficientStockException               |
+-------------------------------+

```