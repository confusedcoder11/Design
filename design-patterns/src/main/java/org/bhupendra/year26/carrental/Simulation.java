package org.bhupendra.year26.carrental;


import org.bhupendra.year26.carrental.model.*;
import org.bhupendra.year26.carrental.repo.BookingRepo;
import org.bhupendra.year26.carrental.repo.BranchRepo;
import org.bhupendra.year26.carrental.service.BookingService;
import org.bhupendra.year26.carrental.strategy.CreditCardPaymentStrategy;
import org.bhupendra.year26.carrental.strategy.HourlyPricingStrategy;
import org.bhupendra.year26.carrental.strategy.LeastBookedVehicleAssigningStrategy;

public class Simulation {
    public static void main(String[] args) {

        // Functionality someone will rent a vehicle
        // create a branch with list vehicles
        Branch b1 = new Branch("b1", "Bangalore");
        Branch b2 = new Branch("b2", "Mumbai");

        //create few vehicles (Available or not will be marked)
        // vehicle will be added to branch
        b1.addVehicle(VehicleFactory.create(VehicleType.SEDAN, "NY1234", 25, 3.5));
        b1.addVehicle(VehicleFactory.create(VehicleType.SEDAN, "NY5678", 22, 3));
        b1.addVehicle(VehicleFactory.create(VehicleType.SUV, "NYB100", 30, 4));

        b2.addVehicle(VehicleFactory.create(VehicleType.SEDAN, "BO1234", 25, 4));

        // create user
        User user = new User("name", "email");

        // just select branch in pickup and drop and call book function
        // for that booking service should be instantiated first
        // with charge/price and vehicle assigning strategy

        BranchRepo branchRepo = new BranchRepo();
        branchRepo.registerBranch(b1);
        branchRepo.registerBranch(b2);

        BookingRepo bookingRepo = new BookingRepo();
        BookingService bookingService = BookingService.getInstance(
                bookingRepo, branchRepo, new LeastBookedVehicleAssigningStrategy(), new HourlyPricingStrategy());

        Long startTime = System.currentTimeMillis();
        Long endTime = System.currentTimeMillis() + 1000 * 60 * 60 * 48;
        Thread t1 = new Thread(
                () -> {
                    System.out.println(Thread.currentThread().getName() + "Booking 1");
                    bookingService.bookVehicle(
                            "b1",
                            user,
                            b1,
                            b2,
                            VehicleType.SEDAN,
                            startTime,
                            endTime,
                            "distanceInKm",
                            new CreditCardPaymentStrategy()
                    );
                }
        );

        t1.start();

    }

}
