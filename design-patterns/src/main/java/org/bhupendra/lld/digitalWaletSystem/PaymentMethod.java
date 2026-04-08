package org.bhupendra.lld.digitalWaletSystem;

abstract class PaymentMethod {
    protected String id;
    public abstract boolean process();
}

