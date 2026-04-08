# ✅ Functional Requirements
Allow users to select different types of coffee.

Display coffee menu with names and prices.

Process payment before dispensing.

Check ingredient availability before making coffee.

Dispense coffee only if payment is valid and ingredients are sufficient.

Track and manage ingredient inventory.

Allow refilling of ingredients.

Support multiple user requests concurrently.

# ✅ Non-Functional Requirements
Thread Safety: Concurrent access to ingredients and coffee preparation must be safe.

Extensibility: New coffee types, ingredients, or payment methods should be easy to add.

Maintainability: Code should follow SOLID principles for ease of debugging and enhancement.

Responsiveness: Minimal latency between user interaction and coffee dispensing.

Testability: Components should be testable in isolation.

# ☕ Coffee Vending Machine Sequence Diagram (makeCoffee)
```User
 |
 |---> CoffeeVendingMachine.makeCoffee(coffeeName, payment)
         |
         |---> recipeMap.get(coffeeName)
         |
         |---> IngredientStore.hasSufficientIngredients(recipe.ingredients)
         |         |
         |         --> returns true/false
         |
         |---> PaymentProcessor.validate(payment, price)
         |         |
         |         --> returns true/false
         |
         |---> IngredientStore.consumeIngredients(recipe.ingredients)
         |
         |---> Dispenser.dispense(coffeeName)
         |
         --> Coffee Dispensed (or appropriate error message)
```

# ✅ UML Class Diagram
```+----------------------+
| CoffeeVendingMachine |
+----------------------+
| - ingredientStore    |
| - paymentProcessor   |
| - recipes            |
| - dispenser          |
+----------------------+
| + selectCoffee()     |
| + makeCoffee()       |
| + refillIngredient() |
| + addRecipe()        |
+----------------------+

+----------------+
| CoffeeRecipe   |
+----------------+
| - name         |
| - ingredients  |
+----------------+
| + getName()    |
| + getIngredients() |
+----------------+

+------------------+
| IngredientStore  |
+------------------+
| - ingredientLevels |
+------------------+
| + hasIngredients() |
| + useIngredients() |
| + refill()         |
| + getLevel()       |
+------------------+

+---------------+
| Dispenser     |
+---------------+
| + dispense()  |
+---------------+

+-------------------+
| PaymentProcessor  |
+-------------------+
| + processPayment()|
+-------------------+

+------------+
| Payment    |
+------------+
| - amount   |
| - type     |
+------------+
```