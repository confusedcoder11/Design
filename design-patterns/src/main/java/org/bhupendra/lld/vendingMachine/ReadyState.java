package org.bhupendra.lld.vendingMachine;

public class ReadyState implements VendingMachineState {
    private VendingMachine vendingMachine;

    public ReadyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void selectProduct(Product product, int quantity) {
        System.out.println("Product already selected. Please make payment");
    }

    @Override
    public void insertCoin(Coin coin) {
        vendingMachine.addPayment(coin.getValue());
        System.out.println("Inserted coin: ₹" + coin.getValue());
        checkPaymentStatus();
    }

    private void checkPaymentStatus() {
        if(vendingMachine.getTotalPayment()>= vendingMachine.getOrderTotal()) {
            vendingMachine.setCurrentState(vendingMachine.getDispenseState());
        }else{
            System.out.println("Error: Insufficient payment. Please insert ₹" + (vendingMachine.getOrderTotal() - vendingMachine.getTotalPayment()));
        }
    }

    @Override
    public void insertNote(Note note) {
        vendingMachine.addPayment(note.getValue());
        System.out.println("Inserted note: ₹" + note.getValue());
        checkPaymentStatus();
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Please make payment first.");
    }

    @Override
    public void returnChange() {
        System.out.println("Please make payment first.");
    }
}
