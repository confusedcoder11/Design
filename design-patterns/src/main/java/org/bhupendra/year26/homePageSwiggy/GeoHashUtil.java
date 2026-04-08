package org.bhupendra.year26.homePageSwiggy;

public class GeoHashUtil {
    static String encode(double lat, double lon) {
        int latBucket = (int)(lat * 10);
        int lonBucket = (int)(lon * 10);
        return latBucket + "_" + lonBucket;
    }
}
