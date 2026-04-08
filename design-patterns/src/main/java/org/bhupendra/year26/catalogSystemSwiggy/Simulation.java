package org.bhupendra.year26.catalogSystemSwiggy;

import java.util.List;

public class Simulation {
    public static void main(String[] args) {
        // create catalog service
        CatalogService catalog =  new CatalogService();

        // add a restaurant
        catalog.addRestaurant("R1","Burger King");

        // create menu
        Menu menu = new Menu(
                "V1",
                List.of(
                        new MenuItem("I1","burger",100),
                        new MenuItem("I2","coffee",70)
                )
        );

        catalog.updateMenu("R1",menu);
        System.out.println("---- MENU V1 ----");
        printMenu(catalog.getMenu("R1"));

        // update item availability in menu
        catalog.markItemUnavailable("R1","I1");
        System.out.println("\n---- AFTER ITEM UNAVAILABLE ----");
        printMenu(catalog.getMenu("R1"));

        // Create New Menu Version (Atomic Replace)
        Menu menuV2 = new Menu(
                "V2",
                List.of(
                        new MenuItem("I1", "Veg Burger", 120),
                        new MenuItem("I2", "Fries", 60),
                        new MenuItem("I3", "Coke", 40)
                )
        );

        catalog.updateMenu("R1",menuV2);
        System.out.println("---- MENU V2 (Atomic Replace) ----");
        printMenu(catalog.getMenu("R1"));
    }

    private static void printMenu(Menu menu) {
        System.out.println("Version: " + menu.getVersion());
        for (MenuItem item : menu.getAllItems()) {
            System.out.println(item);
        }
    }
}
