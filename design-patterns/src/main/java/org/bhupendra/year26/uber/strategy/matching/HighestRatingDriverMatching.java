package org.bhupendra.year26.uber.strategy.matching;

import org.bhupendra.year26.uber.model.Driver;
import org.bhupendra.year26.uber.model.Location;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HighestRatingDriverMatching implements DriverMatchingStrategy {
    @Override
    public Driver findDriver(List<Driver> drivers, Location src) {
        List<Driver> mutable = new ArrayList<>(drivers);
        mutable.sort(
                Comparator.comparingDouble(Driver::getRating).reversed()
        );

        for (Driver driver : mutable) {
            if(driver.markUnavailable()){
                return driver;
            }
        }

        return null;
    }
}
