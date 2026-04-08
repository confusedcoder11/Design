package org.bhupendra.year26.uberSimple.v2;

import org.bhupendra.year26.uberSimple.v2.strategy.DriverMatchingStrategy;
import org.bhupendra.year26.uberSimple.v2.strategy.FareCalculationStrategy;
import org.bhupendra.year26.uberSimple.v2.strategy.HighestRatedDriverMatching;
import org.bhupendra.year26.uberSimple.v2.strategy.SimpleFareCalculationStrategy;

import java.util.ArrayList;
import java.util.List;


public class SimulationConcurrency {
    public static void main(String[] args) throws InterruptedException {

        DriverRepo driverRepo = new DriverRepo();
        RideRepo rideRepo = new RideRepo();
        DriverMatchingStrategy matchingStrategy = new HighestRatedDriverMatching();
        FareCalculationStrategy fareStrategy = new SimpleFareCalculationStrategy();

        RideManager rideService = new RideManager(
                driverRepo, rideRepo, matchingStrategy, fareStrategy
        );

        // Only ONE driver online
        Driver driver = new Driver("D1", "Raj", new Location(0, 0), 4.8);
        driver.goOnline();
        driverRepo.save(driver);
        // Only ONE driver online
        Driver driver2 = new Driver("D2", "lapoton", new Location(1, 1), 4.0);
        driver2.goOnline();
        driverRepo.save(driver2);

        int numberOfRiders = 5;
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= numberOfRiders; i++) {

            int riderNumber = i;

            Thread t = new Thread(() -> {
                Rider rider = new Rider("R" + riderNumber, "Rider-" + riderNumber);

                try {
                    Ride ride = rideService.requestRide(
                            rider,
                            new Location(1, 1),
                            new Location(10, 10)
                    );

                    System.out.println("✅ SUCCESS: " + rider.getName() +
                            " booked ride with driver " + ride.getDriver().getName());

//                    Thread.sleep(10);
                    rideService.completeRide(ride.getRideId(), 5.0);

                } catch (Exception e) {
                    System.out.println("❌ FAILED: " + rider.getName() +
                            " -> " + e.getMessage());
                }
            });

            threads.add(t);
        }

        // Start all threads simultaneously
        for (Thread t : threads) {
            t.start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("\nFinal Driver Status: " + driver);
    }
}
