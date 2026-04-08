package org.bhupendra.year26.doctorappointment.repository;

import org.bhupendra.year26.doctorappointment.model.Patient;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PatientRepo {
    private Map<String, Patient> patientsDb = new HashMap<>();

    public void save(Patient p){
        patientsDb.put(p.getId(),p);
    }

    public Optional<Patient> findById(String id){
        if(patientsDb.containsKey(id)){
            return Optional.of(patientsDb.get(id));
        }
        return Optional.empty();
    }
}
