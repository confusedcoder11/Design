package org.bhupendra.year26.trainTicketBooking;

import java.util.List;

/**
 * Functional Requirements
     * Search trains between source → destination
     * View available seats by class (Sleeper, AC)
     * Book ticket for passengers
     * Prevent double booking (concurrency safe)
     * Support cancellation
     * Generate PNR
     * Basic fare calculation

 * Key Entities
     * Train
     * Coach
     * Seat
     * Ticket
     * Passenger
     * BookingService
     * TrainRepository
     * PaymentService



 Instead of allowing partial bookings or complex rollback logic,
 we intentionally route such cases to a WAITLIST. This keeps booking atomic, improves UX predictability,
 and simplifies concurrency handling. Adjacent coach booking is supported with ordered locking to avoid deadlocks.

 * **/
public class Simulation {
    public static void main(String[] args) {
        TrainRepository trainRepository = new TrainRepository();
        trainRepository.save(new Train(
                "12345",
                "Delhi",
                "Mumbai",
                List.of(
                        new Coach("S1", 2),
                        new Coach("S2", 2)
                )
        ));

        BookingService bookingService = new BookingService();

        String src="Delhi";
        String dest="Mumbai";

        List<Train> trains = trainRepository.search(src,dest);

        Train train = trains.get(0);

        Runnable user1 = ()->{
            try{
                Ticket ticket = bookingService.bookTicket(train,2);
                System.out.println("User1 booked: " + ticket);
            }catch(Exception e){
                System.out.println("User1 failed");
                e.printStackTrace();
            }
        };

        Runnable user2 = ()->{
            try{
                Ticket ticket = bookingService.bookTicket(train,2);
                System.out.println("User2 booked: " + ticket);
            }catch(Exception e){
                System.out.println("User2 failed");
                e.printStackTrace();
            }
        };

        new Thread(user1).start();
        new Thread(user2).start();

    }
}
