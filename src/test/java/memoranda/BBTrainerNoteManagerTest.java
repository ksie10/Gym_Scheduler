package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import nu.xom.Document;
import nu.xom.Element;

/**
 * Blackbox tests for TrainerNoteManager using Equivalence Partitioning.
 * Tests the TrainerNoteManager with different input partitions.
 */
@DisplayName("TrainerNoteManager Blackbox Tests")
public class BBTrainerNoteManagerTest {

    @BeforeEach
    public void setUp() {
        TrainerNoteManager._root = new Element("trainer-notes");
        TrainerNoteManager._doc = new Document(TrainerNoteManager._root);
    }

    @AfterEach
    public void tearDown() {
        TrainerNoteManager._root = new Element("trainer-notes");
        TrainerNoteManager._doc = new Document(TrainerNoteManager._root);
    }

    // Partition 1: Create a single note
    @Test
    @DisplayName("Create single note should add it to the system")
    public void testCreateSingleNote() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "Good work");

        assertNotNull(note);
        assertEquals("trainer1", note.getTrainerId());
        assertEquals("student1", note.getTraineeId());
        assertEquals("Good work", note.getNoteText());
    }

    // Partition 2: Create multiple notes
    @Test
    @DisplayName("Create multiple notes should store all of them")
    public void testCreateMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student1", "Note 2");
        TrainerNoteManager.createNote("trainer1", "student1", "Note 3");

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(3, notes.size());
    }

    // Partition 3: Get notes for specific trainee with no notes
    @Test
    @DisplayName("Get notes for trainee with no notes should return empty list")
    public void testGetNotesForTraineeWithNoNotes() {
        Vector notes = TrainerNoteManager.getNotesForTrainee("student99");

        assertNotNull(notes);
        assertEquals(0, notes.size());
    }

    // Partition 4: Get notes for specific trainee with one note
    @Test
    @DisplayName("Get notes for trainee with one note should return that note")
    public void testGetNotesForTraineeWithOneNote() {
        TrainerNoteManager.createNote("trainer1", "student1", "Only note");

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");
        assertEquals(1, notes.size());

        TrainerNote note = (TrainerNote) notes.get(0);
        assertEquals("student1", note.getTraineeId());
        assertEquals("Only note", note.getNoteText());
    }

    // Partition 5: Get notes for specific trainee with multiple notes
    @Test
    @DisplayName("Get notes for trainee with multiple notes should return all")
    public void testGetNotesForTraineeWithMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student1", "Note 2");
        TrainerNoteManager.createNote("trainer2", "student2", "Other note");

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");
        assertEquals(2, notes.size());
    }

    // Partition 6: Get notes from specific trainer with no notes
    @Test
    @DisplayName("Get notes from trainer with no notes should return empty list")
    public void testGetNotesFromTrainerWithNoNotes() {
        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer99");

        assertNotNull(notes);
        assertEquals(0, notes.size());
    }

    // Partition 7: Get notes from specific trainer with one note
    @Test
    @DisplayName("Get notes from trainer with one note should return that note")
    public void testGetNotesFromTrainerWithOneNote() {
        TrainerNoteManager.createNote("trainer1", "student1", "My note");

        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer1");
        assertEquals(1, notes.size());

        TrainerNote note = (TrainerNote) notes.get(0);
        assertEquals("trainer1", note.getTrainerId());
    }

    // Partition 8: Get notes from specific trainer with multiple notes
    @Test
    @DisplayName("Get notes from trainer with multiple notes should return all")
    public void testGetNotesFromTrainerWithMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student2", "Note 2");
        TrainerNoteManager.createNote("trainer2", "student1", "Other note");

        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer1");
        assertEquals(2, notes.size());
    }

    // Partition 9: Get all notes when system is empty
    @Test
    @DisplayName("Get all notes from empty system should return empty list")
    public void testGetAllNotesWhenEmpty() {
        Vector notes = TrainerNoteManager.getAllNotes();

        assertNotNull(notes);
        assertEquals(0, notes.size());
    }

    // Partition 10: Get all notes with multiple notes
    @Test
    @DisplayName("Get all notes should return all notes in system")
    public void testGetAllNotesWithMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer2", "student2", "Note 2");
        TrainerNoteManager.createNote("trainer3", "student3", "Note 3");

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(3, notes.size());
    }

    // Partition 11: Delete existing note
    @Test
    @DisplayName("Delete existing note should remove it from system")
    public void testDeleteExistingNote() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "To delete");

        Vector beforeDelete = TrainerNoteManager.getAllNotes();
        assertEquals(1, beforeDelete.size());

        TrainerNoteManager.deleteNote(note);

        Vector afterDelete = TrainerNoteManager.getAllNotes();
        assertEquals(0, afterDelete.size());
    }

    // Partition 12: Delete null note
    @Test
    @DisplayName("Delete null note should not cause error")
    public void testDeleteNullNote() {
        TrainerNoteManager.createNote("trainer1", "student1", "Safe note");

        TrainerNoteManager.deleteNote(null);

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(1, notes.size());
    }

    // Partition 13: Update note
    @Test
    @DisplayName("Update note should persist changes")
    public void testUpdateNote() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "Original");

        note.setNoteText("Updated text");
        TrainerNoteManager.updateNote(note);

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");
        TrainerNote retrieved = (TrainerNote) notes.get(0);
        assertEquals("Updated text", retrieved.getNoteText());
    }

    // Partition 14: Update null note
    @Test
    @DisplayName("Update null note should not cause error")
    public void testUpdateNullNote() {
        TrainerNoteManager.createNote("trainer1", "student1", "Safe note");

        TrainerNoteManager.updateNote(null);

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(1, notes.size());
    }

    // Partition 15: Count notes for trainee with no notes
    @Test
    @DisplayName("Count notes for trainee with no notes should return 0")
    public void testCountNotesForTraineeWithNoNotes() {
        int count = TrainerNoteManager.getNoteCountForTrainee("student99");
        assertEquals(0, count);
    }

    // Partition 16: Count notes for trainee with multiple notes
    @Test
    @DisplayName("Count notes for trainee with notes should return correct count")
    public void testCountNotesForTraineeWithNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student1", "Note 2");
        TrainerNoteManager.createNote("trainer2", "student2", "Other");

        int count = TrainerNoteManager.getNoteCountForTrainee("student1");
        assertEquals(2, count);
    }

    // Partition 17: Create note with empty trainer ID
    @Test
    @DisplayName("Create note with empty trainer ID should work")
    public void testCreateNoteWithEmptyTrainerId() {
        TrainerNote note = TrainerNoteManager.createNote("", "student1", "Note");

        assertNotNull(note);
        assertEquals("", note.getTrainerId());
    }

    // Partition 18: Create note with empty trainee ID
    @Test
    @DisplayName("Create note with empty trainee ID should work")
    public void testCreateNoteWithEmptyTraineeId() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "", "Note");

        assertNotNull(note);
        assertEquals("", note.getTraineeId());
    }

    // Partition 19: Create note with empty text
    @Test
    @DisplayName("Create note with empty text should work")
    public void testCreateNoteWithEmptyText() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "");

        assertNotNull(note);
        assertEquals("", note.getNoteText());
    }

    // Partition 20: Multiple trainers, multiple trainees
    @Test
    @DisplayName("System should handle multiple trainers and trainees")
    public void testMultipleTrainersAndTrainees() {
        TrainerNoteManager.createNote("trainer1", "student1", "T1-S1 Note 1");
        TrainerNoteManager.createNote("trainer1", "student2", "T1-S2 Note");
        TrainerNoteManager.createNote("trainer2", "student1", "T2-S1 Note");
        TrainerNoteManager.createNote("trainer2", "student2", "T2-S2 Note");

        Vector t1Notes = TrainerNoteManager.getNotesFromTrainer("trainer1");
        assertEquals(2, t1Notes.size());

        Vector s1Notes = TrainerNoteManager.getNotesForTrainee("student1");
        assertEquals(2, s1Notes.size());

        Vector allNotes = TrainerNoteManager.getAllNotes();
        assertEquals(4, allNotes.size());
    }
}
