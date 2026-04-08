package org.bhupendra.year26.carpooling;

import org.bhupendra.year26.carpooling.strategy.MostVacantStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

public class SimulationMultiThreaded {
    public static void main(String[] args) throws InterruptedException {

        RideManager manager = new RideManager();

        manager.createUser("John", Gender.M, 26);
        manager.createUser("A", Gender.M, 30);
        manager.createUser("B", Gender.M, 30);
        manager.createUser("C", Gender.M, 30);

        manager.addVehicle("John", "Swift", "KA-09-32321");

        manager.offerRide(
                "John",
                "Swift",
                2,
                "Bangalore",
                "Mysore",
                LocalDateTime.now(),
                Duration.ofHours(3)
        );

        Runnable task = ()->{
            Ride ride = manager.selectRide(
                    Thread.currentThread().getName(),
                    "Bangalore",
                    "Mysore",
                    1,
                    new MostVacantStrategy()
            );

            if (ride != null) {
                System.out.println(Thread.currentThread().getName() + " booked ride.");
            } else {
                System.out.println(Thread.currentThread().getName() + " failed to book.");
            }
        };

        Thread t1 = new Thread(task,"A");
        Thread t2 = new Thread(task,"B");
        Thread t3 = new Thread(task,"C");

        t1.start();
        t2.start();
        t3.start();

        //  Main thread, wait until t1 finishes execution.
        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nAfter Booking:");
        manager.printRideStats();

        // Cancellation
        System.out.println("\nA cancelling seat...");
        manager.cancelRide("A", manager.selectRide("A",
                "Bangalore", "Mysore", 0,
                new MostVacantStrategy()), 1);

        System.out.println("\nAfter Cancellation:");
        manager.printRideStats();
    }
}
