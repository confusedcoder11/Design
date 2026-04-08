package org.bhupendra.year26.uber;

import org.bhupendra.year26.uber.model.*;
import org.bhupendra.year26.uber.repo.DriverRepo;
import org.bhupendra.year26.uber.repo.FareRepo;
import org.bhupendra.year26.uber.repo.RideRepo;
import org.bhupendra.year26.uber.repo.RiderRepo;
import org.bhupendra.year26.uber.service.DriverMatchingService;
import org.bhupendra.year26.uber.service.DriverService;
import org.bhupendra.year26.uber.service.FareEstimationService;
import org.bhupendra.year26.uber.service.RiderService;
import org.bhupendra.year26.uber.service.RideService;
import org.bhupendra.year26.uber.strategy.matching.NearestDriverMatching;
import org.bhupendra.year26.uber.strategy.pricing.NightTimePricing;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

/**
 * Simulation to demonstrate Uber LLD: rider registration, fare estimation,
 * fare creation, and ride booking with driver matching.
 */
public class Simulation {
    public static void main(String[] args) {
        // ---- Repos ----
        DriverRepo driverRepo = new DriverRepo();
        FareRepo fareRepo = new FareRepo();
        RideRepo rideRepo = new RideRepo();
        RiderRepo riderRepo = new RiderRepo();

        // ---- Products ----
        Product uberGo = new UberGo("uber-go", ProductType.UBER_GO);
        Product uberXL = new UberXL("uber-xl", ProductType.UBER_XL);

        // ---- Register drivers with vehicles (vehicles offer one or more products) ----
        HashSet<Product> goAndXL = new HashSet<>(List.of(uberGo, uberXL));
        HashSet<Product> goOnly = new HashSet<>(List.of(uberGo));

        DriverService driverService = new DriverService(driverRepo);
        driverService.registerDriver(new Driver(
                "D1", "Raj", new Vehicle("KA-01-AB-1234", goAndXL),
                new Location(12.9, 77.6), true, 4.5));
        driverService.registerDriver(new Driver(
                "D2", "Amit", new Vehicle("KA-02-CD-5678", goOnly),
                new Location(12.91, 77.59), true, 4.2));
        driverService.registerDriver(new Driver(
                "D3", "Priya", new Vehicle("KA-03-EF-9012", goAndXL),
                new Location(12.88, 77.62), true, 4.8));

        // ---- Rider ----
        RiderService riderService = new RiderService(riderRepo);
        Rider rider = new Rider("R1", "Alex");
        riderService.registerRider(rider);

        // ---- Strategies & services ----
        DriverMatchingService driverMatchingService = new DriverMatchingService(
                driverRepo, new NearestDriverMatching());
        FareEstimationService fareEstimationService = new FareEstimationService(
                fareRepo, new NightTimePricing());
        RideService rideService = new RideService(fareRepo, rideRepo, driverMatchingService);

        // ---- Locations ----
        Location src = new Location(12.9, 77.6);
        Location dest = new Location(12.95, 77.65);

        // ---- 1. Get fare estimates for multiple products ----
        System.out.println("--- Fare estimates (src -> dest) ---");
        Map<Product, Double> estimates = fareEstimationService.getFareEstimates(
                src, dest, List.of(uberGo, uberXL));
        estimates.forEach((p, fare) ->
                System.out.println(p.getProductType() + " : Rs " + String.format("%.2f", fare)));

        // ---- 2. Create a fare for rider (required before booking; has TTL) ----
        Fare fare = fareEstimationService.createFare(uberGo, src, dest, rider.getId());
        System.out.println("\n--- Fare created ---");
        System.out.println("FareId: " + fare.getId() + ", Estimated: Rs " +
                String.format("%.2f", fare.getEstimatedCharge()));

        // ---- 3. Request ride using the fare ----
        Ride ride = rideService.requestRide(fare.getId(), uberGo, src, dest, rider);
        System.out.println("\n--- Ride booked ---");
        System.out.println("RideId: " + ride.getId());
        System.out.println("Rider: " + ride.getRider().getName());
        System.out.println("Driver: " + ride.getDriver().getName() + " (rating: " + ride.getDriver().getRating() + ")");
        System.out.println("Vehicle: " + ride.getVehicle().getNumber());
        System.out.println("Product: " + ride.getProduct().getProductType());
    }
}
