package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import java.util.List;
import java.util.Optional;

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
public class SimulationWithCancellation {


        public static void main(String[] args) throws InterruptedException {

            Train train = new Train(
                    "12951",
                    List.of(
                            new Coach("S1", 1),
                            new Coach("S2", 1),
                            new Coach("S3", 1)
                    )
            );

            BookingService service = new BookingService();
            service.registerTrain(train);

            // User 1 books 2 seats
            Optional<Ticket> t1 = service.bookTicket("12951", 2);
            System.out.println("User1: " + t1);

            // User 2 goes to WAITLIST
            Optional<Ticket> t2 = service.bookTicket("12951", 2);
            System.out.println("User2: WAITLISTED");

            service.printWaitlist("12951");

            // Cancellation
            System.out.println("\n--- User1 cancels ticket ---\n");
            service.cancelTicket("12951", t1.get());

            Thread.sleep(500);
            service.printWaitlist("12951");
        }


}
