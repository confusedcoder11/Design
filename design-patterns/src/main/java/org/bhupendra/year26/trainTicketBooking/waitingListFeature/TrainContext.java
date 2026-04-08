package org.bhupendra.year26.trainTicketBooking.waitingListFeature;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;

public class TrainContext {

    private final Train train;
    private final Queue<WaitlistRequest> waitlist = new ConcurrentLinkedQueue<>();
    private final ReentrantLock trainLock = new ReentrantLock();

    public TrainContext(Train train) {
        this.train = train;
    }

    public Train getTrain() {
        return train;
    }

    public Queue<WaitlistRequest> getWaitlist() {
        return waitlist;
    }

    public ReentrantLock getTrainLock() {
        return trainLock;
    }
}

