package org.bhupendra.year26.bookMyShow.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.bookMyShow.models.Movie;
import org.bhupendra.year26.bookMyShow.models.Screen;
import org.bhupendra.year26.bookMyShow.models.Show;
import org.bhupendra.year26.bookMyShow.models.Theatre;
import org.bhupendra.year26.bookMyShow.repository.MovieRepo;
import org.bhupendra.year26.bookMyShow.repository.ShowRepo;
import org.bhupendra.year26.bookMyShow.repository.TheatreRepo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
public class ShowService {
    private final ShowRepo showRepo;
    private final MovieRepo movieRepo;
    private final TheatreRepo theatreRepo;

    public Show createShow(String showId, String movieId, String theatreId, String screenId, LocalDateTime showStartTime) {
        Movie m = movieRepo.findById(movieId);
        Theatre t = theatreRepo.findById(theatreId);
        Screen s = t.getScreen(screenId);
        LocalDateTime endTime = showStartTime.plusMinutes(m.getDurationInMinutes());
        Show show = new Show(showId,m,t,s,showStartTime,endTime);
        showRepo.save(show);
        return show;
    }

    public Show getShow(String showId){
        return showRepo.findById(showId);
    }

    public List<Show> searchMovieShowsByTitle(String title){
        List<Show> shows=showRepo.findAll();

        return shows
                .stream()
                .filter(show -> show.getMovie().getTitle().equalsIgnoreCase(title))
                .toList();
    }
}
