package org.bhupendra.year26.currencyManuplation;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class TransferReq {
    private String sourceAccount;
    private String destinationAccount;

    private BigDecimal amount;

    private String sourceCurrency;
    private String destinationCurrency;

    public TransferReq(String sourceAccount, String destinationAccount, BigDecimal amount, String sourceCurrency, String destinationCurrency) {
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
        this.sourceCurrency = sourceCurrency;
        this.destinationCurrency = destinationCurrency;
    }
}
