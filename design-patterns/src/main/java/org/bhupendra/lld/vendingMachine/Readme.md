# Vending Machine System Design

## Functional Requirements

| **ID** | **Requirement**                                                                                       |
|--------|-------------------------------------------------------------------------------------------------------|
| 1      | **Product Management:** The system should allow for the addition of products with a name, price, and quantity. |
| 2      | **Inventory Management:** The system should keep track of product quantities and prevent out-of-stock selection. |
| 3      | **Payment Handling:** The system should accept coins and notes, track total payment, and return change if necessary. |
| 4      | **State Management:** The system should manage its operational states (Idle, Ready, Dispense, ReturnChange) using the State design pattern. |
| 5      | **User Interaction:** Users should be able to select a product, insert coins/notes, receive products, and get change. |
| 6      | **Product Dispensing:** After a product is selected and payment is sufficient, it should be dispensed to the user. |
| 7      | **Return Change:** If the total payment exceeds the product price, the system should return the change to the user. |

## Non-Functional Requirements

| **ID** | **Requirement**                                                                                       |
|--------|-------------------------------------------------------------------------------------------------------|
| 1      | **Performance:** The system should handle a high volume of users without significant delays. |
| 2      | **Scalability:** The system should be easily scalable to add new payment methods, product types, or states. |
| 3      | **Reliability:** The system should be reliable and handle edge cases such as out-of-stock products or insufficient payments. |
| 4      | **Security:** Payment transactions (coins/notes) should be securely handled. |
| 5      | **Usability:** The user interface should be simple, intuitive, and informative to provide clear feedback (e.g., product out of stock, insufficient payment). |
| 6      | **Maintainability:** The system should be modular and easy to maintain or extend (e.g., new payment methods, products). |
| 7      | **Availability:** The system should be highly available with minimal downtime. |

## Entity Classes

| **Class**           | **Attributes**                                                                                               | **Methods**                                                                                                                                          |
|---------------------|--------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------|
| **VendingMachine**   | - `inventory: Inventory` <br> - `idleState: VendingMachineState` <br> - `readyState: VendingMachineState` <br> - `dispenseState: VendingMachineState` <br> - `returnChangeState: VendingMachineState` <br> - `currentState: VendingMachineState` <br> - `selectedProduct: Product` <br> - `totalPayment: double` | - `addProduct(String, double, int)` <br> - `selectProduct(Product)` <br> - `insertCoin(Coin)` <br> - `insertNote(Note)` <br> - `dispenseProduct()` <br> - `returnChange()` <br> - `setState(VendingMachineState)` <br> - `getInstance()` |
| **Product**         | - `name: String` <br> - `price: double`                                                                       | - `getName()` <br> - `getPrice()`                                                                                                                     |
| **Inventory**       | - `productQuantities: Map<Product, Integer>`                                                                  | - `addProduct(Product, int)` <br> - `getQuantity(Product)` <br> - `reduceQuantity(Product)` <br> - `isAvailable(Product)`                           |
| **Coin**            | - `value: double`                                                                                           | - `getValue()`                                                                                                                                      |
| **Note**            | - `value: double`                                                                                           | - `getValue()`                                                                                                                                      |
| **VendingMachineState** | - (Interface) Methods to handle product selection, coin/note insertion, product dispensing, and change return. | - `selectProduct(Product)` <br> - `insertCoin(Coin)` <br> - `insertNote(Note)` <br> - `dispenseProduct()` <br> - `returnChange()`                   |
| **IdleState**       | - Implements `VendingMachineState`                                                                            | - `selectProduct(Product)` <br> - `insertCoin(Coin)` <br> - `insertNote(Note)` <br> - `dispenseProduct()` <br> - `returnChange()`                  |
| **ReadyState**      | - Implements `VendingMachineState`                                                                            | - `selectProduct(Product)` <br> - `insertCoin(Coin)` <br> - `insertNote(Note)` <br> - `dispenseProduct()` <br> - `returnChange()`                  |
| **DispenseState**   | - Implements `VendingMachineState`                                                                            | - `selectProduct(Product)` <br> - `insertCoin(Coin)` <br> - `insertNote(Note)` <br> - `dispenseProduct()` <br> - `returnChange()`                  |
| **ReturnChangeState**| - Implements `VendingMachineState`                                                                            | - `selectProduct(Product)` <br> - `insertCoin(Coin)` <br> - `insertNote(Note)` <br> - `dispenseProduct()` <br> - `returnChange()`                  |

## Sequence Diagram
```|
|---> VendingMachine.selectProduct(product)
|         |
|         |---> Inventory.isAvailable(product)
|         |         |
|         |         --> returns true / false
|         |
|         |---> if false:
|         |         --> ❌ Error: Product Out of Stock
|         |         --> Abort
|         |
|         --> if true:
|                   selectedProduct set
|                   state = ReadyState
|
|---> VendingMachine.insertCoin(coin)
|         |
|         |---> ReadyState.insertCoin(coin)
|                   |
|                   --> totalPayment += coin.value
|
|---> VendingMachine.insertNote(note)
|         |
|         |---> ReadyState.insertNote(note)
|                   |
|                   --> totalPayment += note.value
|
|---> VendingMachine.dispenseProduct()
|         |
|         |---> ReadyState.dispenseProduct()
|                   |
|                   |---> if totalPayment < product.price:
|                   |         --> ❌ Error: Insufficient Payment
|                   |         --> state = ReadyState (wait for more payment)
|                   |
|                   |---> else:
|                             |---> Inventory.reduceQuantity(product)
|                             |
|                             |---> Dispenser.dispense(product.name)
|                             |
|                             --> state = ReturnChangeState
|
|---> VendingMachine.returnChange()
|         |
|         |---> ReturnChangeState.returnChange()
|                   |
|                   --> calculates and returns change
|                   --> state = IdleState
|
--> ✅ Product Dispensed with Change (Success)
```


## UML Diagram

```+------------------+            +--------------------+
|  VendingMachine  |<>--------->|     Inventory      |
+------------------+            +--------------------+
| - inventory      |            | - productQuantities|
| - currentState   |            +--------------------+
| - totalPayment   |
| - selectedProduct|
| - idleState      |<>--------+
| - readyState     |         |
| - dispenseState  |         |
| - returnChangeSt.|         |
+------------------+         |
| + addProduct()   |         |
| + selectProduct()|         |
| + insertCoin()   |         +--------------------------+
| + insertNote()   |---------| VendingMachineState      |
| + dispenseProd() |         +--------------------------+
| + returnChange() |         | +selectProduct()         |
| + setState()     |         | +insertCoin()            |
+------------------+         | +insertNote()            |
                             | +dispenseProduct()       |
                             | +returnChange()          |
                             +------------^-------------+
                                          |
          +---------------------+---------+----------+---------------------+
          |                     |                    |                     |
  +---------------+   +----------------+   +----------------+   +---------------------+
  |   IdleState   |   |  ReadyState    |   | DispenseState |   | ReturnChangeState   |
  +---------------+   +----------------+   +----------------+   +---------------------+
  | +selectProduct|   | +selectProduct |   | +dispenseProd |   | +returnChange       |
  | +insertCoin   |   | +insertCoin    |   | ...            |   | ...                 |
  | ...           |   | ...            |   |                |   |                     |
  +---------------+   +----------------+   +----------------+   +---------------------+

+-----------+     +--------+     +-------+
|  Product  |     |  Coin  |     | Note  |
+-----------+     +--------+     +-------+
| - name    |     | - value|     | - val.|
| - price   |     +--------+     +-------+
+-----------+     | +getVal|     | +getV |
                  +--------+     +-------+
```