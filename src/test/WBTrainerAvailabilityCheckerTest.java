package memoranda.trainer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * US#60 Task#86 Task#87 White-Box Test: TrainerAvailabilityChecker Logic
 * Testing all code paths, branches, and conditions
 * 
 * Methods tested:
 * - isAvailableForClass() - all branches
 * - getUnavailabilityReason() - all return paths
 * - canAssignToClass() - delegation verification
 */
@DisplayName("US#60 Task#86 Task#87 - TrainerAvailabilityChecker White-Box Tests")
public class WBTrainerAvailabilityCheckerTest {

    private Trainer trainer;
    private LocalTime workStart;
    private LocalTime workEnd;

    @BeforeEach
    void setUp() {
        trainer = new Trainer("David Kim", "Black Belt (4th Dan)", "Master Instructor");
        workStart = LocalTime.of(8, 0);
        workEnd = LocalTime.of(16, 0);
        
        trainer.setWorkHours(DayOfWeek.MONDAY, workStart, workEnd);
    }

    @Test
    @DisplayName("WB: isAvailableForClass - null workHours branch")
    void testIsAvailable_NullWorkHoursBranch() {
        // Test the branch: if (workHours == null) return false;
        boolean result = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.TUESDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertFalse(result, "Should return false when workHours is null");
    }

    @Test
    @DisplayName("WB: isAvailableForClass - start time check fails")
    void testIsAvailable_StartTimeCheckFails() {
        boolean result = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(7, 0), LocalTime.of(9, 0));
        
        assertFalse(result, "Should return false when start is before work start");
    }

    @Test
    @DisplayName("WB: isAvailableForClass - end time check fails")
    void testIsAvailable_EndTimeCheckFails() {
        boolean result = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(15, 0), LocalTime.of(17, 0));
        
        assertFalse(result, "Should return false when end is after work end");
    }

    @Test
    @DisplayName("WB: isAvailableForClass - both conditions true")
    void testIsAvailable_BothConditionsTrue() {
        // Test when both conditions pass: return true
        boolean result = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertTrue(result, "Should return true when both time conditions met");
    }

    @Test
    @DisplayName("WB: isAvailableForClass - boundary exact times")
    void testIsAvailable_BoundaryExactTimes() {
        boolean result = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, workStart, workEnd);
        
        assertTrue(result, "Exact work hours should be available");
    }

    @Test
    @DisplayName("WB: getUnavailabilityReason - null workHours path")
    void testGetReason_NullWorkHoursPath() {
        String reason = TrainerAvailabilityChecker.getUnavailabilityReason(
            trainer, DayOfWeek.SATURDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertNotNull(reason);
        assertTrue(reason.contains("SATURDAY") && reason.contains("does not work"));
    }

    @Test
    @DisplayName("WB: getUnavailabilityReason - start too early path")
    void testGetReason_StartTooEarlyPath() {
        String reason = TrainerAvailabilityChecker.getUnavailabilityReason(
            trainer, DayOfWeek.MONDAY, LocalTime.of(6, 0), LocalTime.of(7, 0));
        
        assertNotNull(reason);
        assertTrue(reason.contains("08:00") && reason.contains("starts"));
    }

    @Test
    @DisplayName("WB: getUnavailabilityReason - end too late path")
    void testGetReason_EndTooLatePath() {
        String reason = TrainerAvailabilityChecker.getUnavailabilityReason(
            trainer, DayOfWeek.MONDAY, LocalTime.of(15, 0), LocalTime.of(18, 0));
        
        assertNotNull(reason);
        assertTrue(reason.contains("16:00") && reason.contains("ends"));
    }

    @Test
    @DisplayName("WB: getUnavailabilityReason - available returns null")
    void testGetReason_AvailableReturnsNull() {
        String reason = TrainerAvailabilityChecker.getUnavailabilityReason(
            trainer, DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(11, 0));
        
        assertNull(reason, "Should return null when trainer is available");
    }

    @Test
    @DisplayName("WB: canAssignToClass delegates correctly")
    void testCanAssign_DelegatesCorrectly() {
        LocalTime start = LocalTime.of(12, 0);
        LocalTime end = LocalTime.of(13, 0);
        
        boolean canAssign = TrainerAvailabilityChecker.canAssignToClass(
            trainer, DayOfWeek.MONDAY, start, end);
        boolean isAvailable = TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, start, end);
        
        assertEquals(isAvailable, canAssign, "Should delegate to isAvailableForClass");
    }

    @Test
    @DisplayName("WB: Execute all paths sequentially")
    void testAllPathsSequentially() {
        // Run through all major code paths in order
        
        // Path 1: No work hours
        assertFalse(TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.FRIDAY, workStart, workEnd));
        
        // Path 2: Start too early
        assertFalse(TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, workStart.minusHours(1), workEnd));
        
        // Path 3: End too late
        assertFalse(TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, workStart, workEnd.plusHours(1)));
        
        // Path 4: Available
        assertTrue(TrainerAvailabilityChecker.isAvailableForClass(
            trainer, DayOfWeek.MONDAY, workStart, workEnd));
    }
}