package org.bhupendra.lld.vendingMachine;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class Inventory {
    private Map<Product,Integer> inventory;

    public Inventory() {
        inventory = new HashMap<>();
    }

    public void addProduct(Product product, int quantity) {
        inventory.put(product, inventory.getOrDefault(product, 0) + quantity);
    }

    public boolean isAvailable(Product product) {
        return inventory.containsKey(product) && inventory.get(product) > 0;
    }

    public void reduceQuantity(Product product, int quantity) {
        inventory.put(product, inventory.get(product) - quantity);
    }

    public int getQuantity(Product product) {
        return inventory.get(product);
    }

}
