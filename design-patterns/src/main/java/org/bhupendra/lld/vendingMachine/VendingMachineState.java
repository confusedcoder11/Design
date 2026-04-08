package org.bhupendra.lld.vendingMachine;

public interface VendingMachineState {
    void selectProduct(Product product,int quantity);
    void insertCoin(Coin coin);
    void insertNote(Note note);
    void dispenseProduct();
    void returnChange();
}
