package org.bhupendra.year26.uber.strategy.matching;

import org.bhupendra.year26.uber.model.Driver;
import org.bhupendra.year26.uber.model.Location;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class NearestDriverMatching implements DriverMatchingStrategy {

    @Override
    public Driver findDriver(List<Driver> drivers, Location src) {
        List<Driver> mutable = new ArrayList<>(drivers);
        mutable.sort(
                Comparator.comparingDouble(
                        driver ->
                                src.toLocation(driver.getLocation())
                )
        );

        /* Assigning driver atomically, because markUnavailable function
        is atomic
        * */
        for (Driver driver : mutable) {
            if(driver.markUnavailable()){
                return driver;
            }
        }

        return null;
    }
}
