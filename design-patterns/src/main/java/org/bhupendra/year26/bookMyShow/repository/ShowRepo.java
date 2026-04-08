package org.bhupendra.year26.bookMyShow.repository;

import org.bhupendra.year26.bookMyShow.models.Show;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShowRepo {
    private final HashMap<String, Show> shows=new HashMap<>();

    public void save(Show show){
        shows.put(show.getId(),show);
    }
    public Show findById(String id){
        return shows.get(id);
    }
    public List<Show> findAll(){
        return shows.values().stream().toList();
    }
}
