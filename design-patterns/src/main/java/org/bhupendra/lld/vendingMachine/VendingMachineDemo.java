package org.bhupendra.lld.vendingMachine;

public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine machine = VendingMachine.getInstance();

        // add some products to machine
        Product coke=machine.addProduct("Coke",20,5);
        Product ZeroCoke=machine.addProduct("Zero Coke",40,5);
        Product sprite=machine.addProduct("Sprite",25,5);

        // select product
        machine.selectProduct(coke,1);
        // insert coin or note
        machine.insertNote(Note.TEN);
        machine.insertCoin(Coin.FIVE);
        machine.insertCoin(Coin.FIVE);

        // Dispense the product
        machine.dispenseProduct();

        // Return change
        machine.returnChange();

        // select product
        machine.selectProduct(ZeroCoke,2);
        // insert coin or note
        machine.insertNote(Note.FIFTY);
        machine.insertNote(Note.TWENTY);
        machine.insertNote(Note.TWENTY);

        // Dispense the product
        machine.dispenseProduct();

        // Return change
        machine.returnChange();

    }
}
