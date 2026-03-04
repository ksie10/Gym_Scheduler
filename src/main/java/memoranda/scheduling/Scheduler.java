package memoranda.scheduling;

import java.util.*;

import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

import memoranda.EligibilityService;
import memoranda.Student;
import memoranda.EventsManager;
import memoranda.date.CalendarDate;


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
    // US138 Task 151: Maps trainers scheduled to a class
    private Map<Date, Trainer> scheduledTrainers = new HashMap<>();
    // US137 Task 150: Maps scheduled trainer ranks, class end times, and calendar dates
    private Map<Date, String> scheduledTrainerRanks = new HashMap<>();
    private Map<Date, Date> scheduledEndTimes = new HashMap<>();
    private Map<Date, CalendarDate> scheduledCalendarDates = new HashMap<>();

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
     * US19 Task 96, US147 Task 164
     * System assigns a trainer to a public scheduled class based on owner input
     * Based on rank qualifications and availability
     * Trainers with "Beginner and Advanced" can teach both Beginner and Advanced classes
     */
    public Trainer assignTrainer(Date dateTime, String trainingRank) {
        for (Trainer trainer : TrainerManager.getTrainers()) {
<<<<<<< HEAD
            // US147 Task#164: Check if trainer qualifies for the requested class level
            boolean isQualified = trainer.getTrainingRank().equalsIgnoreCase(trainingRank) ||
                                trainer.getTrainingRank().equalsIgnoreCase("Beginner and Advanced");
            
            if (isQualified && trainer.isAvailable(dateTime)) {
=======
            if (canTeachLevel(trainer.getTrainingRank(), trainingRank)
                    && trainer.isAvailable(dateTime)) {
>>>>>>> origin/US138-class-events
                trainer.assignClass(dateTime);
                return trainer;
            }
        }
        throw new RuntimeException("No trainer is available to be scheduled with training rank " + trainingRank + " at " + dateTime);
<<<<<<< HEAD
}
=======
    }
    
    /**
     * Checks if a trainer with the given training rank can teach the requested level.
     * Trainers with "Beginner and Advanced" can teach both levels.
     */
    private boolean canTeachLevel(String trainerRank, String requestedLevel) {
        if (trainerRank.equalsIgnoreCase(requestedLevel)) {
            return true;
        }
        if (trainerRank.equalsIgnoreCase("Beginner and Advanced")) {
            return requestedLevel.equalsIgnoreCase("Beginner") || 
                   requestedLevel.equalsIgnoreCase("Advanced");
        }
        return false;
    }
>>>>>>> origin/US138-class-events

    /**
     * US19 Task 97
     * Prevents public class scheduling when no room or trainer are available
     * Also schedules a class when no errors occur
     */
    public void publicClassScheduling(Date startTime, Date endTime, String trainerRank, ClassLevel level) {
        Room room = null;
        try {
            room = assignRoom(startTime);
            Trainer trainer = assignTrainer(startTime, trainerRank);

            // US137 Task 149: Sets the public class when scheduled
            scheduledPublicClasses.put(startTime, level);

            // US138 Task 151: Sets the trainer when scheduled
            scheduledTrainers.put(startTime, trainer);

            // US137 Task 150: Sets the trainer's rank, class end time, and calendar date
            scheduledTrainerRanks.put(startTime, trainerRank);
            scheduledEndTimes.put(startTime, endTime);
            scheduledCalendarDates.put(startTime, new CalendarDate(startTime));

        } catch (RuntimeException exception) {
            if (room != null) {
                room.cancel(startTime);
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

    /**
     * US138 Task 151: Returns the scheduled trainer for a class
     */
    public Trainer getScheduledTrainer(Date dateTime) {
        return scheduledTrainers.get(dateTime);
    }

    /**
     * US137 Task 150: Returns the scheduled trainer's rank for a class
     */
    public String getRequiredRank(Date dateTime) {
        return scheduledTrainerRanks.get(dateTime);
    }

    /**
     * US137 Task 150: Returns the scheduled end time for a class
     */
    public Date getEndTime(Date dateTime) {
        return scheduledEndTimes.get(dateTime);
    }

    /**
     * US137 Task 150: Returns the scheduled calendar date for a class
     */
    public CalendarDate getCalendarDate(Date dateTime) {
        return scheduledCalendarDates.get(dateTime);
    }
}
