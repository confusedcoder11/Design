package org.bhupendra.year26.homePageSwiggy;


import lombok.Getter;

import java.util.Map;
import java.util.Set;

@Getter
public class UserProfile {
    String userId;
    Map<String, Integer> cuisineAffinity;
    Set<String> frequentRestaurantIds;
}
