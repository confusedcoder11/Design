package org.bhupendra.lld.onlineStockBrokerageSystem;

public class Main {
    public static void main(String[] args) throws Exception {
        StockBroker broker = StockBroker.getInstance();

        Stock apple = new Stock("AAPL", "Apple Inc.", 150.0);
        broker.addStock(apple);

        User user1 = new User("u1", "Alice", "alice@example.com");
        Account account1 = broker.createAccount("a1", user1);
        account1.deposit(10000);

        User user2 = new User("u2", "Bob", "bob@example.com");
        Account account2 = broker.createAccount("a2", user2);
        account2.deposit(8000);

        Thread t1 = new Thread(() -> {
            try {
                Order order1 = new BuyOrder("1",account1, apple, 10, 150.0);
                broker.placeOrder(order1);
                System.out.println("Alice bought 10 shares. Remaining balance: $" + account1.getBalance());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                Order order2 = new BuyOrder("2",account2, apple, 5, 150.0);
                broker.placeOrder(order2);
                System.out.println("Bob bought 5 shares. Remaining balance: $" + account2.getBalance());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("✅ Final Holdings:");
        System.out.println("Alice's Portfolio: " + account1.getPortfolio().getHoldings());
        System.out.println("Bob's Portfolio: " + account2.getPortfolio().getHoldings());

        System.out.println("\n");

        // Now simulate Selling
        Thread t3 = new Thread(() -> {
            try {
                Order sellOrder1 = new SellOrder("3",account1, apple, 5, 160.0); // Selling at updated price 160
                broker.placeOrder(sellOrder1);
                System.out.println("✅ Alice sold 5 shares. Updated balance: $" + account1.getBalance());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread t4 = new Thread(() -> {
            try {
                Order sellOrder2 = new SellOrder("4",account2, apple, 2, 160.0); // Selling at updated price 160
                broker.placeOrder(sellOrder2);
                System.out.println("✅ Bob sold 2 shares. Updated balance: $" + account2.getBalance());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread t5 = new Thread(() -> {
            try {
                Order sellOrder2 = new SellOrder("5",account2, apple, 4, 160.0); // Selling at updated price 160
                broker.placeOrder(sellOrder2);
                System.out.println("✅ Bob sold 2 shares. Updated balance: $" + account2.getBalance());
            } catch (Exception e) {
                System.out.println(e);
            }
        });

        t3.start();
        t4.start();
        t5.start();

        t3.join();
        t4.join();
        t5.join();

        System.out.println("\n🎯 After Selling:");
        System.out.println("Alice's Portfolio: " + account1.getPortfolio().getHoldings());
        System.out.println("Bob's Portfolio: " + account2.getPortfolio().getHoldings());


        Thread t6 = new Thread(() -> {
            try {
                Order buyOrder = new BuyOrder("6",account1, apple, 3, 5600.0); // Selling at updated price 160
                broker.placeOrder(buyOrder);
                System.out.println("✅ Alice bought 3 shares. Updated balance: $" + account1.getBalance());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t6.start();
        t6.join();
        System.out.println("\n🎯 After Buying:");
        System.out.println("Alice's Portfolio: " + account1.getPortfolio().getHoldings());
        System.out.println("Bob's Portfolio: " + account2.getPortfolio().getHoldings());

    }
}
