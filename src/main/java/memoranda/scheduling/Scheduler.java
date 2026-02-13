package memoranda.scheduling;

import java.time.LocalDateTime;
import java.util.List;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

/**
 * US19 Task 95/96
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
     * System assigns a room based on owner input
     */
    public Room assignRoom(LocalDateTime dateTime) {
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
     * System assigns a trainer based on owner input
     * Based on rank qualifications and availability
     */
    public Trainer assignTrainer(LocalDateTime dateTime, String trainerRank) {
        for (Trainer trainer : TrainerManager.getTrainers()) {
            if (trainer.getTrainingRank().equals(trainerRank) && trainer.isAvailable(dateTime)) {
                trainer.assignClass(dateTime);
                return trainer;
            }
        }
        throw new RuntimeException("No trainer is available to be scheduled with rank " + trainerRank + " at " + dateTime);
    }
}