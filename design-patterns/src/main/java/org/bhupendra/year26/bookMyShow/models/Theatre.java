package org.bhupendra.year26.bookMyShow.models;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class Theatre {
    String id;
    String name;
    Map<String,Screen> screens = new HashMap<>();

    public Theatre(String id,String name){
        this.id=id;
        this.name=name;
    }

    public void addScreen(Screen screen){
        screens.put(screen.getId(),screen);
    }
    public Screen getScreen(String screenId){
        return screens.get(screenId);
    }
}
