package org.bhupendra.year26.parkingLot.companyReservation;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Simulation for multi-company parking slot reservations/bookings.
 * Demonstrates: overlapping intervals, different slots, edge cases (adjacent, same slot, cancel).
 */
public class ReservationSimulation {

    public static void main(String[] args) {
        SlotReservationService service = new SlotReservationService();

        Company companyA = new Company("C1", "Company A");
        Company companyB = new Company("C2", "Company B");
        service.registerCompany(companyA);
        service.registerCompany(companyB);

        // Slots aligned with existing parking lot (e.g. f1s1, f1s2, f1s3)
        service.registerSlots(List.of("f1s1", "f1s2", "f1s3"));

        long t9 = 9 * 60 * 60 * 1000L;   // 9:00
        long t10 = 10 * 60 * 60 * 1000L;  // 10:00
        long t11 = 11 * 60 * 60 * 1000L;  // 11:00
        long t12 = 12 * 60 * 60 * 1000L;  // 12:00
        long t13 = 13 * 60 * 60 * 1000L;  // 13:00

        // 1. Company A reserves f1s1 for 9:00–11:00
        Optional<List<SlotReservation>> r1 = service.reserveSlots("C1", List.of("f1s1"), t9, t11);
        System.out.println("C1 reserve f1s1 [9–11]: " + (r1.isPresent() ? "OK" : "FAIL"));

        // 2. Company B reserves f1s2 for 10:00–12:00 (different slot – OK)
        Optional<List<SlotReservation>> r2 = service.reserveSlots("C2", List.of("f1s2"), t10, t12);
        System.out.println("C2 reserve f1s2 [10–12]: " + (r2.isPresent() ? "OK" : "FAIL"));

        // 3. Company A books f1s1 for 11:00–13:00 (adjacent to 9–11, no overlap – OK)
        Optional<SlotBooking> b1 = service.bookSlots("C1", List.of("f1s1"), t11, t13);
        System.out.println("C1 book f1s1 [11–13]: " + (b1.isPresent() ? "OK" : "FAIL"));

        // 4. Company B tries to book f1s1 for 10:00–11:00 (overlaps with C1's reservation 9–11) – FAIL
        Optional<SlotBooking> b2 = service.bookSlots("C2", List.of("f1s1"), t10, t11);
        System.out.println("C2 book f1s1 [10–11] (overlap with C1 reserve): " + (b2.isEmpty() ? "Rejected (expected)" : "Unexpected OK"));

        // 5. Company B books f1s3 for 9:00–10:00 (no overlap) – OK
        Optional<SlotBooking> b3 = service.bookSlots("C2", List.of("f1s3"), t9, t10);
        System.out.println("C2 book f1s3 [9–10]: " + (b3.isPresent() ? "OK" : "FAIL"));

        // 6. Cancel C1's reservation (e.g. first reservation id from r1)
        if (r1.isPresent() && !r1.get().isEmpty()) {
            service.cancelReservation(r1.get().get(0).getId());
            System.out.println("Cancelled C1 reservation for f1s1 [9–11]");
        }

        // 7. Now f1s1 [9–11] is free; Company B can book it
        Optional<SlotBooking> b4 = service.bookSlots("C2", List.of("f1s1"), t9, t11);
        System.out.println("C2 book f1s1 [9–11] after cancel: " + (b4.isPresent() ? "OK" : "FAIL"));

        // 8. Available slots at 10:30 (overlaps 10–12 and 11–13)
        Set<String> available = service.getAvailableSlots(t10 + 30 * 60 * 1000, t11);
        System.out.println("Available slots at 10:30–11:00: " + available);

        System.out.println("\n--- Summary: Reservations and bookings handle overlapping intervals and edge cases ---");
    }
}
