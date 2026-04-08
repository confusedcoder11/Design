package org.bhupendra.year26.currencyManuplation;

import java.math.BigDecimal;

public class LedgerService {
    void record(TransferReq req, BigDecimal rate, BigDecimal convertedAmount){
        System.out.println("Ledger Entry:");
        System.out.println("  Debit  " + req.getSourceAccount() + " " + req.getAmount() + " " + req.getSourceCurrency());
        System.out.println("  Credit " + req.getDestinationAccount() + " " + convertedAmount + " " + req.getDestinationCurrency());
    }
}
