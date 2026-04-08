package org.bhupendra.year26.carpooling;


import lombok.Getter;

@Getter
public class Vehicle {
    String name;
    String regNo;
    User owner;

    public Vehicle(String name, String regNo, User owner) {
        this.name = name;
        this.regNo = regNo;
        this.owner = owner;
    }
}
