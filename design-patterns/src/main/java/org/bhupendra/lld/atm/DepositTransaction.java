package org.bhupendra.lld.atm;

public class DepositTransaction extends Transaction {

    public DepositTransaction(String accountNumber, Double amount) {
        super(accountNumber, amount);
    }

    @Override
    public void process(BankingService bankingService) {
        bankingService.getAccount(accountNumber).deposit(amount);
    }
}
