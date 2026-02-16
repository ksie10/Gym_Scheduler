package memoranda.appointment;

import java.util.ArrayList;
import java.util.List;

public class AppointmentManager {
    private static final List<AppointmentSlot> slots = new ArrayList<>();

    public static void addSlot(AppointmentSlot slot) { slots.add(slot); }

    public static List<AppointmentSlot> getSlots() { return slots; }

    public static List<AppointmentSlot> getAvailableSlots() {
        List<AppointmentSlot> available = new ArrayList<>();
        for (AppointmentSlot slot : slots) {
            if (!slot.isBooked()) available.add(slot);
        }
        return available;
    }
}
