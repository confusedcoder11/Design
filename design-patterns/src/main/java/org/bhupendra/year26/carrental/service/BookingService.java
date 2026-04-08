package org.bhupendra.year26.carrental.service;

import org.bhupendra.year26.carrental.repo.BookingRepo;
import org.bhupendra.year26.carrental.repo.BranchRepo;
import org.bhupendra.year26.carrental.strategy.BookingStrategy;
import org.bhupendra.year26.carrental.strategy.PaymentStrategy;
import org.bhupendra.year26.carrental.strategy.PricingStrategy;
import org.bhupendra.year26.carrental.model.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BookingService {
    private final BookingRepo bookingRepo;
    private final BranchRepo branchRepo;
    private final BookingStrategy bookingStrategy;
    private final PricingStrategy pricingStrategy;

    private static BookingService instance;

    private BookingService(BookingRepo bookingRepo, BranchRepo branchRepo,BookingStrategy strategy,
                           PricingStrategy pricingStrategy) {
        this.bookingRepo = bookingRepo;
        this.branchRepo = branchRepo;
        this.bookingStrategy = strategy;
        this.pricingStrategy = pricingStrategy;
    }

    public static BookingService getInstance(BookingRepo bookingRepo, BranchRepo branchRepo,
                                             BookingStrategy bookingStrategy,
                                             PricingStrategy pricingStrategy) {
        if(instance == null){
            synchronized(BookingService.class){
                instance = new BookingService(bookingRepo, branchRepo,bookingStrategy,pricingStrategy);
            }
        }
        return instance;
    }


    public Optional<Vehicle> bookVehicle(String branchId, User user, Branch pickUpBranch, Branch dropBranch, VehicleType vehicleType, Long startTime, Long endTime, String distanceInKm, PaymentStrategy paymentStrategy) {

        Optional<Branch> optional = branchRepo.findById(branchId);
        if(!optional.isPresent()) {
            System.err.println("Branch with id " + branchId + " not found");
            return Optional.empty();
        }

        Branch branch = optional.get();
        List<Vehicle> vehicles = branch.getVehiclesByType(vehicleType);
        // let's first filter based on availability
        vehicles=vehicles.stream()
                .filter(vehicle -> vehicle.getStatus().equals(VehicleAvailabilityStatus.AVAILABLE))
                .filter(vehicle -> !vehicle.getIsBooked().get())
                .toList();

        Vehicle vehicle = bookingStrategy.bookVehicle(vehicles);

        if (vehicle == null) {
            System.out.println("No vehicle could be booked.");
            return Optional.empty();
        }

        double charge = pricingStrategy.calculatePrice(vehicle, startTime, endTime, distanceInKm);


        Booking booking = Booking.builder()
                .bookingId(UUID.randomUUID().toString())
                .vehicle(vehicle)
                .charge(charge)
                .dropOff(dropBranch)
                .pickUp(pickUpBranch)
                .period(endTime-startTime)
                .user(user)
                .start(startTime)
                .end(endTime)
                .build();


        PaymentProcessor processor = new PaymentProcessor(paymentStrategy);
        if (!processor.processPayment(booking)) {
            System.out.println("Payment failed");
            // Rollback booking if payment fails
            vehicle.getIsBooked().set(false);
            return Optional.empty();
        }

        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepo.addBooking(booking);

        vehicle.incrementBookingCount();
        vehicle.setStatus(VehicleAvailabilityStatus.UNAVAILABLE);

        System.out.println(booking);

        return Optional.of(vehicle);
    }
    public void returnVehicle(String bookingId) {
        Optional<Booking> bookingOpt = bookingRepo.getBookingById(bookingId);
        if (bookingOpt.isEmpty()) {
            throw new RuntimeException("Booking not found");
        }

        Booking booking = bookingOpt.get();

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Vehicle is not currently booked");
        }

        booking.setStatus(BookingStatus.COMPLETED);
        booking.getVehicle().getIsBooked().set(false);

        Branch dropBranch = booking.getDropOff();
        dropBranch.addVehicle(booking.getVehicle());
        System.out.println("Vehicle returned to branch " + dropBranch.getCity() + ": " + booking.getVehicle().getPlateNumber());
    }
}
