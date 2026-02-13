package memoranda.scheduling;

import java.util.Date;
import java.util.List;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

/**
 * US19 Task 95/96/97
 * Creates schedular for scheduling operations
 * Currently used for public class scheduling by the owner
 */
public class Scheduler {
    private List<Room> rooms;

    public Scheduler(List<Room> rooms) {
        this.rooms = rooms;
    }

    /**
     * US19 Task 95
     * System assigns a room to a public scheduled class based on owner input
     */
    public Room assignRoom(Date dateTime) {
        for (Room room : rooms) {
            if (room.isAvailable(dateTime)) {
                room.chooseRoom(dateTime);
                return room;
            }
        }
        throw new RuntimeException("Rooms cannot be scheduled at " + dateTime);
    }

    /**
     * US19 Task 96
     * System assigns a trainer to a public scheduled class based on owner input
     * Based on rank qualifications and availability
     */
    public Trainer assignTrainer(Date dateTime, String trainerRank) {
        for (Trainer trainer : TrainerManager.getTrainers()) {
            if (trainer.getTrainingRank().equals(trainerRank) && trainer.isAvailable(dateTime)) {
                trainer.assignClass(dateTime);
                return trainer;
            }
        }
        throw new RuntimeException("No trainer is available to be scheduled with rank " + trainerRank + " at " + dateTime);
    }

    /**
     * US19 Task 97
     * Prevents public class scheduling when no room or trainer are available
     */
    public void publicClassSchedulingPrevention(Date dateTime, String trainerRank) {
        Room assignedRoom = null;
        Trainer assignedTrainer = null;

        boolean roomAvailable = true;
        boolean trainerAvailable = true;

        // Error check for when a room is not available
        try {
            assignedRoom = assignRoom(dateTime);
        } catch (RuntimeException exception) {
            roomAvailable = false;
        }

        // Error check for when a trainer is not available
        try {
            assignedTrainer = assignTrainer(dateTime, trainerRank);
        } catch (RuntimeException exception) {
            trainerAvailable = false;
        }

        if (!roomAvailable && !trainerAvailable) {
            throw new RuntimeException("Cannot schedule a class because no rooms and trainers are available.");
        } else if (!roomAvailable) {
            throw new RuntimeException("Cannot schedule a class because no rooms are available");
        } else if (!trainerAvailable) {
            assignedRoom.cancel(dateTime);
            throw new RuntimeException("Cannot schedule a class because no trainers are available");
        }
    }
}