package org.bhupendra.lld.FoodDeliveryApp;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        FoodDeliveryService service = FoodDeliveryService.getInstance();

        // 1. Register Customers
        Customer customer1 = new Customer("1", "John Doe", "john@example.com", "1234567890");
        service.registerCustomer(customer1);

        // 2. Register Restaurants
        String address1 = "123 Main Street";
        Restaurant restaurant1 = new Restaurant("1", "Pizza Palace", "123 Main St",address1);
        restaurant1.addMenuItem(new MenuItem("1", "Margherita Pizza", "Classic cheese pizza", 250.0, true));
        restaurant1.addMenuItem(new MenuItem("2", "Pepperoni Pizza", "Spicy pepperoni pizza", 300.0, true));
        service.registerRestaurant(restaurant1);

        // 3. Register Delivery Agents
        DeliveryAgent agent1 = new DeliveryAgent("1", "Alice", "9876543210");
        agent1.makeAvailable();
        service.registerDeliveryAgent(agent1);

        // 4. Browse Restaurants
        System.out.println("\nAvailable Restaurants:");
        for (Restaurant rest : service.getRestaurants()) {
            System.out.println(rest.getName() + " - " + rest.getAddress());
        }

        // 5. View Menu
        System.out.println("\nMenu for Pizza Palace:");
        for (MenuItem item : service.getMenuItemsForRestaurant(restaurant1.getId())) {
            System.out.println(item.getName() + " - ₹" + item.getPrice());
        }

        // 6. Place Order
        List<OrderItem> orderItems = new ArrayList<>();
        orderItems.add(new OrderItem(new MenuItem("1", "Margherita Pizza", "Classic cheese pizza", 250.0, true), 2));
        orderItems.add(new OrderItem(new MenuItem("2", "Pepperoni Pizza", "Spicy pepperoni pizza", 300.0, true), 1));

        Order order = service.placeOrder("1", "1", orderItems);

        System.out.println("\nOrder Placed Successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Total Amount: ₹" + order.calculateTotalPrice());

        // 7. Update Order Status
        service.updateOrderStatus(order.getOrderId(), OrderStatus.PREPARING);
        service.updateOrderStatus(order.getOrderId(), OrderStatus.OUT_FOR_DELIVERY);
        service.updateOrderStatus(order.getOrderId(), OrderStatus.DELIVERED);

        // 8. Cancel Order (optional demo)
        // service.cancelOrder(order.getId()); // Will not cancel if already delivered
    }
}

