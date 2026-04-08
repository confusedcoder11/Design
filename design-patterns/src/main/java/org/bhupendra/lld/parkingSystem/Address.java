package org.bhupendra.lld.parkingSystem;

import lombok.Getter;


public class Address {
    String city;
    String street;
    String number;
    public Address(String city, String street, String number) {
        city = city;
        street = street;
        number=number;
    }
}
