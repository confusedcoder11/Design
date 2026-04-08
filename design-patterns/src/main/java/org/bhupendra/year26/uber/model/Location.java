package org.bhupendra.year26.uber.model;


import lombok.Getter;

@Getter
public class Location {
    private double longitude;
    private double latitude;

    public Location(double longitude, double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public double toLocation(Location dest) {
        double longDiff = dest.getLongitude() - longitude;
        double latDiff = dest.getLatitude() - latitude;

        return Math.sqrt(longDiff*longDiff + latDiff*latDiff);
    }
}
