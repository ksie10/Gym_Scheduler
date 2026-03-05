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
 * Whitebox tests for US133 Search Filter backend functionality.
 * Tests: 
 * - filterByName() method
 * - filterByNameAndBelt() method
 */
@DisplayName("US133 Search Filter - Whitebox Backend Tests")
public class WBStudentTableModelFilterTest {

    private StudentTableModel tableModel;

    @BeforeEach
    void setUp() {
        StudentManager.init();
        StudentManager._doc = new Document(new Element("students-list"));
        
        tableModel = new StudentTableModel();
    }

    // filterByName() Tests
    
    // PATH 1: searchText is null - should show all students
    @Test
    @DisplayName("filterByName: null search text shows all students")
    void testFilterByName_NullSearchText() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName(null);
        
        assertEquals(2, tableModel.getRowCount(), "Should show all students when search is null");
    }
    
    // PATH 2: searchText is empty string - should show all students
    @Test
    @DisplayName("filterByName: empty search text shows all students")
    void testFilterByName_EmptySearchText() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName("");
        
        assertEquals(2, tableModel.getRowCount(), "Should show all students when search is empty");
    }
    
    // PATH 3: searchText is whitespace only - should show all students
    @Test
    @DisplayName("filterByName: whitespace search text shows all students")
    void testFilterByName_WhitespaceSearchText() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName("   ");
        
        assertEquals(2, tableModel.getRowCount(), "Should show all students when search is only whitespace");
    }
    
    // PATH 4: searchText matches no students - loop runs but if condition never true
    @Test
    @DisplayName("filterByName: no matches returns empty list")
    void testFilterByName_NoMatches() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName("Zebra");
        
        assertEquals(0, tableModel.getRowCount(), "Should show no students when search doesn't match anyone");
    }
    
    // PATH 5: searchText matches exactly one student - if condition true once
    @Test
    @DisplayName("filterByName: matches one student")
    void testFilterByName_OneMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName("Alice");
        
        assertEquals(1, tableModel.getRowCount(), "Should show only Alice");
        assertEquals("Alice", tableModel.getValueAt(0, 0), "First student should be Alice");
    }
    
    // PATH 6: searchText matches multiple students - if condition true multiple times
    @Test
    @DisplayName("filterByName: matches multiple students")
    void testFilterByName_MultipleMatches() {
        StudentManager.createStudent("Alice Anderson", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob Baker", "bob@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Anna Adams", "anna@test.com", "333", "Green", CalendarDate.today());
        
        tableModel.filterByName("A");
        
        assertEquals(3, tableModel.getRowCount(), "Should show students with 'A' in their name");
    }
    
    // PATH 7: searchText is case insensitive - toLowerCase() works correctly
    @Test
    @DisplayName("filterByName: case insensitive search")
    void testFilterByName_CaseInsensitive() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName("ALICE");
        
        assertEquals(1, tableModel.getRowCount(), "Should match 'Alice' regardless of case");
        assertEquals("Alice", tableModel.getValueAt(0, 0), "Should find Alice with uppercase search");
    }
    
    // PATH 8: searchText is partial match using contains() - not exact match
    @Test
    @DisplayName("filterByName: partial name match")
    void testFilterByName_PartialMatch() {
        StudentManager.createStudent("Christopher", "chris@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByName("ris");
        
        assertEquals(1, tableModel.getRowCount(), "Should match 'Christopher' with partial string 'ris'");
        assertEquals("Christopher", tableModel.getValueAt(0, 0), "Should find Christopher");
    }
    
    // PATH 9: empty student list - loop runs 0 iterations
    @Test
    @DisplayName("filterByName: empty student list")
    void testFilterByName_EmptyStudentList() {
        tableModel.filterByName("Alice");
        
        assertEquals(0, tableModel.getRowCount(), "Should return 0 when no students exist");
    }

    // filterByNameAndBelt() Tests
    
    // PATH 10: both filters are inactive (null/empty name, "All" belt) - show all students
    @Test
    @DisplayName("filterByNameAndBelt: no filters shows all students")
    void testFilterByNameAndBelt_NoFilters() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt(null, "All");
        
        assertEquals(2, tableModel.getRowCount(), "Should show all students when no filters active");
    }
    
    // PATH 11: only name filter active, belt is "All" - nameMatch checked, beltMatch always true
    @Test
    @DisplayName("filterByNameAndBelt: only name filter active")
    void testFilterByNameAndBelt_OnlyNameFilter() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Alice", "All");
        
        assertEquals(1, tableModel.getRowCount(), "Should filter by name only");
        assertEquals("Alice", tableModel.getValueAt(0, 0), "Should find Alice");
    }
    
    // PATH 12: only belt filter active, name is null - beltMatch checked, nameMatch always true
    @Test
    @DisplayName("filterByNameAndBelt: only belt filter active")
    void testFilterByNameAndBelt_OnlyBeltFilter() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Charlie", "charlie@test.com", "333", "White", CalendarDate.today());
        
        tableModel.filterByNameAndBelt(null, "White");
        
        assertEquals(2, tableModel.getRowCount(), "Should filter by belt only");
    }
    
    // PATH 13: both filters active, no matches - both conditions checked, if statement false
    @Test
    @DisplayName("filterByNameAndBelt: both filters active, no matches")
    void testFilterByNameAndBelt_BothFilters_NoMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Alice", "Yellow");
        
        assertEquals(0, tableModel.getRowCount(), "Should find no students when filters don't match together");
    }
    
    // PATH 14: both filters active, some matches - both conditions true
    @Test
    @DisplayName("filterByNameAndBelt: both filters active, has matches")
    void testFilterByNameAndBelt_BothFilters_HasMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Alice Smith", "alice2@test.com", "333", "White", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Alice", "White");
        
        assertEquals(2, tableModel.getRowCount(), "Should find students matching both filters");
    }
    
    // PATH 15: name matches but belt doesn't - nameMatch true, beltMatch false
    @Test
    @DisplayName("filterByNameAndBelt: name matches but belt doesn't")
    void testFilterByNameAndBelt_NameMatchBeltNoMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Alice", "Yellow");
        
        assertEquals(0, tableModel.getRowCount(), "Should not show Alice when belt doesn't match");
    }
    
    // PATH 16: belt matches but name doesn't - beltMatch true, nameMatch false
    @Test
    @DisplayName("filterByNameAndBelt: belt matches but name doesn't")
    void testFilterByNameAndBelt_BeltMatchNameNoMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "White", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Charlie", "White");
        
        assertEquals(0, tableModel.getRowCount(), "Should not show students when name doesn't match");
    }
    
    // PATH 17: case insensitive on both filters
    @Test
    @DisplayName("filterByNameAndBelt: case insensitive on both filters")
    void testFilterByNameAndBelt_CaseInsensitive() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("bob", "bob@test.com", "222", "yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("ALICE", "WHITE");
        
        assertEquals(1, tableModel.getRowCount(), "Should match regardless of case");
        assertEquals("Alice", tableModel.getValueAt(0, 0), "Should find Alice");
    }
    
    // PATH 18: empty string for name with specific belt
    @Test
    @DisplayName("filterByNameAndBelt: empty name with specific belt")
    void testFilterByNameAndBelt_EmptyNameSpecificBelt() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Charlie", "charlie@test.com", "333", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("", "Yellow");
        
        assertEquals(2, tableModel.getRowCount(), "Should show all Yellow belts when name is empty");
    }
    
    // PATH 19: partial name match with belt filter
    @Test
    @DisplayName("filterByNameAndBelt: partial name match with belt filter")
    void testFilterByNameAndBelt_PartialNameWithBelt() {
        StudentManager.createStudent("Alice Anderson", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Andy Adams", "andy@test.com", "222", "White", CalendarDate.today());
        StudentManager.createStudent("Andrew Allen", "andrew@test.com", "333", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("And", "White");
        
        assertEquals(2, tableModel.getRowCount(), "Should find students with 'And' in name and White belt");
    }
    
    // PATH 20: all students filtered out with both conditions
    @Test
    @DisplayName("filterByNameAndBelt: all students filtered out")
    void testFilterByNameAndBelt_AllFilteredOut() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "Yellow", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Nonexistent", "Black");
        
        assertEquals(0, tableModel.getRowCount(), "Should show no students when nothing matches");
    }
    
    // PATH 21: empty student list with filters
    @Test
    @DisplayName("filterByNameAndBelt: empty student list")
    void testFilterByNameAndBelt_EmptyStudentList() {
        tableModel.filterByNameAndBelt("Alice", "White");
        
        assertEquals(0, tableModel.getRowCount(), "Should return 0 when no students exist");
    }
    
    // PATH 22: single student matches both filters
    @Test
    @DisplayName("filterByNameAndBelt: single student matches both")
    void testFilterByNameAndBelt_SingleStudentMatch() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("Alice", "White");
        
        assertEquals(1, tableModel.getRowCount(), "Should find the one matching student");
        assertEquals("Alice", tableModel.getValueAt(0, 0), "Should be Alice");
    }
    
    // PATH 23: whitespace in search text with belt filter
    @Test
    @DisplayName("filterByNameAndBelt: whitespace search with belt filter")
    void testFilterByNameAndBelt_WhitespaceWithBelt() {
        StudentManager.createStudent("Alice", "alice@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Bob", "bob@test.com", "222", "White", CalendarDate.today());
        
        tableModel.filterByNameAndBelt("   ", "White");
        
        assertEquals(2, tableModel.getRowCount(), "Should show all White belts when name search is whitespace");
    }
}
