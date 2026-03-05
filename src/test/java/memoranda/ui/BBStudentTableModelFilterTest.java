package memoranda.ui;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import memoranda.StudentManager;
import memoranda.date.CalendarDate;
import nu.xom.Document;
import nu.xom.Element;

/**
 * Blackbox tests for US133 Search Filter backend.
 */
@DisplayName("US133 Search Filter - Blackbox Backend Tests")
public class BBStudentTableModelFilterTest {

    private StudentTableModel model;

    @BeforeEach
    void setUp() {
        StudentManager.init();
        StudentManager._doc = new Document(new Element("students-list"));
        model = new StudentTableModel();
    }

    @Test
    @DisplayName("Empty search returns all students")
    void testEmptySearch() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Jane", "jane@test.com", "222", "Yellow", CalendarDate.today());
        
        model.filterByName("");
        
        assertEquals(2, model.getRowCount());
    }

    @Test
    @DisplayName("Search finds exact name match")
    void testExactNameMatch() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Jane", "jane@test.com", "222", "Yellow", CalendarDate.today());
        
        model.filterByName("John");
        
        assertEquals(1, model.getRowCount());
        assertEquals("John", model.getValueAt(0, 0));
    }

    @Test
    @DisplayName("Search is case insensitive")
    void testCaseInsensitive() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        
        model.filterByName("JOHN");
        
        assertEquals(1, model.getRowCount());
    }

    @Test
    @DisplayName("Partial name search works")
    void testPartialSearch() {
        StudentManager.createStudent("Christopher", "chris@test.com", "111", "White", CalendarDate.today());
        
        model.filterByName("Chris");
        
        assertEquals(1, model.getRowCount());
    }

    @Test
    @DisplayName("No match returns empty")
    void testNoMatch() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        
        model.filterByName("NotFound");
        
        assertEquals(0, model.getRowCount());
    }

    @Test
    @DisplayName("Belt filter shows only matching belt")
    void testBeltFilter() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Jane", "jane@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Jack", "jack@test.com", "333", "White", CalendarDate.today());
        
        model.filterByNameAndBelt(null, "White");
        
        assertEquals(2, model.getRowCount());
    }

    @Test
    @DisplayName("Belt filter 'All' shows all students")
    void testBeltFilterAll() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Jane", "jane@test.com", "222", "Yellow", CalendarDate.today());
        
        model.filterByNameAndBelt(null, "All");
        
        assertEquals(2, model.getRowCount());
    }

    @Test
    @DisplayName("Combined name and belt filter works")
    void testCombinedFilter() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Jane", "jane@test.com", "222", "White", CalendarDate.today());
        StudentManager.createStudent("Jack", "jack@test.com", "333", "Yellow", CalendarDate.today());
        
        model.filterByNameAndBelt("J", "White");
        
        assertEquals(2, model.getRowCount());
    }

    @Test
    @DisplayName("Combined filter with no match returns empty")
    void testCombinedFilterNoMatch() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        
        model.filterByNameAndBelt("John", "Yellow");
        
        assertEquals(0, model.getRowCount());
    }

    @Test
    @DisplayName("Multiple students with same name prefix")
    void testMultipleSamePrefix() {
        StudentManager.createStudent("John Smith", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Johnny Doe", "johnny@test.com", "222", "Yellow", CalendarDate.today());
        
        model.filterByName("John");
        
        assertEquals(2, model.getRowCount());
    }

    @Test
    @DisplayName("Filter persists after refresh")
    void testFilterAfterRefresh() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Jane", "jane@test.com", "222", "Yellow", CalendarDate.today());
        
        model.filterByName("John");
        StudentManager.createStudent("Jack", "jack@test.com", "333", "Green", CalendarDate.today());
        model.refreshData();
        
        assertEquals(3, model.getRowCount());
    }

    @Test
    @DisplayName("Search with leading/trailing whitespace")
    void testWhitespaceHandling() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        
        model.filterByName("  John  ");
        
        assertEquals(0, model.getRowCount());
    }

    @Test
    @DisplayName("Belt filter is case insensitive")
    void testBeltCaseInsensitive() {
        StudentManager.createStudent("John", "john@test.com", "111", "White", CalendarDate.today());
        
        model.filterByNameAndBelt(null, "white");
        
        assertEquals(1, model.getRowCount());
    }

    @Test
    @DisplayName("Empty table filters return zero")
    void testEmptyTable() {
        model.filterByName("Anything");
        
        assertEquals(0, model.getRowCount());
    }

    @Test
    @DisplayName("All students match filter")
    void testAllMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Amy", "amy@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Anna", "anna@test.com", "333", "Green", CalendarDate.today());
        
        model.filterByName("A");
        
        assertEquals(3, model.getRowCount());
    }
}
