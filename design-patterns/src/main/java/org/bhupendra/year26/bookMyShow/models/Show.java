package org.bhupendra.year26.bookMyShow.models;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@ToString
public class Show {
    String id;
    Movie movie;
    Theatre theatre;
    Screen screen;
    LocalDateTime startTime;
    LocalDateTime endTime;

    public Show(String id,Movie m,Theatre t,Screen s, LocalDateTime startTime, LocalDateTime endTime){
        this.id=id;
        this.movie=m;
        this.theatre=t;
        this.screen=s;
        this.startTime=startTime;
        this.endTime=endTime;
    }
}
