package org.bhupendra.lld.coffeeVendingMachine;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CoffeeVendingMachine {
    private static CoffeeVendingMachine instanace;
    private Map<String,CoffeeRecipe> recipes;
    private PaymentProcessor paymentProcessor;
    private IngredientStore store;
    private Dispenser dispenser;

    private CoffeeVendingMachine() {
        store = new IngredientStore();
        paymentProcessor = new PaymentProcessor();
        recipes = new ConcurrentHashMap<>();
        dispenser = new Dispenser();
    }

    public static CoffeeVendingMachine getInstanace() {
        if(instanace == null) {
            instanace = new CoffeeVendingMachine();
        }
        return instanace;
    }

    public void makeCoffee(String coffeeName,Payment payment){
        CoffeeRecipe coffee= recipes.getOrDefault(coffeeName,null);
        if(coffee == null) {
            System.out.printf("Coffee recipe not found with name %s%n",coffeeName);
            return;
        }

        if(!paymentProcessor.validatePayment(payment, coffee.getCoffeePrice())){
            System.out.printf("Insufficient payment for %s. Please pay %d%n",coffeeName,coffee.getCoffeePrice());
            return;
        }

        if(!store.hasSufficientIngredients(coffee.getIngredients())) {
            System.out.printf("Insufficient ingredients for %s. Please refill the ingredients%n",coffeeName);
            return;
        }

        paymentProcessor.processPayment(payment);
        store.consumeIngredients(coffee.getIngredients());
        dispenser.dispense(coffeeName);

    }

    public void addCoffeeRecipe(CoffeeRecipe coffeeRecipe){
        recipes.put(coffeeRecipe.getCoffeeName(),coffeeRecipe);
    }

    public void supplyIngredient(String ingredient, Integer quantity){
        store.refill(ingredient,quantity);
    }

    public void displayMeny() {
        System.out.println("Available Coffees:");
        for (String name : recipes.keySet()) {
            System.out.println(" - " + name);
        }
    }

}
