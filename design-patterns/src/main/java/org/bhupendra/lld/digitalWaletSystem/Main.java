package org.bhupendra.lld.digitalWaletSystem;

public class Main {
    public static void main(String[] args) {
        DigitalWallet wallet = DigitalWallet.getInstance();

        User alice = new User("u1", "Alice", "alice@example.com","123");
        User bob = new User("u2", "Bob", "bob@example.com","234");

        Account acc1 = new Account("a1", Currency.USD, 1000.0);
        Account acc2 = new Account("a2", Currency.INR, 5000.0);

        alice.addAccount(acc1);
        bob.addAccount(acc2);

        PaymentMethod card = new CreditCard("pm1", "4111111111111111");
        PaymentMethod bank = new DebitCard("pm2", "1234567890");

        alice.addPaymentMethod(card);
        alice.addPaymentMethod(bank);

        wallet.registerUser(alice);
        wallet.registerUser(bob);

        System.out.println("Initial account status:");

        System.out.println("Alice Accounts : ");
        alice.getAccounts().forEach(System.out::println);
        System.out.println("Alice transactions : ");
        alice.getAccounts().forEach(account -> System.out.println(account.getTransactions()));

        System.out.println("Bob Accounts : ");
        bob.getAccounts().forEach(System.out::println);
        System.out.println("Bob transactions : ");
        bob.getAccounts().forEach(account -> System.out.println(account.getTransactions()));


        Transaction txn = wallet.transferFunds(alice, bob, 100);
        System.out.println("Transaction Status: " + txn.getStatus());

        System.out.println("After transfer funds: ");

        System.out.println("Alice Accounts : ");
        alice.getAccounts().forEach(System.out::println);
        System.out.println("Alice transactions : ");
        alice.getAccounts().forEach(account -> System.out.println(account.getTransactions()));

        System.out.println("Bob Accounts : ");
        bob.getAccounts().forEach(System.out::println);
        System.out.println("Bob transactions : ");
        bob.getAccounts().forEach(account -> System.out.println(account.getTransactions()));


        boolean paymentStatus = wallet.makePayment(alice, 250,card);
        System.out.println("Payment Status: " + paymentStatus);

        System.out.println("Alice Accounts : ");
        alice.getAccounts().forEach(System.out::println);
        System.out.println("Alice transactions : ");
        alice.getAccounts().forEach(account -> System.out.println(account.getTransactions()));

    }
}
