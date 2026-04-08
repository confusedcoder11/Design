package org.bhupendra.lld.vendingMachine;

import lombok.Getter;
import lombok.Setter;

@Getter
public class VendingMachine {
    private static VendingMachine instance;

    private final Inventory inventory;
    private final VendingMachineState idleState;
    private final VendingMachineState readyState;
    private final VendingMachineState returnChangeState;
    private final VendingMachineState dispenseState;

    @Setter
    private VendingMachineState currentState;
    @Setter
    private Product selectedProduct;
    @Setter
    private Integer orderedQty;
    @Setter
    private Double orderTotal;
    private Double totalPayment;

    private VendingMachine() {
        this.inventory = new Inventory();
        this.idleState = new IdleState(this);
        this.readyState = new ReadyState(this);
        this.returnChangeState = new ReturnChangeState(this);
        this.dispenseState = new DispenseState(this);
        reset();
    }

    public static VendingMachine getInstance() {
        if (instance == null) {
            instance = new VendingMachine();
        }
        return instance;
    }

    public Product addProduct(String name, double price,int quantity) {
        Product product=new Product(name,price);
        inventory.addProduct(product,quantity);
        return product;
    }

    public void selectProduct(Product product,int quantity) {
        reset();
        currentState.selectProduct(product,quantity);
    }

    public void insertCoin(Coin coin) {
        currentState.insertCoin(coin);
    }

    public void insertNote(Note note) {
        currentState.insertNote(note);
    }

    public void dispenseProduct() {
        currentState.dispenseProduct();
    }

    public void returnChange() {
        currentState.returnChange();
    }

    public void addPayment(double amount) {
        totalPayment += amount;
    }

    public void reset() {
        selectedProduct = null;
        totalPayment =  0.0;
        orderedQty = 0;
        orderTotal = 0.0;
        currentState = idleState;
    }
}
