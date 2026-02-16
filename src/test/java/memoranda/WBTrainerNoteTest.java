package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import nu.xom.Attribute;
import nu.xom.Element;

/**
 * Whitebox tests for TrainerNote - Critical Paths.
 * Tests all branches, loops, and conditions in TrainerNote.
 */
@DisplayName("TrainerNote Whitebox Tests - Critical Paths")
public class WBTrainerNoteTest {

    // Critical Path 1: Constructor creates element and sets all attributes
    @Test
    @DisplayName("Constructor should create element and set all attributes")
    public void testConstructorCreatesElementAndSetsAttributes() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Test note");

        Element element = note.getContent();
        assertNotNull(element);
        assertEquals("trainerNote", element.getLocalName());

        Attribute trainerAttr = element.getAttribute("trainerId");
        assertNotNull(trainerAttr);
        assertEquals("trainer1", trainerAttr.getValue());

        Attribute traineeAttr = element.getAttribute("traineeId");
        assertNotNull(traineeAttr);
        assertEquals("student1", traineeAttr.getValue());

        Attribute noteAttr = element.getAttribute("noteText");
        assertNotNull(noteAttr);
        assertEquals("Test note", noteAttr.getValue());

        Attribute timestampAttr = element.getAttribute("timestamp");
        assertNotNull(timestampAttr);
    }

    // Critical Path 2: Constructor from existing element wraps it
    @Test
    @DisplayName("Constructor from element should wrap existing element")
    public void testConstructorFromElementWrapsElement() {
        Element element = new Element("trainerNote");
        element.addAttribute(new Attribute("trainerId", "trainer1"));
        element.addAttribute(new Attribute("traineeId", "student1"));
        element.addAttribute(new Attribute("noteText", "Note"));
        element.addAttribute(new Attribute("timestamp", "2/9/2026"));

        TrainerNote note = new TrainerNote(element);

        assertEquals(element, note.getContent());
        assertEquals("trainer1", note.getTrainerId());
        assertEquals("student1", note.getTraineeId());
        assertEquals("Note", note.getNoteText());
        assertEquals("2/9/2026", note.getTimestamp());
    }

    // Critical Path 3a: getTrainerId when attribute exists (if branch false)
    @Test
    @DisplayName("getTrainerId should return value when attribute exists")
    public void testGetTrainerIdWhenAttributeExists() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        String trainerId = note.getTrainerId();

        assertEquals("trainer1", trainerId);
    }

    // Critical Path 3b: getTrainerId when attribute is null (if branch true)
    @Test
    @DisplayName("getTrainerId should return empty string when attribute is null")
    public void testGetTrainerIdWhenAttributeIsNull() {
        Element element = new Element("trainerNote");
        TrainerNote note = new TrainerNote(element);

        String trainerId = note.getTrainerId();

        assertEquals("", trainerId);
    }

    // Critical Path 4a: getTraineeId when attribute exists (if branch false)
    @Test
    @DisplayName("getTraineeId should return value when attribute exists")
    public void testGetTraineeIdWhenAttributeExists() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        String traineeId = note.getTraineeId();

        assertEquals("student1", traineeId);
    }

    // Critical Path 4b: getTraineeId when attribute is null (if branch true)
    @Test
    @DisplayName("getTraineeId should return empty string when attribute is null")
    public void testGetTraineeIdWhenAttributeIsNull() {
        Element element = new Element("trainerNote");
        TrainerNote note = new TrainerNote(element);

        String traineeId = note.getTraineeId();

        assertEquals("", traineeId);
    }

    // Critical Path 5a: getNoteText when attribute exists (if branch false)
    @Test
    @DisplayName("getNoteText should return value when attribute exists")
    public void testGetNoteTextWhenAttributeExists() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Test note");

        String noteText = note.getNoteText();

        assertEquals("Test note", noteText);
    }

    // Critical Path 5b: getNoteText when attribute is null (if branch true)
    @Test
    @DisplayName("getNoteText should return empty string when attribute is null")
    public void testGetNoteTextWhenAttributeIsNull() {
        Element element = new Element("trainerNote");
        TrainerNote note = new TrainerNote(element);

        String noteText = note.getNoteText();

        assertEquals("", noteText);
    }

    // Critical Path 6a: getTimestamp when attribute exists (if branch false)
    @Test
    @DisplayName("getTimestamp should return value when attribute exists")
    public void testGetTimestampWhenAttributeExists() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        String timestamp = note.getTimestamp();

        assertNotNull(timestamp);
        assertFalse(timestamp.isEmpty());
    }

    // Critical Path 6b: getTimestamp when attribute is null (if branch true)
    @Test
    @DisplayName("getTimestamp should return empty string when attribute is null")
    public void testGetTimestampWhenAttributeIsNull() {
        Element element = new Element("trainerNote");
        TrainerNote note = new TrainerNote(element);

        String timestamp = note.getTimestamp();

        assertEquals("", timestamp);
    }

    // Critical Path 7a: setAttr adds new attribute (if branch true)
    @Test
    @DisplayName("setAttr should add new attribute when it does not exist")
    public void testSetAttrAddsNewAttribute() {
        Element element = new Element("trainerNote");
        TrainerNote note = new TrainerNote(element);

        note.setTrainerId("newTrainer");

        Attribute attr = element.getAttribute("trainerId");
        assertNotNull(attr);
        assertEquals("newTrainer", attr.getValue());
    }

    // Critical Path 7b: setAttr updates existing attribute (if branch false)
    @Test
    @DisplayName("setAttr should update existing attribute value")
    public void testSetAttrUpdatesExistingAttribute() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        note.setTrainerId("trainer2");

        String trainerId = note.getTrainerId();
        assertEquals("trainer2", trainerId);
    }

    // Critical Path 8: setTrainerId calls setAttr
    @Test
    @DisplayName("setTrainerId should call setAttr to update trainer ID")
    public void testSetTrainerIdCallsSetAttr() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        note.setTrainerId("newTrainer");

        assertEquals("newTrainer", note.getTrainerId());
    }

    // Critical Path 9: setTraineeId calls setAttr
    @Test
    @DisplayName("setTraineeId should call setAttr to update trainee ID")
    public void testSetTraineeIdCallsSetAttr() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        note.setTraineeId("newStudent");

        assertEquals("newStudent", note.getTraineeId());
    }

    // Critical Path 10: setNoteText calls setAttr
    @Test
    @DisplayName("setNoteText should call setAttr to update note text")
    public void testSetNoteTextCallsSetAttr() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        note.setNoteText("Updated note");

        assertEquals("Updated note", note.getNoteText());
    }

    // Critical Path 11: setTimestamp calls setAttr
    @Test
    @DisplayName("setTimestamp should call setAttr to update timestamp")
    public void testSetTimestampCallsSetAttr() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Note");

        note.setTimestamp("2/10/2026");

        assertEquals("2/10/2026", note.getTimestamp());
    }

    // Critical Path 12: toString formats output
    @Test
    @DisplayName("toString should format timestamp and note text")
    public void testToStringFormatsOutput() {
        TrainerNote note = new TrainerNote("trainer1", "student1", "Test note");
        note.setTimestamp("2/9/2026");

        String result = note.toString();

        assertTrue(result.contains("2/9/2026"));
        assertTrue(result.contains("Test note"));
        assertTrue(result.contains(" - "));
    }
}
