package memoranda;

import nu.xom.Attribute;
import nu.xom.Element;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Whitebox tests for US157 belt-rank behavior:
 * - Exercise internal element attribute behavior (setAttr path)
 * - Ensure StudentManager returns wrappers over same underlying XML element
 * - Validate negative paths and edge cases
 */
public class WBStudentBeltRankUS157Test {

    private final String testId = "US157-WB-1";

    @AfterEach
    void cleanup() {
        removeStudentElementById(testId);
    }

    @Test
    void setCurrentBeltRank_createsOrUpdatesUnderlyingAttribute() {
        Element el = new Element("student");
        el.addAttribute(new Attribute("id", testId));
        Student s = new StudentImpl(el);

        // attribute missing initially
        assertNull(el.getAttribute("currentBeltRank"),
                "Precondition: currentBeltRank should not exist yet");

        s.setCurrentBeltRank("Green");

        assertNotNull(el.getAttribute("currentBeltRank"),
                "After setCurrentBeltRank, attribute should exist");
        assertEquals("Green", el.getAttribute("currentBeltRank").getValue(),
                "Attribute value should match what was set");
    }

    @Test
    void getStudentsByBeltRank_doesNotReturnNonMatchingStudents() {
        addStudentElement(testId, "Test Student", "White");

        assertFalse(StudentManager.getStudentsByBeltRank("Blue").contains(StudentManager.getStudent(testId)),
                "Non-matching belt rank should not include the student");
    }

    @Test
    void studentManagerGetStudent_seesUpdatedBeltRankBecauseSameElementIsBacked() {
        Student s = addStudentElement(testId, "Test Student", "White");
        s.setCurrentBeltRank("Blue");

        Student reloaded = StudentManager.getStudent(testId);
        assertNotNull(reloaded, "Expected student to be retrievable by id");
        assertEquals("Blue", reloaded.getCurrentBeltRank(),
                "Expected StudentManager.getStudent to reflect updated belt rank");
    }

    @Test
    void defaultBeltRank_isWhiteWhenAttributePresentButNullNotPossible() {
        // Whitebox note: XOM Attribute values can't be null, but attribute can be missing.
        // So the meaningful branch is attr == null -> "White".
        Element el = new Element("student");
        el.addAttribute(new Attribute("id", testId));
        Student s = new StudentImpl(el);

        assertEquals("White", s.getCurrentBeltRank(),
                "Branch coverage: attr == null should return White");
    }

    //Helpers
    private Student addStudentElement(String id, String name, String beltRank) {
        StudentManager.init();

        Element el = new Element("student");
        el.addAttribute(new Attribute("id", id));
        el.addAttribute(new Attribute("name", name));
        el.addAttribute(new Attribute("currentBeltRank", beltRank));

        StudentManager._root.appendChild(el);
        return new StudentImpl(el);
    }

    private void removeStudentElementById(String id) {
        StudentManager.init();
        if (StudentManager._root == null) return;

        for (int i = 0; i < StudentManager._root.getChildElements("student").size(); i++) {
            Element sEl = StudentManager._root.getChildElements("student").get(i);
            Attribute a = sEl.getAttribute("id");
            if (a != null && id.equals(a.getValue())) {
                StudentManager._root.removeChild(sEl);
                return;
            }
        }
    }
}
