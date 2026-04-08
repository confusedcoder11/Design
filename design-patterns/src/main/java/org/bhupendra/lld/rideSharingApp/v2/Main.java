package org.bhupendra.lld.rideSharingApp.v2;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        Location loc1 = new Location(12.9716, 77.5946);  // Bangalore
        Location loc2 = new Location(12.9352, 77.6245);  // Near Bangalore
        Location loc3 = new Location(13.0352, 77.6175);  // Another place near Bangalore

        Vehicle car =VehicleFactory.createVehicle("AB123CD",VehicleType.CAR);
        Vehicle bike =VehicleFactory.createVehicle("XY987Z",VehicleType.MOTORCYCLE);

        Captain driver1 = new Captain("Alice", "alice@rideshare.com", loc2, car);
        Captain driver2 = new Captain("Bob", "bob@rideshare.com", loc3, bike);

        Rider passenger1 = new Rider("John", "john@rideshare.com", loc1);


        RideMatchingService rideMatchingServiceSystem = new RideMatchingService();
        rideMatchingServiceSystem.addCaptain(driver1);
        rideMatchingServiceSystem.addCaptain(driver2);

        rideMatchingServiceSystem.requestRide(passenger1,10,new StandardFareStrategy());


    }
}
