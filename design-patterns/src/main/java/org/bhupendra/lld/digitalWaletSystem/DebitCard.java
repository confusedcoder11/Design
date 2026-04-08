package org.bhupendra.lld.digitalWaletSystem;

public class DebitCard extends PaymentMethod {
    private String accountNumber;
    public DebitCard(String id, String accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
    }
    @Override
    public boolean process() {
        System.out.println("Processing DebitCard Payment");
        return true;
    }
}
