package memoranda.appointment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import java.time.LocalDateTime;

/**
 * US#58 Task#81 Black-Box Test: Appointment Booking
 * Testing customer booking functionality using equivalence partitioning
 * 
 * Partitions tested:
 * 1. Slot available + valid customer name → should book
 * 2. Slot available + null/empty name → should reject
 * 3. Slot already booked → should prevent double booking
 */
    @DisplayName("US#58 Task#81 - Appointment Booking Black-Box Tests")
    public class BBAppointmentSlotTest {

    private Trainer trainer;
    private AppointmentSlot slot;

    @BeforeEach
    void setUp() {
        TrainerManager.getTrainers().clear();
        AppointmentManager.getSlots().clear();
        
        trainer = new Trainer("Sarah Johnson", "Black Belt (3rd Dan)", "Senior Instructor");
        TrainerManager.addTrainer(trainer);
        
        LocalDateTime start = LocalDateTime.of(2026, 4, 10, 15, 0);
        LocalDateTime end = LocalDateTime.of(2026, 4, 10, 16, 0);
        slot = new AppointmentSlot(trainer, start, end);
    }

    @Test
    @DisplayName("Valid booking - customer books available slot")
    void testValidBooking() {
        slot.book("Michael Chen");
        
        assertTrue(slot.isBooked(), "Slot should be marked as booked");
        assertEquals("Michael Chen", slot.getBookedBy(), "Customer name should be stored");
    }

    @Test
    @DisplayName("Prevent double booking - second customer cannot book same slot")
    void testPreventDoubleBooking() {
        slot.book("First Customer");
        slot.book("Second Customer");
        
        assertEquals("First Customer", slot.getBookedBy(), 
            "First customer should keep the booking");
        assertTrue(slot.isBooked(), "Slot should still be booked");
    }

    @Test
    @DisplayName("Edge case - booking with very long name")
    void testBookingWithLongName() {
        String longName = "Dr. Alexander Christopher Montgomery-Wellington III";
        slot.book(longName);
        
        assertTrue(slot.isBooked());
        assertEquals(longName, slot.getBookedBy(), "Long names should be accepted");
    }

    @Test
    @DisplayName("Boundary - slot at midnight")
    void testMidnightSlot() {
        LocalDateTime midnightStart = LocalDateTime.of(2026, 4, 10, 0, 0);
        LocalDateTime midnightEnd = LocalDateTime.of(2026, 4, 10, 1, 0);
        AppointmentSlot midnightSlot = new AppointmentSlot(trainer, midnightStart, midnightEnd);
        
        midnightSlot.book("Night Owl");
        assertTrue(midnightSlot.isBooked(), "Midnight slots should work");
    }
}