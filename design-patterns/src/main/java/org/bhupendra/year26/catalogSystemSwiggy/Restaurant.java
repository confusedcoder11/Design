package org.bhupendra.year26.catalogSystemSwiggy;


import lombok.Getter;


public class Restaurant {
    @Getter
    private String id;
    @Getter
    private String name;
    /**
     🔎 Why volatile?
            Ensures latest menu visible to all threads
            Simple concurrency safety
     * */
    private volatile Menu currentMenu; // atomic reference

    public Restaurant(String restaurantId, String name) {
        this.id = restaurantId;
        this.name = name;
    }

    // Atomic menu replace
    public synchronized void updateMenu(Menu newMenu) {
        this.currentMenu = newMenu;
    }

    public Menu getMenu() {
        return currentMenu;
    }
}
