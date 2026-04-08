package org.bhupendra.year26.uberSimple.v2;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Location {
    private double longitude;
    private double latitude;

    public Location(double longitude, double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public double distanceTo(Location dest) {
        double longDiff = dest.getLongitude() - longitude;
        double latDiff = dest.getLatitude() - latitude;

        return Math.sqrt(Math.pow(longDiff,2) + Math.pow(latDiff,2));
    }
}
