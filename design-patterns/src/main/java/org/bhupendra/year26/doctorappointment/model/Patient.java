package org.bhupendra.year26.doctorappointment.model;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
public class Patient {
    private String name;
    private String id;

    public Patient(String name) {
        this.name = name;
        this.id = UUID.randomUUID().toString();
    }
}
