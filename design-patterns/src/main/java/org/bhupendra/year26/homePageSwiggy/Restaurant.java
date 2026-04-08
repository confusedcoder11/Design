package org.bhupendra.year26.homePageSwiggy;

import lombok.Getter;

import java.util.Set;

@Getter
public class Restaurant {
    String id;
    String name;
    double lat;
    double lon;
    double serviceRadiusKm;
    double rating;
    Set<String> cuisines;
}
