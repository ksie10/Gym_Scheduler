package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import memoranda.date.CalendarDate;
import nu.xom.Document;
import nu.xom.Element;

/**
 * Whitebox tests for StudentManager covering all critical paths.
 * 
 * Critical paths tested:
 * 1. getStudent() - loop with early exit on match
 * 2. getStudent() - loop completes without match
 * 3. getAllStudents() - loop 0, 1, n iterations
 * 4. getAllStudentsCount() - exception handling
 * 5. getEligibleStudents() - loop with conditional check
 * 6. getEligibleStudentsCount() - loop with counter increment
 * 7. getStudentsByBeltRank() - loop with string comparison
 * 8. removeStudent() - null check, loop with removal
 * 9. updateStudent() - null check
 */
@DisplayName("StudentManager Whitebox Tests - Critical Paths")
public class WBStudentManagerTest {

    @BeforeEach
    void setUp() {
        StudentManager._doc = new Document(new Element("students-list"));
        StudentManager._root = StudentManager._doc.getRootElement();
    }
    
    // PATH 1: getStudent() - loop finds match on first iteration
    @Test
    @DisplayName("Path: getStudent finds match on first student")
    void testGetStudent_FirstMatch() {
        Student s1 = StudentManager.createStudent("Student 1", "s1@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Student 2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        
        Student found = StudentManager.getStudent(s1.getID());
        
        assertNotNull(found);
        assertEquals(s1.getID(), found.getID());
    }
    
    // PATH 2: getStudent() - loop finds match on middle iteration
    @Test
    @DisplayName("Path: getStudent finds match in middle of list")
    void testGetStudent_MiddleMatch() {
        StudentManager.createStudent("Student 1", "s1@test.com", "111", "White", CalendarDate.today());
        Student s2 = StudentManager.createStudent("Student 2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Student 3", "s3@test.com", "333", "Green", CalendarDate.today());
        
        Student found = StudentManager.getStudent(s2.getID());
        
        assertNotNull(found);
        assertEquals(s2.getID(), found.getID());
    }
    
    // PATH 3: getStudent() - loop completes without finding match
    @Test
    @DisplayName("Path: getStudent returns null when not found")
    void testGetStudent_NoMatch() {
        StudentManager.createStudent("Student 1", "s1@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Student 2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        
        Student found = StudentManager.getStudent("non-existent-id");
        
        assertNull(found);
    }
    
    // PATH 4: getAllStudents() - loop with 0 iterations (empty list)
    @Test
    @DisplayName("Path: getAllStudents with empty list")
    void testGetAllStudents_EmptyList() {
        Vector students = StudentManager.getAllStudents();
        
        assertNotNull(students);
        assertEquals(0, students.size());
    }
    
    // PATH 5: getAllStudents() - loop with 1 iteration
    @Test
    @DisplayName("Path: getAllStudents with single student")
    void testGetAllStudents_SingleStudent() {
        StudentManager.createStudent("Only Student", "only@test.com", "111", "White", CalendarDate.today());
        
        Vector students = StudentManager.getAllStudents();
        
        assertEquals(1, students.size());
    }
    
    // PATH 6: getAllStudents() - loop with n iterations
    @Test
    @DisplayName("Path: getAllStudents with multiple students")
    void testGetAllStudents_MultipleStudents() {
        StudentManager.createStudent("Student 1", "s1@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("Student 2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        StudentManager.createStudent("Student 3", "s3@test.com", "333", "Green", CalendarDate.today());
        
        Vector students = StudentManager.getAllStudents();
        
        assertEquals(3, students.size());
    }
    
    // PATH 7: getAllStudentsCount() - try block succeeds
    @Test
    @DisplayName("Path: getAllStudentsCount normal execution")
    void testGetAllStudentsCount_NormalExecution() {
        StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        
        int count = StudentManager.getAllStudentsCount();
        
        assertEquals(2, count);
    }
    
    // PATH 8: getAllStudentsCount() - catch block (NullPointerException)
    @Test
    @DisplayName("Path: getAllStudentsCount handles null exception")
    void testGetAllStudentsCount_NullException() {
        StudentManager._root = null;
        
        int count = StudentManager.getAllStudentsCount();
        
        assertEquals(0, count, "Should return 0 on exception");
    }
    
    // PATH 9: getEligibleStudents() - empty list (loop 0 iterations)
    @Test
    @DisplayName("Path: getEligibleStudents with no students")
    void testGetEligibleStudents_EmptyList() {
        Vector eligible = StudentManager.getEligibleStudents();
        
        assertNotNull(eligible);
        assertEquals(0, eligible.size());
    }
    
    // PATH 10: getEligibleStudents() - no eligible students (if condition always false)
    @Test
    @DisplayName("Path: getEligibleStudents when none are eligible")
    void testGetEligibleStudents_NoneEligible() {
        Student s1 = StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        Student s2 = StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        s1.setEligibleForAdvancement(false);
        s2.setEligibleForAdvancement(false);
        
        Vector eligible = StudentManager.getEligibleStudents();
        
        assertEquals(0, eligible.size());
    }
    
    // PATH 11: getEligibleStudents() - some eligible (if condition sometimes true)
    @Test
    @DisplayName("Path: getEligibleStudents with mixed eligibility")
    void testGetEligibleStudents_MixedEligibility() {
        Student s1 = StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        Student s2 = StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        Student s3 = StudentManager.createStudent("S3", "s3@test.com", "333", "Green", CalendarDate.today());
        
        s1.setEligibleForAdvancement(true);
        s2.setEligibleForAdvancement(false);
        s3.setEligibleForAdvancement(true);
        
        Vector eligible = StudentManager.getEligibleStudents();
        
        assertEquals(2, eligible.size());
    }
    
    // PATH 12: getEligibleStudents() - all eligible (if condition always true)
    @Test
    @DisplayName("Path: getEligibleStudents when all are eligible")
    void testGetEligibleStudents_AllEligible() {
        Student s1 = StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        Student s2 = StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        
        s1.setEligibleForAdvancement(true);
        s2.setEligibleForAdvancement(true);
        
        Vector eligible = StudentManager.getEligibleStudents();
        
        assertEquals(2, eligible.size());
    }
    
    // PATH 13: getEligibleStudentsCount() - counter never increments
    @Test
    @DisplayName("Path: getEligibleStudentsCount with no eligible students")
    void testGetEligibleStudentsCount_NoneEligible() {
        Student s1 = StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        s1.setEligibleForAdvancement(false);
        
        int count = StudentManager.getEligibleStudentsCount();
        
        assertEquals(0, count);
    }
    
    // PATH 14: getEligibleStudentsCount() - counter increments multiple times
    @Test
    @DisplayName("Path: getEligibleStudentsCount with multiple eligible")
    void testGetEligibleStudentsCount_MultipleEligible() {
        Student s1 = StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        Student s2 = StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        Student s3 = StudentManager.createStudent("S3", "s3@test.com", "333", "Green", CalendarDate.today());
        
        s1.setEligibleForAdvancement(true);
        s2.setEligibleForAdvancement(false);
        s3.setEligibleForAdvancement(true);
        
        int count = StudentManager.getEligibleStudentsCount();
        
        assertEquals(2, count);
    }
    
    // PATH 15: getStudentsByBeltRank() - no matches (if condition always false)
    @Test
    @DisplayName("Path: getStudentsByBeltRank with no matches")
    void testGetStudentsByBeltRank_NoMatches() {
        StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        
        Vector students = StudentManager.getStudentsByBeltRank("Black");
        
        assertEquals(0, students.size());
    }
    
    // PATH 16: getStudentsByBeltRank() - case insensitive match
    @Test
    @DisplayName("Path: getStudentsByBeltRank case insensitive")
    void testGetStudentsByBeltRank_CaseInsensitive() {
        StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        StudentManager.createStudent("S2", "s2@test.com", "222", "white", CalendarDate.today());
        
        Vector students = StudentManager.getStudentsByBeltRank("WHITE");
        
        assertEquals(2, students.size(), "Should match case-insensitively");
    }
    
    // PATH 17: getStudentsByBeltRank() - multiple matches
    @Test
    @DisplayName("Path: getStudentsByBeltRank with multiple matches")
    void testGetStudentsByBeltRank_MultipleMatches() {
        StudentManager.createStudent("S1", "s1@test.com", "111", "Yellow", CalendarDate.today());
        StudentManager.createStudent("S2", "s2@test.com", "222", "White", CalendarDate.today());
        StudentManager.createStudent("S3", "s3@test.com", "333", "Yellow", CalendarDate.today());
        
        Vector students = StudentManager.getStudentsByBeltRank("Yellow");
        
        assertEquals(2, students.size());
    }
    
    // PATH 18: removeStudent() - student is null (if condition true)
    @Test
    @DisplayName("Path: removeStudent when student not found")
    void testRemoveStudent_StudentNotFound() {
        int initialCount = StudentManager.getAllStudents().size();
        
        StudentManager.removeStudent("non-existent-id");
        
        int finalCount = StudentManager.getAllStudents().size();
        assertEquals(initialCount, finalCount, "Count should not change");
    }
    
    // PATH 19: removeStudent() - student found, loop to find and remove
    @Test
    @DisplayName("Path: removeStudent successfully removes student")
    void testRemoveStudent_SuccessfulRemoval() {
        Student s1 = StudentManager.createStudent("S1", "s1@test.com", "111", "White", CalendarDate.today());
        Student s2 = StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", CalendarDate.today());
        
        int beforeCount = StudentManager.getAllStudents().size();
        StudentManager.removeStudent(s1.getID());
        int afterCount = StudentManager.getAllStudents().size();
        
        assertEquals(beforeCount - 1, afterCount);
        assertNull(StudentManager.getStudent(s1.getID()));
        assertNotNull(StudentManager.getStudent(s2.getID()));
    }
    
    // PATH 20: updateStudent() - null student (if condition true)
    @Test
    @DisplayName("Path: updateStudent with null student")
    void testUpdateStudent_NullStudent() {
        assertDoesNotThrow(() -> StudentManager.updateStudent(null),
            "Should handle null student gracefully");
    }
    
    // PATH 21: updateStudent() - valid student (if condition false)
    @Test
    @DisplayName("Path: updateStudent with valid student")
    void testUpdateStudent_ValidStudent() {
        Student student = StudentManager.createStudent("Original", "orig@test.com", "111", "White", CalendarDate.today());
        student.setName("Updated");
        
        assertDoesNotThrow(() -> StudentManager.updateStudent(student),
            "Should update valid student");
        
        Student retrieved = StudentManager.getStudent(student.getID());
        assertEquals("Updated", retrieved.getName());
    }
    
    // PATH 22: createStudent with ID - all parameters
    @Test
    @DisplayName("Path: createStudent with explicit ID")
    void testCreateStudent_WithExplicitId() {
        Student student = StudentManager.createStudent(
            "custom-id-123",
            "Test Student",
            "test@test.com",
            "555-1234",
            "Blue",
            CalendarDate.today()
        );
        
        assertNotNull(student);
        assertEquals("custom-id-123", student.getID());
        assertEquals("Test Student", student.getName());
    }
    
    // PATH 23: createStudent without ID - delegates to method with ID
    @Test
    @DisplayName("Path: createStudent generates ID automatically")
    void testCreateStudent_AutoGeneratedId() {
        Student student = StudentManager.createStudent(
            "Auto ID Student",
            "auto@test.com",
            "555-1234",
            "Green",
            CalendarDate.today()
        );
        
        assertNotNull(student);
        assertNotNull(student.getID());
        assertFalse(student.getID().isEmpty());
    }
    
    // PATH 24: createStudent - initializes all fields
    @Test
    @DisplayName("Path: createStudent initializes all fields correctly")
    void testCreateStudent_InitializesAllFields() {
        CalendarDate enrollDate = CalendarDate.today();
        Student student = StudentManager.createStudent(
            "New Student",
            "new@test.com",
            "555-9999",
            "Orange",
            enrollDate
        );
        
        assertEquals("New Student", student.getName());
        assertEquals("new@test.com", student.getEmail());
        assertEquals("555-9999", student.getPhone());
        assertEquals("Orange", student.getCurrentBeltRank());
        assertEquals(0, student.getTotalClassesAttended());
        assertEquals(0, student.getClassesAtCurrentBelt());
        assertFalse(student.isEligibleForAdvancement());
    }
}
