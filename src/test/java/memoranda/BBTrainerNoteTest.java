package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import nu.xom.Element;

/**
 * Blackbox tests for TrainerNote using Equivalence Partitioning.
 * Tests the TrainerNote model class with different input partitions.
 */
@DisplayName("TrainerNote Blackbox Tests")
public class BBTrainerNoteTest {

    private TrainerNote note;

    @BeforeEach
    public void setUp() {
        note = new TrainerNote("trainer1", "student1", "Good progress today");
    }

    // Partition 1: Valid trainer ID
    @Test
    @DisplayName("Valid trainer ID should be stored and retrieved")
    public void testValidTrainerId() {
        String trainerId = note.getTrainerId();
        assertEquals("trainer1", trainerId);
    }

    // Partition 2: Empty trainer ID
    @Test
    @DisplayName("Empty trainer ID should be allowed")
    public void testEmptyTrainerId() {
        TrainerNote emptyNote = new TrainerNote("", "student1", "Note text");
        String trainerId = emptyNote.getTrainerId();
        assertEquals("", trainerId);
    }

    // Partition 3: Valid trainee ID
    @Test
    @DisplayName("Valid trainee ID should be stored and retrieved")
    public void testValidTraineeId() {
        String traineeId = note.getTraineeId();
        assertEquals("student1", traineeId);
    }

    // Partition 4: Empty trainee ID
    @Test
    @DisplayName("Empty trainee ID should be allowed")
    public void testEmptyTraineeId() {
        TrainerNote emptyNote = new TrainerNote("trainer1", "", "Note text");
        String traineeId = emptyNote.getTraineeId();
        assertEquals("", traineeId);
    }

    // Partition 5: Valid note text
    @Test
    @DisplayName("Valid note text should be stored and retrieved")
    public void testValidNoteText() {
        String noteText = note.getNoteText();
        assertEquals("Good progress today", noteText);
    }

    // Partition 6: Empty note text
    @Test
    @DisplayName("Empty note text should be allowed")
    public void testEmptyNoteText() {
        TrainerNote emptyNote = new TrainerNote("trainer1", "student1", "");
        String noteText = emptyNote.getNoteText();
        assertEquals("", noteText);
    }

    // Partition 7: Long note text
    @Test
    @DisplayName("Long note text should be stored completely")
    public void testLongNoteText() {
        String longText = "This is a very long note about the student's progress. " +
                "They showed excellent technique in class today and demonstrated " +
                "great improvement in their skills.";
        TrainerNote longNote = new TrainerNote("trainer1", "student1", longText);
        String noteText = longNote.getNoteText();
        assertEquals(longText, noteText);
    }

    // Partition 8: Timestamp is automatically set
    @Test
    @DisplayName("Timestamp should be automatically set when note is created")
    public void testTimestampIsSet() {
        String timestamp = note.getTimestamp();
        assertNotNull(timestamp);
        assertFalse(timestamp.isEmpty());
    }

    // Partition 9: Update trainer ID
    @Test
    @DisplayName("Trainer ID should be updatable")
    public void testUpdateTrainerId() {
        note.setTrainerId("trainer2");
        String trainerId = note.getTrainerId();
        assertEquals("trainer2", trainerId);
    }

    // Partition 10: Update trainee ID
    @Test
    @DisplayName("Trainee ID should be updatable")
    public void testUpdateTraineeId() {
        note.setTraineeId("student2");
        String traineeId = note.getTraineeId();
        assertEquals("student2", traineeId);
    }

    // Partition 11: Update note text
    @Test
    @DisplayName("Note text should be updatable")
    public void testUpdateNoteText() {
        note.setNoteText("Updated progress note");
        String noteText = note.getNoteText();
        assertEquals("Updated progress note", noteText);
    }

    // Partition 12: Note with special characters
    @Test
    @DisplayName("Note text with special characters should be handled")
    public void testNoteTextWithSpecialCharacters() {
        String specialText = "Student showed 100% effort! Great job :)";
        TrainerNote specialNote = new TrainerNote("trainer1", "student1", specialText);
        String noteText = specialNote.getNoteText();
        assertEquals(specialText, noteText);
    }

    // Partition 13: Creating from existing Element
    @Test
    @DisplayName("TrainerNote should be creatable from existing Element")
    public void testCreateFromElement() {
        Element element = note.getContent();
        TrainerNote newNote = new TrainerNote(element);

        assertEquals(note.getTrainerId(), newNote.getTrainerId());
        assertEquals(note.getTraineeId(), newNote.getTraineeId());
        assertEquals(note.getNoteText(), newNote.getNoteText());
    }

    // Partition 14: toString method
    @Test
    @DisplayName("toString should return formatted note information")
    public void testToString() {
        String result = note.toString();
        assertNotNull(result);
        assertTrue(result.contains("Good progress today"));
    }
}
