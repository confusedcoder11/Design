package org.bhupendra.year26.doctorappointment.model;

import lombok.Getter;
import lombok.Setter;
import org.bhupendra.year26.doctorappointment.enums.BookingStatus;

import java.util.UUID;


@Getter
public class Booking {
    private final String bookingId;
    private final String doctorId;
    private final String patientId;
    private final String slot;

    public Booking(String doctorId, String patientId, String slot) {
        this.bookingId = UUID.randomUUID().toString();
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.slot = slot;
    }


}
