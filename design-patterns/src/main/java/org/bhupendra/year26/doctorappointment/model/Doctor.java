package org.bhupendra.year26.doctorappointment.model;

import lombok.Getter;
import lombok.Setter;
import org.bhupendra.year26.doctorappointment.enums.Specialization;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class Doctor {
    private final String id;
    @Setter
    private String name;
    @Setter
    private Specialization specialization;
    private final Map<String, Boolean> availability;
    @Setter
    private Double rating;

    public Doctor(String doctorName, Specialization specialization, Double rating) {
        this.id = UUID.randomUUID().toString();
        this.name = doctorName;
        this.specialization = specialization;
        this.availability = new HashMap<>();
        this.rating = rating;
    }
}
