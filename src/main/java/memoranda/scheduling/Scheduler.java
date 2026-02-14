package memoranda.scheduling;

import java.util.ArrayList;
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

    public Scheduler() {
        rooms = new ArrayList<>();
        rooms.add(new Room(1));
        rooms.add(new Room(2));
        rooms.add(new Room(3));
        rooms.add(new Room(4));
    }

    public List<Room> getRooms() {
        return rooms;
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

    public List<Trainer> getTrainers() {
        return TrainerManager.getTrainers();
    }

    /**
     * US19 Task 96
     * System assigns a trainer to a public scheduled class based on owner input
     * Based on rank qualifications and availability
     */
    public Trainer assignTrainer(Date dateTime, String trainingRank) {
        for (Trainer trainer : TrainerManager.getTrainers()) {
            if (trainer.getTrainingRank().equalsIgnoreCase(trainingRank)
                    && trainer.isAvailable(dateTime)) {
                trainer.assignClass(dateTime);
                return trainer;
            }
        }
        throw new RuntimeException("No trainer is available to be scheduled with training rank " + trainingRank + " at " + dateTime);
    }

    /**
     * US19 Task 97
     * Prevents public class scheduling when no room or trainer are available
     * Also schedules a class when no errors occur
     */
    public void publicClassScheduling(Date dateTime, String trainerRank) {
        Room availableRoom = null;
        Trainer availableTrainer = null;

        // Error check for when a room is not available
        for (Room room : rooms) {
            if (room.isAvailable(dateTime)) {
                availableRoom = room;
                break;
            }
        }

        if (availableRoom == null) {
            throw new RuntimeException("Cannot schedule a class because no rooms are available.");
        }

        // Check trainer availability
        for (Trainer trainer : TrainerManager.getTrainers()) {
            if (trainer.getTrainingRank().equalsIgnoreCase(trainerRank)
                    && trainer.isAvailable(dateTime)) {
                availableTrainer = trainer;
                break;
            }
        }

        if (availableTrainer == null) {
            throw new RuntimeException("Cannot schedule a class because no trainers are available.");
        }

        availableRoom.chooseRoom(dateTime);
        availableTrainer.assignClass(dateTime);
    }
}