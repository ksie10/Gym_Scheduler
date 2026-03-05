package memoranda;

import nu.xom.Attribute;
import nu.xom.Element;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.Vector;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Blackbox tests for US157 belt-rank behavior:
 * - Default belt rank behavior
 * - Filtering by belt rank
 * - Observing updates after changing belt rank
 */
public class BBStudentBeltRankUS157Test {

    private final String testId = "US157-BB-1";

    @AfterEach
    void cleanup() {
        removeStudentElementById(testId);
    }

    @Test
    void defaultBeltRank_isWhiteWhenMissingAttribute() {
        Element el = new Element("student");
        el.addAttribute(new Attribute("id", testId));
        Student s = new StudentImpl(el);

        assertEquals("White", s.getCurrentBeltRank(),
                "If currentBeltRank attribute is missing, default should be White");
    }

    @Test
    void getStudentsByBeltRank_findsStudentWithExactRank() {
        addStudentElement(testId, "Test Student", "Blue");

        Vector students = StudentManager.getStudentsByBeltRank("Blue");
        assertTrue(containsStudentId(students, testId),
                "Expected getStudentsByBeltRank to include student with matching belt rank");
    }

    @Test
    void getStudentsByBeltRank_isCaseInsensitive() {
        addStudentElement(testId, "Test Student", "blue");

        Vector students = StudentManager.getStudentsByBeltRank("BLUE");
        assertTrue(containsStudentId(students, testId),
                "Expected belt rank matching to be case-insensitive");
    }

    @Test
    void changingBeltRank_movesStudentBetweenFilteredResults() {
        Student s = addStudentElement(testId, "Test Student", "White");

        assertTrue(containsStudentId(StudentManager.getStudentsByBeltRank("White"), testId),
                "Student should initially appear under White");
        assertFalse(containsStudentId(StudentManager.getStudentsByBeltRank("Blue"), testId),
                "Student should not initially appear under Blue");

        s.setCurrentBeltRank("Blue");

        assertFalse(containsStudentId(StudentManager.getStudentsByBeltRank("White"), testId),
                "After changing belt rank, student should no longer appear under old rank");
        assertTrue(containsStudentId(StudentManager.getStudentsByBeltRank("Blue"), testId),
                "After changing belt rank, student should appear under new rank");
    }

    // Helpers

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

    private boolean containsStudentId(Vector students, String id) {
        for (Object o : students) {
            if (o instanceof Student) {
                if (id.equals(((Student) o).getID())) return true;
            }
        }
        return false;
    }
}
