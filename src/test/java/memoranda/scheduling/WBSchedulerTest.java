package memoranda.scheduling;

import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * White-Box testing for Schedular.java
 */
public class WBSchedulerTest {

    private Scheduler scheduler;

    @BeforeEach
    void setup() {
        scheduler = new Scheduler();

        TrainerManager.getTrainers().clear();

        Trainer alice = new Trainer("Alice", "blue", "Beginner");
        Trainer john = new Trainer("John", "blue", "Advanced");
        for (DayOfWeek day : DayOfWeek.values()) {
            alice.setWorkHours(day, LocalTime.of(8, 0), LocalTime.of(18, 0));
            john.setWorkHours(day, LocalTime.of(8, 0), LocalTime.of(18, 0));
        }
        TrainerManager.addTrainer(alice);
        TrainerManager.addTrainer(john);
    }

    /**
     * TEST 1: Trainer assignment fails
     * when a trainer rank is invalid
     */
    @Test
    void testAssignTrainerNoMatch() {
        Date dateTime = new Date();
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> scheduler.assignTrainer(dateTime, "Expert"));
        assertTrue(exception.getMessage().contains("No trainer is available"));
    }

    /**
     * TEST 2: Trainer assignment fails
     * when a trainer is already scheduled
     * for a class at the same date and time
     */
    @Test
    void testAssignTrainerAlreadyBooked() {
        Date dateTime = new Date();
        scheduler.assignTrainer(dateTime, "Beginner"); // Alice booked

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> scheduler.assignTrainer(dateTime, "Beginner"));
        assertTrue(exception.getMessage().contains("No trainer is available"));
    }

    /**
     * TEST 3: Trainer assignment failing
     * does not affect room availability
     */
    @Test
    void testPublicClassSchedulingRoomRollback() {
        Date dateTime = new Date();

        TrainerManager.addTrainer(new Trainer("Anna", "White", "Advanced"));
        scheduler.assignTrainer(dateTime, "Beginner");

        Room roomBefore = scheduler.getRooms().get(0);
        boolean wasAvailableBefore = roomBefore.isAvailable(dateTime);

        Date endTime = new Date(dateTime.getTime() + 3600000);
        assertThrows(RuntimeException.class,
                () -> scheduler.publicClassScheduling(dateTime, endTime, "Beginner", ClassLevel.BEGINNER));

        assertTrue(roomBefore.isAvailable(dateTime),
                "Room should be available after trainer assignment failure");
    }

    /**
     * TEST 4: Public class scheduling
     * should allow a past date or
     * time to be scheduled
     *
     * NOTE: While this passes here,
     * PublicCLassScheduleDialog.java prevents
     * past date and time scheduling upon
     * scheduler.java implementation
     */
    @Test
    void testPublicClassSchedulingPastDate() {
        Date past = new Date(System.currentTimeMillis() - 60000);
        Date pastEnd = new Date(past.getTime() + 3600000);
        assertDoesNotThrow(() -> scheduler.publicClassScheduling(past, pastEnd, "Beginner", ClassLevel.BEGINNER),
                "Public class scheduler should not prevent scheduling a class for a past date/time");
    }
}