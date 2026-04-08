package org.bhupendra.year26.catalogSystemSwiggy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogService {

    private final Map<String,Restaurant> restDB = new ConcurrentHashMap<>();


    public void addRestaurant(String restId, String name) {
        restDB.put(restId, new Restaurant(restId,name));
    }
    // Get Restaurant
    public Restaurant getRestaurant(String id) {
        return restDB.get(id);
    }

    // Add or Update Menu (Atomic Replace)
    public void updateMenu(String restId, Menu newMenu) {
        Restaurant restaurant = restDB.get(restId);
        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }
        restaurant.updateMenu(newMenu);
    }


    public Menu getMenu(String restId) {
        Restaurant restaurant = restDB.get(restId);
        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }
        return restaurant.getMenu();
    }

    // Mark item unavailable
    public void markItemUnavailable(String restaurantId, String itemId) {
        Menu menu = getMenu(restaurantId);
        MenuItem item = menu.getItem(itemId);
        if (item != null) {
            item.markUnAvailable();
        }
    }
}
