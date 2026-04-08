package org.bhupendra.year26.trainTicketBooking;

import java.util.*;

public class TrainRepository {
    private final List<Train> trains;

    public TrainRepository() {
        trains=new ArrayList<>();
    }

    public void save(Train train) {
        trains.add(train);
    }

    public List<Train> search(String src, String dest) {
        return trains.stream()
                .filter(t -> t.matches(src, dest))
                .toList();
    }
}

