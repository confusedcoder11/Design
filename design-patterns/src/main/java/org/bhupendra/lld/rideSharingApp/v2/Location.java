package org.bhupendra.lld.rideSharingApp.v2;

import lombok.Getter;

@Getter
public class Location {

    private Double latitude;
    private Double longitude;


    public Location(Double latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Double calculateDistance(Location location) {
        // Haversine formula to calculate distance between two points on the earth
        // Euclidean Formula
        double lat1 = this.getLatitude();
        double lon1 = this.getLongitude();

        double lat2 = location.getLatitude();
        double lon2 = location.getLongitude();

        double dLat =(Math.toRadians(lat2 - lat1));
        double dLon = Math.toRadians(lon2 - lon1);

        return Math.sqrt(dLat*dLat+dLon*dLon);
    }
}
