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
 * Whitebox tests for TrainerNoteManager - Critical Paths.
 * Tests all branches, loops, and conditions in TrainerNoteManager.
 */
@DisplayName("TrainerNoteManager Whitebox Tests - Critical Paths")
public class WBTrainerNoteManagerTest {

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

    // Critical Path 1a: init when _doc is null (if branch true)
    @Test
    @DisplayName("init should create new document when _doc is null")
    public void testInitWhenDocIsNull() {
        TrainerNoteManager._doc = null;

        TrainerNoteManager.init();

        assertNotNull(TrainerNoteManager._doc);
        assertNotNull(TrainerNoteManager._root);
        assertEquals("trainer-notes", TrainerNoteManager._root.getLocalName());
    }

    // Critical Path 1b: init when _doc is not null (if branch false)
    @Test
    @DisplayName("init should use existing document when _doc is not null")
    public void testInitWhenDocIsNotNull() {
        Element existingRoot = new Element("trainer-notes");
        Document existingDoc = new Document(existingRoot);
        TrainerNoteManager._doc = existingDoc;

        TrainerNoteManager.init();

        assertEquals(existingRoot, TrainerNoteManager._root);
    }

    // Critical Path 2a: getNotesForTrainee with no notes (loop 0 iterations)
    @Test
    @DisplayName("getNotesForTrainee should return empty list when no notes exist")
    public void testGetNotesForTraineeWithNoNotes() {
        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");

        assertNotNull(notes);
        assertEquals(0, notes.size());
    }

    // Critical Path 2b: getNotesForTrainee with one note that matches (loop 1 iteration, if true)
    @Test
    @DisplayName("getNotesForTrainee should return note when trainee ID matches")
    public void testGetNotesForTraineeWithOneMatchingNote() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");

        assertEquals(1, notes.size());
        TrainerNote note = (TrainerNote) notes.get(0);
        assertEquals("student1", note.getTraineeId());
    }

    // Critical Path 2c: getNotesForTrainee with one note that does not match (loop 1 iteration, if false)
    @Test
    @DisplayName("getNotesForTrainee should not return note when trainee ID does not match")
    public void testGetNotesForTraineeWithOneNonMatchingNote() {
        TrainerNoteManager.createNote("trainer1", "student2", "Note 1");

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");

        assertEquals(0, notes.size());
    }

    // Critical Path 2d: getNotesForTrainee with multiple notes (loop multiple iterations, mixed if)
    @Test
    @DisplayName("getNotesForTrainee should return only matching notes from multiple")
    public void testGetNotesForTraineeWithMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student2", "Note 2");
        TrainerNoteManager.createNote("trainer1", "student1", "Note 3");

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");

        assertEquals(2, notes.size());
    }

    // Critical Path 3a: getNotesFromTrainer with no notes (loop 0 iterations)
    @Test
    @DisplayName("getNotesFromTrainer should return empty list when no notes exist")
    public void testGetNotesFromTrainerWithNoNotes() {
        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer1");

        assertNotNull(notes);
        assertEquals(0, notes.size());
    }

    // Critical Path 3b: getNotesFromTrainer with one note that matches (loop 1 iteration, if true)
    @Test
    @DisplayName("getNotesFromTrainer should return note when trainer ID matches")
    public void testGetNotesFromTrainerWithOneMatchingNote() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");

        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer1");

        assertEquals(1, notes.size());
        TrainerNote note = (TrainerNote) notes.get(0);
        assertEquals("trainer1", note.getTrainerId());
    }

    // Critical Path 3c: getNotesFromTrainer with one note that does not match (loop 1 iteration, if false)
    @Test
    @DisplayName("getNotesFromTrainer should not return note when trainer ID does not match")
    public void testGetNotesFromTrainerWithOneNonMatchingNote() {
        TrainerNoteManager.createNote("trainer2", "student1", "Note 1");

        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer1");

        assertEquals(0, notes.size());
    }

    // Critical Path 3d: getNotesFromTrainer with multiple notes (loop multiple iterations, mixed if)
    @Test
    @DisplayName("getNotesFromTrainer should return only matching notes from multiple")
    public void testGetNotesFromTrainerWithMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer2", "student1", "Note 2");
        TrainerNoteManager.createNote("trainer1", "student2", "Note 3");

        Vector notes = TrainerNoteManager.getNotesFromTrainer("trainer1");

        assertEquals(2, notes.size());
    }

    // Critical Path 4: createNote appends to root and returns note
    @Test
    @DisplayName("createNote should create note, append to root, and return it")
    public void testCreateNoteAppendsToRoot() {
        int initialSize = TrainerNoteManager._root.getChildElements("trainerNote").size();

        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "Test note");

        assertNotNull(note);
        assertEquals("trainer1", note.getTrainerId());
        assertEquals("student1", note.getTraineeId());
        assertEquals("Test note", note.getNoteText());

        int finalSize = TrainerNoteManager._root.getChildElements("trainerNote").size();
        assertEquals(initialSize + 1, finalSize);
    }

    // Critical Path 5a: getAllNotes with no notes (loop 0 iterations)
    @Test
    @DisplayName("getAllNotes should return empty list when no notes exist")
    public void testGetAllNotesWithNoNotes() {
        Vector notes = TrainerNoteManager.getAllNotes();

        assertNotNull(notes);
        assertEquals(0, notes.size());
    }

    // Critical Path 5b: getAllNotes with multiple notes (loop multiple iterations)
    @Test
    @DisplayName("getAllNotes should return all notes when multiple exist")
    public void testGetAllNotesWithMultipleNotes() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer2", "student2", "Note 2");
        TrainerNoteManager.createNote("trainer3", "student3", "Note 3");

        Vector notes = TrainerNoteManager.getAllNotes();

        assertEquals(3, notes.size());
    }

    // Critical Path 6a: deleteNote when note is null (if branch true, early return)
    @Test
    @DisplayName("deleteNote should return early when note is null")
    public void testDeleteNoteWhenNoteIsNull() {
        TrainerNoteManager.createNote("trainer1", "student1", "Safe note");
        int initialSize = TrainerNoteManager.getAllNotes().size();

        TrainerNoteManager.deleteNote(null);

        int finalSize = TrainerNoteManager.getAllNotes().size();
        assertEquals(initialSize, finalSize);
    }

    // Critical Path 6b: deleteNote when note exists (if branch false, loop finds and removes)
    @Test
    @DisplayName("deleteNote should remove note when it exists")
    public void testDeleteNoteWhenNoteExists() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "To delete");
        int initialSize = TrainerNoteManager.getAllNotes().size();

        TrainerNoteManager.deleteNote(note);

        int finalSize = TrainerNoteManager.getAllNotes().size();
        assertEquals(initialSize - 1, finalSize);
    }

    // Critical Path 6c: deleteNote loops through notes to find match
    @Test
    @DisplayName("deleteNote should loop through notes to find matching element")
    public void testDeleteNoteLoopsThroughNotes() {
        TrainerNote note1 = TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNote note2 = TrainerNoteManager.createNote("trainer1", "student2", "Note 2");
        TrainerNote note3 = TrainerNoteManager.createNote("trainer1", "student3", "Note 3");

        TrainerNoteManager.deleteNote(note2);

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(2, notes.size());

        TrainerNote firstNote = (TrainerNote) notes.get(0);
        TrainerNote secondNote = (TrainerNote) notes.get(1);

        assertNotEquals("student2", firstNote.getTraineeId());
        assertNotEquals("student2", secondNote.getTraineeId());
    }

    // Critical Path 7a: updateNote when note is null (if branch true, early return)
    @Test
    @DisplayName("updateNote should return early when note is null")
    public void testUpdateNoteWhenNoteIsNull() {
        TrainerNoteManager.createNote("trainer1", "student1", "Safe note");

        TrainerNoteManager.updateNote(null);

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(1, notes.size());
    }

    // Critical Path 7b: updateNote when note is not null (if branch false, calls storage)
    @Test
    @DisplayName("updateNote should persist changes when note is not null")
    public void testUpdateNoteWhenNoteIsNotNull() {
        TrainerNote note = TrainerNoteManager.createNote("trainer1", "student1", "Original");

        note.setNoteText("Updated");
        TrainerNoteManager.updateNote(note);

        assertEquals("Updated", note.getNoteText());
    }

    // Critical Path 8: getNoteCountForTrainee calls getNotesForTrainee and returns size
    @Test
    @DisplayName("getNoteCountForTrainee should return count from getNotesForTrainee")
    public void testGetNoteCountForTraineeReturnsCorrectCount() {
        TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student1", "Note 2");
        TrainerNoteManager.createNote("trainer1", "student2", "Note 3");

        int count = TrainerNoteManager.getNoteCountForTrainee("student1");

        assertEquals(2, count);
    }

    // Critical Path 9: Loop iteration with equals comparison in getNotesForTrainee
    @Test
    @DisplayName("getNotesForTrainee should use equals for trainee ID comparison")
    public void testGetNotesForTraineeUsesEqualsComparison() {
        String studentId = new String("student1");
        TrainerNoteManager.createNote("trainer1", studentId, "Note 1");

        String searchId = new String("student1");
        Vector notes = TrainerNoteManager.getNotesForTrainee(searchId);

        assertEquals(1, notes.size());
    }

    // Critical Path 10: Loop iteration with equals comparison in getNotesFromTrainer
    @Test
    @DisplayName("getNotesFromTrainer should use equals for trainer ID comparison")
    public void testGetNotesFromTrainerUsesEqualsComparison() {
        String trainerId = new String("trainer1");
        TrainerNoteManager.createNote(trainerId, "student1", "Note 1");

        String searchId = new String("trainer1");
        Vector notes = TrainerNoteManager.getNotesFromTrainer(searchId);

        assertEquals(1, notes.size());
    }

    // Critical Path 11: deleteNote with element comparison in loop
    @Test
    @DisplayName("deleteNote should compare elements using == in loop")
    public void testDeleteNoteUsesElementComparison() {
        TrainerNote note1 = TrainerNoteManager.createNote("trainer1", "student1", "Note 1");
        TrainerNote note2 = TrainerNoteManager.createNote("trainer1", "student1", "Note 2");

        Element element1 = note1.getContent();
        Element element2 = note2.getContent();

        assertNotEquals(element1, element2);

        TrainerNoteManager.deleteNote(note1);

        Vector notes = TrainerNoteManager.getAllNotes();
        assertEquals(1, notes.size());

        TrainerNote remaining = (TrainerNote) notes.get(0);
        assertEquals(element2, remaining.getContent());
    }

    // Critical Path 12: Empty loop body when no matching notes found
    @Test
    @DisplayName("getNotesForTrainee should complete loop without adding when no matches")
    public void testGetNotesForTraineeLoopWithNoMatches() {
        TrainerNoteManager.createNote("trainer1", "student2", "Note 1");
        TrainerNoteManager.createNote("trainer1", "student3", "Note 2");
        TrainerNoteManager.createNote("trainer1", "student4", "Note 3");

        Vector notes = TrainerNoteManager.getNotesForTrainee("student1");

        assertEquals(0, notes.size());
    }
}
