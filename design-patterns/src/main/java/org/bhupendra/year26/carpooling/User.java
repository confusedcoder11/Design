package org.bhupendra.year26.carpooling;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class User {
    String name;
    Gender gender;
    int age;


    List<Vehicle> vehicles = new ArrayList<>();
    List<Ride> offeredRides = new ArrayList<>();
    List<Ride> takenRides = new ArrayList<>();

    public User(String name, Gender gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }
}
