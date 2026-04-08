package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import java.util.*;


public class BookingService{
    private final Map<String, TrainContext> trainContexts = new HashMap<>();

    public void registerTrain(Train train) {
        trainContexts.put(train.getTrainNumber(), new TrainContext(train));
    }
    /**
     * We intentionally route complex seat fragmentation cases to WAITLIST to preserve atomicity.
     * Adjacent coach booking is supported with ordered locking to prevent deadlocks.
     * This avoids seat-level CAS complexity and keeps correctness stronger than throughput.
     * **/
    public Optional<Ticket> bookTicket(String trainNumber, int seatsNeeded) {

        TrainContext context = trainContexts.get(trainNumber);
        context.getTrainLock().lock();

        try {
            Train train = context.getTrain();

            Optional<Ticket> ticket = tryBooking(train, seatsNeeded);
            if (ticket.isPresent()) {
                return ticket;
            }

            context.getWaitlist().add(new WaitlistRequest(seatsNeeded));
            return Optional.empty();

        } finally {
            context.getTrainLock().unlock();
        }

    }

    private Optional<Ticket> tryBooking(Train train,int seatCount) {
        // try same coach
        for (Coach coach : train.getCoaches()) {
            coach.getLock().lock();
            try{
                List<Seat> seats = coach.getAvailableSeats(seatCount);
                if (!seats.isEmpty()) {
                    seats.forEach(Seat::book);
                    return Optional.of(new Ticket(train.getTrainNumber(), seats));
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
            }finally {
                coach.getLock().unlock();
            }
        }

        // try adjacent coach
        List<Coach> coaches = train.getCoaches();
        for (int i=0;i<coaches.size()-1;i++) {

            Coach c1 = coaches.get(i);
            Coach c2 = coaches.get(i + 1);

            // Lock ordering avoids deadlock
            c1.getLock().lock();
            c2.getLock().lock();

            try {
                int totalAvailable = c1.availableCount() + c2.availableCount();
                if (totalAvailable >= seatCount) {

                    List<Seat> bookedSeats = new ArrayList<>();

                    bookedSeats.addAll(c1.getAvailableSeats(
                            Math.min(seatCount, c1.availableCount())
                    ));

                    if (bookedSeats.size() < seatCount) {
                        bookedSeats.addAll(
                                c2.getAvailableSeats(seatCount - bookedSeats.size())
                        );
                    }
                    // mark each seat booked
                    bookedSeats.forEach(Seat::book);
                    return Optional.of(new Ticket(train.getTrainNumber(), bookedSeats));
                }

            } finally {
                c2.getLock().unlock();
                c1.getLock().unlock();
            }

        }
        return Optional.empty();
    }

    /* ================= CANCEL ================= */

    public void cancelTicket(String trainNumber, Ticket ticket) {

        TrainContext context = trainContexts.get(trainNumber);
        context.getTrainLock().lock();

        try {
            if (!ticket.isActive()) return;

            for (Seat seat : ticket.getSeats()) {
                seat.release();
            }
            ticket.cancel();

            promoteFromWaitlist(context);

        } finally {
            context.getTrainLock().unlock();
        }
    }


/* ================= PROMOTION ================= */

    private void promoteFromWaitlist(TrainContext context) {

    Iterator<WaitlistRequest> iterator =
            context.getWaitlist().iterator();

    while (iterator.hasNext()) {
        WaitlistRequest request = iterator.next();

        Optional<Ticket> promoted =
                tryBooking(context.getTrain(), request.getSeatCount());

        if (promoted.isPresent()) {
            System.out.println("PROMOTED: " + promoted.get());
            iterator.remove();
        } else {
            break; // FIFO fairness
        }
    }
}


    public void printWaitlist(String trainNumber) {
        TrainContext context = trainContexts.get(trainNumber);
        System.out.println("WAITLIST: " + context.getWaitlist());
    }
}
