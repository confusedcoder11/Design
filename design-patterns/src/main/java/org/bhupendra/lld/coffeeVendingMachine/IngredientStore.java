package org.bhupendra.lld.coffeeVendingMachine;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class IngredientStore {
    private Map<String ,Integer> inventory;

    public IngredientStore() {
        inventory = new ConcurrentHashMap<>();
    }

    public synchronized void refill(String ingredient,Integer quantity) {
        inventory.merge(ingredient,quantity,Integer::sum);
    }

    public synchronized void consumeIngredients(Map<String ,Integer> requiredIngredients) {
        for(Map.Entry<String,Integer> entry : requiredIngredients.entrySet()){
            String ingredient = entry.getKey();
            Integer quantity = entry.getValue();
            inventory.computeIfPresent(ingredient, (k,v) -> v - quantity);
        }
    }

    public Integer getQuantity(String ingredient) {
        return inventory.getOrDefault(ingredient,0);
    }

    public synchronized boolean hasSufficientIngredients(Map<String ,Integer> requiredIngredients) {
        for(Map.Entry<String,Integer> entry : requiredIngredients.entrySet()){
            if(inventory.getOrDefault(entry.getKey(),0) < entry.getValue()){
                return false;
            }
        }
        return true;
    }
}
