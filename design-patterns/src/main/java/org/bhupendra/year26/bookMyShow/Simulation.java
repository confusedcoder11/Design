package org.bhupendra.year26.bookMyShow;

import org.bhupendra.year26.bookMyShow.models.*;
import org.bhupendra.year26.bookMyShow.repository.MovieRepo;
import org.bhupendra.year26.bookMyShow.repository.ShowRepo;
import org.bhupendra.year26.bookMyShow.repository.TheatreRepo;
import org.bhupendra.year26.bookMyShow.repository.BookingRepo;

import org.bhupendra.year26.bookMyShow.service.*;
import org.bhupendra.year26.bookMyShow.strategy.InMemoryLockProvider;
import org.bhupendra.year26.bookMyShow.strategy.LockProvider;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


public class Simulation {
    public static void main(String[] args) throws Exception {
        // flow
        // movie -> show -> theater -> ticket

        // movie
        // show
        // theatre
        // booking

        // Repo
        MovieRepo movieRepo = new MovieRepo();
        ShowRepo showRepo = new ShowRepo();
        TheatreRepo theatreRepo = new TheatreRepo();
        BookingRepo bookingRepo = new BookingRepo();

        // Service
        MovieService movieService = new MovieService(movieRepo);
        TheatreService theatreService = new TheatreService(theatreRepo);
        ShowService showService = new ShowService(showRepo,movieRepo,theatreRepo);

        // Lock Provider
        LockProvider lockProvider = new InMemoryLockProvider();

        BookingService bookingService = new BookingService(bookingRepo,lockProvider);

        // create theatre & screens
        Theatre pvr = theatreService.createTheatre("t1","PVR INOX");
        Screen s1 =  new Screen("s1");
        theatreService.addScreen("t1",s1);
        // add regular seats to sreens
        theatreService.addSeat("t1","s1",new RegularSeat("s1-1",150));
        theatreService.addSeat("t1","s1",new RegularSeat("s1-2",150));
        theatreService.addSeat("t1","s1",new RegularSeat("s1-3",150));
        theatreService.addSeat("t1","s1",new RegularSeat("s1-4",150));
        // add recliner seats
        theatreService.addSeat("t1","s1",new ReclinerSeat("s1-11",350));
        theatreService.addSeat("t1","s1",new ReclinerSeat("s1-22",350));


        // create movie
        Movie movie = movieService.createMovie("m1","interseller",300);
        // create show

        LocalDateTime showStartTime = LocalDateTime.of(2026,02,23,16,30,0);
        Show show1 = showService.createShow("show1","m1","t1","s1",showStartTime);

        System.out.println("=== DEMO 1 - Search show for movie ===");
        List<Show> shows = showService.searchMovieShowsByTitle("interseller");
        shows.forEach(System.out::println);

        // book seats
        System.out.println("=== DEMO 2 - 1 user book seats ===");
        Booking booking1 = bookingService.createBooking("user1",show1, List.of("s1-1","s1-2"));
        bookingService.confirmBooking(booking1, PaymentType.CARD);
        // book overlapping seats
        System.out.println("=== DEMO 3 - 2 user try to book overlapping seats ===");

        ExecutorService executor = Executors.newFixedThreadPool(5);
        executor.submit(
                ()->{
                    try{
                        Booking booking = bookingService.createBooking("user2", show1, List.of("s1-3", "s1-4"));
                        Thread.sleep(1000);
                        bookingService.confirmBooking(booking, PaymentType.CARD);
                    }catch(Exception e){
                        System.out.println("user2 failed to book seats");
                    }
                }
        );
        executor.submit(
                ()->{
                    try{
                        Booking booking = bookingService.createBooking("user3", show1, List.of("s1-4", "s1-11"));
                        Thread.sleep(1000);
                        bookingService.confirmBooking(booking, PaymentType.CARD);
                    }catch(Exception e){
                        System.out.println("user3 failed to book seats");
                    }
                }
        );
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);


        System.out.println("=== DEMO 4 - 2 user try to book overlapping seats after lock expired ===");

        executor = Executors.newFixedThreadPool(5);
        executor.submit(
                ()->{
                    try{
                        Booking booking = bookingService.createBooking("user4", show1, List.of("s1-22"));
                        Thread.sleep(7000);
                        bookingService.confirmBooking(booking, PaymentType.CARD);
                    }catch(Exception e){
                        System.out.println("user4 failed to book seats");
                    }
                }
        );
        executor.submit(
                ()->{
                    try{
                        Thread.sleep(7000);
                        Booking booking = bookingService.createBooking("user5", show1, List.of("s1-22"));
                        Thread.sleep(1000);
                        bookingService.confirmBooking(booking, PaymentType.CARD);
                    }catch(Exception e){
                        System.out.println("user5 failed to book seats");
                    }
                }
        );
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);


    }
}
