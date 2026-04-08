package org.bhupendra.year26.doctorappointment.strategy;

import org.bhupendra.year26.doctorappointment.dto.DoctorSlot;
import org.bhupendra.year26.doctorappointment.model.Doctor;

import java.util.List;

public interface RankingStrategy {
    List<DoctorSlot> sortDoctors(List<DoctorSlot> doctors);
}
