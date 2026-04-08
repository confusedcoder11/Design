package org.bhupendra.year26.doctorappointment.strategy;

import org.bhupendra.year26.doctorappointment.Utils;
import org.bhupendra.year26.doctorappointment.dto.DoctorSlot;
import org.bhupendra.year26.doctorappointment.model.Doctor;

import java.util.Comparator;
import java.util.List;

public class TimeBasedRanking implements RankingStrategy {
    @Override
    public List<DoctorSlot> sortDoctors(List<DoctorSlot> doctors) {
        doctors.sort(Comparator.comparing(slot -> Utils.convertStringToLocalTime(slot.getSlot())));
        return doctors;
    }
}
