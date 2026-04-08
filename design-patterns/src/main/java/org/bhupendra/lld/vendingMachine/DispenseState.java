package org.bhupendra.lld.vendingMachine;

public class DispenseState implements VendingMachineState {
    private VendingMachine vendingMachine;

    public DispenseState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void selectProduct(Product product, int quantity) {
        System.out.println("Product already selected. Please collect the dispensed product.");
    }

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("Payment already done. Please collect the dispensed product.");
    }

    @Override
    public void insertNote(Note note) {
        System.out.println("Payment already done. Please collect the dispensed product.");
    }

    @Override
    public void dispenseProduct() {
        Inventory inventory = vendingMachine.getInventory();
        Product product= vendingMachine.getSelectedProduct();
        inventory.reduceQuantity(product, vendingMachine.getOrderedQty());
        System.out.printf("Dispensed %s quantity of product %s successfully.%n",vendingMachine.getOrderedQty(),product.getProductName());
        vendingMachine.setCurrentState(vendingMachine.getReturnChangeState());
    }

    @Override
    public void returnChange() {
        System.out.println("Please collect the dispensed product first.");
    }
}
