package org.bhupendra.year26.doctorappointment.service;

import org.bhupendra.year26.doctorappointment.PatientNotFound;
import org.bhupendra.year26.doctorappointment.model.Patient;
import org.bhupendra.year26.doctorappointment.repository.PatientRepo;

import java.util.Optional;

public class PatientService {
    private final PatientRepo patientRepo;

    public PatientService(PatientRepo patientRepo) {
        this.patientRepo = patientRepo;
    }

    public Patient register(String name) {
        Patient patient = new Patient(name);
        patientRepo.save(patient);
        return patient;
    }

    public Patient findById
            (String id) throws PatientNotFound {
        Optional<Patient> patient = patientRepo.findById(id);
        if (patient.isPresent()) {
            return patient.get();
        }else{
            throw new PatientNotFound("Patient with id " + id + " not found");
        }
    }
}
