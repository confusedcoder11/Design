package org.bhupendra.year26.bookMyShow.service;

import lombok.AllArgsConstructor;
import org.bhupendra.year26.bookMyShow.models.Movie;
import org.bhupendra.year26.bookMyShow.repository.MovieRepo;

@AllArgsConstructor
public class MovieService {
    private final MovieRepo movieRepo;

    public Movie createMovie(String id, String name, int durationInMinutes) {
        Movie m = new Movie(id,name,durationInMinutes);
        movieRepo.save(m);
        return m;
    }

    public Movie getMovie(String id){
        return movieRepo.findById(id);
    }


}
