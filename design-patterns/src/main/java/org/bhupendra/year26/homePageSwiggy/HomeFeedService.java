package org.bhupendra.year26.homePageSwiggy;

import java.util.List;
import java.util.Map;
import java.util.Set;

class HomeFeedService {

    private final GeoIndexService geoService;
    private final Map<String, Restaurant> restaurantStore;
    private final PersonalizationService personalizationService;

    HomeFeedService(GeoIndexService geoService,
                    Map<String, Restaurant> restaurantStore,
                    PersonalizationService personalizationService) {
        this.geoService = geoService;
        this.restaurantStore = restaurantStore;
        this.personalizationService = personalizationService;
    }

    public List<Restaurant> getHomeFeed(
            double lat,
            double lon,
            UserProfile user
    ) {
        Set<String> ids = geoService.getRestaurants(lat, lon);

        return ids.stream()
                .map(restaurantStore::get)
                .sorted((a, b) -> Double.compare(
                        personalizationService.score(b, user),
                        personalizationService.score(a, user)
                ))
                .limit(20)
                .toList();
    }
}
