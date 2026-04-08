package org.bhupendra.year26.trainTicketBooking;

import java.util.List;

public class BookingService {

    public Ticket bookTicket(Train train,int passengerCount){
        for(Coach coach : train.getCoaches()){
            coach.getLock().lock();
            try {
                List<Seat> seats = coach.getAvailableSeats(passengerCount);
                if(!seats.isEmpty()){
                    // mark seats locked
                    seats.forEach(s->s.setStatus(SeatStatus.LOCKED));
                    // then do payment / simulate
                    Thread.sleep(100);
                    // mark booked
                    seats.forEach(s->s.setStatus(SeatStatus.BOOKED));
                    // then create ticket
                    return new Ticket(train.getTrainNumber(), seats);
                }else{
                    System.out.println("No available seats for train " + train.getTrainNumber());
                }
            }catch(Exception e){
                System.out.println(e.getMessage());
            }finally {
                coach.getLock().unlock();
            }
        }
        throw new RuntimeException("No seats available");
    }

}
