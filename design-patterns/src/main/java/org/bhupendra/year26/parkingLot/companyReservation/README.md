# Multi-Company Parking Slot Reservations (LLD)

This package extends the parking lot with **multiple parking slots reservable by multiple companies** and handles **booking with overlapping intervals** and edge cases.

## LLD Thinking Style

1. **Overlapping intervals**  
   Two time ranges overlap iff `startA < endB && startB < endA`.  
   - Same slot + overlapping time → reject new reservation/booking.  
   - Adjacent intervals (e.g. 9–11 and 11–13) do **not** overlap → allowed.

2. **Different slots**  
   Companies can reserve/book different slots independently.  
   Same slot cannot have two overlapping reservations/bookings (any company).

3. **Edge cases**
   - Empty slot list → reject.
   - Invalid interval (start >= end) → reject via `TimeInterval` constructor.
   - Cancel reservation → remove; slot becomes available for that interval.
   - Cancel booking → mark CANCELLED; slot becomes available for that interval.
   - All-or-nothing: reserve/book multiple slots fails if **any** slot has overlap.

## Components

| Class | Role |
|-------|------|
| `TimeInterval` | [start, end) with overlap check. |
| `Company` | Registered company (id, name). |
| `SlotReservation` | One company reserves one slot for an interval. |
| `SlotBooking` | One company books one or more slots for an interval. |
| `SlotReservationService` | reserveSlots, bookSlots, cancel, getAvailableSlots. |

## Usage

- Register companies and slot IDs (e.g. from existing `ParkingLot` floors/slots).
- `reserveSlots(companyId, slotIds, startMs, endMs)` – all-or-nothing.
- `bookSlots(companyId, slotIds, startMs, endMs)` – all-or-nothing.
- `getAvailableSlots(startMs, endMs)` – slots with no overlapping reservation/booking.
- Run `ReservationSimulation` to see overlap and edge-case behaviour.

Existing parking lot code is **not modified**; this lives under `parkingLot/companyReservation/`.
