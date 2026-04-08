package org.bhupendra.lld.atm;

public class AtmService {
    private BankingService bankingService;
    private CashDispenser cashDispenser;

    public AtmService(BankingService bankingService, CashDispenser cashDispenser) {
        this.bankingService = bankingService;
        this.cashDispenser = cashDispenser;
    }

    public boolean authenticateCard(Card card) {
        return bankingService.getAccount(card.getCardNumber())!=null;
    }

    public Double checkBalance(Card card) {
        return bankingService.getAccount(card.getCardNumber()).getBalance();
    }

    public void withdrawCash(Card card, Double amount) {
        WithdrawTransaction withdrawTransaction = new WithdrawTransaction(card.getCardNumber(), amount);
        bankingService.processTransaction(withdrawTransaction);
        cashDispenser.withdrawCash(amount);
    }

    public void depositCash(Card card, Double amount) {
        DepositTransaction depositTransaction = new DepositTransaction(card.getCardNumber(), amount);
        bankingService.processTransaction(depositTransaction);
        cashDispenser.depositCash(amount);
    }
}
