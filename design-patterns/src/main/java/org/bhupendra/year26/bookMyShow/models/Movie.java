package org.bhupendra.year26.bookMyShow.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;


@Getter
@AllArgsConstructor
@ToString
public class Movie {
    String id;
    String title;
    int durationInMinutes;
}
