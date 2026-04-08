package org.bhupendra.year26.bookMyShow.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Booking {
    String id;
    String showId;
    String userId;
    List<String> seats;
    @Setter
    BookingStatus bookingStatus;
    @Setter
    PaymentType paymentType;
    @Setter
    String paymentStatus;
    double amount;

}
