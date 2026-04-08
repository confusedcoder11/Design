# 📋 1. Functional Requirements (Covered)

| Requirement | Covered In Design? | Where? |
|:---|:---|:---|
| Customers can browse restaurants | ✅ Yes | `FoodDeliveryService.getAllRestaurants()` |
| Customers can view menus of restaurants | ✅ Yes | `FoodDeliveryService.getMenuForRestaurant()` |
| Customers can place orders from restaurants | ✅ Yes | `FoodDeliveryService.placeOrder()` |
| Restaurants can manage (add/remove) menu items | ✅ Yes | `Restaurant.addMenuItem()`, `Restaurant.removeMenuItem()` |
| Restaurants can update availability of menu items | ✅ Yes | `MenuItem.isAvailable` field |
| Delivery agents can accept and fulfill orders | ✅ Yes | `Order.assignDeliveryAgent()`, `DeliveryAgent.isAvailable()` |
| The system assigns a delivery agent automatically | ✅ Yes | In `FoodDeliveryService.placeOrder()` |
| Customers can track order status (PENDING → CONFIRMED → PREPARING → OUT_FOR_DELIVERY → DELIVERED) | ✅ Yes | `Order.updateStatus()` |
| The system sends real-time notifications (status updates, delivery agent assigned) | ✅ Yes | `NotificationService.sendOrderStatusNotification()` and `sendDeliveryAssignmentNotification()` |
| Customers can cancel orders if eligible | ✅ Yes | `FoodDeliveryService.cancelOrder()` |
| The system must support multiple concurrent orders | ✅ Yes | By design, orders are independent; concurrent-safe maps can be used |
| The system supports multiple payment methods | ⚡ Not Yet | (Can add `PaymentService` later) |
| Restaurants can see orders coming to them (future extension) | ⚡ Planned | (Not yet directly modeled) |

# 📋 2. Non-Functional Requirements (Covered / Planned)

| Non-Functional Requirement | Covered In Design? | How? |
|:---|:---|:---|
| Scalability — Should handle thousands of orders per second | ⚡ Partially | Singleton designed, thread-safe collections to be added |
| Availability — System should be always available | ⚡ Planned | High availability not modeled (can move to microservices) |
| Consistency — Orders, status updates must be consistent | ✅ Yes | Proper data update functions, entity ownership |
| Fault Tolerance — Should handle failures (e.g., Delivery agent fails) | ⚡ Planned | Retry mechanism can be added |
| Real-Time Notifications | ✅ Yes | `NotificationService` utility |
| Extensibility — Adding payments, promotions, ratings later | ✅ Yes | Decoupled modular design |
| Security — Protect customer info, secure payments | ⚡ Planned | Authentication module to be added separately |
| Performance — Low latency for placing and updating orders | ✅ Yes | In-memory object references (for now) |
| Maintainability — Easy to add/remove features | ✅ Yes | Clear class separation |
| Logging and Monitoring — Needed for real systems | ⚡ Planned | Future: add audit logs |

# 📋 3. Classes, Interfaces, and Enumerations

| Class/Interface/Enum | Description |
|----------------------|-------------|
| **Customer** | Represents a customer who can place orders. It contains customer details such as ID, name, email, and phone number. |
| **Restaurant** | Represents a restaurant that offers menu items. It contains restaurant details such as ID, name, address, and a list of menu items. It provides methods to add and remove menu items. |
| **MenuItem** | Represents an item on a restaurant's menu. It contains details such as ID, name, description, price, and availability status. |
| **Order** | Represents an order placed by a customer. It contains order details such as ID, customer, restaurant, list of order items, status, and assigned delivery agent. It provides methods to add and remove order items, update order status, and assign a delivery agent. |
| **OrderItem** | Represents an item within an order. It contains the selected menu item and the quantity ordered. |
| **OrderStatus (Enum)** | Represents the different statuses an order can have, such as PENDING, CONFIRMED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, and CANCELLED. |
| **DeliveryAgent** | Represents a delivery agent who fulfills orders. It contains details such as ID, name, phone number, and availability status. |
| **FoodDeliveryService** | Main class that manages the food delivery service. Follows the Singleton pattern to ensure only one instance exists. Provides methods to register customers, restaurants, and delivery agents; retrieve available restaurants and menus; place orders; update order status; cancel orders; and assign delivery agents to orders. Also handles notifications to customers, restaurants, and delivery agents. |
| **NotificationService** | Utility class responsible for sending real-time notifications about order status updates and delivery assignments to customers, restaurants, and delivery agents. |


# 📋 4. UML Diagram

```
+--------------------------------+
|         Customer               |
+--------------------------------+
| - id: int                      |
| - name: String                 |
| - email: String                |
| - phoneNumber: String          |
+--------------------------------+
             |
             | Association (places orders)
             ↓
+--------------------------------+
|         Order                  |
+--------------------------------+
| - id: int                      |
| - customer: Customer           |
| - restaurant: Restaurant       |
| - orderItems: List<OrderItem>  |
| - status: OrderStatus          |
| - deliveryAgent: DeliveryAgent |
+--------------------------------+

Order --(has)--> 1 Restaurant
Order --(has)--> 1 DeliveryAgent
Order --(has)--> * OrderItem

---------------------------------

+--------------------------------+
|         Restaurant             |
+--------------------------------+
| - id: int                      |
| - name: String                 |
| - address: String              |
| - menuItems: List<MenuItem>    |
+--------------------------------+
             |
             | Aggregation (has menu items)
             ◇
             ↓
+--------------------------------+
|         MenuItem               |
+--------------------------------+
| - id: int                      |
| - name: String                 |
| - description: String          |
| - price: double                |
| - isAvailable: boolean         |
+--------------------------------+

Restaurant ◇---> * MenuItem

---------------------------------

+--------------------------------+
|         DeliveryAgent          |
+--------------------------------+
| - id: int                      |
| - name: String                 |
| - phoneNumber: String          |
| - isAvailable: boolean         |
+--------------------------------+

---------------------------------

+--------------------------------+
|         OrderItem              |
+--------------------------------+
| - menuItem: MenuItem           |
| - quantity: int                |
+--------------------------------+

OrderItem --(has)--> 1 MenuItem

---------------------------------

+--------------------------------+
|         FoodDeliveryService    |
|      (Singleton)               |
+--------------------------------+
| - customers: Map               |
| - restaurants: Map             |
| - deliveryAgents: Map          |
| - orders: Map                  |
| - orderIdCounter: int          |
+--------------------------------+
| + registerCustomer(customer)   |
| + registerRestaurant(restaurant)|
| + registerDeliveryAgent(agent) |
| + getAllRestaurants(): List    |
| + getMenuForRestaurant(id): List|
| + placeOrder(customerId, restId, items): Order |
| + cancelOrder(orderId)          |
| + updateOrderStatus(orderId, status) |
+--------------------------------+

FoodDeliveryService --(manages)--> * Customer
FoodDeliveryService --(manages)--> * Restaurant
FoodDeliveryService --(manages)--> * DeliveryAgent
FoodDeliveryService --(manages)--> * Order

---------------------------------

+--------------------------------+
|         NotificationService   |
|         (Utility Class)        |
+--------------------------------+
| + sendOrderStatusNotification(order) |
| + sendDeliveryAssignmentNotification(order) |
+--------------------------------+

FoodDeliveryService --(uses)--> NotificationService

---------------------------------

+-------------------------------+
|         OrderStatus (Enum)     |
+-------------------------------+
| PENDING, CONFIRMED, PREPARING, |
| OUT_FOR_DELIVERY, DELIVERED,   |
| CANCELLED                     |
+-------------------------------+

Order --(has)--> 1 OrderStatus

```