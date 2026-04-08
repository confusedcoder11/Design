package org.bhupendra.year26.currencyManuplation;

public enum TransferState {
    CREATED,
    LOCKED_FX_RATE,
    DEBITED,
    CREDITED,
    COMPLETED,

    FAILED,
    COMPENSATED
}
