package org.bhupendra.year26.doctorappointment;

import java.time.LocalTime;
import java.util.List;

public class Utils {
    public static LocalTime convertStringToLocalTime(String time){
        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        return LocalTime.of(hour, minute);
    }
}
