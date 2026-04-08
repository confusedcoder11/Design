package org.bhupendra.year26.homePageSwiggy;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class GeoIndexService {
    private final Map<String, Set<String>> geoToRestaurantIds = new HashMap<>();

    public void addRestaurant(Restaurant r) {
        int cells = (int) (r.serviceRadiusKm * 10);
        for (int i = -cells; i <= cells; i++) {
            for (int j = -cells; j <= cells; j++) {
                String geo = GeoHashUtil.encode(
                        r.lat + i * 0.01,
                        r.lon + j * 0.01
                );
                geoToRestaurantIds
                        .computeIfAbsent(geo, k -> new HashSet<>())
                        .add(r.id);
            }
        }
    }

    public Set<String> getRestaurants(double lat, double lon) {
        String geo = GeoHashUtil.encode(lat, lon);
        return geoToRestaurantIds.getOrDefault(geo, Set.of());
    }
}

