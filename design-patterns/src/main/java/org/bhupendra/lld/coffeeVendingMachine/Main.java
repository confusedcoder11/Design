package org.bhupendra.lld.coffeeVendingMachine;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        CoffeeVendingMachine machine = CoffeeVendingMachine.getInstanace();

        // Define and add coffee recipes with prices
        CoffeeRecipe espresso = new CoffeeRecipe("Espresso", 50,
                Map.of("CoffeeBeans", 10, "Water", 30));
        CoffeeRecipe cappuccino = new CoffeeRecipe("Cappuccino", 70,
                Map.of("CoffeeBeans", 10, "Water", 30, "Milk", 20));
        CoffeeRecipe latte = new CoffeeRecipe("Latte", 80,
                Map.of("CoffeeBeans", 10, "Water", 30, "Milk", 30));

        machine.addCoffeeRecipe(espresso);
        machine.addCoffeeRecipe(cappuccino);
        machine.addCoffeeRecipe(latte);

        // Refill ingredients
        machine.supplyIngredient("CoffeeBeans", 100);
        machine.supplyIngredient("Water", 200);
        machine.supplyIngredient("Milk", 150);

        // Display available coffee options
        machine.displayMeny();

        // Example 1: Valid Espresso order
        Payment payment1 = new Payment(50, "CASH");
        machine.makeCoffee("Espresso", payment1);

        // Example 2: Valid Cappuccino order
        Payment payment2 = new Payment(70, "CARD");
        machine.makeCoffee("Cappuccino", payment2);

        // Example 3: Invalid Latte order (insufficient funds)
        Payment payment3 = new Payment(60, "CASH");
        machine.makeCoffee("Latte", payment3);

        // Example 4: Valid Latte order
        Payment payment4 = new Payment(100, "CASH");
        machine.makeCoffee("Latte", payment4);

        // Example 5: Invalid order (unknown recipe)
        Payment payment5 = new Payment(90, "CASH");
        machine.makeCoffee("Mocha", payment5);
    }
}

