package org.bhupendra.lld.rideSharingApp.v1;

public class User {
    private Location location;
    private String name;

    public User(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }

}
class Rider extends User {
    private boolean isBoarded;

    public Rider(String name) {
        super(name);
    }
    public void assignRide() {
        isBoarded = false;
    }

    public void rideStarted() {
        isBoarded = true;
    }

}

class Captain extends User{
    private Vehicle vehicle;
    private boolean isFree;
    private Rider currentUser;

    public Captain(String name, Vehicle vehicle) {
        super(name);
        this.vehicle=vehicle;
        isFree=true;
    }
    public boolean isFreeToTakeRide() {
        return isFree;
    }
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void freeUp() {
        isFree=true;
        currentUser=null;
    }

    public boolean assignRide(Rider rider){
        if(isFree){
            isFree=false;
            currentUser=rider;
            currentUser.assignRide();
            return true;
        }
        return false;
    }

    public void rideStarted() {
        currentUser.rideStarted();
    }

    public Rider getCurrentUser() {
        return currentUser;
    }
}
