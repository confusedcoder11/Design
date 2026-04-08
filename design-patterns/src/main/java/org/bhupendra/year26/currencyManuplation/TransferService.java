package org.bhupendra.year26.currencyManuplation;

import java.math.BigDecimal;
import java.util.UUID;

public class TransferService {
    private final AccountService accountService;
    private final FxRateService fxRateService;
    private final LedgerService ledgerService;


    public TransferService(AccountService accountService, FxRateService fxRateService, LedgerService ledgerService) {
        this.accountService = accountService;
        this.fxRateService = fxRateService;
        this.ledgerService = ledgerService;
    }


    public void executeTransfer(TransferReq req) {

        String transferId = UUID.randomUUID().toString();

        TransferState state = TransferState.CREATED;

        System.out.println("\n--- Starting Transfer " + transferId + " ---");

        BigDecimal fxLockedRate=null;
        BigDecimal convertedAmount=null;

        try {

            //lock the fixed rate first
            fxLockedRate = fxRateService.
                    getLockedRate(
                            req.getSourceCurrency(),
                            req.getDestinationCurrency()
                    );
            state = TransferState.LOCKED_FX_RATE;
            System.out.println("FX Rate Locked: 1 " + req.getSourceCurrency() +
                    " = " + fxLockedRate + " " + req.getDestinationCurrency());

            accountService.debit(req.getSourceAccount(), req.getAmount());
            state = TransferState.DEBITED;

            convertedAmount=fxLockedRate.multiply(req.getAmount());
            accountService.credit(req.getDestinationAccount(), convertedAmount);

            state = TransferState.CREDITED;

            ledgerService.record(req,fxLockedRate,convertedAmount);
            state = TransferState.COMPLETED;
            System.out.println("Transfer COMPLETED successfully ✔");
        }catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            compensate(req, state, fxLockedRate, convertedAmount);
        }

    }

    private void compensate(TransferReq req, TransferState state, BigDecimal fxLockedRate, BigDecimal convertedAmount) {
        System.out.println("Running compensation...");

        if(state.equals(TransferState.DEBITED)){
            // need to credit again
            accountService.credit(req.getSourceAccount(), req.getAmount());
            System.out.println("Reversed debit");
        }

        if(state.equals(TransferState.CREDITED)){
            accountService.debit(req.getDestinationAccount(), convertedAmount);
            System.out.println("Reversed credit");
        }

        System.out.println("Transfer FAILED but system is consistent ✔");

    }
}
