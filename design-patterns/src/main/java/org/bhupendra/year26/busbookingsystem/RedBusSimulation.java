package org.bhupendra.year26.busbookingsystem;

import java.util.*;


public class RedBusSimulation {

    public static void main(String[] args) throws InterruptedException {

        Bus bus = new Bus("BUS-101", "Bangalore", "Chennai", 5);
        List<Bus> buses = List.of(bus);

        SearchService searchService = new SearchService();


        Bus result = searchService.search(buses, "Bangalore", "Chennai");


        SeatLockService seatLockService = new SeatLockService();
        BookingService bookingService = new BookingService(seatLockService);


        Runnable user1 = () -> {
            try {
                List<Seat> seats = List.of(
                        bus.getSeat("S1"),
                        bus.getSeat("S2")
                );

                Booking booking = bookingService.createBooking("User1", seats);
                Thread.sleep(2000); // payment delay
                bookingService.confirmBooking(booking);

            } catch (Exception e) {
                System.out.println("User1 failed: " + e.getMessage());
            }
        };

        Runnable user2 = () -> {
            try {
                List<Seat> seats = List.of(
                        bus.getSeat("S2"),
                        bus.getSeat("S3")
                );

                Booking booking = bookingService.createBooking("User2", seats);
                Thread.sleep(1000); // faster payment
                bookingService.confirmBooking(booking);

            } catch (Exception e) {
                System.out.println("User2 failed: " + e.getMessage());
            }
        };

        Thread t1 = new Thread(user1);
        Thread t2 = new Thread(user2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nFinal Seat States:");
        for (int i = 1; i <= 5; i++) {
            Seat seat = bus.getSeat("S" + i);
            System.out.println(seat.getSeatId() + " -> " + seat.getStatus());
        }
    }
}

