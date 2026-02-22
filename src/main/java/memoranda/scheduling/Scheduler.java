package memoranda.scheduling;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import java.util.HashMap;
import java.util.Map;

import memoranda.EligibilityService;
import memoranda.Student;


/**
 * US19 Task 95/96/97
 * Creates schedular for scheduling operations
 * Currently used for public class scheduling by the owner
 */
public class Scheduler {
    private List<Room> rooms;
    // Minimal in-memory enrollment tracking by class date/time.
    private Map<Date, List<Student>> enrollments = new HashMap<>();
    private Map<Date, ClassLevel> scheduledPublicClasses = new HashMap<>();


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
    public void publicClassScheduling(Date dateTime, String trainerRank, ClassLevel level) {
        Room room = null;
        try {
            room = assignRoom(dateTime);
            Trainer trainer = assignTrainer(dateTime, trainerRank);
            // US137 Task 149: Sets the public class when scheduled
            scheduledPublicClasses.put(dateTime, level);
        } catch (RuntimeException exception) {
            if (room != null) {
                room.cancel(dateTime);
            }
            throw exception;
        }
    }

    /**
     * US137 Task 149
     * Returns a scheduled public class
     */
    public Map<Date, ClassLevel> getScheduledPublicClasses() {
        return scheduledPublicClasses;
    }
    
        /**
     * US57: Enroll a student in a public class at a given time if eligible.
     * Returns true if enrolled, false if rejected.
     */
    public boolean enrollStudentInPublicClass(Student student, Date dateTime, ClassLevel level) {
        if (student == null || dateTime == null || level == null) {
            return false;
        }

        // US137 Task 149: Checks if a public class is scheduled
        if (!scheduledPublicClasses.containsKey(dateTime)) {
            return false;
        }

        // US57 enforcement
        if (!EligibilityService.canEnrollInPublicClass(student, level)) {
            return false;
        }

        enrollments.computeIfAbsent(dateTime, k -> new ArrayList<>());

        // Prevent duplicate enrollments
        if (!enrollments.get(dateTime).contains(student)) {
            enrollments.get(dateTime).add(student);
        }
        return true;
    }

    /**
     * US57 support: read-only view for tests/UI to confirm enrollment status.
     */
    public List<Student> getEnrolledStudents(Date dateTime) {
        return enrollments.getOrDefault(dateTime, new ArrayList<>());
    }

}
