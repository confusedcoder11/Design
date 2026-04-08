package org.bhupendra.year26.uber.model;

import lombok.Getter;

import java.util.HashSet;
import java.util.List;

@Getter
public class Vehicle {
    private String number;
    private HashSet<Product> services;

    public Vehicle(String number, HashSet<Product> services) {
        this.number = number;
        this.services = services;
    }
}
