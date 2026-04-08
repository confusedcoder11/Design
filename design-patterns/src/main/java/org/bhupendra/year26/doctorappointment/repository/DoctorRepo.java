package org.bhupendra.year26.doctorappointment.repository;

import org.bhupendra.year26.doctorappointment.enums.Specialization;
import org.bhupendra.year26.doctorappointment.model.Doctor;

import java.util.*;

public class DoctorRepo {
    private final Map<String, Doctor> doctorDb = new HashMap<>();

    public Optional<Doctor> findById(String id){
        if(doctorDb.containsKey(id)){
            return Optional.of(doctorDb.get(id));
        }
        return Optional.empty();
    }

    public void save(Doctor doctor){
        doctorDb.put(doctor.getId(),doctor);

    }

    public List<Doctor> getDoctorsBySpecialization(Specialization specialization){
        return doctorDb.values().stream().
                filter(doctor -> doctor.getSpecialization().equals(specialization))
                .toList();
    }
}
