package org.bhupendra.year26.parkingLot.companyReservation;

import lombok.Getter;

/**
 * Represents a time interval [startMs, endMs) for slot reservations/bookings.
 * Overlap check: two intervals overlap iff start1 < end2 AND start2 < end1.
 * Edge cases: adjacent intervals (e.g. 10-12 and 12-14) do NOT overlap (allowed).
 */
@Getter
public class TimeInterval {
    private final long startMs;
    private final long endMs;

    public TimeInterval(long startMs, long endMs) {
        if (startMs >= endMs) {
            throw new IllegalArgumentException("Interval start must be strictly before end: start=" + startMs + ", end=" + endMs);
        }
        this.startMs = startMs;
        this.endMs = endMs;
    }

    /**
     * Two intervals overlap iff: startA < endB AND startB < endA.
     * Handles: exact same, partial overlap, one contained in other.
     * Adjacent (endA == startB) does not overlap.
     */
    public static boolean overlaps(TimeInterval a, TimeInterval b) {
        return a.startMs < b.endMs && b.startMs < a.endMs;
    }

    public boolean overlapsWith(TimeInterval other) {
        return overlaps(this, other);
    }
}
