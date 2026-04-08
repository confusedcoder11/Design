package org.bhupendra.lld.vendingMachine;

public class IdleState implements VendingMachineState {
    private VendingMachine vendingMachine;

    public IdleState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void selectProduct(Product product, int quantity) {
        Inventory inventory = vendingMachine.getInventory();
        if(inventory.isAvailable(product) && inventory.getQuantity(product) >= quantity) {
            vendingMachine.setOrderedQty(quantity);
            vendingMachine.setSelectedProduct(product);
            vendingMachine.setCurrentState(vendingMachine.getReadyState());
            vendingMachine.setOrderTotal(quantity*vendingMachine.getSelectedProduct().getPrice());
            System.out.printf("Selected %s quantity of product: %s%n" ,quantity, product.getProductName());
        }else{
            System.out.println("Product is not available");
        }
    }
    @Override
    public void insertCoin(Coin coin) {
        System.out.println("Select a product first.");
    }

    @Override
    public void insertNote(Note note) {
        System.out.println("Select a product first.");
    }
    @Override
    public void dispenseProduct() {
        System.out.println("Select a product first.");
    }
    @Override
    public void returnChange() {
        System.out.println("Select a product first.");
    }
}
