package org.bhupendra.year26.carpooling;

import org.bhupendra.year26.carpooling.strategy.EarliestEndingRideStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 Core Design (LLD)
 Actors
     User → can be Driver or Passenger
     Vehicle → owned by a User
     Ride → offered by Driver using a Vehicle
     RideManager → central service
     RideSelectionStrategy → handles preferences

 | Requirement               | Design                     |
 | ------------------------- | -------------------------- |
 | User registration         | `UserService.createUser()` |
 | Multiple vehicles         | `User → List<Vehicle>`     |
 | Offer ride                | `RideService.offerRide()`  |
 | Search & select ride      | `RideService.selectRide()` |
 | Preferences               | **Strategy Pattern**       |
 | Track rides taken/offered | Stored inside `User`       |


 🎯 Thread Safety Goals
     We must guarantee:
         No overbooking
         Atomic seat update
         Safe ride search while rides are being added
         High concurrency (don’t lock entire system)

 CAS
    -> no lock, no blocking, pure cpu level atomic operation
 * */
public class Simulation {
    public static void main(String[] args){
        RideManager manager = new RideManager();

        manager.createUser("John", Gender.M, 26);
        manager.createUser("Smith", Gender.M, 30);

        manager.addVehicle("John", "Swift", "KA-09-32321");
        manager.addVehicle("John", "XUV", "KA-09-88888");

        manager.offerRide(
                "John",
                "Swift",
                3,
                "Bangalore",
                "Mysore",
                LocalDateTime.of(2024, 3, 21, 10, 0),
                Duration.ofHours(3)
        );

        manager.offerRide(
                "John",
                "XUV",
                4,
                "Bangalore",
                "Mysore",
                LocalDateTime.of(2024, 3, 21, 9, 0),
                Duration.ofHours(4)
        );

        Ride ride = manager.selectRide(
                "Smith",
                "Bangalore",
                "Mysore",
                2,
                new EarliestEndingRideStrategy()
        );

        System.out.println("Ride selected: " + ride.getVehicle().name +
                " ends at " + ride.getEndTime());
    }
}
