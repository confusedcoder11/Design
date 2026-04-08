package org.bhupendra.lld.atm;

public class ATMDemo {
    public static void main(String[] args) {
        BankingService bankingService = new BankingService();
        CashDispenser cashDispenser = new CashDispenser((double)(10000));
        AtmService atm = new AtmService(bankingService, cashDispenser);

        bankingService.createAccount("1234567890", (double)(1000));
        Card card = new Card("1234567890", "1234");

        if (atm.authenticateCard(card)) {
            System.out.println("Authenticated successfully.");
            System.out.println("Balance: " + atm.checkBalance(card));
            atm.withdrawCash(card, (double)(500));
            System.out.println("Balance after withdrawal: " + atm.checkBalance(card));
            atm.depositCash(card, (double)(200));
            System.out.println("Balance after deposit: " + atm.checkBalance(card));
        } else {
            System.out.println("Authentication failed.");
        }
    }
}
