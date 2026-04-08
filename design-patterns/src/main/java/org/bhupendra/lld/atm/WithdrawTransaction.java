package org.bhupendra.lld.atm;

public class WithdrawTransaction extends Transaction {

    public WithdrawTransaction(String accountNumber, Double amount) {
        super(accountNumber, amount);
    }

    @Override
    public void process(BankingService bankingService) {
        bankingService.getAccount(accountNumber).withdraw(amount);
    }
}
