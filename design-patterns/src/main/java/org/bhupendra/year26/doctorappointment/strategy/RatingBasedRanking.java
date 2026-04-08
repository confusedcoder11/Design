package org.bhupendra.year26.doctorappointment.strategy;

import org.bhupendra.year26.doctorappointment.dto.DoctorSlot;
import org.bhupendra.year26.doctorappointment.model.Doctor;

import java.util.Comparator;
import java.util.List;

public class RatingBasedRanking implements RankingStrategy {
    @Override
    public List<DoctorSlot> sortDoctors(List<DoctorSlot> doctors) {
        doctors.sort((a,b)-> Double.compare(b.getDoctor().getRating(), a.getDoctor().getRating()));
        return List.of();
    }
}
