package kr_dental;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TimeSlotUtil {

    public static List<String> generateTimeSlots() {
        List<String> slots = new ArrayList<>();
        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(20, 0);

        while (start.isBefore(end)) {
            LocalTime slotEnd = start.plusMinutes(45);
            slots.add(formatSlot(start, slotEnd));
            start = slotEnd;
        }

        return slots;
    }

    private static String formatSlot(LocalTime from, LocalTime to) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        return from.format(formatter) + " - " + to.format(formatter);
    }
}
