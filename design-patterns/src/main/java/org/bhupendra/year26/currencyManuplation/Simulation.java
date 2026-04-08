package org.bhupendra.year26.currencyManuplation;

import java.math.BigDecimal;

public class Simulation {
    public static void main(String[] args) {
        AccountService accountService = new AccountService();
        FxRateService fxRateService =  new FxRateService();
        LedgerService ledgerService =  new LedgerService();

        TransferService transferService = new TransferService(accountService,fxRateService,ledgerService);

        // first create two accounts in different currencies
        // Setup accounts
        accountService.createAccount("A_USD", "USD", new BigDecimal("1000"));
        accountService.createAccount("B_INR", "INR", new BigDecimal("10000"));

        System.out.println("\n===== INITIAL BALANCES =====");
        accountService.printBalances();


        // create a transfer req from one account to different account
        TransferReq req = new TransferReq(
                "A_USD",
                "B_INR",
                BigDecimal.valueOf(100),
                "USD",
                "INR"
        );

        transferService.executeTransfer(req);

        System.out.println("\n===== BALANCES AFTER SUCCESS =====");
        accountService.printBalances();


    }
}
