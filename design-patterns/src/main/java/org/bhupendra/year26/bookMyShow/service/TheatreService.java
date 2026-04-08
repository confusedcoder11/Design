package org.bhupendra.year26.bookMyShow.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.bookMyShow.models.Screen;
import org.bhupendra.year26.bookMyShow.models.Seat;
import org.bhupendra.year26.bookMyShow.models.Theatre;
import org.bhupendra.year26.bookMyShow.repository.TheatreRepo;

@AllArgsConstructor
public class TheatreService {
    private final TheatreRepo theatreRepo;

    public Theatre createTheatre(String id, String name) {
        Theatre t = new Theatre(id,name);
        theatreRepo.save(t);
        return t;
    }

    public void addScreen(String id, Screen screen) {
        Theatre t = theatreRepo.findById(id);
        t.addScreen(screen);
        theatreRepo.save(t);
    }

    public void addSeat(String theatreId, String screenId, Seat seat) {
        Theatre t = theatreRepo.findById(theatreId);
        Screen screen = t.getScreen(screenId);
        screen.addSeat(seat);
        theatreRepo.save(t);
    }
}
