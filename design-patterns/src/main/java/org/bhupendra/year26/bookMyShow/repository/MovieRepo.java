package org.bhupendra.year26.bookMyShow.repository;

import org.bhupendra.year26.bookMyShow.models.Movie;

import java.util.HashMap;

public class MovieRepo {
    private final HashMap<String, Movie> movies=new HashMap<>();

    public void save(Movie movie){
        movies.put(movie.getId(),movie);
    }
    public Movie findById(String id){
        return movies.get(id);
    }
}
