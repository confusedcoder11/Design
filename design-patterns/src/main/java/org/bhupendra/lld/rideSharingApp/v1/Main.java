package org.bhupendra.lld.rideSharingApp.v1;

public class Main {
    public static void main(String[] args){
        RideSharingService rideSharingService = new RideSharingService();

        Rider rider1 = new Rider("Bhupendra1");rider1.setLocation(new Location(1.2,3.1));
        Rider rider2 = new Rider("Bhupendra2");rider2.setLocation(new Location(2.2,3.3));

        rideSharingService.addRiders(rider1);
        rideSharingService.addRiders(rider2);


        Captain captain1 = new Captain("Captain1",new Car("1234",VehicleType.CAR));
        captain1.setLocation(new Location(1.5,3.5));
        Captain captain2 = new Captain("Captain2",new Car("1235",VehicleType.CAR));
        captain2.setLocation(new Location(1.6,3.6));

        rideSharingService.addCaptains(captain1);
        rideSharingService.addCaptains(captain2);

        rideSharingService.bookRide(rider1,10.0);
    }
}
