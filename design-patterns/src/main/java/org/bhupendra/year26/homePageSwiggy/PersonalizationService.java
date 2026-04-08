package org.bhupendra.year26.homePageSwiggy;

class PersonalizationService {

    public double score(Restaurant r, UserProfile user) {
        double score = r.rating;

        for (String cuisine : r.cuisines) {
            score += user.cuisineAffinity.getOrDefault(cuisine, 0) * 0.5;
        }

        if (user.frequentRestaurantIds.contains(r.id)) {
            score += 2.0;
        }
        return score;
    }
}

