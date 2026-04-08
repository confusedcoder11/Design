package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import java.util.List;
import java.util.Optional;

/**
 *
 Instead of allowing partial bookings or complex rollback logic,
 we intentionally route such cases to a WAITLIST. This keeps booking atomic, improves UX predictability,
 and simplifies concurrency handling. Adjacent coach booking is supported with ordered locking to avoid deadlocks.

 * */
public class Simulation {
    public static void main(String[] args) {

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

        Runnable user = () -> {
            Optional<Ticket> ticket = service.bookTicket("12951", 2);
            if (ticket.isPresent()) {
                System.out.println(Thread.currentThread().getName()
                        + " BOOKED " + ticket.get());
            } else {
                System.out.println(Thread.currentThread().getName()
                        + " moved to WAITLIST");
            }
        };

        new Thread(user, "User-1").start();
        new Thread(user, "User-2").start();
        new Thread(user, "User-3").start();

        try { Thread.sleep(1000); } catch (Exception ignored) {}
        service.printWaitlist("12951");


    }
}
