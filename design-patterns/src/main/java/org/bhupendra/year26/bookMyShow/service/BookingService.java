package org.bhupendra.year26.bookMyShow.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.bookMyShow.models.*;
import org.bhupendra.year26.bookMyShow.repository.BookingRepo;
import org.bhupendra.year26.bookMyShow.strategy.LockProvider;
import org.bhupendra.year26.bookMyShow.strategy.PaymentStrategy;
import org.bhupendra.year26.bookMyShow.strategy.UPIPayment;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class BookingService {
    private final BookingRepo bookingRepo;
    private final LockProvider lockProvider;
    private final long TTL_MS=5000L;

    // try to work with seatLock tye of thing with
    public Booking createBooking(String userId, Show show, List<String> seats) throws Exception {
        // try reserving all seats, if any of it not available revert
        List<String> reserved =  new ArrayList<>();
        boolean allLocked=true;
        for(String seatId : seats){
            String key = show.getId()+":"+seatId;
            if(lockProvider.tryLock(key,userId,TTL_MS)){
                reserved.add(key);
            }else{
                // release lock from all seats
                allLocked=false;
                rollback(reserved);
                throw new Exception("Seat is alreay booked "+seatId);
            }
        }

        if(allLocked){
            // create booking
            double totalPrice=0;
            for(String seatId : seats){
                totalPrice+=show.getScreen().getSeatById(seatId).getPrice();
            }
            String bookingId = UUID.randomUUID().toString();
            Booking b= new Booking(bookingId,show.getId(),userId,seats, BookingStatus.RESERVED,null, null,totalPrice);
            bookingRepo.save(b);
            System.out.println("Booking created, bookingId "+bookingId+" for user " + userId);
            return b;
        }
        return null;
    }

    public void confirmBooking(Booking booking, PaymentType paymentType) throws Exception {
        if(!booking.getBookingStatus().equals(BookingStatus.RESERVED)){
            System.out.println("Booking Status mismatch");
            return;
        }

        // verify seat lock expired or not and used by same user
        for(String seatId : booking.getSeats()) {
            String key = booking.getShowId() + ":" + seatId;
            if(lockProvider.isLockExpired(key) || !lockProvider.isLockedBy(key,booking.getUserId())){
                throw new Exception("lock expired on seats, booking failed for booking id "+booking.getId());
            }
        }

        // based on payment type from paymentStrategy factory get payment strategy
        PaymentStrategy strategy = new UPIPayment();
        boolean paid = strategy.pay(booking);
        booking.setPaymentStatus(paid ? "success" : "failed");
        booking.setPaymentType(paymentType);

        // release lock
        for(String seatId : booking.getSeats()) {
            String key = booking.getShowId() + ":" + seatId;
            lockProvider.releaseLock(key);
        }

        booking.setBookingStatus(BookingStatus.CONFIRMED);
        bookingRepo.save(booking);
        System.out.println("Booking confirmed, bookingId "+booking.getId()+" for user " + booking.getUserId());
    }

    private void rollback(List<String> reservedKeys) {
        // showId:seatId
        for(String key : reservedKeys){
            lockProvider.releaseLock(key);
        }
    }
}
