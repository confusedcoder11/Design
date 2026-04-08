package org.bhupendra.year26.parkingLot.companyReservation;

import lombok.Getter;

@Getter
public class Company {
    private final String id;
    private final String name;

    public Company(String id, String name) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Company id cannot be null or blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Company name cannot be null or blank");
        this.id = id;
        this.name = name;
    }
}
