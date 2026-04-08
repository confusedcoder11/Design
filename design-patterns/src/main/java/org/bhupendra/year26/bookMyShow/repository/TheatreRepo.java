package org.bhupendra.year26.bookMyShow.repository;

import org.bhupendra.year26.bookMyShow.models.Theatre;

import java.util.HashMap;

public class TheatreRepo {
    private final HashMap<String, Theatre> theatres=new HashMap<>();

    public void save(Theatre theatre){
        theatres.put(theatre.getId(),theatre);
    }
    public Theatre findById(String id){
        return theatres.get(id);
    }
}
