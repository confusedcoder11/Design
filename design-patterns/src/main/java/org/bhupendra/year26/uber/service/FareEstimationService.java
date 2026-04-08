package org.bhupendra.year26.uber.service;

import org.bhupendra.year26.uber.model.Fare;
import org.bhupendra.year26.uber.model.Location;
import org.bhupendra.year26.uber.model.Product;
import org.bhupendra.year26.uber.repo.FareRepo;
import org.bhupendra.year26.uber.strategy.pricing.PricingStrategy;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FareEstimationService {
    private final FareRepo fareRepo;
    private final PricingStrategy pricingStrategy;

    public FareEstimationService(FareRepo fareRepo, PricingStrategy pricingStrategy) {
        this.fareRepo = fareRepo;
        this.pricingStrategy = pricingStrategy;
    }

    public Map<Product,Double> getFareEstimates(Location src, Location dest, List<Product> products) {
        Map<Product,Double> estimates = new HashMap<>();

        // first need to compute src to dest distance
        // uber uses routing engine -> But we are using simple euclidean formula
        double distance = src.toLocation(dest);

        // estimated time taken
        // assuming
        int duration = (int)(distance*2);

        // update in hash map estimated fare charge corresponding to each product

        for (Product product : products) {
            double baseFare = calculateFareBase(distance,duration,product);
            double surge = pricingStrategy.calculateFare(src,dest);

            estimates.put(product,baseFare+surge);
        }


        return estimates;

    }
    private double calculateFareBase(double distance, int duration, Product product) {
        return product.getBaseFare() + distance * product.getPerKmFare()
                + duration * product.getPerMinFare();
    }


    public Fare createFare(Product product, Location src, Location dest, String riderId){
        // first need to compute src to dest distance
        // uber uses routing engine -> But we are using simple euclidean formula
        double distance = src.toLocation(dest);

        // estimated time taken
        // assuming
        int duration = (int)(distance*2);

        // update in hash map estimated fare charge corresponding to each product

        double baseFare = calculateFareBase(distance,duration,product);
        double surge = pricingStrategy.calculateFare(src,dest);

        baseFare += surge;

        Fare fare = new Fare(baseFare,product,src,dest);

        fareRepo.save(fare,riderId, Duration.ofSeconds(5));

        return fare;

    }




}
