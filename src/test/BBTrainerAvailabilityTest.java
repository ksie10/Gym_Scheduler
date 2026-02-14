package memoranda.trainer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * US#60 Task#86 & Task#87 Black-Box Test: Trainer Availability Checking
 * Testing availability logic using equivalence partitioning
 * 
 * Partitions:
 * 1. Trainer works this day + class within hours → available
 * 2. Trainer works this day + class outside hours → not available
 * 3. Trainer doesn't work this day → not available
 */
@DisplayName("US#60 Task#86 Task#87 - Trainer Availability Black-Box Tests")
public class BBTrainerAvailabilityTest {

    private Trainer trainer;

    @BeforeEach
    void setUp() {
        trainer = new Trainer("John", "Black Belt (2nd Dan)", "Instructor");
        trainer.setWorkHours(DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0));
        trainer.setWorkHours(DayOfWeek.WEDNESDAY, LocalTime.of(9, 0), LocalTime.of(17, 0));
    }

    @Test
    @DisplayName("Available - class during work hours")
    void testAvailableDuringWorkHours() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertTrue(available, "Should be available during scheduled work hours");
    }

    @Test
    @DisplayName("Not available - class before work hours")
    void testNotAvailableBeforeWorkHours() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(7, 0), LocalTime.of(8, 0));
        
        assertFalse(available, "Should not be available before work starts");
        
        String reason = TrainerAvailabilityChecker.getUnavailabilityReason(
            trainer, DayOfWeek.MONDAY, LocalTime.of(7, 0), LocalTime.of(8, 0));
        
        assertNotNull(reason, "Should explain why not available");
        assertTrue(reason.contains("09:00"), "Should mention actual work start time");
    }

    @Test
    @DisplayName("Not available - class after work hours")
    void testNotAvailableAfterWorkHours() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(18, 0), LocalTime.of(19, 0));
        
        assertFalse(available, "Should not be available after work ends");
    }

    @Test
    @DisplayName("Not available - doesn't work this day")
    void testNotAvailableOnNonWorkDay() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.FRIDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertFalse(available, "Should not be available on days off");
        
        String reason = TrainerAvailabilityChecker.getUnavailabilityReason(
            trainer, DayOfWeek.FRIDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertTrue(reason.contains("FRIDAY") || reason.toLowerCase().contains("does not work"), 
            "Should mention the day or that trainer doesn't work");
    }

    @Test
    @DisplayName("Boundary - class starts exactly when work starts")
    void testBoundaryExactStartTime() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(10, 0));
        
        assertTrue(available, "Class at exact start time should be allowed");
    }

    @Test
    @DisplayName("Boundary - class ends exactly when work ends")
    void testBoundaryExactEndTime() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(16, 0), LocalTime.of(17, 0));
        
        assertTrue(available, "Class ending at exact end time should be allowed");
    }

    @Test
    @DisplayName("Boundary - one minute before work starts")
    void testBoundaryOneMinuteTooEarly() {
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(8, 59), LocalTime.of(9, 59));
        
        assertFalse(available, "Starting even one minute early should be blocked");
    }

    @Test
    @DisplayName("Edge case - trainer with no schedule set")
    void testTrainerWithNoSchedule() {
        Trainer newTrainer = new Trainer("New Person", "White Belt", "Assistant Instructor");
        
        boolean available = TrainerAvailabilityChecker.isAvailableForClass(
            newTrainer, DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertFalse(available, "Trainer with no schedule should not be available");
    }
}