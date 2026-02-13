package memoranda.scheduling;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * US19 Task 95
 * Creates room information
 */
public class Room {
    // Room identifier
    private int number;
    // When a room is scheduled for a class
    private List<LocalDateTime> scheduledRooms;

    public Room(int number) {
        this.number = number;
        this.scheduledRooms = new ArrayList<>();
    }

    public int getNumber() {
        return number;
    }

    public boolean isAvailable(LocalDateTime dateTime) {
        return !scheduledRooms.contains(dateTime);
    }

    public void chooseRoom(LocalDateTime dateTime) {
        if (!isAvailable(dateTime)) {
            throw new IllegalArgumentException("There is already a class with this room at " + dateTime);
        }
        scheduledRooms.add(dateTime);
    }

    @Override
    public String toString() {
        return "Room " + number;
    }
}