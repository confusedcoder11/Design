package org.bhupendra.lld.FoodDeliveryApp;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FoodDeliveryService {
    private static FoodDeliveryService instance;

    private Map<String,Customer> customers;
    private Map<String, Restaurant> restaurants;
    private Map<String,DeliveryAgent> deliveryAgents;
    private Map<String,Order> orders;

    private int orderIdCounter = 1;


    private FoodDeliveryService() {
        this.customers = new ConcurrentHashMap<>();
        this.restaurants = new ConcurrentHashMap<>();
        this.deliveryAgents = new ConcurrentHashMap<>();
        this.orders = new ConcurrentHashMap<>();
    }

    public static synchronized FoodDeliveryService getInstance() {
        if (instance == null) {
            instance = new FoodDeliveryService();
        }
        return instance;
    }

    public synchronized void registerCustomer(Customer customer) {
        customers.put(customer.getId(), customer);
    }

    public synchronized void registerRestaurant(Restaurant restaurant) {
        restaurants.put(restaurant.getId(), restaurant);
    }

    public synchronized void registerDeliveryAgent(DeliveryAgent deliveryAgent) {
        deliveryAgents.put(deliveryAgent.getId(), deliveryAgent);
    }

    public List<MenuItem> getMenuItemsForRestaurant(String restaurantId) {
        return restaurants.get(restaurantId).getMenuItems();
    }

    public List<Restaurant> getRestaurants() {
        return new ArrayList<>(restaurants.values());
    }

    public Order placeOrder(String customerId, String restaurantId, List<OrderItem> orderItems) {
        Customer customer = customers.get(customerId);
        Restaurant restaurant = restaurants.get(restaurantId);
        if(customer == null || restaurant == null) {
            System.out.println("Customer or Restaurant not found");
            return null;
        }

        Order order = new Order(UUID.randomUUID().toString() +orderIdCounter++,customer,orderItems,OrderStatus.PENDING);

        order.updateOrderStatus(OrderStatus.CONFIRMED);
        Double orderTotal=order.calculateTotalPrice();

        orders.put(order.getOrderId(), order);
        assignDeliveryAgent(order);

        return order;
    }

    public void cancelOrder(String orderId) {
        Order order = orders.get(orderId);
        if (order != null && order.getOrderStatus() != OrderStatus.DELIVERED) {
            order.updateOrderStatus(OrderStatus.CANCELLED);
            orders.remove(orderId);
        }else{
            System.out.println("Order not found");
        }
    }

    public void assignDeliveryAgent(Order order) {
        for (DeliveryAgent deliveryAgent : deliveryAgents.values()) {
            if(deliveryAgent.isAvailable()){
                order.assignDeliveryAgent(deliveryAgent);
                return;
            }
        }
    }

    public void updateOrderStatus(String orderId, OrderStatus orderStatus) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.updateOrderStatus(orderStatus);
        }
    }

}
