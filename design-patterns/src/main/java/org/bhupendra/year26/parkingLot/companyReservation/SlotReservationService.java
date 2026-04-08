package org.bhupendra.year26.parkingLot.companyReservation;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Handles multi-company slot reservations and bookings with overlap checks.
 * Edge cases handled:
 * - Overlapping intervals: reject new reservation/booking if any slot has overlap.
 * - Adjacent intervals (end == start): allowed (no overlap).
 * - Empty slot list: reject.
 * - Cancel non-existent: idempotent (no-op) or optional validation.
 * - Same company / different companies: same overlap rules apply.
 */
public class SlotReservationService {

    private final Map<String, Company> companies = new HashMap<>();
    private final Map<String, SlotReservation> reservations = new HashMap<>();
    private final Map<String, SlotBooking> bookings = new HashMap<>();
    /** All slot IDs that exist in the parking lot (can be populated from ParkingLot or passed in). */
    private final Set<String> knownSlotIds = new HashSet<>();

    public void registerCompany(Company company) {
        if (company == null) throw new IllegalArgumentException("Company cannot be null");
        companies.put(company.getId(), company);
    }

    public void registerSlots(Collection<String> slotIds) {
        if (slotIds != null) knownSlotIds.addAll(slotIds);
    }

    /**
     * Check if the given interval for the given slot has any overlapping reservation or confirmed booking.
     */
    public boolean hasOverlapForSlot(String slotId, TimeInterval interval) {
        for (SlotReservation r : reservations.values()) {
            if (r.getSlotId().equals(slotId) && TimeInterval.overlaps(r.getInterval(), interval)) {
                return true;
            }
        }
        for (SlotBooking b : bookings.values()) {
            if (b.getStatus() != BookingStatus.CONFIRMED) continue;
            if (b.getSlotIds().contains(slotId) && TimeInterval.overlaps(b.getInterval(), interval)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Reserve multiple slots for a company for the given time interval.
     * Fails if any slot has an overlapping reservation or booking (all-or-nothing).
     */
    public Optional<List<SlotReservation>> reserveSlots(String companyId, List<String> slotIds, long startMs, long endMs) {
        if (!companies.containsKey(companyId)) {
            throw new IllegalArgumentException("Company not registered: " + companyId);
        }
        if (slotIds == null || slotIds.isEmpty()) {
            throw new IllegalArgumentException("Slot list cannot be null or empty");
        }
        TimeInterval interval = new TimeInterval(startMs, endMs);

        for (String slotId : slotIds) {
            if (hasOverlapForSlot(slotId, interval)) {
                return Optional.empty(); // at least one slot has overlap
            }
        }

        List<SlotReservation> created = new ArrayList<>();
        for (String slotId : slotIds) {
            SlotReservation r = new SlotReservation(companyId, slotId, interval);
            reservations.put(r.getId(), r);
            created.add(r);
        }
        return Optional.of(created);
    }

    /**
     * Book multiple slots for a company for the given time interval.
     * Fails if any slot has an overlapping reservation or confirmed booking (all-or-nothing).
     */
    public Optional<SlotBooking> bookSlots(String companyId, List<String> slotIds, long startMs, long endMs) {
        if (!companies.containsKey(companyId)) {
            throw new IllegalArgumentException("Company not registered: " + companyId);
        }
        if (slotIds == null || slotIds.isEmpty()) {
            throw new IllegalArgumentException("Slot list cannot be null or empty");
        }
        TimeInterval interval = new TimeInterval(startMs, endMs);

        for (String slotId : slotIds) {
            if (hasOverlapForSlot(slotId, interval)) {
                return Optional.empty();
            }
        }

        SlotBooking booking = new SlotBooking(companyId, new ArrayList<>(slotIds), interval);
        bookings.put(booking.getId(), booking);
        return Optional.of(booking);
    }

    public void cancelReservation(String reservationId) {
        reservations.remove(reservationId);
    }

    public void cancelBooking(String bookingId) {
        SlotBooking b = bookings.get(bookingId);
        if (b != null) b.setStatus(BookingStatus.CANCELLED);
    }

    /**
     * Get slot IDs that have no overlapping reservation or confirmed booking in the given interval.
     */
    public Set<String> getAvailableSlots(long startMs, long endMs) {
        TimeInterval interval = new TimeInterval(startMs, endMs);
        Set<String> available = new HashSet<>(knownSlotIds);
        if (available.isEmpty()) {
            // If no slots registered, consider all slots that ever appeared in reservations/bookings as universe
            reservations.values().forEach(r -> available.add(r.getSlotId()));
            bookings.values().forEach(b -> available.addAll(b.getSlotIds()));
        }
        for (String slotId : new ArrayList<>(available)) {
            if (hasOverlapForSlot(slotId, interval)) {
                available.remove(slotId);
            }
        }
        return available;
    }

    public List<SlotReservation> getReservationsForSlot(String slotId) {
        return reservations.values().stream()
                .filter(r -> r.getSlotId().equals(slotId))
                .collect(Collectors.toList());
    }

    public List<SlotBooking> getBookingsForSlot(String slotId) {
        return bookings.values().stream()
                .filter(b -> b.getSlotIds().contains(slotId) && b.getStatus() == BookingStatus.CONFIRMED)
                .collect(Collectors.toList());
    }

    public Map<String, SlotReservation> getReservations() {
        return Collections.unmodifiableMap(reservations);
    }

    public Map<String, SlotBooking> getBookings() {
        return Collections.unmodifiableMap(bookings);
    }
}
