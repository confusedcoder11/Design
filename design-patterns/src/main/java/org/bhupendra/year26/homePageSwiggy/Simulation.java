package org.bhupendra.year26.homePageSwiggy;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Simulation {
    public static void main(String[] args){
        GeoIndexService geo = new GeoIndexService();
        Map<String, Restaurant> store = new HashMap<>();
        PersonalizationService ps = new PersonalizationService();

        Restaurant r1 = new Restaurant();
        r1.id = "R1";
        r1.name = "Burger Hub";
        r1.lat = 12.9;
        r1.lon = 77.6;
        r1.serviceRadiusKm = 5;
        r1.rating = 4.2;
        r1.cuisines = Set.of("FastFood");

        geo.addRestaurant(r1);
        store.put(r1.id, r1);

        UserProfile user = new UserProfile();
        user.userId = "U1";
        user.cuisineAffinity = Map.of("FastFood", 3);
        user.frequentRestaurantIds = Set.of("R1");

        HomeFeedService feed =
                new HomeFeedService(geo, store, ps);

        feed.getHomeFeed(12.91, 77.61, user)
                .forEach(r -> System.out.println(r.name));
    }
}
