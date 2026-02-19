package memoranda.appointment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import memoranda.trainer.Trainer;
import java.time.LocalDateTime;

/**
 * US#58 Task#80 White-Box Test: AppointmentSlot Internal Logic
 * Coverage goals:
 * - All statements executed
 * - All branches (if conditions) tested
 * - Constructor, getters, and booking logic verified
 */
@DisplayName("US#58 Task#80 - AppointmentSlot White-Box Tests")
public class WBAppointmentSlotTest {

    private Trainer trainer;
    private LocalDateTime start;
    private LocalDateTime end;
    private AppointmentSlot slot;

    @BeforeEach
    void setUp() {
        trainer = new Trainer("Emma Davis", "Black Belt (1st Dan)", "Instructor");
        start = LocalDateTime.of(2026, 5, 20, 14, 0);
        end = LocalDateTime.of(2026, 5, 20, 15, 0);
        slot = new AppointmentSlot(trainer, start, end);
    }

    @Test
    @DisplayName("WB: Constructor sets all fields correctly")
    void testConstructorInitialization() {
        assertSame(trainer, slot.getTrainer(), "Trainer reference should be stored");
        assertEquals(start, slot.getStartTime(), "Start time should match");
        assertEquals(end, slot.getEndTime(), "End time should match");
        assertFalse(slot.isBooked(), "New slot should not be booked");
        assertNull(slot.getBookedBy(), "BookedBy should start as null");
    }

    @Test
    @DisplayName("WB: book() method - if branch when not booked")
    void testBookMethodWhenNotBooked() {
        slot.book("Customer A");
        
        assertTrue(slot.isBooked(), "booked field should be set to true");
        assertEquals("Customer A", slot.getBookedBy(), "bookedBy should be set");
    }

    @Test
    @DisplayName("WB: book() method - if branch when already booked")
    void testBookMethodWhenAlreadyBooked() {
        slot.book("First Customer");
        
        slot.book("Second Customer");
        
        assertEquals("First Customer", slot.getBookedBy(), 
            "Second booking should not overwrite (false branch tested)");
    }

    @Test
    @DisplayName("WB: book() with null parameter")
    void testBookWithNullParameter() {
        slot.book(null);
        
        // Testing what happens with null input
        assertTrue(slot.isBooked(), "booked flag should still be set");
        assertNull(slot.getBookedBy(), "null should be stored as-is");
    }

    @Test
    @DisplayName("WB: book() with empty string")
    void testBookWithEmptyString() {
        slot.book("");
        
        assertTrue(slot.isBooked(), "booked flag should be set");
        assertEquals("", slot.getBookedBy(), "empty string should be stored");
    }

    @Test
    @DisplayName("WB: isBooked() returns correct value both states")
    void testIsBookedBothStates() {
        // State 1: not booked
        assertFalse(slot.isBooked(), "Should return false initially");
        
        slot.book("Someone");
        
        // State 2: booked
        assertTrue(slot.isBooked(), "Should return true after booking");
    }

    @Test
    @DisplayName("WB: All getters return expected values")
    void testAllGetters() {
        assertSame(trainer, slot.getTrainer());
        assertEquals(start, slot.getStartTime());
        assertEquals(end, slot.getEndTime());
        assertFalse(slot.isBooked());
        assertNull(slot.getBookedBy());
    }

    @Test
    @DisplayName("WB: Complete execution path - multiple bookings")
    void testCompleteExecutionPath() {
        // Path 1: Initial state
        assertFalse(slot.isBooked());
        
        // Path 2: First booking (if condition TRUE)
        slot.book("First");
        assertTrue(slot.isBooked());
        
        // Path 3: Second booking attempt (if condition FALSE)
        slot.book("Second");
        assertEquals("First", slot.getBookedBy());
        
        // Path 4: Third booking attempt (if condition still FALSE)
        slot.book("Third");
        assertEquals("First", slot.getBookedBy(), "Still original booking");
    }
}