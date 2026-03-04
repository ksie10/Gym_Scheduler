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
 * Black-Box for Scheduler.java
 */
public class BBSchedulerTest {

    private Scheduler scheduler;

    @BeforeEach
    void setup() {
        scheduler = new Scheduler();

        TrainerManager.getTrainers().clear();

        Trainer mary = new Trainer("Mary", "black1", "Beginner");
        Trainer john = new Trainer("John", "blue", "Advanced");
        
        for (DayOfWeek day : DayOfWeek.values()) {
            mary.setWorkHours(day, LocalTime.of(8, 0), LocalTime.of(18, 0));
            john.setWorkHours(day, LocalTime.of(8, 0), LocalTime.of(18, 0));
        }
        
        TrainerManager.addTrainer(mary);
        TrainerManager.addTrainer(john);
    }

    /**
     * TEST 1: A room is successfully assigned
     * to a scheduled public class
     */
    @Test
    void testRoomAssignmentSuccess() {
        Date dateTime = new Date();
        Room room = scheduler.assignRoom(dateTime);

        assertNotNull(room, "Room should be available");
        assertFalse(room.isAvailable(dateTime), "Room should be assigned to a class");
    }

    /**
     * TEST 2: Room assignment fails when all rooms
     * are scheduled for public classes
     */
    @Test
    void testRoomAssignmentFull() {
        Date dateTime = new Date();
        for (int i = 0; i < 4; i++) {
            scheduler.assignRoom(dateTime);
        }

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> scheduler.assignRoom(dateTime),
                "Exception should be thrown when no rooms are available");
        assertTrue(exception.getMessage().contains("Rooms cannot be scheduled"));
    }

    /**
     * TEST 3: A trainer is successfully
     * assigned to a scheduled public class
     */
    @Test
    void testTrainerAssignmentSuccess() {
        Date dateTime = new Date();
        Trainer trainer = scheduler.assignTrainer(dateTime, "Beginner");

        assertNotNull(trainer, "Trainer should be available");
        assertFalse(trainer.isAvailable(dateTime), "Trainer should be assigned to a class");
    }

    /**
     * TEST 4: Trainer assignment fails when
     * no trainers are available
     */
    @Test
    void testTrainerAssignmentUnavailable() {
        Date dateTime = new Date();
        scheduler.assignTrainer(dateTime, "Beginner");

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> scheduler.assignTrainer(dateTime, "Beginner"),
                "Exception should be thrown when no trainers are available");
        assertTrue(exception.getMessage().toLowerCase().contains("no trainer"));
    }

    /**
     * TEST 5: Public class scheduling succeeds
     * when room and trainer are available
     */
    @Test
    void testPublicClassSchedulingSuccess() {
        Date past = new Date();
        Date pastEnd = new Date(past.getTime() + 3600000);
        assertDoesNotThrow(() -> scheduler.publicClassScheduling(past, pastEnd, "Beginner", ClassLevel.BEGINNER),
                "Class scheduling should be successful");
    }

    /**
     * TEST 6: Public class scheduling fails
     * when no rooms are available
     */
    @Test
    void testPublicClassSchedulingUnavailableRooms() {
        Date dateTime = new Date();
        for (int i = 0; i < 4; i++) {
            scheduler.assignRoom(dateTime);
        }

        Date endTime = new Date(dateTime.getTime() + 3600000);
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> scheduler.publicClassScheduling(dateTime, endTime, "Beginner", ClassLevel.BEGINNER),
                "Exception should be thrown when no rooms are available");
        assertTrue(exception.getMessage().toLowerCase().contains("rooms cannot be scheduled"));
    }

    /**
     * TEST 7: Public class scheduling fails
     * when no trainers are available
     */
    @Test
    void testPublicClassSchedulingNoTrainers() {
        Date dateTime = new Date();
        scheduler.assignTrainer(dateTime, "Beginner");

        Date endTime = new Date(dateTime.getTime() + 3600000);
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> scheduler.publicClassScheduling(dateTime, endTime, "Beginner", ClassLevel.BEGINNER),
                "Exception should be thrown when no trainers are available");
        assertTrue(exception.getMessage().toLowerCase().contains("no trainer"));
    }

    /**
     * TEST 8: Trainer assignment succeeds
     * with different case sensitivity
     */
    @Test
    void testTrainerRankCaseInsensitive() {
        Date dateTime = new Date();
        Trainer trainer = scheduler.assignTrainer(dateTime, "beginner");

        assertNotNull(trainer, "Trainer should be assigned no matter the case sensitivity");
        assertEquals("Mary", trainer.getName(), "Trainer Mary should be assigned to a class");
    }

    /**
     * TEST 9: Trainers of the same rank can both
     * be assigned to public classes without overlooking
     * one or the other
     */
    @Test
    void testMultipleTrainersSameRank() {
        Date dateTime = new Date();

        Trainer ben = new Trainer("Ben", "black1", "Beginner");
        for (DayOfWeek day : DayOfWeek.values()) {
            ben.setWorkHours(day, LocalTime.of(8, 0), LocalTime.of(18, 0));
        }
        TrainerManager.addTrainer(ben);

        Trainer first = scheduler.assignTrainer(dateTime, "Beginner");
        Trainer second = scheduler.assignTrainer(dateTime, "Beginner");

        assertEquals("Mary", first.getName(), "The first trainer should be Mary");
        assertEquals("Ben", second.getName(), "The second trainer should be Ben");
        assertFalse(first.isAvailable(dateTime), "Trainer Mary should now be scheduled");
        assertFalse(second.isAvailable(dateTime), "Trainer Ben should now be scheduled");
    }

    /**
     * TEST 10: A room can be reassigned to
     * a trainer after cancelling scheduling
     */
    @Test
    void testRoomReassignmentAfterCancel() {
        Date dateTime = new Date();
        Room room = scheduler.assignRoom(dateTime);
        room.cancel(dateTime);

        Room reused = scheduler.assignRoom(dateTime);
        assertEquals(room.getNumber(), reused.getNumber(),
                "Canceled rooms should be able to be assigned again");
    }
}