package org.bhupendra.lld.rideSharingApp.v2;


import lombok.Getter;

public class Ride {
    private Rider rider;
    private Captain captain;
    private FareStrategy fareStrategy;
    @Getter
    private Double fare;
    private Double distance;
    private RideStatus status;

    public Ride(Rider rider, Captain captain,Double distance, FareStrategy fareStrategy) {
        this.rider = rider;
        this.captain = captain;
        this.fareStrategy = fareStrategy;
        this.distance = distance;
        this.status = RideStatus.SCHEDULED;
    }

    public void calculateFare(){
        this.fare=fareStrategy.fareCalc(captain.getVehicle(),distance);
        return;
    }

    public void updateRideStatus(RideStatus newStatus) {
        this.status = newStatus;
        // notify
        notifyUsers(status);
    }

    private void notifyUsers(RideStatus status) {
        rider.notify("%s : Your ride is %s".formatted(rider.getName(),status));
        captain.notify("%s : Ride status %s".formatted(captain.getName(),status));
    }
}

