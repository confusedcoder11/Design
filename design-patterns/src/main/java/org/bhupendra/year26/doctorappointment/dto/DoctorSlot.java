package org.bhupendra.year26.doctorappointment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bhupendra.year26.doctorappointment.model.Doctor;

@Getter
@AllArgsConstructor
public class DoctorSlot {
    private Doctor doctor;
    private String slot;
}
