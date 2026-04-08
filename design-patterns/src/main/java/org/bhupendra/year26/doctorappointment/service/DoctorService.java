package org.bhupendra.year26.doctorappointment.service;

import org.bhupendra.year26.doctorappointment.DoctorNotFound;
import org.bhupendra.year26.doctorappointment.enums.Specialization;
import org.bhupendra.year26.doctorappointment.model.Doctor;
import org.bhupendra.year26.doctorappointment.repository.DoctorRepo;

import java.util.List;
import java.util.Optional;

public class DoctorService {
    private final DoctorRepo doctorRepo;

    public DoctorService(DoctorRepo doctorRepo) {
        this.doctorRepo = doctorRepo;
    }

    public Doctor register(String name, Specialization specialization, Double rating) {
        Doctor doctor = new Doctor(name, specialization, rating);
        doctorRepo.save(doctor);
        return doctor;
    }

    public Doctor getDoctorById(String id) throws DoctorNotFound {
        Optional<Doctor> doctor = doctorRepo.findById(id);
        if(doctor.isPresent()) {
            return doctor.get();
        }else{
            throw new DoctorNotFound("Doctor not found with id " + id);
        }
    }

    public void declareAvailability(String doctorId, List<String> slots) throws DoctorNotFound {
        Optional<Doctor> doctor= doctorRepo.findById(doctorId);
        if(doctor.isPresent()) {
            for(String slot : slots) {
                doctor.get().getAvailability().put(slot, true);
            }
        }else{
            throw new DoctorNotFound("Doctor not found with id "+doctorId);
        }
    }

}
