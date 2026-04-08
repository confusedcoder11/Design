package org.bhupendra.year26.busbookingsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookingService {
    private final SeatLockService seatLockService;

    public BookingService(SeatLockService seatLockService) {
        this.seatLockService = seatLockService;
    }

    // -------------------------
    // CREATE + RESERVE BOOKING
    // -------------------------
    public Booking createBooking(String userId, List<Seat> seats) {
        List<Seat> reservedSeats=new ArrayList<>();
        // Try reserving all seats
        for (Seat seat : seats) {
            boolean reserved = seatLockService.reserveSeat(seat, userId);
            if (!reserved) {
                rollback(reservedSeats);
                throw new RuntimeException(
                        "Seat not available: " + seat.getSeatId()
                );
            }
            reservedSeats.add(seat);
        }

        System.out.println("🔒 Reserved seats for user " + userId);

        return new Booking(UUID.randomUUID().toString(),userId, seats);
    }

    // -------------------------
    // CONFIRM BOOKING
    // -------------------------
    public boolean confirmBooking(Booking booking) {

        // Validate all seat locks
        for (Seat seat : booking.getSeats()) {
            if (!seatLockService.validateLock(seat, booking.getUserId())) {
                rollback(booking.getSeats());
                booking.setStatus(BookingStatus.FAILED);
                System.out.println("❌ Booking failed (lock invalid)");
                return false;
            }
        }

        // Payment
        if (!mockPayment()) {
            rollback(booking.getSeats());
            booking.setStatus(BookingStatus.FAILED);
            System.out.println("❌ Payment failed");
            return false;
        }

        // Final booking
        for (Seat seat : booking.getSeats()) {
            seatLockService.markBooked(seat);
        }

        booking.setStatus(BookingStatus.CONFIRMED);
        System.out.println("✅ Booking confirmed for userId "+booking.getUserId());
        return true;
    }

    // -------------------------
    // HELPERS
    // -------------------------
    private void rollback(List<Seat> seats) {
        for (Seat seat : seats) {
            seatLockService.releaseSeat(seat);
        }
    }


    private boolean mockPayment() {
        return Math.random() > 0.2; // 80% success
    }
}

